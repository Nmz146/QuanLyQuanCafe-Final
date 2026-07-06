package com.qlcafe.view.inventory;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NguyenLieuPanel extends JPanel {

    private JTextField txtMaNguyenLieu, txtTenNguyenLieu, txtDonViTinh,
            txtSoLuongTon, txtMucCanhBao, txtGiaNhapGanNhat, txtTimKiem;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTimKiem, btnReset;
    private JTable table;
    private DefaultTableModel tableModel;
    private JPanel formPanel;
    private JPanel buttonPanel;

    public NguyenLieuPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ NGUYÊN LIỆU");

        formPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        txtMaNguyenLieu = new JTextField();
        txtTenNguyenLieu = new JTextField();
        txtDonViTinh = new JTextField();
        txtSoLuongTon = new JTextField();
        txtMucCanhBao = new JTextField();
        txtGiaNhapGanNhat = new JTextField();

        Theme.styleONhap(txtMaNguyenLieu);
        Theme.styleONhap(txtTenNguyenLieu);
        Theme.styleONhap(txtDonViTinh);
        Theme.styleONhap(txtSoLuongTon);
        Theme.styleONhap(txtMucCanhBao);
        Theme.styleONhap(txtGiaNhapGanNhat);

        formPanel.add(Theme.taoNhan("Mã NL:"));
        formPanel.add(txtMaNguyenLieu);
        formPanel.add(Theme.taoNhan("Tên nguyên liệu:"));
        formPanel.add(txtTenNguyenLieu);

        formPanel.add(Theme.taoNhan("Đơn vị tính:"));
        formPanel.add(txtDonViTinh);
        formPanel.add(Theme.taoNhan("Tồn kho:"));
        formPanel.add(txtSoLuongTon);

        formPanel.add(Theme.taoNhan("Mức cảnh báo:"));
        formPanel.add(txtMucCanhBao);
        formPanel.add(Theme.taoNhan("Giá nhập gần nhất:"));
        formPanel.add(txtGiaNhapGanNhat);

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
        btnTimKiem = new JButton("Tìm");
        btnReset = new JButton("Reset");
        Theme.styleNutPhu(btnTimKiem);
        Theme.styleNutNhat(btnReset);
        btnTimKiem.setIcon(IconHelper.icon("search"));
        btnReset.setIcon(IconHelper.icon("refresh"));

        searchPanel.add(Theme.taoNhan("Tìm mã/tên nguyên liệu:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTimKiem);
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
                "ID", "Mã NL", "Tên nguyên liệu", "ĐVT", "Tồn kho",
                "Mức cảnh báo", "Giá nhập gần nhất", "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtMaNguyenLieu() {
        return txtMaNguyenLieu;
    }

    public JTextField getTxtTenNguyenLieu() {
        return txtTenNguyenLieu;
    }

    public JTextField getTxtDonViTinh() {
        return txtDonViTinh;
    }

    public JTextField getTxtSoLuongTon() {
        return txtSoLuongTon;
    }

    public JTextField getTxtMucCanhBao() {
        return txtMucCanhBao;
    }

    public JTextField getTxtGiaNhapGanNhat() {
        return txtGiaNhapGanNhat;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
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

    public JButton getBtnReset() {
        return btnReset;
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
