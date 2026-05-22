import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// $VF: renamed from: d
class class_15 extends WindowAdapter implements ActionListener {
   private class_16 field_48;

   @Override
   public void actionPerformed(ActionEvent var1) {
      GmDecompiler.field_22.stop();
      this.field_48.dispose();
   }

   @Override
   public void windowClosed(WindowEvent var1) {
      GmDecompiler.field_22.stop();
   }

   class_15(class_16 var1, Object var2) {
      this.field_48 = var1;
   }
}
