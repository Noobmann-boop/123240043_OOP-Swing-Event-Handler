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
public class HalamanUtama extends JFrame {
    private JTextField txtPanjang, txtLebar, txtTinggi;
    private JLabel lblHasilLuasPersegi, lblHasilKelilingPersegi;
    private JLabel lblHasilVolume, lblHasilLuasPermukaan;
    private JButton btnHitung, btnReset;
    
    public HalamanUtama(String sapa, String NamaUser){
        setTitle("Halaman Utama");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents(sapa, NamaUser);
    }
    
    private void initComponents(String sapa, String NamaUser) {
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBackground(new Color(245, 245, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        // Header
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(new Color(245, 245, 245));
        JLabel lblWelcome = new JLabel("Welcome, " + sapa + " " + NamaUser);
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 20));
        
        JLabel lblsub = new JLabel("Tentukan Panjang, Lebar, Tinggi untuk Menghitung Balok");
        lblsub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblsub.setForeground(Color.GRAY);
        
        panelHeader.add(lblWelcome, BorderLayout.NORTH);
        panelHeader.add(lblsub, BorderLayout.SOUTH);
        
        mainPanel.add(panelHeader, BorderLayout.NORTH);
        
        // Form Input
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 10, 10));
        panelInput.setBackground(new Color(245, 245, 245));
 
        JLabel lblPanjang = new JLabel("Panjang");
        lblPanjang.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtPanjang = new JTextField();
        txtPanjang.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtPanjang.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        
        JLabel lblLebar = new JLabel("Lebar");
        lblLebar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtLebar = new JTextField();
        txtLebar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtLebar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        
        JLabel lblTinggi = new JLabel("Tinggi");
        lblTinggi.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtTinggi = new JTextField();
        txtTinggi.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtTinggi.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        
        panelInput.add(lblPanjang); panelInput.add(txtPanjang);
        panelInput.add(lblLebar);  panelInput.add(txtLebar);
        panelInput.add(lblTinggi); panelInput.add(txtTinggi);
        
        // Tombol Hitung dan Reset
        JPanel panelTombol = new JPanel(new GridLayout(2, 1, 5, 8));
        panelTombol.setBackground(new Color(245, 245, 245));
 
        btnHitung = new JButton("Hitung");
        btnHitung.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnHitung.setBackground(Color.WHITE);
        btnHitung.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        btnHitung.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnReset = new JButton("Reset");
        btnReset.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnReset.setBackground(Color.WHITE);
        btnReset.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        btnReset.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panelTombol.add(btnHitung);
        panelTombol.add(btnReset);
        
        // Panel Input sama Panel Tombol digabungin jadi Panel Tengah
        JPanel PanelTengah = new JPanel(new BorderLayout(5,15));
        PanelTengah.setBackground(new Color(245, 245, 245));
        PanelTengah.add(panelInput, BorderLayout.NORTH);
        PanelTengah.add(panelTombol, BorderLayout.SOUTH);
        
        mainPanel.add(PanelTengah, BorderLayout.CENTER);
        
        // Hasil Hitungan
        JPanel PanelHasil = new JPanel(new GridLayout(5, 2, 5, 8));
        PanelHasil.setBackground(new Color(245, 245, 245));
        
        // Header hasil
        JLabel lblHeaderkosong = new JLabel("");
        JLabel lblHeaderhasil = new JLabel("Hasil", SwingConstants.CENTER);
        lblHeaderhasil.setFont(new Font("SansSerif", Font.BOLD, 13));
        PanelHasil.add(lblHeaderkosong);
        PanelHasil.add(lblHeaderhasil);
        
        // Luas Persegi
        JLabel lblNamaLP = new JLabel("Luas Persegi");
        lblNamaLP.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblHasilLuasPersegi = new JLabel("[Hasil berupa angka]");
        lblHasilLuasPersegi.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        PanelHasil.add(lblNamaLP);
        PanelHasil.add(lblHasilLuasPersegi);
        
        // Keliling Persegi 
        JLabel lblNamaKP = new JLabel("Keliling Persegi");
        lblNamaKP.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblHasilKelilingPersegi = new JLabel("[Hasil berupa angka]");
        lblHasilKelilingPersegi.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        PanelHasil.add(lblNamaKP);
        PanelHasil.add(lblHasilKelilingPersegi);
        
        // Volume Balok
        JLabel lblNamaVB = new JLabel("Volume Balok");
        lblNamaVB.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblHasilVolume = new JLabel("[Hasil berupa angka]");
        lblHasilVolume.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        PanelHasil.add(lblNamaVB);
        PanelHasil.add(lblHasilVolume);
        
        // Luas Permukaan
        JLabel lblNamaLPB = new JLabel("Luas Permukaan Balok");
        lblNamaLPB.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblHasilLuasPermukaan = new JLabel("[Hasil berupa angka]");
        lblHasilLuasPermukaan.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        PanelHasil.add(lblNamaLPB);
        PanelHasil.add(lblHasilLuasPermukaan);
        
        mainPanel.add(PanelHasil, BorderLayout.SOUTH);
        
        // EVENT HANDLER
        btnHitung.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                hitungAction();
            }
        });
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetAction();
            }
        });
 
        add(mainPanel);
    }
    
    private void hitungAction() {
        String strP = txtPanjang.getText().trim();
        String strL = txtLebar.getText().trim();
        String strT = txtTinggi.getText().trim();
        
        if (strP.isEmpty() || strL.isEmpty() || strT.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua Field Harus Diisi", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            double p = Double.parseDouble(strP);
            double l = Double.parseDouble(strL);
            double t = Double.parseDouble(strT);
            
            if(p <= 0 || l <= 0 || t <= 0){
                JOptionPane.showMessageDialog(this, "Nilai Harus Lebih dari 0 dan Tidak Negatif", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            double luasPersegi = p * l;
            double kelilingPersegi = 2 * (p + l);
            double volumeBalok = p * l * t;
            double luasPermukaan = 2 * ((p * l) + (p * t) + (l * t));
            
            lblHasilLuasPersegi.setText(String.valueOf(luasPersegi));
            lblHasilKelilingPersegi.setText(String.valueOf(kelilingPersegi));
            lblHasilVolume.setText(String.valueOf(volumeBalok));
            lblHasilLuasPermukaan.setText(String.valueOf(luasPermukaan));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Input harus berupa angka!", "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void resetAction() {
        txtPanjang.setText("");
        txtLebar.setText("");
        txtTinggi.setText("");
        lblHasilLuasPersegi.setText("Hasil Berupa Angka");
        lblHasilKelilingPersegi.setText("Hasil Berupa Angka");
        lblHasilVolume.setText("Hasil Berupa Angka");
        lblHasilLuasPermukaan.setText("Hasil Berupa Angka");
    }
}
