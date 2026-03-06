import java.nio.*;
import java.nio.channels.*;
import java.net.*;
import java.util.*;

public class IntgenServer {
    public static final int DEFAULT_PORT = 1919;
    public static void main(String[] args) throws Exception {
        int port = DEFAULT_PORT;
        System.out.println("Listening for connections on port " + port);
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
                it.remove();	// remove key for re-processing

                if (key.isAcceptable()) {
                    ServerSocketChannel server = (ServerSocketChannel) key.channel();
                    SocketChannel client = server.accept();
                    if (client == null) continue;

                    client.configureBlocking(false);
                    System.out.println("Accepted: " + client);

                    ByteBuffer buffer = ByteBuffer.allocate(4);
                    buffer.putInt(0);  // start from 0
                    buffer.flip();

                    client.register(selector, SelectionKey.OP_WRITE, buffer);

                } else if (key.isWritable()) {
                    SocketChannel client = (SocketChannel) key.channel();
                    ByteBuffer buffer = (ByteBuffer) key.attachment();

                    if (!buffer.hasRemaining()) {
                        buffer.rewind();
                        int value = buffer.getInt();

                        if (value >= 1000) {   // stop sending after 1000
                            System.out.println("Reached 1000 for client. Closing: " + client);
                            key.cancel();
                            client.close();
                            continue;
                        }

                        buffer.clear();
                        buffer.putInt(value + 1);
                        buffer.flip();
                    }

                    int bytesWritten = client.write(buffer);

                    // Handle client closing connection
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
