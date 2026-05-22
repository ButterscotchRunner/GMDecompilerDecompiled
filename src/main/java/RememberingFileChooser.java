import java.io.File;
import java.util.prefs.Preferences;
import javax.swing.JFileChooser;

// $VF: renamed from: c
public class RememberingFileChooser extends JFileChooser {
   // $VF: renamed from: b java.util.prefs.Preferences
   private Preferences field_52;
   // $VF: renamed from: A long
   private static final long field_53 = 1L;
   // $VF: renamed from: a java.lang.String
   private String field_54;

   @Override
   public void cancelSelection() {
      super.cancelSelection();
      this.method_71();
   }

   public RememberingFileChooser(String var1, String var2) {
      this.field_54 = var2;
      this.field_52 = Preferences.userRoot().node(var1);
      this.setCurrentDirectory(new File(this.field_52.get(var2, this.getCurrentDirectory().getAbsolutePath())));
   }

   // $VF: renamed from: a () void
   private void method_71() {
      this.field_52.put(this.field_54, this.getCurrentDirectory().getAbsolutePath());
   }

   @Override
   public void approveSelection() {
      super.approveSelection();
      this.method_71();
   }
}
