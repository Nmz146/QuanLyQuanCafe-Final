package com.qlcafe.view.menu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoUongPanel extends JPanel {

    private JTextField txtMaMon, txtTenMon, txtDonGia, txtDonViTinh, txtTimKiem;
    private JComboBox<String> cboLoaiDoUong, cboTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim;
    private JTable table;
    private DefaultTableModel tableModel;

    public DoUongPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("QUẢN LÝ ĐỒ UỐNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        txtMaMon = new JTextField();
        txtTenMon = new JTextField();
        txtDonGia = new JTextField();
        txtDonViTinh = new JTextField();

        cboLoaiDoUong = new JComboBox<>();
        cboTrangThai = new JComboBox<>(new String[]{"Đang bán", "Ngừng bán"});

        formPanel.add(new JLabel("Mã món:"));
        formPanel.add(txtMaMon);
        formPanel.add(new JLabel("Tên món:"));
        formPanel.add(txtTenMon);

        formPanel.add(new JLabel("Loại đồ uống:"));
        formPanel.add(cboLoaiDoUong);
        formPanel.add(new JLabel("Đơn giá:"));
        formPanel.add(txtDonGia);

        formPanel.add(new JLabel("Đơn vị tính:"));
        formPanel.add(txtDonViTinh);
        formPanel.add(new JLabel("Trạng thái:"));
        formPanel.add(cboTrangThai);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        txtTimKiem = new JTextField(20);
        btnTim = new JButton("Tìm");

        searchPanel.add(new JLabel("Tìm tên món:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);

        JPanel topContent = new JPanel(new BorderLayout());
        topContent.add(searchPanel, BorderLayout.NORTH);
        topContent.add(formPanel, BorderLayout.CENTER);
        topContent.add(buttonPanel, BorderLayout.SOUTH);

        add(topContent, BorderLayout.CENTER);

        String[] columns = {
                "ID", "Mã món", "Tên món", "Loại", "Đơn giá", "Đơn vị", "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(0, 300));

        add(scrollPane, BorderLayout.SOUTH);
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
}