import java.io.File;
import javax.swing.filechooser.FileFilter;

// $VF: renamed from: t
class SimpleFileFilter extends FileFilter {
   // $VF: renamed from: A java.lang.String[]
   String[] extensions;
   // $VF: renamed from: a java.lang.String
   String description;

   @Override
   public boolean accept(File file) {
      if (file.isDirectory()) {
         return true;
      }

      for (String ext : this.extensions) {
         if (file.getPath().endsWith(ext)) {
            return true;
         }
      }

      return false;
   }

   SimpleFileFilter(String extension, String description) {
      this.extensions = new String[]{"." + extension};
      this.description = description;
   }

   @Override
   public String getDescription() {
      return this.description;
   }

   SimpleFileFilter(String[] exts, String description) {
      this.extensions = new String[exts.length];

      for (int i = 0; i < exts.length; i++) {
         this.extensions[i] = "." + exts[i];
      }

      this.description = description;
   }
}
