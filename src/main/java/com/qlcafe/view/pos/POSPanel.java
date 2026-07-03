package com.qlcafe.view.pos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class POSPanel extends JPanel {

    private JComboBox<String> cboBan, cboDoUong;
    private JTextField txtSoLuong;
    private JLabel lblTongTien, lblBanDangChon;
    private JButton btnThemMon, btnXoaMon, btnThanhToan, btnLamMoi;
    private JTable table;

    private final Map<String, DefaultTableModel> hoaDonTheoBan = new HashMap<>();
    private DefaultTableModel tableModel;

    public POSPanel() {
        initUI();
        
    }
    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("BÁN HÀNG / POS", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new GridLayout(2, 4, 10, 10));

        cboBan = new JComboBox<>();
        cboDoUong = new JComboBox<>();

        txtSoLuong = new JTextField();
        btnThemMon = new JButton("Thêm vào hóa đơn");

        topPanel.add(new JLabel("Chọn bàn:"));
        topPanel.add(cboBan);
        topPanel.add(new JLabel("Chọn món:"));
        topPanel.add(cboDoUong);

        topPanel.add(new JLabel("Số lượng:"));
        topPanel.add(txtSoLuong);
        topPanel.add(new JLabel(""));
        topPanel.add(btnThemMon);

        add(topPanel, BorderLayout.CENTER);

        String[] columns = {"STT", "Tên món", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);


        JPanel bottomPanel = new JPanel(new BorderLayout());

        lblBanDangChon = new JLabel("Hóa đơn: ");
        lblBanDangChon.setFont(new Font("Arial", Font.BOLD, 16));
        bottomPanel.add(lblBanDangChon, BorderLayout.NORTH);

        bottomPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        lblTongTien = new JLabel("Tổng tiền: 0 VNĐ");
        lblTongTien.setFont(new Font("Arial", Font.BOLD, 16));

        btnXoaMon = new JButton("Xóa món");
        btnLamMoi = new JButton("Làm mới hóa đơn");
        btnThanhToan = new JButton("Thanh toán");

        actionPanel.add(lblTongTien);
        actionPanel.add(btnXoaMon);
        actionPanel.add(btnLamMoi);
        actionPanel.add(btnThanhToan);

        bottomPanel.add(actionPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

//        cboBan.addActionListener(e -> chuyenBan());
//        btnThemMon.addActionListener(e -> themMon());
//        btnXoaMon.addActionListener(e -> xoaMon());
//        btnLamMoi.addActionListener(e -> lamMoiHoaDonBanHienTai());
//        btnThanhToan.addActionListener(e -> thanhToan());
    }

    private DefaultTableModel taoHoaDonMoi() {
        String[] columns = {"STT", "Tên món", "Số lượng", "Đơn giá", "Thành tiền"};
        return new DefaultTableModel(columns, 0);
    }

    private void chuyenBan() {
        String ban = cboBan.getSelectedItem().toString();

        hoaDonTheoBan.putIfAbsent(ban, taoHoaDonMoi());
        tableModel = hoaDonTheoBan.get(ban);
        table.setModel(tableModel);

        lblBanDangChon.setText("Hóa đơn: " + ban);
        capNhatTongTien();
    }

    private void themMon() {
        String selected = cboDoUong.getSelectedItem().toString();
        String soLuongText = txtSoLuong.getText().trim();

        if (soLuongText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số lượng!");
            return;
        }

        int soLuong;

        try {
            soLuong = Integer.parseInt(soLuongText);
            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng phải là số!");
            return;
        }

        String[] parts = selected.split(" - ");
        String tenMon = parts[0];
        double donGia = Double.parseDouble(parts[1]);
        double thanhTien = soLuong * donGia;

        int stt = tableModel.getRowCount() + 1;

        tableModel.addRow(new Object[]{
                stt,
                tenMon,
                soLuong,
                donGia,
                thanhTien
        });

        txtSoLuong.setText("");
        capNhatTongTien();
    }

    private void xoaMon() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn món cần xóa!");
            return;
        }

        tableModel.removeRow(row);
        capNhatSTT();
        capNhatTongTien();
    }

    private void lamMoiHoaDonBanHienTai() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn làm mới hóa đơn của bàn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.setRowCount(0);
            txtSoLuong.setText("");
            capNhatTongTien();
        }
    }

    private void thanhToan() {
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Hóa đơn chưa có món!");
            return;
        }

        String ban = cboBan.getSelectedItem().toString();
        double tongTien = tinhTongTien();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Thanh toán " + ban + "\nTổng tiền: " + tongTien + " VNĐ",
                "Xác nhận thanh toán",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Thanh toán thành công cho " + ban);
            tableModel.setRowCount(0);
            capNhatTongTien();
        }
    }

    private double tinhTongTien() {
        double tongTien = 0;

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            tongTien += Double.parseDouble(tableModel.getValueAt(i, 4).toString());
        }

        return tongTien;
    }

    private void capNhatTongTien() {
        lblTongTien.setText("Tổng tiền: " + tinhTongTien() + " VNĐ");
    }

    private void capNhatSTT() {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            tableModel.setValueAt(i + 1, i, 0);
        }
    }
    public JComboBox<String> getCboBan() {
    return cboBan;
}

public JComboBox<String> getCboDoUong() {
    return cboDoUong;
}

public JTextField getTxtSoLuong() {
    return txtSoLuong;
}

public JLabel getLblTongTien() {
    return lblTongTien;
}

public JLabel getLblBanDangChon() {
    return lblBanDangChon;
}

public JButton getBtnThemMon() {
    return btnThemMon;
}

public JButton getBtnXoaMon() {
    return btnXoaMon;
}

public JButton getBtnThanhToan() {
    return btnThanhToan;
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