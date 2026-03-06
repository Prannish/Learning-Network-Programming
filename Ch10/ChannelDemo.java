//ChannelDemo.java
import java.io.*;
import java.nio.*;

public class ChannelDemo{
	public static void main(String[] args) throws Exception{
		RandomAccessFile f = new RandomAccessFile("abc.txt", "r");
		FileChannel fc = f.getChannel();
		ByteBuffer bb = fc.allocate(512);
		while(fc.read(bb) > 0){
			bb.flip();
			while(bb.hasRemaining(){
				System.out.println(char(bb.get());
			}
		}
		f.close();
	}
}