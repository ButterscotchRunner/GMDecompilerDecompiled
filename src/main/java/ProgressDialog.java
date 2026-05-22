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
   public JProgressBar progressBar;
   // $VF: renamed from: A long
   private static final long serialVersionUID_PD = 1L;
   // $VF: renamed from: a d
   private ProgressDialogListener listener = new ProgressDialogListener(this, null);

   public ProgressDialog() {
      super(GmDecompiler.mainFrame, "Working...");
      this.setModalityType(ModalityType.APPLICATION_MODAL);
      this.setDefaultCloseOperation(2);
      this.addWindowListener(this.listener);
      this.add(new JLabel(" "));
      this.progressBar = new JProgressBar();
      this.progressBar.setStringPainted(true);
      this.progressBar.setAlignmentX(0.5F);
      this.progressBar.setAlignmentY(0.5F);
      this.setLayout(new BoxLayout(this.getContentPane(), 1));
      JLabel spacer = new JLabel(" ");
      JPanel barPanel = new JPanel(new FlowLayout());
      barPanel.add(spacer);
      barPanel.add(this.progressBar);
      barPanel.add(spacer);
      this.add(barPanel);
      JButton cancelButton = new JButton("Cancel");
      this.add(spacer);
      cancelButton.setAlignmentX(0.5F);
      cancelButton.setAlignmentY(0.5F);
      cancelButton.addActionListener(this.listener);
      this.add(cancelButton);
      this.add(spacer);
      this.pack();
      this.setResizable(false);
   }

   // $VF: renamed from: a () void
   public void show() {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            ProgressDialog.this.setVisible(true);
         }
      });
      this.setLocationRelativeTo(GmDecompiler.mainFrame);
   }

   // $VF: renamed from: a (int, java.lang.String) void
   public void update(final int percent, final String message) {
      SwingUtilities.invokeLater(new Runnable() {
         // $VF: renamed from: run () void
         @Override
         public void run() {
            if (percent >= 0 && percent <= 100) {
               ProgressDialog.this.progressBar.setValue(percent);
            } else {
               ProgressDialog.this.progressBar.setIndeterminate(true);
            }

            ProgressDialog.this.progressBar.setString(message);
         }
      });
   }
}
