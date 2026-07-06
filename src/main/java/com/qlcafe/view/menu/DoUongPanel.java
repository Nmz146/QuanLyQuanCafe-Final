package com.qlcafe.view.menu;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoUongPanel extends JPanel {

    private JTextField txtMaMon, txtTenMon, txtDonGia, txtDonViTinh, txtTimKiem;
    private JComboBox<String> cboLoaiDoUong, cboTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim, btnReset;
    private JTable table;
    private DefaultTableModel tableModel;
    private JPanel formPanel;
    private JPanel buttonPanel;

    public DoUongPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ ĐỒ UỐNG");

        formPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        txtMaMon = new JTextField();
        txtTenMon = new JTextField();
        txtDonGia = new JTextField();
        txtDonViTinh = new JTextField();
        Theme.styleONhap(txtMaMon);
        Theme.styleONhap(txtTenMon);
        Theme.styleONhap(txtDonGia);
        Theme.styleONhap(txtDonViTinh);

        cboLoaiDoUong = new JComboBox<>();
        cboTrangThai = new JComboBox<>(new String[]{"Đang bán", "Ngừng bán"});
        Theme.styleComboBox(cboLoaiDoUong);
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Mã món:"));
        formPanel.add(txtMaMon);
        formPanel.add(Theme.taoNhan("Tên món:"));
        formPanel.add(txtTenMon);

        formPanel.add(Theme.taoNhan("Loại đồ uống:"));
        formPanel.add(cboLoaiDoUong);
        formPanel.add(Theme.taoNhan("Đơn giá:"));
        formPanel.add(txtDonGia);

        formPanel.add(Theme.taoNhan("Đơn vị tính:"));
        formPanel.add(txtDonViTinh);
        formPanel.add(Theme.taoNhan("Trạng thái:"));
        formPanel.add(cboTrangThai);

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
        btnTim = new JButton("Tìm");
        btnReset = new JButton("Reset");
        Theme.styleNutPhu(btnTim);
        Theme.styleNutNhat(btnReset);
        btnTim.setIcon(IconHelper.icon("search"));
        btnReset.setIcon(IconHelper.icon("refresh"));

        searchPanel.add(Theme.taoNhan("Tìm tên món:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);
        searchPanel.add(btnReset);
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
                "ID", "Mã món", "Tên món", "Loại", "Đơn giá", "Đơn vị", "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtMaMon() {
        return txtMaMon;
    }

    public JTextField getTxtTenMon() {
        return txtTenMon;
    }

    public JTextField getTxtDonGia() {
        return txtDonGia;
    }

    public JTextField getTxtDonViTinh() {
        return txtDonViTinh;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public JComboBox<String> getCboLoaiDoUong() {
        return cboLoaiDoUong;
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

    public JButton getBtnTim() {
        return btnTim;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
    public JButton getBtnReset() {
        return btnReset;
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