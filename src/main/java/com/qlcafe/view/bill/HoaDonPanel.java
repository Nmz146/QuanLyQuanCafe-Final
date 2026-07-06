package com.qlcafe.view.bill;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HoaDonPanel extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnXemChiTiet, btnLamMoi;

    public HoaDonPanel() {
        initUI();
//        loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ HÓA ĐƠN");
        add(lblTitle, BorderLayout.NORTH);

        String[] columns = {
                "ID", "Mã hóa đơn", "Bàn", "Nhân viên",
                "Thời gian mở", "Trạng thái", "Tổng tiền"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        Theme.trongSuot(buttonPanel);

        btnXemChiTiet = new JButton("Xem chi tiết");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutPhu(btnXemChiTiet);
        Theme.styleNutNhat(btnLamMoi);

        buttonPanel.add(btnXemChiTiet);
        buttonPanel.add(btnLamMoi);

        add(buttonPanel, BorderLayout.SOUTH);

//        btnXemChiTiet.addActionListener(e -> xemChiTiet());
//        btnLamMoi.addActionListener(e -> {
//            tableModel.setRowCount(0);
//            loadFakeData();
//        });
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{
                1, "HD001", "Bàn 1", "admin",
                "2026-06-28 09:30", "Đang phục vụ", 55000
        });

        tableModel.addRow(new Object[]{
                2, "HD002", "Bàn 2", "admin",
                "2026-06-28 10:15", "Đã thanh toán", 85000
        });
    }

    private void xemChiTiet() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần xem!");
            return;
        }

        String maHoaDon = tableModel.getValueAt(row, 1).toString();

        JOptionPane.showMessageDialog(
                this,
                "Xem chi tiết hóa đơn: " + maHoaDon
        );
    }
    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getBtnXemChiTiet() {
        return btnXemChiTiet;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }
}