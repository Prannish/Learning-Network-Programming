import java.nio.*;
import java.nio.channels.*;
import java.net.*;
import java.util.*;

public class CharGenServer {
    public static final int DEFAULT_PORT = 1919;
    public static void main(String[] args) throws Exception {
        int port = DEFAULT_PORT;
        System.out.println("CharGen Server listening on port " + port);
        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.configureBlocking(false);
        serverChannel.bind(new InetSocketAddress(port));

        Selector selector = Selector.open();
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);

        while (true) {
            selector.select();
            Iterator<SelectionKey> it = selector.selectedKeys().iterator();
            while (it.hasNext()) {
                SelectionKey key = it.next();
                it.remove();

                if (key.isAcceptable()) {
                    ServerSocketChannel server = (ServerSocketChannel) key.channel();
                    SocketChannel client = server.accept();
                    
					if (client == null) continue;
                    client.configureBlocking(false);
                    System.out.println("Accepted: " + client);

                    // Buffer holds 72 ASCII characters starting from ' ' (32)
                    ByteBuffer buffer = ByteBuffer.allocate(72);
                    for (int i = 0; i < 72; i++) {
                        buffer.put((byte) (' ' + (i % 95))); // printable ASCII 32-126=94 char
                    }
                    buffer.flip();

                    client.register(selector, SelectionKey.OP_WRITE, buffer);

                } else if (key.isWritable()) {
                    SocketChannel client = (SocketChannel) key.channel();
                    ByteBuffer buffer = (ByteBuffer) key.attachment();
                    if (!buffer.hasRemaining()) {
                        buffer.rewind(); // infinite loop pattern
                    }
                    int bytesWritten = client.write(buffer);

					//client close 
                    if (bytesWritten == -1) {
                        System.out.println("Client closed connection: " + client);
                        key.cancel();
                        client.close();
                    }
                }
            }
        }
    }
}
