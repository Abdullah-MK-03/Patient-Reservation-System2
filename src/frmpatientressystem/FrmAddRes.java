package frmpatientressystem;

public class FrmAddRes extends javax.swing.JFrame {
public static FrmMyRes sharedResFrame;
    public FrmAddRes() {
        initComponents();

    setTitle("Patient Reservation System");
    setLocationRelativeTo(null);
    setResizable(false);

    DocCB.addItem("Dr. Ahmad");
    DocCB.addItem("Dr. Sarah");
    DocCB.addItem("Dr. Ali");

    TimeCB.addItem("10:00 AM");
    TimeCB.addItem("12:00 PM");
    TimeCB.addItem("2:00 PM");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        CredentialsPnl = new javax.swing.JPanel();
        NameLbl = new javax.swing.JLabel();
        NameTxt = new javax.swing.JTextField();
        PhoneNumLbl = new javax.swing.JLabel();
        PhoneNumTxt = new javax.swing.JTextField();
        AptPnl = new javax.swing.JPanel();
        DocLbl = new javax.swing.JLabel();
        DocCB = new javax.swing.JComboBox<>();
        DateLbl = new javax.swing.JLabel();
        DateTxt = new javax.swing.JTextField();
        TimeLbl = new javax.swing.JLabel();
        TimeCB = new javax.swing.JComboBox<>();
        SubmitBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();
        BackBtn = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);

        CredentialsPnl.setToolTipText("Credentials");

        NameLbl.setText("Name");

        PhoneNumLbl.setText("Phone Number");

        javax.swing.GroupLayout CredentialsPnlLayout = new javax.swing.GroupLayout(CredentialsPnl);
        CredentialsPnl.setLayout(CredentialsPnlLayout);
        CredentialsPnlLayout.setHorizontalGroup(
            CredentialsPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, CredentialsPnlLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(CredentialsPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(PhoneNumLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(37, 37, 37)
                .addGroup(CredentialsPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(NameTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE)
                    .addComponent(PhoneNumTxt))
                .addGap(134, 134, 134))
        );
        CredentialsPnlLayout.setVerticalGroup(
            CredentialsPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CredentialsPnlLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(CredentialsPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NameLbl)
                    .addComponent(NameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(CredentialsPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PhoneNumTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PhoneNumLbl)))
        );

        DocLbl.setText("Choose Doctor");

        DocCB.setToolTipText("");

        DateLbl.setText("Select Date");

        TimeLbl.setText("Select Time");

        TimeCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TimeCBActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout AptPnlLayout = new javax.swing.GroupLayout(AptPnl);
        AptPnl.setLayout(AptPnlLayout);
        AptPnlLayout.setHorizontalGroup(
            AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AptPnlLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DocLbl)
                    .addComponent(DateLbl)
                    .addComponent(TimeLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addGroup(AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TimeCB, 0, 131, Short.MAX_VALUE)
                    .addComponent(DocCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DateTxt))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        AptPnlLayout.setVerticalGroup(
            AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AptPnlLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DocLbl)
                    .addComponent(DocCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DateLbl)
                    .addComponent(DateTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(AptPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TimeCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TimeLbl))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        SubmitBtn.setText("Submit");
        SubmitBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SubmitBtnActionPerformed(evt);
            }
        });

        ClearBtn.setText("Clear");
        ClearBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearBtnActionPerformed(evt);
            }
        });

        BackBtn.setText("Back");
        BackBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(CredentialsPnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(AptPnl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(ClearBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(BackBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(CredentialsPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(AptPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SubmitBtn)
                    .addComponent(ClearBtn)
                    .addComponent(BackBtn))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TimeCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TimeCBActionPerformed
 
    }//GEN-LAST:event_TimeCBActionPerformed

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
String name = NameTxt.getText();
    String phone = PhoneNumTxt.getText();
    String date = DateTxt.getText();
    String time = TimeCB.getSelectedItem().toString();

    if (name.isEmpty() || phone.isEmpty() || date.isEmpty()){
        javax.swing.JOptionPane.showMessageDialog(this, "Please fill all fields");
    }
    else if(!phone.matches("[0-9]+")){
        javax.swing.JOptionPane.showMessageDialog(this, "Phone number must contain numbers only");
    }
    else {
        // SUCCESS: Save data array directly to your static global ArrayList
        FrmMyRes.reservations.add(new String[]{name, date, time, "Booked"});
        
        javax.swing.JOptionPane.showMessageDialog(this, "Reservation Booked Successfully");
        
        // Clear text fields for the next entry
        NameTxt.setText("");
        PhoneNumTxt.setText("");
        DateTxt.setText("");
    }
    }//GEN-LAST:event_SubmitBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
          NameTxt.setText("");
          PhoneNumTxt.setText("");
          DateTxt.setText("");
    }//GEN-LAST:event_ClearBtnActionPerformed

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
    this.setVisible(false); 
    }//GEN-LAST:event_BackBtnActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmAddRes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmAddRes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmAddRes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmAddRes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

 
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAddRes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel AptPnl;
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton ClearBtn;
    private javax.swing.JPanel CredentialsPnl;
    private javax.swing.JLabel DateLbl;
    private javax.swing.JTextField DateTxt;
    private javax.swing.JComboBox<String> DocCB;
    private javax.swing.JLabel DocLbl;
    private javax.swing.JLabel NameLbl;
    private javax.swing.JTextField NameTxt;
    private javax.swing.JLabel PhoneNumLbl;
    private javax.swing.JTextField PhoneNumTxt;
    private javax.swing.JButton SubmitBtn;
    private javax.swing.JComboBox<String> TimeCB;
    private javax.swing.JLabel TimeLbl;
    private javax.swing.JComboBox<String> jComboBox1;
    // End of variables declaration//GEN-END:variables
}
