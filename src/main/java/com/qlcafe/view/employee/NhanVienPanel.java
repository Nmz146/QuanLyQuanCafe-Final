package com.qlcafe.view.employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NhanVienPanel extends JPanel {

    private JTextField txtMaNV, txtHoTen, txtSoDienThoai, txtEmail, txtChucVu;
    private JComboBox<String> cboGioiTinh, cboTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;

    public NhanVienPanel() {
        initUI();
//        loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("QUẢN LÝ NHÂN VIÊN", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));

        txtMaNV = new JTextField();
        txtHoTen = new JTextField();
        txtSoDienThoai = new JTextField();
        txtEmail = new JTextField();
        txtChucVu = new JTextField();

        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ", "Khác"});
        cboTrangThai = new JComboBox<>(new String[]{"Đang làm", "Nghỉ việc"});

        formPanel.add(new JLabel("Mã NV:"));
        formPanel.add(txtMaNV);
        formPanel.add(new JLabel("Họ tên:"));
        formPanel.add(txtHoTen);

        formPanel.add(new JLabel("Giới tính:"));
        formPanel.add(cboGioiTinh);
        formPanel.add(new JLabel("Số điện thoại:"));
        formPanel.add(txtSoDienThoai);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Chức vụ:"));
        formPanel.add(txtChucVu);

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

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.CENTER);

        String[] columns = {
                "ID", "Mã NV", "Họ tên", "Giới tính", "SĐT", "Email", "Chức vụ", "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.SOUTH);

//        btnThem.addActionListener(e -> themNhanVien());
//        btnSua.addActionListener(e -> suaNhanVien());
//        btnXoa.addActionListener(e -> xoaNhanVien());
//        btnLamMoi.addActionListener(e -> lamMoi());
//
//        table.getSelectionModel().addListSelectionListener(e -> {
//            if (!e.getValueIsAdjusting()) {
//                hienThiDongDuocChon();
//            }
//        });
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "NV01", "Nguyễn Văn A", "Nam", "0987654321", "a@example.com", "Quản lý", "Đang làm"});
        tableModel.addRow(new Object[]{2, "NV02", "Trần Thị B", "Nữ", "0912345678", "b@example.com", "Nhân viên", "Đang làm"});
    }

    private void themNhanVien() {
        String maNV = txtMaNV.getText().trim();
        String hoTen = txtHoTen.getText().trim();

        if (maNV.isEmpty() || hoTen.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã nhân viên và họ tên!");
            return;
        }

        int id = tableModel.getRowCount() + 1;

        tableModel.addRow(new Object[]{
                id,
                maNV,
                hoTen,
                cboGioiTinh.getSelectedItem(),
                txtSoDienThoai.getText().trim(),
                txtEmail.getText().trim(),
                txtChucVu.getText().trim(),
                cboTrangThai.getSelectedItem()
        });

        lamMoi();
    }

    private void suaNhanVien() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa!");
            return;
        }

        tableModel.setValueAt(txtMaNV.getText().trim(), row, 1);
        tableModel.setValueAt(txtHoTen.getText().trim(), row, 2);
        tableModel.setValueAt(cboGioiTinh.getSelectedItem(), row, 3);
        tableModel.setValueAt(txtSoDienThoai.getText().trim(), row, 4);
        tableModel.setValueAt(txtEmail.getText().trim(), row, 5);
        tableModel.setValueAt(txtChucVu.getText().trim(), row, 6);
        tableModel.setValueAt(cboTrangThai.getSelectedItem(), row, 7);

        JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
    }

    private void xoaNhanVien() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa nhân viên này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            lamMoi();
        }
    }

    private void lamMoi() {
        txtMaNV.setText("");
        txtHoTen.setText("");
        txtSoDienThoai.setText("");
        txtEmail.setText("");
        txtChucVu.setText("");
        cboGioiTinh.setSelectedIndex(0);
        cboTrangThai.setSelectedIndex(0);
        table.clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = table.getSelectedRow();

        if (row == -1) return;

        txtMaNV.setText(tableModel.getValueAt(row, 1).toString());
        txtHoTen.setText(tableModel.getValueAt(row, 2).toString());
        cboGioiTinh.setSelectedItem(tableModel.getValueAt(row, 3).toString());
        txtSoDienThoai.setText(tableModel.getValueAt(row, 4).toString());
        txtEmail.setText(tableModel.getValueAt(row, 5).toString());
        txtChucVu.setText(tableModel.getValueAt(row, 6).toString());
        cboTrangThai.setSelectedItem(tableModel.getValueAt(row, 7).toString());
    }
    public JTextField getTxtMaNV() { return txtMaNV; }
    public JTextField getTxtHoTen() { return txtHoTen; }
    public JTextField getTxtSoDienThoai() { return txtSoDienThoai; }
    public JTextField getTxtEmail() { return txtEmail; }
    public JTextField getTxtChucVu() { return txtChucVu; }

    public JComboBox<String> getCboGioiTinh() { return cboGioiTinh; }
    public JComboBox<String> getCboTrangThai() { return cboTrangThai; }

    public JButton getBtnThem() { return btnThem; }
    public JButton getBtnSua() { return btnSua; }
    public JButton getBtnXoa() { return btnXoa; }
    public JButton getBtnLamMoi() { return btnLamMoi; }

    public JTable getTable() { return table; }
    public DefaultTableModel getTableModel() { return tableModel; }
}