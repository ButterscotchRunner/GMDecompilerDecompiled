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
public class class_16 extends JDialog {
   // $VF: renamed from: b javax.swing.JProgressBar
   public JProgressBar field_49;
   // $VF: renamed from: A long
   private static final long field_50 = 1L;
   // $VF: renamed from: a d
   private class_15 field_51 = new class_15(this, null);

   public class_16() {
      super(GmDecompiler.field_30, class_19.method_88("Cze\u007fy{t:2{"));
      this.setModalityType(ModalityType.APPLICATION_MODAL);
      this.setDefaultCloseOperation(2);
      this.addWindowListener(this.field_51);
      this.add(new JLabel(class_19.method_88("u")));
      this.field_49 = new JProgressBar();
      this.field_49.setStringPainted(true);
      this.field_49.setAlignmentX(0.5F);
      this.field_49.setAlignmentY(0.5F);
      this.setLayout(new BoxLayout(this.getContentPane(), 1));
      JLabel var1 = new JLabel(class_19.method_88("u"));
      JPanel var2;
      (var2 = new JPanel(new FlowLayout())).add(var1);
      var2.add(this.field_49);
      var2.add(var1);
      this.add(var2);
      JButton var3 = new JButton(class_19.method_88("Wtywu9"));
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
            class_16.this.setVisible(true);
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
               class_16.this.field_49.setValue(var1);
            } else {
               class_16.this.field_49.setIndeterminate(true);
            }

            class_16.this.field_49.setString(var2);
         }
      });
   }
}
