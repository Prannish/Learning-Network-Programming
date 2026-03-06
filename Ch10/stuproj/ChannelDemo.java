import java.io.*;
import java.nio.*;
import java.nio.channels.*;

public class ChannelDemo {
    public static void main(String[] args) throws Exception {
        RandomAccessFile f = new RandomAccessFile("abc.txt", "r");
        FileChannel fc = f.getChannel();
        ByteBuffer bb = ByteBuffer.allocate(512);
        while (fc.read(bb) > 0) {
            bb.flip();
            while (bb.hasRemaining()) {
                System.out.print((char) bb.get());
            }
            bb.clear();
        }
        f.close();
    }
}
