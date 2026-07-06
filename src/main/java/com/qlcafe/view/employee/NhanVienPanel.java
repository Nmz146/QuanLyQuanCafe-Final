package com.qlcafe.view.employee;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;

public class NhanVienPanel extends JPanel {

    private JTextField txtMaNV;
    private JTextField txtHoTen;
    private JTextField txtSoDienThoai;
    private JTextField txtEmail;
    private JTextField txtChucVu;
    private JTextField txtDiaChi;
    private JSpinner spnNgaySinh;
    private JSpinner spnNgayVaoLam;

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

        JPanel formPanel = new JPanel(new GridLayout(5,4,10,10));

        txtMaNV = new JTextField();
        txtHoTen = new JTextField();
        txtSoDienThoai = new JTextField();
        txtEmail = new JTextField();
        txtChucVu = new JTextField();
        txtDiaChi = new JTextField();
        Theme.styleONhap(txtMaNV);
        Theme.styleONhap(txtHoTen);
        Theme.styleONhap(txtSoDienThoai);
        Theme.styleONhap(txtEmail);
        Theme.styleONhap(txtChucVu);
        Theme.styleONhap(txtDiaChi);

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

        spnNgaySinh = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnNgaySinh.setEditor(new JSpinner.DateEditor(spnNgaySinh, "yyyy-MM-dd"));
        Theme.styleSpinner(spnNgaySinh);

        spnNgayVaoLam = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnNgayVaoLam.setEditor(new JSpinner.DateEditor(spnNgayVaoLam, "yyyy-MM-dd"));
        Theme.styleSpinner(spnNgayVaoLam);

        formPanel.add(Theme.taoNhan("Mã NV"));
        formPanel.add(txtMaNV);

        formPanel.add(Theme.taoNhan("Họ tên"));
        formPanel.add(txtHoTen);

        formPanel.add(Theme.taoNhan("Giới tính"));
        formPanel.add(cboGioiTinh);

        formPanel.add(Theme.taoNhan("Ngày sinh"));
        formPanel.add(spnNgaySinh);

        formPanel.add(Theme.taoNhan("SĐT"));
        formPanel.add(txtSoDienThoai);

        formPanel.add(Theme.taoNhan("Email"));
        formPanel.add(txtEmail);

        formPanel.add(Theme.taoNhan("Địa chỉ"));
        formPanel.add(txtDiaChi);

        formPanel.add(Theme.taoNhan("Chức vụ"));
        formPanel.add(txtChucVu);

        formPanel.add(Theme.taoNhan("Ngày vào làm"));
        formPanel.add(spnNgayVaoLam);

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

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, buttonPanel, centerPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(centerPanel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {
                "ID",
                "Mã NV",
                "Họ tên",
                "Giới tính",
                "Ngày sinh",
                "SĐT",
                "Email",
                "Địa chỉ",
                "Chức vụ",
                "Ngày vào làm",
                "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns,0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane,BorderLayout.CENTER);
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

    public JTextField getTxtDiaChi() {
        return txtDiaChi;
    }

    public JSpinner getSpnNgaySinh() {
        return spnNgaySinh;
    }

    public JSpinner getSpnNgayVaoLam() {
        return spnNgayVaoLam;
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