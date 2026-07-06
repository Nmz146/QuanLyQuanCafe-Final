package com.qlcafe.view.employee;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NhanVienPanel extends JPanel {

    private JTextField txtMaNV;
    private JTextField txtHoTen;
    private JTextField txtSoDienThoai;
    private JTextField txtEmail;
    private JTextField txtChucVu;

    private JComboBox<String> cboGioiTinh;
    private JComboBox<String> cboTrangThai;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private JTable table;
    private DefaultTableModel tableModel;

    public NhanVienPanel() {
        initUI();
    }

    private void initUI() {

        setLayout(new BorderLayout(10,10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ NHÂN VIÊN");
        add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4,4,10,10));

        txtMaNV = new JTextField();
        txtHoTen = new JTextField();
        txtSoDienThoai = new JTextField();
        txtEmail = new JTextField();
        txtChucVu = new JTextField();
        Theme.styleONhap(txtMaNV);
        Theme.styleONhap(txtHoTen);
        Theme.styleONhap(txtSoDienThoai);
        Theme.styleONhap(txtEmail);
        Theme.styleONhap(txtChucVu);

        cboGioiTinh = new JComboBox<>(new String[]{
                "Nam",
                "Nữ",
                "Khác"
        });

        cboTrangThai = new JComboBox<>(new String[]{
                "Đang làm",
                "Nghỉ việc"
        });
        Theme.styleComboBox(cboGioiTinh);
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Mã NV"));
        formPanel.add(txtMaNV);

        formPanel.add(Theme.taoNhan("Họ tên"));
        formPanel.add(txtHoTen);

        formPanel.add(Theme.taoNhan("Giới tính"));
        formPanel.add(cboGioiTinh);

        formPanel.add(Theme.taoNhan("SĐT"));
        formPanel.add(txtSoDienThoai);

        formPanel.add(Theme.taoNhan("Email"));
        formPanel.add(txtEmail);

        formPanel.add(Theme.taoNhan("Chức vụ"));
        formPanel.add(txtChucVu);

        formPanel.add(Theme.taoNhan("Trạng thái"));
        formPanel.add(cboTrangThai);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, buttonPanel, centerPanel);

        add(centerPanel, BorderLayout.CENTER);

        String[] columns = {
                "ID",
                "Mã NV",
                "Họ tên",
                "Giới tính",
                "SĐT",
                "Email",
                "Chức vụ",
                "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns,0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(0,300));
        Theme.styleScrollPane(scrollPane);

        add(scrollPane,BorderLayout.SOUTH);
    }

    public JTextField getTxtMaNV() {
        return txtMaNV;
    }

    public JTextField getTxtHoTen() {
        return txtHoTen;
    }

    public JTextField getTxtSoDienThoai() {
        return txtSoDienThoai;
    }

    public JTextField getTxtEmail() {
        return txtEmail;
    }

    public JTextField getTxtChucVu() {
        return txtChucVu;
    }

    public JComboBox<String> getCboGioiTinh() {
        return cboGioiTinh;
    }

    public JComboBox<String> getCboTrangThai() {
        return cboTrangThai;
    }

    public JButton getBtnThem() {
        return btnThem;
    }

    public JButton getBtnSua() {
        return btnSua;
    }

    public JButton getBtnXoa() {
        return btnXoa;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}