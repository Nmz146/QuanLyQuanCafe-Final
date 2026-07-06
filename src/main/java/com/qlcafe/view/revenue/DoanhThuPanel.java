package com.qlcafe.view.revenue;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;

public class DoanhThuPanel extends JPanel {

    private JSpinner spnTuNgay, spnDenNgay;
    private JButton btnHomNay, btnBay7Ngay, btnThangNay, btnNamNay;
    private JButton btnThongKe, btnLamMoi;

    private JLabel lblTongDoanhThu, lblTongSoHoaDon, lblTongSoMonBan, lblDoanhThuTrungBinh;

    private BieuDoCotPanel bieuDoCotTongQuan;
    private BieuDoTronPanel bieuDoTronTongQuan;

    private JTable tableDoUong;
    private DefaultTableModel tableDoUongModel;

    private JTable tableLoai;
    private DefaultTableModel tableLoaiModel;

    private JTable tableNgay;
    private DefaultTableModel tableNgayModel;

    public DoanhThuPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        Theme.trongSuot(top);
        top.add(Theme.taoTieuDeTrang("THỐNG KÊ DOANH THU"), BorderLayout.NORTH);

        JPanel giuaTop = new JPanel(new BorderLayout(0, 12));
        Theme.trongSuot(giuaTop);
        giuaTop.add(taoBoLoc(), BorderLayout.NORTH);
        giuaTop.add(taoTheTongQuan(), BorderLayout.CENTER);
        top.add(giuaTop, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Tổng quan", taoTabTongQuan());
        tabs.addTab("Theo đồ uống", taoTabDoUong());
        tabs.addTab("Theo loại đồ uống", taoTabLoaiDoUong());
        tabs.addTab("Theo ngày", taoTabTheoNgay());

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel taoBoLoc() {
        JPanel locPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(locPanel);

        btnHomNay = new JButton("Hôm nay");
        btnBay7Ngay = new JButton("7 ngày gần nhất");
        btnThangNay = new JButton("Tháng này");
        btnNamNay = new JButton("Năm này");
        Theme.styleNutPhu(btnHomNay);
        Theme.styleNutPhu(btnBay7Ngay);
        Theme.styleNutPhu(btnThangNay);
        Theme.styleNutPhu(btnNamNay);

        spnTuNgay = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnTuNgay.setEditor(new JSpinner.DateEditor(spnTuNgay, "yyyy-MM-dd"));
        Theme.styleSpinner(spnTuNgay);

        spnDenNgay = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnDenNgay.setEditor(new JSpinner.DateEditor(spnDenNgay, "yyyy-MM-dd"));
        Theme.styleSpinner(spnDenNgay);

        btnThongKe = new JButton("Thống kê");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThongKe);
        Theme.styleNutNhat(btnLamMoi);

        locPanel.add(btnHomNay);
        locPanel.add(btnBay7Ngay);
        locPanel.add(btnThangNay);
        locPanel.add(btnNamNay);
        locPanel.add(Theme.taoNhan("Từ ngày:"));
        locPanel.add(spnTuNgay);
        locPanel.add(Theme.taoNhan("Đến ngày:"));
        locPanel.add(spnDenNgay);
        locPanel.add(btnThongKe);
        locPanel.add(btnLamMoi);

        return locPanel;
    }

    private JPanel taoTheTongQuan() {
        JPanel the = new JPanel(new GridLayout(1, 4, 12, 0));
        Theme.trongSuot(the);

        lblTongDoanhThu = Theme.taoNhanDam("Tổng doanh thu: 0 VNĐ");
        lblTongSoHoaDon = Theme.taoNhanDam("Tổng hóa đơn: 0");
        lblTongSoMonBan = Theme.taoNhanDam("Tổng số món bán: 0");
        lblDoanhThuTrungBinh = Theme.taoNhanDam("TB / hóa đơn: 0 VNĐ");

        the.add(Theme.taoTheSoLieu(lblTongDoanhThu));
        the.add(Theme.taoTheSoLieu(lblTongSoHoaDon));
        the.add(Theme.taoTheSoLieu(lblTongSoMonBan));
        the.add(Theme.taoTheSoLieu(lblDoanhThuTrungBinh));

        return the;
    }

    private JPanel taoTabTongQuan() {
        JPanel tab = new JPanel(new GridLayout(1, 2, 12, 0));
        Theme.trongSuot(tab);

        bieuDoCotTongQuan = new BieuDoCotPanel();
        bieuDoCotTongQuan.setBorder(BorderFactory.createTitledBorder("Doanh thu theo ngày"));

        bieuDoTronTongQuan = new BieuDoTronPanel();
        bieuDoTronTongQuan.setBorder(BorderFactory.createTitledBorder("Tỷ trọng doanh thu theo loại"));

        tab.add(bieuDoCotTongQuan);
        tab.add(bieuDoTronTongQuan);

        return tab;
    }

    private JPanel taoTabDoUong() {
        JPanel tab = new JPanel(new BorderLayout());
        Theme.trongSuot(tab);

        String[] cols = {"Mã món", "Tên món", "Loại", "Số lượng bán", "Doanh thu", "Tỷ trọng %"};
        tableDoUongModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 5 ? Double.class : Object.class;
            }
        };
        tableDoUong = new JTable(tableDoUongModel);
        Theme.styleBang(tableDoUong);
        tableDoUong.getColumnModel().getColumn(5).setCellRenderer(new PhanTramRenderer());

        JScrollPane sp = new JScrollPane(tableDoUong);
        Theme.styleScrollPane(sp);
        tab.add(sp, BorderLayout.CENTER);

        return tab;
    }

    private JPanel taoTabLoaiDoUong() {
        JPanel tab = new JPanel(new BorderLayout());
        Theme.trongSuot(tab);

        String[] cols = {"Loại đồ uống", "Số lượng bán", "Doanh thu", "Tỷ trọng %"};
        tableLoaiModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 3 ? Double.class : Object.class;
            }
        };
        tableLoai = new JTable(tableLoaiModel);
        Theme.styleBang(tableLoai);
        tableLoai.getColumnModel().getColumn(3).setCellRenderer(new PhanTramRenderer());

        JScrollPane sp = new JScrollPane(tableLoai);
        Theme.styleScrollPane(sp);
        tab.add(sp, BorderLayout.CENTER);

        return tab;
    }

    private JPanel taoTabTheoNgay() {
        JPanel tab = new JPanel(new BorderLayout());
        Theme.trongSuot(tab);

        String[] cols = {"Ngày", "Số hóa đơn", "Doanh thu"};
        tableNgayModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableNgay = new JTable(tableNgayModel);
        Theme.styleBang(tableNgay);

        JScrollPane sp = new JScrollPane(tableNgay);
        Theme.styleScrollPane(sp);
        tab.add(sp, BorderLayout.CENTER);

        return tab;
    }

    /** Cột % vẽ bằng JProgressBar cho dễ so sánh trực quan thay vì chỉ hiện số. */
    private static class PhanTramRenderer extends JProgressBar implements TableCellRenderer {
        PhanTramRenderer() {
            super(0, 100);
            setStringPainted(true);
            setForeground(Theme.VANG_DONG);
            setBackground(Color.WHITE);
            setBorderPainted(false);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                         boolean hasFocus, int row, int column) {
            double phanTram = value instanceof Number ? ((Number) value).doubleValue() : 0;
            setValue((int) Math.round(phanTram));
            setString(String.format("%.1f%%", phanTram));
            return this;
        }
    }

    public JSpinner getSpnTuNgay() {
        return spnTuNgay;
    }

    public JSpinner getSpnDenNgay() {
        return spnDenNgay;
    }

    public JButton getBtnHomNay() {
        return btnHomNay;
    }

    public JButton getBtnBay7Ngay() {
        return btnBay7Ngay;
    }

    public JButton getBtnThangNay() {
        return btnThangNay;
    }

    public JButton getBtnNamNay() {
        return btnNamNay;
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

    public JLabel getLblTongSoHoaDon() {
        return lblTongSoHoaDon;
    }

    public JLabel getLblTongSoMonBan() {
        return lblTongSoMonBan;
    }

    public JLabel getLblDoanhThuTrungBinh() {
        return lblDoanhThuTrungBinh;
    }

    public BieuDoCotPanel getBieuDoCotTongQuan() {
        return bieuDoCotTongQuan;
    }

    public BieuDoTronPanel getBieuDoTronTongQuan() {
        return bieuDoTronTongQuan;
    }

    public DefaultTableModel getTableDoUongModel() {
        return tableDoUongModel;
    }

    public DefaultTableModel getTableLoaiModel() {
        return tableLoaiModel;
    }

    public DefaultTableModel getTableNgayModel() {
        return tableNgayModel;
    }
}
