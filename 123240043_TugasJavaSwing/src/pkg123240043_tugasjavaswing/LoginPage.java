/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240043_tugasjavaswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author adili
 */
public class LoginPage extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JRadioButton rbLakilaki;
    private JRadioButton rbPerempuan;
    private ButtonGroup bgJenisKelamin;
    private JButton btnLogin;
    
    public LoginPage() {
    initComponents();
    }
    
    private void initComponents() {
        setTitle("Login Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 420);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel utama pakek Border Layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        
        JPanel panelJudul = new JPanel(new BorderLayout());
        panelJudul.setBackground(new Color(240, 240, 240));
 
        JLabel lblJudul = new JLabel("Selamat Datang!");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 22));
 
        JLabel lblSub = new JLabel("Silakan masuk untuk melanjutkan.");
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSub.setForeground(Color.GRAY);
 
        panelJudul.add(lblJudul, BorderLayout.NORTH);
        panelJudul.add(lblSub, BorderLayout.SOUTH);
 
        mainPanel.add(panelJudul, BorderLayout.NORTH);
        
        // Form Input
        JPanel panelForm = new JPanel(new GridLayout(6, 1, 5, 5));
        panelForm.setBackground(new Color(240, 240, 240));
 
        // Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panelForm.add(lblUsername);
 
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        panelForm.add(txtUsername);
        
        // Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panelForm.add(lblPassword);
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        panelForm.add(txtPassword);
        
        // Jenis Kelamin
        JLabel lblJenisKelamin = new JLabel("Jenis Kelamin");
        lblJenisKelamin.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panelForm.add(lblJenisKelamin);
        
        // Radio Button
        JPanel RadioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        RadioPanel.setBackground(new Color(240, 240, 240));
        
        // Radio Laki Laki
        rbLakilaki =  new JRadioButton("Laki-Laki");
        rbLakilaki.setFont(new Font("SansSerif", Font.PLAIN, 13));
        rbLakilaki.setBackground(new Color(240, 240, 240));
        
        // Radio Perempuan
        rbPerempuan =  new JRadioButton("Perempuan");
        rbPerempuan.setFont(new Font("SansSerif", Font.PLAIN, 13));
        rbPerempuan.setBackground(new Color(240, 240, 240));
        
        // Button Group Jenis Kelamin
        bgJenisKelamin = new ButtonGroup();
        bgJenisKelamin.add(rbLakilaki);
        bgJenisKelamin.add(rbPerempuan);
        
        RadioPanel.add(rbLakilaki);
        RadioPanel.add(rbPerempuan);
        panelForm.add(RadioPanel);
        
        mainPanel.add(panelForm, BorderLayout.CENTER);
        
        // Tombol Login
        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnLogin.setPreferredSize(new Dimension(0, 40));
        btnLogin.setBackground(Color.WHITE);
        btnLogin.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        mainPanel.add(btnLogin, BorderLayout.SOUTH);
        
        // INI EVENT HANDLER NYA
        btnLogin.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                loginAction();
            }
        });
        
        add(mainPanel);
        setVisible(true);
        
    }
        
        private void loginAction() {
            String Username = txtUsername.getText().trim();
            String Password = new String(txtPassword.getPassword()).trim();
            
            if (Username.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Username tidak boleh kosong!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
                txtUsername.requestFocus();
                return;
            }
 
            if (Password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Password tidak boleh kosong!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
                txtPassword.requestFocus();
                return;
            }
            
            if (!rbLakilaki.isSelected() && !rbPerempuan.isSelected()) {
                JOptionPane.showMessageDialog(this,
                    "Silakan pilih Jenis Kelamin!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String sapa = rbLakilaki.isSelected() ? "Mr." : "Mrs.";
            new HalamanUtama(sapa, Username).setVisible(true);
            this.dispose();
        }
    
}
