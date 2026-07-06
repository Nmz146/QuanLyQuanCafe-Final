package com.qlcafe.view.bill;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;

public class HoaDonPanel extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnXemChiTiet, btnLamMoi;

    private JComboBox<String> cboNhanVien;
    private JComboBox<String> cboBan;
    private JSpinner spnTuNgay;
    private JSpinner spnDenNgay;
    private JButton btnLoc;

    public HoaDonPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(Theme.taoTieuDeTrang("QUẢN LÝ HÓA ĐƠN"), BorderLayout.NORTH);
        top.add(taoBoLoc(), BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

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
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        buttonPanel.add(btnXemChiTiet);
        buttonPanel.add(btnLamMoi);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel taoBoLoc() {
        JPanel locPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(locPanel);

        cboNhanVien = new JComboBox<>();
        cboBan = new JComboBox<>();
        Theme.styleComboBox(cboNhanVien);
        Theme.styleComboBox(cboBan);

        Calendar motThangTruoc = Calendar.getInstance();
        motThangTruoc.add(Calendar.MONTH, -1);

        spnTuNgay = new JSpinner(new SpinnerDateModel(motThangTruoc.getTime(), null, null, Calendar.DAY_OF_MONTH));
        spnTuNgay.setEditor(new JSpinner.DateEditor(spnTuNgay, "yyyy-MM-dd"));
        Theme.styleSpinner(spnTuNgay);

        spnDenNgay = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnDenNgay.setEditor(new JSpinner.DateEditor(spnDenNgay, "yyyy-MM-dd"));
        Theme.styleSpinner(spnDenNgay);

        btnLoc = new JButton("Lọc");
        Theme.styleNutChinh(btnLoc);
        btnLoc.setIcon(IconHelper.icon("search"));

        locPanel.add(Theme.taoNhan("Nhân viên:"));
        locPanel.add(cboNhanVien);
        locPanel.add(Theme.taoNhan("Bàn:"));
        locPanel.add(cboBan);
        locPanel.add(Theme.taoNhan("Từ ngày:"));
        locPanel.add(spnTuNgay);
        locPanel.add(Theme.taoNhan("Đến ngày:"));
        locPanel.add(spnDenNgay);
        locPanel.add(btnLoc);

        return locPanel;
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

    public JComboBox<String> getCboNhanVien() {
        return cboNhanVien;
    }

    public JComboBox<String> getCboBan() {
        return cboBan;
    }

    public JSpinner getSpnTuNgay() {
        return spnTuNgay;
    }

    public JSpinner getSpnDenNgay() {
        return spnDenNgay;
    }

    public JButton getBtnLoc() {
        return btnLoc;
    }
}
