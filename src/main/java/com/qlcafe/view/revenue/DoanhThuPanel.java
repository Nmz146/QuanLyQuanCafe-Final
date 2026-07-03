package com.qlcafe.view.revenue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoanhThuPanel extends JPanel {

    private JTextField txtTuNgay, txtDenNgay;
    private JButton btnThongKe, btnLamMoi;
    private JLabel lblTongDoanhThu, lblSoHoaDon;
    private JTable table;
    private DefaultTableModel tableModel;

    public DoanhThuPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("THỐNG KÊ DOANH THU", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtTuNgay = new JTextField(12);
        txtDenNgay = new JTextField(12);
        btnThongKe = new JButton("Thống kê");
        btnLamMoi = new JButton("Làm mới");

        filterPanel.add(new JLabel("Từ ngày:"));
        filterPanel.add(txtTuNgay);
        filterPanel.add(new JLabel("Đến ngày:"));
        filterPanel.add(txtDenNgay);
        filterPanel.add(btnThongKe);
        filterPanel.add(btnLamMoi);

        add(filterPanel, BorderLayout.CENTER);

        String[] columns = {
                "Ngày", "Số hóa đơn", "Tổng doanh thu"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        lblSoHoaDon = new JLabel("Số hóa đơn: 0");
        lblTongDoanhThu = new JLabel("Tổng doanh thu: 0 VNĐ");

        lblSoHoaDon.setFont(new Font("Arial", Font.BOLD, 16));
        lblTongDoanhThu.setFont(new Font("Arial", Font.BOLD, 16));

        summaryPanel.add(lblSoHoaDon);
        summaryPanel.add(lblTongDoanhThu);

        bottomPanel.add(summaryPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

//        btnThongKe.addActionListener(e -> thongKe());
//        btnLamMoi.addActionListener(e -> lamMoi());
    }

    private void thongKe() {
        tableModel.setRowCount(0);

        tableModel.addRow(new Object[]{"2026-06-28", 5, 450000});
        tableModel.addRow(new Object[]{"2026-06-29", 7, 720000});
        tableModel.addRow(new Object[]{"2026-06-30", 3, 280000});

        lblSoHoaDon.setText("Số hóa đơn: 15");
        lblTongDoanhThu.setText("Tổng doanh thu: 1,450,000 VNĐ");
    }

    private void lamMoi() {
        txtTuNgay.setText("");
        txtDenNgay.setText("");
        tableModel.setRowCount(0);
        lblSoHoaDon.setText("Số hóa đơn: 0");
        lblTongDoanhThu.setText("Tổng doanh thu: 0 VNĐ");
    }
    public JTextField getTxtTuNgay() {
    return txtTuNgay;
}

public JTextField getTxtDenNgay() {
    return txtDenNgay;
}

public JButton getBtnThongKe() {
    return btnThongKe;
}

public JButton getBtnLamMoi() {
    return btnLamMoi;
}

public JLabel getLblTongDoanhThu() {
    return lblTongDoanhThu;
}

public JLabel getLblSoHoaDon() {
    return lblSoHoaDon;
}

public JTable getTable() {
    return table;
}

public DefaultTableModel getTableModel() {
    return tableModel;
}
}