import java.nio.*;
import java.nio.channels.*;
import java.net.*;
import java.util.*;

public class CharGenClient {
    public static void main(String[] args) throws Exception {
        int port = 1919;
        InetSocketAddress serverAddress = new InetSocketAddress("localhost", port);
        SocketChannel client = SocketChannel.open();
        client.configureBlocking(false);
        client.connect(serverAddress);

        Selector selector = Selector.open();
        client.register(selector, SelectionKey.OP_CONNECT | SelectionKey.OP_READ);

        ByteBuffer buffer = ByteBuffer.allocate(72);
        int totalChars = 0;           
        final int maxChars = 95;      

        while (true) {
            selector.select();
            Iterator<SelectionKey> it = selector.selectedKeys().iterator();
            while (it.hasNext()) {
                SelectionKey key = it.next();
                it.remove();

                SocketChannel channel = (SocketChannel) key.channel();
                if (key.isConnectable()) {
                    if (channel.finishConnect()) {
                        System.out.println("Connected to CharGen Server: " + channel.getRemoteAddress());
                    }
                }

                if (key.isReadable()) {
                    buffer.clear();
                    int bytesRead = channel.read(buffer);

                    if (bytesRead > 0) {
                        buffer.flip();
                        byte[] arr = new byte[buffer.remaining()];

                        buffer.get(arr);
                        // Only count printable ASCII
                        for (byte b : arr) {
                            if (b >= 32 && b <= 126) {
                                System.out.print((char) b);
                                totalChars++;
                            }
                        }
                        // Stop chargen
                        if (totalChars >= maxChars) {
                            System.out.println("\nAll printable char printed.");
                            channel.close();
                            return;
                        }
                    }
                }
            }
        }
    }
}
