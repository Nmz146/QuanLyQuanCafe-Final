package com.qlcafe.view.log;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NhatKyHoatDongPanel extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnLamMoi;
    private JTextField txtTimKiem;
    private JButton btnTim;

    public NhatKyHoatDongPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("NHẬT KÝ HOẠT ĐỘNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtTimKiem = new JTextField(25);
        btnTim = new JButton("Tìm");
        btnLamMoi = new JButton("Làm mới");

        searchPanel.add(new JLabel("Tìm theo hành động / nội dung:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);
        searchPanel.add(btnLamMoi);

        add(searchPanel, BorderLayout.CENTER);

        String[] columns = {
                "ID",
                "Tài khoản ID",
                "Hành động",
                "Đối tượng",
                "Đối tượng ID",
                "Nội dung",
                "Thời gian"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(0, 450));

        add(scrollPane, BorderLayout.SOUTH);
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public JButton getBtnTim() {
        return btnTim;
    }
}