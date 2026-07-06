package com.qlcafe.view.bill;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ThanhToanPanel extends JPanel {

    private JLabel lblTongTien;
    private JButton btnDong;
    private JButton btnThanhToan;
    private JTable table;
    private DefaultTableModel tableModel;

    public ThanhToanPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("THANH TOÁN HÓA ĐƠN");
        add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"STT", "Tên món", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);

        add(taoKhuVucHanhDong(), BorderLayout.SOUTH);
    }

    /** Khu vực hành động ở cuối dialog: tổng tiền + nút Đóng/Thanh toán. */
    private JPanel taoKhuVucHanhDong() {
        JPanel khuVuc = new JPanel(new BorderLayout(10, 10));
        Theme.trongSuot(khuVuc);
        khuVuc.setBorder(new EmptyBorder(14, 0, 0, 0));

        lblTongTien = Theme.taoNhanDam("Tổng tiền: 0 VNĐ");
        lblTongTien.setFont(new Font("Segoe UI", Font.BOLD, 18));
        khuVuc.add(Theme.taoTheSoLieu(lblTongTien), BorderLayout.WEST);

        JPanel nutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        Theme.trongSuot(nutPanel);

        btnDong = new JButton("Đóng");
        btnThanhToan = new JButton("Thanh toán");
        Theme.styleNutNhat(btnDong);
        Theme.styleNutChinh(btnThanhToan);

        btnThanhToan.setIcon(IconHelper.icon("payment"));

        nutPanel.add(btnDong);
        nutPanel.add(btnThanhToan);

        khuVuc.add(nutPanel, BorderLayout.EAST);

        return khuVuc;
    }

    public JLabel getLblTongTien() {
        return lblTongTien;
    }

    public JButton getBtnDong() {
        return btnDong;
    }

    public JButton getBtnThanhToan() {
        return btnThanhToan;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}
