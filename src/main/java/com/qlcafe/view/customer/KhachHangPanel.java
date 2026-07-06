package com.qlcafe.view.customer;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KhachHangPanel extends JPanel {

    private JTextField txtMaKhachHang, txtHoTen, txtSoDienThoai, txtEmail, txtDiaChi, txtGhiChu, txtTimKiem;
    private JComboBox<String> cboTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTimKiem;
    private JTable table;
    private DefaultTableModel tableModel;
    private JPanel formPanel;
    private JPanel buttonPanel;

    public KhachHangPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ KHÁCH HÀNG");

        formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        txtMaKhachHang = new JTextField();
        txtHoTen = new JTextField();
        txtSoDienThoai = new JTextField();
        txtEmail = new JTextField();
        txtDiaChi = new JTextField();
        txtGhiChu = new JTextField();
        Theme.styleONhap(txtMaKhachHang);
        Theme.styleONhap(txtHoTen);
        Theme.styleONhap(txtSoDienThoai);
        Theme.styleONhap(txtEmail);
        Theme.styleONhap(txtDiaChi);
        Theme.styleONhap(txtGhiChu);

        cboTrangThai = new JComboBox<>(new String[]{"Hoạt động", "Ngừng hoạt động"});
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Mã KH:"));
        formPanel.add(txtMaKhachHang);

        formPanel.add(Theme.taoNhan("Họ tên:"));
        formPanel.add(txtHoTen);

        formPanel.add(Theme.taoNhan("SĐT:"));
        formPanel.add(txtSoDienThoai);

        formPanel.add(Theme.taoNhan("Email:"));
        formPanel.add(txtEmail);

        formPanel.add(Theme.taoNhan("Địa chỉ:"));
        formPanel.add(txtDiaChi);

        formPanel.add(Theme.taoNhan("Trạng thái:"));
        formPanel.add(cboTrangThai);

        formPanel.add(Theme.taoNhan("Ghi chú:"));
        formPanel.add(txtGhiChu);

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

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

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));

        txtTimKiem = new JTextField(20);
        Theme.styleONhap(txtTimKiem);
        btnTimKiem = new JButton("Tìm kiếm");
        Theme.styleNutPhu(btnTimKiem);
        btnTimKiem.setIcon(IconHelper.icon("search"));

        searchPanel.add(Theme.taoNhan("Tìm kiếm:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTimKiem);

        JPanel topContent = new JPanel(new BorderLayout());
        topContent.add(searchPanel, BorderLayout.NORTH);
        topContent.add(formPanel, BorderLayout.CENTER);
        topContent.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, buttonPanel, searchPanel, topContent);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(topContent, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {
                "ID", "Mã KH", "Họ tên", "SĐT", "Email", "Địa chỉ",
                "Ngày đăng ký", "Trạng thái", "Ghi chú"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtMaKhachHang() {
        return txtMaKhachHang;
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

    public JTextField getTxtDiaChi() {
        return txtDiaChi;
    }

    public JTextField getTxtGhiChu() {
        return txtGhiChu;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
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

    public JButton getBtnTimKiem() {
        return btnTimKiem;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    /**
     * Chế độ chỉ xem (dùng cho tài khoản Nhân viên): ẩn form nhập liệu và các nút
     * Thêm/Sửa/Xóa, chỉ giữ lại tìm kiếm + bảng danh sách.
     */
    public void setCheDoChiXem(boolean chiXem) {
        formPanel.setVisible(!chiXem);
        buttonPanel.setVisible(!chiXem);
    }
}
