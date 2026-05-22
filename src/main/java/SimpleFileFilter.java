import java.io.File;
import javax.swing.filechooser.FileFilter;

// $VF: renamed from: t
class SimpleFileFilter extends FileFilter {
   // $VF: renamed from: A java.lang.String[]
   String[] extensions;
   // $VF: renamed from: a java.lang.String
   String description;

   @Override
   public boolean accept(File var1) {
      if (var1.isDirectory()) {
         return true;
      }

      String[] var5 = this.extensions;
      int var4 = this.extensions.length;

      int var3;
      for (int var10000 = var3 = 0; var10000 < var4; var10000 = ++var3) {
         String var2 = var5[var3];
         if (var1.getPath().endsWith(var2)) {
            return true;
         }
      }

      return false;
   }

   SimpleFileFilter(String var1, String var2) {
      this.extensions = new String[]{"." + var1};
      this.description = var2;
   }

   @Override
   public String getDescription() {
      return this.description;
   }

   SimpleFileFilter(String[] var1, String var2) {
      this.extensions = new String[var1.length];

      int var3;
      for (int var10000 = var3 = 0; var10000 < var1.length; var10000 = ++var3) {
         this.extensions[var3] = "." + var1[var3];
      }

      this.description = var2;
   }
}
