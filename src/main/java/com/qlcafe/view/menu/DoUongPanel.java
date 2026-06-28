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
        loadFakeData();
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

        cboLoaiDoUong = new JComboBox<>(new String[]{"Cà phê", "Trà sữa", "Nước ép", "Sinh tố"});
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
        topContent.add(formPanel, BorderLayout.CENTER);
        topContent.add(buttonPanel, BorderLayout.SOUTH);
        topContent.add(searchPanel, BorderLayout.NORTH);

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

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "CF01", "Cà phê sữa", "Cà phê", 25000, "Ly", "Đang bán"});
        tableModel.addRow(new Object[]{2, "TS01", "Trà sữa trân châu", "Trà sữa", 30000, "Ly", "Đang bán"});
        tableModel.addRow(new Object[]{3, "NE01", "Nước ép cam", "Nước ép", 35000, "Ly", "Đang bán"});
    }
}