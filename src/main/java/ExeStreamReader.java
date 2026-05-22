import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

// $VF: renamed from: i
public class ExeStreamReader extends GmStreamReader {
   public ExeStreamReader(File file) throws FileNotFoundException {
      super(file);
   }

   public ExeStreamReader(String path) throws FileNotFoundException {
      super(path);
   }

   public ExeStreamReader(InputStream in) {
      super(in);
   }

   @Override
   public int read() throws IOException {
      int b = this.bufferedStream.read();
      if (b == -1) {
         throw new IOException("Unexpected end of file");
      }

      b = b + this.position & 0xFF;
      this.position++;
      return b;
   }

   @Override
   public int read(byte[] buffer, int offset, int length) throws IOException {
      int actuallyRead = this.bufferedStream.read(buffer, offset, length);
      if (actuallyRead != length) {
         throw new IOException("Unexpected end of file");
      }

      for (int i = 0; i < actuallyRead; i++) {
         int decoded = (buffer[offset + i] & 255) + this.position + i & 0xFF;
         buffer[offset + i] = (byte)decoded;
      }

      this.position += actuallyRead;
      return actuallyRead;
   }
}
