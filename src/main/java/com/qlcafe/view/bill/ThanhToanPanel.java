package com.qlcafe.view.bill;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ThanhToanPanel extends JPanel {

    private JComboBox<String> cboHoaDon;
    private JTextField txtTienKhachDua;
    private JLabel lblTongTien, lblTienThua;
    private JButton btnTinhTienThua, btnXacNhanThanhToan, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;

    private double tongTien = 55000;

    public ThanhToanPanel() {
        initUI();
//        loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("THANH TOÁN HÓA ĐƠN", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        cboHoaDon = new JComboBox<>(new String[]{"HD001 - Bàn 1", "HD002 - Bàn 2"});
        txtTienKhachDua = new JTextField();

        lblTongTien = new JLabel("Tổng tiền: 55,000 VNĐ");
        lblTienThua = new JLabel("Tiền thừa: 0 VNĐ");

        btnTinhTienThua = new JButton("Tính tiền thừa");
        btnXacNhanThanhToan = new JButton("Xác nhận thanh toán");
        btnLamMoi = new JButton("Làm mới");

        topPanel.add(new JLabel("Chọn hóa đơn:"));
        topPanel.add(cboHoaDon);
        topPanel.add(lblTongTien);
        topPanel.add(new JLabel(""));

        topPanel.add(new JLabel("Tiền khách đưa:"));
        topPanel.add(txtTienKhachDua);
        topPanel.add(lblTienThua);
        topPanel.add(btnTinhTienThua);

        topPanel.add(btnXacNhanThanhToan);
        topPanel.add(btnLamMoi);

        add(topPanel, BorderLayout.CENTER);

        String[] columns = {"STT", "Tên món", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.SOUTH);

//        btnTinhTienThua.addActionListener(e -> tinhTienThua());
//        btnXacNhanThanhToan.addActionListener(e -> xacNhanThanhToan());
//        btnLamMoi.addActionListener(e -> lamMoi());
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "Cà phê sữa", 1, 25000, 25000});
        tableModel.addRow(new Object[]{2, "Trà sữa trân châu", 1, 30000, 30000});
    }

    private void tinhTienThua() {
        String tienKhachDuaText = txtTienKhachDua.getText().trim();

        if (tienKhachDuaText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tiền khách đưa!");
            return;
        }

        try {
            double tienKhachDua = Double.parseDouble(tienKhachDuaText);

            if (tienKhachDua < tongTien) {
                JOptionPane.showMessageDialog(this, "Tiền khách đưa chưa đủ!");
                return;
            }

            double tienThua = tienKhachDua - tongTien;
            lblTienThua.setText("Tiền thừa: " + tienThua + " VNĐ");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Tiền khách đưa phải là số!");
        }
    }

    private void xacNhanThanhToan() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận thanh toán hóa đơn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Thanh toán thành công!");
            lamMoi();
        }
    }

    private void lamMoi() {
        txtTienKhachDua.setText("");
        lblTienThua.setText("Tiền thừa: 0 VNĐ");
    }
    public JComboBox<String> getCboHoaDon() {
    return cboHoaDon;
}

public JTextField getTxtTienKhachDua() {
        return txtTienKhachDua;
    }

    public JLabel getLblTongTien() {
        return lblTongTien;
    }

    public JLabel getLblTienThua() {
        return lblTienThua;
    }

    public JButton getBtnTinhTienThua() {
        return btnTinhTienThua;
    }

    public JButton getBtnXacNhanThanhToan() {
        return btnXacNhanThanhToan;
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