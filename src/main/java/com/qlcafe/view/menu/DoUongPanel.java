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
//        loadFakeData();
    }

    private void themDoUong() {
        String maMon = txtMaMon.getText().trim();
        String tenMon = txtTenMon.getText().trim();
        String donGia = txtDonGia.getText().trim();
        String donVi = txtDonViTinh.getText().trim();

        if (maMon.isEmpty() || tenMon.isEmpty() || donGia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã món, tên món và đơn giá!");
            return;
        }

        int id = tableModel.getRowCount() + 1;

        tableModel.addRow(new Object[]{
                id,
                maMon,
                tenMon,
                cboLoaiDoUong.getSelectedItem(),
                donGia,
                donVi,
                cboTrangThai.getSelectedItem()
        });

        lamMoiForm();
    }

    private void suaDoUong() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn món cần sửa!");
            return;
        }

        tableModel.setValueAt(txtMaMon.getText().trim(), row, 1);
        tableModel.setValueAt(txtTenMon.getText().trim(), row, 2);
        tableModel.setValueAt(cboLoaiDoUong.getSelectedItem(), row, 3);
        tableModel.setValueAt(txtDonGia.getText().trim(), row, 4);
        tableModel.setValueAt(txtDonViTinh.getText().trim(), row, 5);
        tableModel.setValueAt(cboTrangThai.getSelectedItem(), row, 6);

        JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
    }

    private void xoaDoUong() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn món cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa món này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            lamMoiForm();
        }
    }

    private void lamMoiForm() {
        txtMaMon.setText("");
        txtTenMon.setText("");
        txtDonGia.setText("");
        txtDonViTinh.setText("");
        txtTimKiem.setText("");
        cboLoaiDoUong.setSelectedIndex(0);
        cboTrangThai.setSelectedIndex(0);
        table.clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        txtMaMon.setText(tableModel.getValueAt(row, 1).toString());
        txtTenMon.setText(tableModel.getValueAt(row, 2).toString());
        cboLoaiDoUong.setSelectedItem(tableModel.getValueAt(row, 3).toString());
        txtDonGia.setText(tableModel.getValueAt(row, 4).toString());
        txtDonViTinh.setText(tableModel.getValueAt(row, 5).toString());
        cboTrangThai.setSelectedItem(tableModel.getValueAt(row, 6).toString());
    }

    private void timKiem() {
        String keyword = txtTimKiem.getText().trim().toLowerCase();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên món cần tìm!");
            return;
        }

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String tenMon = tableModel.getValueAt(i, 2).toString().toLowerCase();

            if (tenMon.contains(keyword)) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Không tìm thấy món!");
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
       // btnThem.addActionListener(e -> themDoUong());
       // btnSua.addActionListener(e -> suaDoUong());
       // btnXoa.addActionListener(e -> xoaDoUong());
       // btnLamMoi.addActionListener(e -> lamMoiForm());
       // btnTim.addActionListener(e -> timKiem());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "CF01", "Cà phê sữa", "Cà phê", 25000, "Ly", "Đang bán"});
        tableModel.addRow(new Object[]{2, "TS01", "Trà sữa trân châu", "Trà sữa", 30000, "Ly", "Đang bán"});
        tableModel.addRow(new Object[]{3, "NE01", "Nước ép cam", "Nước ép", 35000, "Ly", "Đang bán"});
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