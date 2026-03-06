import java.nio.*;
import java.nio.channels.*;
import java.net.*;
import java.util.*;

public class IntgenClient {
    public static void main(String[] args) throws Exception {
        int port = 1919;
        InetSocketAddress serverAddress = new InetSocketAddress("localhost", port);

        // Open SocketChannel and configure non-blocking
        SocketChannel client = SocketChannel.open();
        client.configureBlocking(false);
        client.connect(serverAddress);

        Selector selector = Selector.open();
        client.register(selector, SelectionKey.OP_CONNECT | SelectionKey.OP_READ);
        ByteBuffer buffer = ByteBuffer.allocate(4);

        while (true) {
            selector.select();
            Iterator<SelectionKey> it = selector.selectedKeys().iterator();
            while (it.hasNext()) {
                SelectionKey key = it.next();
                it.remove();
                SocketChannel channel = (SocketChannel) key.channel();
                if (key.isConnectable()) {
                    if (channel.finishConnect()) {
                        System.out.println("Connected to server: " + channel.getRemoteAddress());
                    }
                }

                if (key.isReadable()) {
                    buffer.clear();
                    int bytesRead = channel.read(buffer);
                    if (bytesRead > 0) {
                        buffer.flip();
                        int value = buffer.getInt();
                        System.out.println("Received: " + value);
						
						if (value >= 1000) {  // stop after 1000
                            System.out.println("Reached 1000. Closing connection.");
                            channel.close();
                            return;  // exit program
                        }
                    }
                }
            }
        }
    }
}
