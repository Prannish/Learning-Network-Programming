//Client: SocketChannelClient.java
import java.io.*;
import java.net.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.channels.SocketChannel;
import java.nio.file.*;
import java.util.EnumSet;

public class ServerSocketChannelDemo {
   public static void main(String[] args) throws IOException {
      ServerSocketChannel serverSocket = null;
      SocketChannel client = null;
      serverSocket = ServerSocketChannel.open();
      serverSocket.socket().bind(new InetSocketAddress(9000));
	  System.out.println("Server Started at : 9000");
      client = serverSocket.accept();
      System.out.println("Connection Set:  " + client.getRemoteAddress());
      
	  FileChannel fileChannel = FileChannel.open(
		Paths.get("received.txt"),
		StandardOpenOption.CREATE,
		StandardOpenOption.WRITE
	  );
 
	 ByteBuffer buffer = ByteBuffer.allocate(1024);
      while(client.read(buffer) > 0) {
         buffer.flip();
         fileChannel.write(buffer);
         buffer.clear();
      }
	  
      fileChannel.close();
      System.out.println("File Received");
      client.close();
   }
}

//Output
//Running the client will not print anything until server starts.

