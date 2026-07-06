package com.qlcafe.view.log;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("NHẬT KÝ HOẠT ĐỘNG");
        add(lblTitle, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(searchPanel);

        txtTimKiem = new JTextField(25);
        Theme.styleONhap(txtTimKiem);
        btnTim = new JButton("Tìm");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnTim);
        Theme.styleNutNhat(btnLamMoi);
        btnTim.setIcon(IconHelper.icon("search"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        searchPanel.add(Theme.taoNhan("Tìm theo hành động / nội dung:"));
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
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(0, 450));
        Theme.styleScrollPane(scrollPane);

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