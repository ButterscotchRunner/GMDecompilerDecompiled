import java.io.File;
import javax.swing.filechooser.FileFilter;

// $VF: renamed from: t
class class_0 extends FileFilter {
   // $VF: renamed from: A java.lang.String[]
   String[] field_0;
   // $VF: renamed from: a java.lang.String
   String field_1;

   @Override
   public boolean accept(File var1) {
      if (var1.isDirectory()) {
         return true;
      }

      String[] var5 = this.field_0;
      int var4 = this.field_0.length;

      int var3;
      for (int var10000 = var3 = 0; var10000 < var4; var10000 = ++var3) {
         String var2 = var5[var3];
         if (var1.getPath().endsWith(var2)) {
            return true;
         }
      }

      return false;
   }

   class_0(String var1, String var2) {
      this.field_0 = new String[]{class_19.method_88("{") + var1};
      this.field_1 = var2;
   }

   @Override
   public String getDescription() {
      return this.field_1;
   }

   class_0(String[] var1, String var2) {
      this.field_0 = new String[var1.length];

      int var3;
      for (int var10000 = var3 = 0; var10000 < var1.length; var10000 = ++var3) {
         this.field_0[var3] = class_19.method_88("{") + var1[var3];
      }

      this.field_1 = var2;
   }
}
