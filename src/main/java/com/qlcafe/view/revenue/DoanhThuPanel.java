package com.qlcafe.view.revenue;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;

public class DoanhThuPanel extends JPanel {

    private JComboBox<String> cboKieuThongKe;
    private JSpinner spnTuNgay, spnDenNgay;
    private JButton btnThongKe, btnLamMoi;
    private JLabel lblTongDoanhThu, lblSoHoaDon, lblSoMonBan;
    private JTable table;
    private DefaultTableModel tableModel;
    private BieuDoCotPanel bieuDoCot;

    private JTable tableTopDoUong;
    private DefaultTableModel tableTopDoUongModel;
    private JTable tableTheoLoai;
    private DefaultTableModel tableTheoLoaiModel;
    private BieuDoTronPanel bieuDoTron;

    public DoanhThuPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        add(Theme.taoTieuDeTrang("THỐNG KÊ DOANH THU"), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Doanh thu theo thời gian", taoTabTheoThoiGian());
        tabs.addTab("Top sản phẩm & loại đồ uống", taoTabTopSanPham());

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel taoTabTheoThoiGian() {
        JPanel tab = new JPanel(new BorderLayout(10, 10));
        Theme.trongSuot(tab);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(filterPanel);

        cboKieuThongKe = new JComboBox<>(new String[]{"Theo ngày", "Theo tháng", "Theo năm"});
        Theme.styleComboBox(cboKieuThongKe);

        Calendar motThangTruoc = Calendar.getInstance();
        motThangTruoc.add(Calendar.MONTH, -1);

        spnTuNgay = new JSpinner(new SpinnerDateModel(motThangTruoc.getTime(), null, null, Calendar.DAY_OF_MONTH));
        spnTuNgay.setEditor(new JSpinner.DateEditor(spnTuNgay, "yyyy-MM-dd"));
        Theme.styleSpinner(spnTuNgay);

        spnDenNgay = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnDenNgay.setEditor(new JSpinner.DateEditor(spnDenNgay, "yyyy-MM-dd"));
        Theme.styleSpinner(spnDenNgay);

        btnThongKe = new JButton("Thống kê");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThongKe);
        Theme.styleNutNhat(btnLamMoi);
        btnThongKe.setIcon(IconHelper.icon("analytics"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        filterPanel.add(Theme.taoNhan("Thống kê:"));
        filterPanel.add(cboKieuThongKe);
        filterPanel.add(Theme.taoNhan("Từ ngày:"));
        filterPanel.add(spnTuNgay);
        filterPanel.add(Theme.taoNhan("Đến ngày:"));
        filterPanel.add(spnDenNgay);
        filterPanel.add(btnThongKe);
        filterPanel.add(btnLamMoi);

        tab.add(filterPanel, BorderLayout.NORTH);

        String[] columns = {"Mốc thời gian", "Số hóa đơn", "Tổng doanh thu"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        bieuDoCot = new BieuDoCotPanel();
        bieuDoCot.setBorder(BorderFactory.createTitledBorder("Biểu đồ cột doanh thu"));

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollPane, bieuDoCot);
        split.setResizeWeight(0.55);
        split.setOpaque(false);

        tab.add(split, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 8));
        Theme.trongSuot(summaryPanel);

        lblSoHoaDon = Theme.taoNhanDam("Tổng số hóa đơn: 0");
        lblSoMonBan = Theme.taoNhanDam("Tổng số món bán: 0");
        lblTongDoanhThu = Theme.taoNhanDam("Tổng doanh thu: 0 VNĐ");

        summaryPanel.add(Theme.taoTheSoLieu(lblSoHoaDon));
        summaryPanel.add(Theme.taoTheSoLieu(lblSoMonBan));
        summaryPanel.add(Theme.taoTheSoLieu(lblTongDoanhThu));

        tab.add(summaryPanel, BorderLayout.SOUTH);

        return tab;
    }

    private JPanel taoTabTopSanPham() {
        JPanel tab = new JPanel(new GridLayout(1, 2, 12, 0));
        Theme.trongSuot(tab);

        JPanel trai = new JPanel(new BorderLayout(0, 8));
        Theme.trongSuot(trai);
        trai.add(Theme.taoNhanDam("TOP 10 ĐỒ UỐNG BÁN CHẠY"), BorderLayout.NORTH);

        String[] colsTop = {"Tên món", "Số lượng bán", "Doanh thu"};
        tableTopDoUongModel = new DefaultTableModel(colsTop, 0);
        tableTopDoUong = new JTable(tableTopDoUongModel);
        Theme.styleBang(tableTopDoUong);
        JScrollPane spTop = new JScrollPane(tableTopDoUong);
        Theme.styleScrollPane(spTop);
        trai.add(spTop, BorderLayout.CENTER);

        JPanel phai = new JPanel(new BorderLayout(0, 8));
        Theme.trongSuot(phai);
        phai.add(Theme.taoNhanDam("DOANH THU THEO LOẠI ĐỒ UỐNG"), BorderLayout.NORTH);

        String[] colsLoai = {"Loại đồ uống", "Số lượng bán", "Doanh thu"};
        tableTheoLoaiModel = new DefaultTableModel(colsLoai, 0);
        tableTheoLoai = new JTable(tableTheoLoaiModel);
        Theme.styleBang(tableTheoLoai);
        JScrollPane spLoai = new JScrollPane(tableTheoLoai);
        Theme.styleScrollPane(spLoai);

        bieuDoTron = new BieuDoTronPanel();
        bieuDoTron.setBorder(BorderFactory.createTitledBorder("Biểu đồ tròn theo loại"));

        JSplitPane splitPhai = new JSplitPane(JSplitPane.VERTICAL_SPLIT, spLoai, bieuDoTron);
        splitPhai.setResizeWeight(0.5);
        splitPhai.setOpaque(false);
        phai.add(splitPhai, BorderLayout.CENTER);

        tab.add(trai);
        tab.add(phai);

        return tab;
    }

    public JComboBox<String> getCboKieuThongKe() {
        return cboKieuThongKe;
    }

    public JSpinner getSpnTuNgay() {
        return spnTuNgay;
    }

    public JSpinner getSpnDenNgay() {
        return spnDenNgay;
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

    public JLabel getLblSoMonBan() {
        return lblSoMonBan;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public BieuDoCotPanel getBieuDoCot() {
        return bieuDoCot;
    }

    public DefaultTableModel getTableTopDoUongModel() {
        return tableTopDoUongModel;
    }

    public DefaultTableModel getTableTheoLoaiModel() {
        return tableTheoLoaiModel;
    }

    public BieuDoTronPanel getBieuDoTron() {
        return bieuDoTron;
    }
}
