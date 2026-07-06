package com.qlcafe.view.bill;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LichSuHoaDonPanel extends JPanel {

    private JTextField txtTimKiem;
    private JButton btnTim, btnLamMoi, btnXemChiTiet;
    private JTable table;
    private DefaultTableModel tableModel;

    public LichSuHoaDonPanel() {
        initUI();
//        loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("LỊCH SỬ HÓA ĐƠN");
        add(lblTitle, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(searchPanel);

        txtTimKiem = new JTextField(25);
        Theme.styleONhap(txtTimKiem);
        btnTim = new JButton("Tìm");
        btnLamMoi = new JButton("Làm mới");
        btnXemChiTiet = new JButton("Xem chi tiết");
        Theme.styleNutChinh(btnTim);
        Theme.styleNutNhat(btnLamMoi);
        Theme.styleNutPhu(btnXemChiTiet);

        searchPanel.add(Theme.taoNhan("Tìm mã hóa đơn:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);
        searchPanel.add(btnLamMoi);
        searchPanel.add(btnXemChiTiet);

        add(searchPanel, BorderLayout.CENTER);

        String[] columns = {
                "ID", "Mã hóa đơn", "Bàn", "Nhân viên",
                "Thời gian thanh toán", "Trạng thái", "Tổng tiền"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.SOUTH);

//        btnTim.addActionListener(e -> timHoaDon());
//        btnLamMoi.addActionListener(e -> {
//            txtTimKiem.setText("");
//            tableModel.setRowCount(0);
//            loadFakeData();
//        });
//        btnXemChiTiet.addActionListener(e -> xemChiTiet());
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{
                1, "HD001", "Bàn 1", "admin",
                "2026-06-28 10:00", "Đã thanh toán", 55000
        });

        tableModel.addRow(new Object[]{
                2, "HD002", "Bàn 2", "admin",
                "2026-06-28 11:20", "Đã thanh toán", 85000
        });

        tableModel.addRow(new Object[]{
                3, "HD003", "Bàn 3", "admin",
                "2026-06-28 12:15", "Đã hủy", 0
        });
    }

    private void timHoaDon() {
        String keyword = txtTimKiem.getText().trim().toLowerCase();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã hóa đơn cần tìm!");
            return;
        }

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String maHoaDon = tableModel.getValueAt(i, 1).toString().toLowerCase();

            if (maHoaDon.contains(keyword)) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Không tìm thấy hóa đơn!");
    }

    private void xemChiTiet() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần xem!");
            return;
        }

        String maHoaDon = tableModel.getValueAt(row, 1).toString();
        String tongTien = tableModel.getValueAt(row, 6).toString();

        JOptionPane.showMessageDialog(
                this,
                "Chi tiết hóa đơn: " + maHoaDon + "\nTổng tiền: " + tongTien + " VNĐ"
        );
    }
    public JTextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public JButton getBtnTim() {
        return btnTim;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }

    public JButton getBtnXemChiTiet() {
        return btnXemChiTiet;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}