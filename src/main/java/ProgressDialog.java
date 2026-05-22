import java.awt.FlowLayout;
import java.awt.Dialog.ModalityType;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

// $VF: renamed from: g
public class ProgressDialog extends JDialog {
   // $VF: renamed from: b javax.swing.JProgressBar
   public JProgressBar field_49;
   // $VF: renamed from: A long
   private static final long field_50 = 1L;
   // $VF: renamed from: a d
   private ProgressDialogListener field_51 = new ProgressDialogListener(this, null);

   public ProgressDialog() {
      super(GmDecompiler.field_30, "Working...");
      this.setModalityType(ModalityType.APPLICATION_MODAL);
      this.setDefaultCloseOperation(2);
      this.addWindowListener(this.field_51);
      this.add(new JLabel(" "));
      this.field_49 = new JProgressBar();
      this.field_49.setStringPainted(true);
      this.field_49.setAlignmentX(0.5F);
      this.field_49.setAlignmentY(0.5F);
      this.setLayout(new BoxLayout(this.getContentPane(), 1));
      JLabel var1 = new JLabel(" ");
      JPanel var2;
      (var2 = new JPanel(new FlowLayout())).add(var1);
      var2.add(this.field_49);
      var2.add(var1);
      this.add(var2);
      JButton var3 = new JButton("Cancel");
      this.add(var1);
      var3.setAlignmentX(0.5F);
      var3.setAlignmentY(0.5F);
      var3.addActionListener(this.field_51);
      this.add(var3);
      this.add(var1);
      this.pack();
      this.setResizable(false);
   }

   // $VF: renamed from: a () void
   public void method_69() {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            ProgressDialog.this.setVisible(true);
         }
      });
      this.setLocationRelativeTo(GmDecompiler.field_30);
   }

   // $VF: renamed from: a (int, java.lang.String) void
   public void method_70(final int var1, final String var2) {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            if (var1 >= 0 && var1 <= 100) {
               ProgressDialog.this.field_49.setValue(var1);
            } else {
               ProgressDialog.this.field_49.setIndeterminate(true);
            }

            ProgressDialog.this.field_49.setString(var2);
         }
      });
   }
}
