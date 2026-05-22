import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

// $VF: renamed from: i
public class ExeStreamReader extends GmStreamReader {
   public ExeStreamReader(File var1) throws FileNotFoundException {
      super(var1);
   }

   public ExeStreamReader(String var1) throws FileNotFoundException {
      super(var1);
   }

   public ExeStreamReader(InputStream var1) {
      super(var1);
   }

   @Override
   public int read() throws IOException {
      int var1;
      if ((var1 = this.bufferedStream.read()) == -1) {
         throw new IOException("Unexpected end of file");
      }

      var1 = var1 + this.position & 0xFF;
      this.position++;
      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4;
      if ((var4 = this.bufferedStream.read(var1, var2, var3)) != var3) {
         throw new IOException("Unexpected end of file");
      }

      int var5;
      for (int var10000 = var5 = 0; var10000 < var4; var10000 = ++var5) {
         int var7 = (var1[var2 + var5] & 255) + this.position + var5 & 0xFF;
         var1[var2 + var5] = (byte)var7;
      }

      this.position += var4;
      return var4;
   }
}
