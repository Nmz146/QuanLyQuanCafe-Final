package com.qlcafe.view.revenue;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("THỐNG KÊ DOANH THU");
        add(lblTitle, BorderLayout.NORTH);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(filterPanel);

        txtTuNgay = new JTextField(12);
        txtDenNgay = new JTextField(12);
        Theme.styleONhap(txtTuNgay);
        Theme.styleONhap(txtDenNgay);
        btnThongKe = new JButton("Thống kê");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThongKe);
        Theme.styleNutNhat(btnLamMoi);

        filterPanel.add(Theme.taoNhan("Từ ngày:"));
        filterPanel.add(txtTuNgay);
        filterPanel.add(Theme.taoNhan("Đến ngày:"));
        filterPanel.add(txtDenNgay);
        filterPanel.add(btnThongKe);
        filterPanel.add(btnLamMoi);

        add(filterPanel, BorderLayout.CENTER);

        String[] columns = {
                "Ngày", "Số hóa đơn", "Tổng doanh thu"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        Theme.trongSuot(bottomPanel);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 8));
        Theme.trongSuot(summaryPanel);

        lblSoHoaDon = Theme.taoNhanDam("Số hóa đơn: 0");
        lblTongDoanhThu = Theme.taoNhanDam("Tổng doanh thu: 0 VNĐ");

        summaryPanel.add(Theme.taoTheSoLieu(lblSoHoaDon));
        summaryPanel.add(Theme.taoTheSoLieu(lblTongDoanhThu));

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