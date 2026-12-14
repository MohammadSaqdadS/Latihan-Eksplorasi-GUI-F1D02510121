import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LatihanGUI extends JFrame implements ActionListener {

    private JLabel lblAngka1, lblAngka2, lblHasil;
    private JTextField tfAngka1, tfAngka2;
    private JButton btnTambah, btnKurang, btnKali, btnBagi, btnReset;
    private JTextArea taRiwayat;

    private JPanel panelAtas, panelInput, panelTombol, panelBawah;
    private JScrollPane scrollRiwayat;

    public LatihanGUI() {
        setTitle("Latihan GUI - Kalkulator Mini");
        setSize(420, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        lblAngka1 = new JLabel("Angka 1:");
        lblAngka2 = new JLabel("Angka 2:");
        tfAngka1 = new JTextField();
        tfAngka2 = new JTextField();

        panelInput = new JPanel(new GridLayout(2, 2, 5, 5));
        panelInput.add(lblAngka1);
        panelInput.add(tfAngka1);
        panelInput.add(lblAngka2);
        panelInput.add(tfAngka2);

        btnTambah = new JButton("+");
        btnKurang = new JButton("-");
        btnKali = new JButton("x");
        btnBagi = new JButton("/");
        btnReset = new JButton("Reset");

        panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        JButton[] semuaTombol = {btnTambah, btnKurang, btnKali, btnBagi, btnReset};
        for (JButton b : semuaTombol) {
            b.addActionListener(this);
            b.addMouseListener(new HoverEffect());
            panelTombol.add(b);
        }

        panelAtas = new JPanel(new BorderLayout(5, 5));
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        taRiwayat = new JTextArea();
        taRiwayat.setEditable(false);
        scrollRiwayat = new JScrollPane(taRiwayat);
        scrollRiwayat.setBorder(BorderFactory.createTitledBorder("Riwayat"));

        lblHasil = new JLabel("Hasil: -");
        lblHasil.setFont(new Font("Arial", Font.BOLD, 16));
        panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBawah.add(lblHasil);

        add(panelAtas, BorderLayout.NORTH);
        add(scrollRiwayat, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int pilihan = JOptionPane.showConfirmDialog(
                        LatihanGUI.this,
                        "Yakin ingin keluar?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);
                if (pilihan == JOptionPane.YES_OPTION) {
                    dispose();
                    System.exit(0);
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object sumber = e.getSource();

        if (sumber == btnReset) {
            tfAngka1.setText("");
            tfAngka2.setText("");
            taRiwayat.setText("");
            lblHasil.setText("Hasil: -");
            return;
        }

        try {
            double a = Double.parseDouble(tfAngka1.getText().trim());
            double b = Double.parseDouble(tfAngka2.getText().trim());
            double hasil = 0;
            String operator = "";

            if (sumber == btnTambah) {
                hasil = a + b;
                operator = "+";
            } else if (sumber == btnKurang) {
                hasil = a - b;
                operator = "-";
            } else if (sumber == btnKali) {
                hasil = a * b;
                operator = "x";
            } else if (sumber == btnBagi) {
                if (b == 0) {
                    JOptionPane.showMessageDialog(this,
                            "Tidak bisa dibagi dengan nol!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                hasil = a / b;
                operator = "/";
            }

            lblHasil.setText("Hasil: " + hasil);
            taRiwayat.append(a + " " + operator + " " + b + " = " + hasil + "\n");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan angka yang valid!",
                    "Input Salah", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static class HoverEffect extends MouseAdapter {
        @Override
        public void mouseEntered(MouseEvent e) {
            ((JButton) e.getSource()).setBackground(Color.CYAN);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            ((JButton) e.getSource()).setBackground(null);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LatihanGUI().setVisible(true));
    }
}