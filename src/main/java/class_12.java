import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

// $VF: renamed from: i
public class class_12 extends class_11 {
   public class_12(File var1) throws FileNotFoundException {
      super(var1);
   }

   public class_12(String var1) throws FileNotFoundException {
      super(var1);
   }

   public class_12(InputStream var1) {
      super(var1);
   }

   @Override
   public int read() throws IOException {
      int var1;
      if ((var1 = this.field_14.read()) == -1) {
         throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}l0"));
      }

      var1 = var1 + this.field_15 & 0xFF;
      this.field_15++;
      return var1;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var4;
      if ((var4 = this.field_14.read(var1, var2, var3)) != var3) {
         throw new IOException(class_19.method_88("A{rl`pp`yq?qvq;{b5a}l0"));
      }

      int var5;
      for (int var10000 = var5 = 0; var10000 < var4; var10000 = ++var5) {
         int var7 = (var1[var2 + var5] & 255) + this.field_15 + var5 & 0xFF;
         var1[var2 + var5] = (byte)var7;
      }

      this.field_15 += var4;
      return var4;
   }
}
