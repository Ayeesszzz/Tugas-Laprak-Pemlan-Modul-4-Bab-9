package Laprak_Modul4_Bab9;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormDaftarUlang extends JFrame {
    private JTextField txtNama, txtTglLahir, txtNoTelp, txtEmail;
    private JTextArea txtAlamat;
    private JButton btnSubmit;

    public FormDaftarUlang() {
        setTitle("Form Pendaftaran Mahasiswa Baru");
        setSize(450, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(245, 245, 245)); 

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        tambahKomponen(gbc, 0, "Nama Lengkap:", txtNama = new JTextField(20));
        tambahKomponen(gbc, 1, "Tanggal Lahir:", txtTglLahir = new JTextField(20));
        tambahKomponen(gbc, 2, "Nomor Telepon:", txtNoTelp = new JTextField(20));
        
        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Alamat:"), gbc);
        gbc.gridx = 1;
        txtAlamat = new JTextArea(4, 20);
        txtAlamat.setLineWrap(true);
        txtAlamat.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(new JScrollPane(txtAlamat), gbc);

        tambahKomponen(gbc, 4, "E-mail:", txtEmail = new JTextField(20));

        btnSubmit = new JButton("submit");
        gbc.gridx = 1; gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        add(btnSubmit, gbc);

        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtNama.getText().isEmpty() || txtTglLahir.getText().isEmpty() || 
                    txtNoTelp.getText().isEmpty() || txtAlamat.getText().isEmpty() || 
                    txtEmail.getText().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(null, "Semua kolom harus terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                } else {
                    
                    int konfirmasi = JOptionPane.showConfirmDialog(null, 
                            "Apakah anda yakin data yang Anda isi sudah benar?", 
                            "Konfirmasi", JOptionPane.OK_CANCEL_OPTION);
                    
                    if (konfirmasi == JOptionPane.OK_OPTION) {
                        tampilkanHasil();
                    }
                }
            }
        });
    }

    private void tambahKomponen(GridBagConstraints gbc, int y, String label, JTextField field) {
        gbc.gridx = 0; gbc.gridy = y;
        add(new JLabel(label), gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }

    private void tampilkanHasil() {
        JFrame frameHasil = new JFrame("Data Mahasiswa");
        frameHasil.setSize(400, 300);
        frameHasil.setLocationRelativeTo(this);
        
        JTextArea areaHasil = new JTextArea();
        areaHasil.setEditable(false);
        areaHasil.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaHasil.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String konten = "Data Mahasiswa\n" +
                        "------------------------------------\n" +
                        "Nama          : " + txtNama.getText() + "\n" +
                        "Tanggal Lahir : " + txtTglLahir.getText() + "\n" +
                        "No. Telp      : " + txtNoTelp.getText() + "\n" +
                        "Alamat        : " + txtAlamat.getText() + "\n" +
                        "E-mail        : " + txtEmail.getText();
        
        areaHasil.setText(konten);
        frameHasil.add(new JScrollPane(areaHasil));
        frameHasil.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormDaftarUlang().setVisible(true));
    }
}