import java.io.File;
import java.util.prefs.Preferences;
import javax.swing.JFileChooser;

// $VF: renamed from: c
public class RememberingFileChooser extends JFileChooser {
   // $VF: renamed from: b java.util.prefs.Preferences
   private Preferences prefs;
   // $VF: renamed from: A long
   private static final long serialVersionUID_RFC = 1L;
   // $VF: renamed from: a java.lang.String
   private String prefsKey;

   @Override
   public void cancelSelection() {
      super.cancelSelection();
      this.savePrefs();
   }

   public RememberingFileChooser(String prefsNode, String prefsKey) {
      this.prefsKey = prefsKey;
      this.prefs = Preferences.userRoot().node(prefsNode);
      this.setCurrentDirectory(new File(this.prefs.get(prefsKey, this.getCurrentDirectory().getAbsolutePath())));
   }

   // $VF: renamed from: a () void
   private void savePrefs() {
      this.prefs.put(this.prefsKey, this.getCurrentDirectory().getAbsolutePath());
   }

   @Override
   public void approveSelection() {
      super.approveSelection();
      this.savePrefs();
   }
}
