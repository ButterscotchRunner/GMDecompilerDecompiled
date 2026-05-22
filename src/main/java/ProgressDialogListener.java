import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// $VF: renamed from: d
class ProgressDialogListener extends WindowAdapter implements ActionListener {
   private ProgressDialog dialog;

   @Override
   public void actionPerformed(ActionEvent var1) {
      GmDecompiler.workerThread.stop();
      this.dialog.dispose();
   }

   @Override
   public void windowClosed(WindowEvent var1) {
      GmDecompiler.workerThread.stop();
   }

   ProgressDialogListener(ProgressDialog var1, Object var2) {
      this.dialog = var1;
   }
}
