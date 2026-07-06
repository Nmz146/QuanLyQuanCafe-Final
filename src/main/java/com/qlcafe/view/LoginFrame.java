package com.qlcafe.view;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;

    public LoginFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Đăng nhập - Quản lý quán cà phê");
        setSize(920, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);
        setContentPane(root);

        root.add(taoKhungForm(), BorderLayout.CENTER);
        root.add(taoKhungTrangTri(), BorderLayout.EAST);
    }

    private JPanel taoKhungForm() {
        JPanel khung = new JPanel();
        khung.setLayout(new BoxLayout(khung, BoxLayout.Y_AXIS));
        khung.setBackground(Color.WHITE);
        khung.setBorder(new EmptyBorder(70, 80, 70, 60));
        khung.setPreferredSize(new Dimension(520, 0));

        JLabel lblIcon = new JLabel("☕");
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        lblIcon.setForeground(Theme.VANG_DONG);
        lblIcon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTitle = new JLabel("Đăng nhập");
        lblTitle.setFont(Theme.FONT_TIEU_DE_LON);
        lblTitle.setForeground(Theme.CHU_CHINH);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTitle.setBorder(new EmptyBorder(18, 0, 4, 0));

        JLabel lblSub = new JLabel("Quản lý quán cà phê - đăng nhập để tiếp tục");
        lblSub.setFont(Theme.FONT_PHU_DE);
        lblSub.setForeground(Theme.CHU_PHU);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblSub.setBorder(new EmptyBorder(0, 0, 40, 0));

        JLabel lblUsername = Theme.taoNhan("TÊN ĐĂNG NHẬP");
        lblUsername.setFont(Theme.FONT_NHAN_NHO);
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtUsername = new JTextField();
        Theme.styleONhap(txtUsername);
        khoaChieuCao(txtUsername);

        JLabel lblPassword = Theme.taoNhan("MẬT KHẨU");
        lblPassword.setFont(Theme.FONT_NHAN_NHO);
        lblPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblPassword.setBorder(new EmptyBorder(20, 0, 0, 0));

        txtPassword = new JPasswordField();
        Theme.styleONhap(txtPassword);
        khoaChieuCao(txtPassword);

        btnLogin = new JButton("ĐĂNG NHẬP");
        Theme.styleNutChinh(btnLogin);
        btnLogin.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        btnLogin.setPreferredSize(new Dimension(0, 48));

        btnExit = new JButton("Thoát");
        Theme.styleNutNhat(btnExit);
        btnExit.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnExit.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        khung.add(lblIcon);
        khung.add(lblTitle);
        khung.add(lblSub);
        khung.add(lblUsername);
        khung.add(Box.createRigidArea(new Dimension(0, 8)));
        khung.add(txtUsername);
        khung.add(lblPassword);
        khung.add(Box.createRigidArea(new Dimension(0, 8)));
        khung.add(txtPassword);
        khung.add(Box.createRigidArea(new Dimension(0, 34)));
        khung.add(btnLogin);
        khung.add(Box.createRigidArea(new Dimension(0, 10)));
        khung.add(btnExit);
        khung.add(Box.createVerticalGlue());

        return khung;
    }

    /**
     * Khung trang trí bên phải: không dùng ảnh chụp bên ngoài (tránh nhúng ảnh/nhãn
     * hiệu của bên thứ ba) mà vẽ nền gradient ấm + hoạ tiết ly cà phê để gợi không khí
     * "premium cafe" tương tự bố cục 2 cột của các ảnh tham khảo.
     */
    private JPanel taoKhungTrangTri() {
        JPanel khung = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint nen = new GradientPaint(
                        0, 0, new Color(112, 74, 52),
                        getWidth(), getHeight(), new Color(58, 38, 28)
                );
                g2.setPaint(nen);
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(255, 255, 255, 18));
                g2.fillOval(-60, -80, 260, 260);
                g2.fillOval(getWidth() - 140, getHeight() - 160, 260, 260);

                g2.dispose();
            }
        };
        khung.setPreferredSize(new Dimension(400, 0));

        JPanel noiDung = new JPanel();
        noiDung.setOpaque(false);
        noiDung.setLayout(new BoxLayout(noiDung, BoxLayout.Y_AXIS));

        JLabel lblCup = new JLabel("☕");
        lblCup.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 96));
        lblCup.setForeground(Color.WHITE);
        lblCup.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTen = new JLabel("CÀ PHÊ VIỆT");
        lblTen.setFont(new Font("Cambria", Font.BOLD, 26));
        lblTen.setForeground(Color.WHITE);
        lblTen.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTen.setBorder(new EmptyBorder(18, 0, 6, 0));

        JLabel lblKhau = new JLabel("Đậm đà hương vị, tận tâm phục vụ");
        lblKhau.setFont(Theme.FONT_PHU_DE);
        lblKhau.setForeground(new Color(255, 255, 255, 200));
        lblKhau.setAlignmentX(Component.CENTER_ALIGNMENT);

        noiDung.add(lblCup);
        noiDung.add(lblTen);
        noiDung.add(lblKhau);

        khung.add(noiDung);
        return khung;
    }

    private void khoaChieuCao(JTextField field) {
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setPreferredSize(new Dimension(0, 42));
    }

    public String getUsername() {
        return txtUsername.getText().trim();
    }

    public String getPassword() {
        return String.valueOf(txtPassword.getPassword());
    }

    public JButton getBtnLogin() {
        return btnLogin;
    }

    public JButton getBtnExit() {
        return btnExit;
    }
}
