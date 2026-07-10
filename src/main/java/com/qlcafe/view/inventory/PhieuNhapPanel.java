package com.qlcafe.view.inventory;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PhieuNhapPanel extends JPanel {

    private JComboBox<String> cboNhaCungCap;
    private JComboBox<String> cboNhanVien;
    private JComboBox<String> cboNguyenLieu;
    private JTextField txtSoLuong;
    private JTextField txtDonGia;
    private JButton btnThemDong;
    private JButton btnXoaDong;

    private JTable tableCart;
    private DefaultTableModel tableCartModel;
    private JLabel lblTongTien;
    private JButton btnLuuPhieu;
    private JButton btnLamMoi;

    private JTextField txtTimKiem;
    private JButton btnTim;
    private JButton btnXemChiTiet;
    private JButton btnXoaPhieu;

    private JTable tableLichSu;
    private DefaultTableModel tableLichSuModel;

    public PhieuNhapPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        add(Theme.taoTieuDeTrang("QUẢN LÝ PHIẾU NHẬP HÀNG"), BorderLayout.NORTH);

        JPanel giua = new JPanel(new BorderLayout(0, 12));
        Theme.trongSuot(giua);
        giua.add(taoKhuVucTaoPhieu(), BorderLayout.NORTH);
        giua.add(taoKhuVucLichSu(), BorderLayout.CENTER);

        add(giua, BorderLayout.CENTER);
    }

    private JPanel taoKhuVucTaoPhieu() {
        JPanel khuVuc = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(khuVuc);

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        Theme.trongSuot(formPanel);

        cboNhaCungCap = new JComboBox<>();
        cboNhanVien = new JComboBox<>();
        cboNguyenLieu = new JComboBox<>();
        txtSoLuong = new JTextField();
        txtDonGia = new JTextField();
        Theme.styleComboBox(cboNhaCungCap);
        Theme.styleComboBox(cboNhanVien);
        Theme.styleComboBox(cboNguyenLieu);
        Theme.styleONhap(txtSoLuong);
        Theme.styleONhap(txtDonGia);

        formPanel.add(Theme.taoNhan("Nhà cung cấp"));
        formPanel.add(cboNhaCungCap);
        formPanel.add(Theme.taoNhan("Nhân viên nhập"));
        formPanel.add(cboNhanVien);

        formPanel.add(Theme.taoNhan("Nguyên liệu"));
        formPanel.add(cboNguyenLieu);
        formPanel.add(Theme.taoNhan("Số lượng / Đơn giá"));

        JPanel slDgPanel = new JPanel(new GridLayout(1, 2, 6, 0));
        Theme.trongSuot(slDgPanel);
        slDgPanel.add(txtSoLuong);
        slDgPanel.add(txtDonGia);
        formPanel.add(slDgPanel);

        khuVuc.add(formPanel, BorderLayout.NORTH);

        JPanel buttonHang = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        Theme.trongSuot(buttonHang);
        btnThemDong = new JButton("Thêm dòng");
        btnXoaDong = new JButton("Xóa dòng đã chọn");
        Theme.styleNutChinh(btnThemDong);
        Theme.styleNutNguyHiem(btnXoaDong);
        btnThemDong.setIcon(IconHelper.icon("add"));
        btnXoaDong.setIcon(IconHelper.icon("delete"));
        buttonHang.add(btnThemDong);
        buttonHang.add(btnXoaDong);

        String[] cartCols = {"Nguyên liệu", "ĐVT", "Số lượng", "Đơn giá", "Thành tiền", "nguyenLieuId"};
        tableCartModel = new DefaultTableModel(cartCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableCart = new JTable(tableCartModel);
        Theme.styleBang(tableCart);
        // Ẩn cột nguyenLieuId (dùng nội bộ để lưu phiếu, không hiển thị cho người dùng)
        tableCart.getColumnModel().getColumn(5).setMinWidth(0);
        tableCart.getColumnModel().getColumn(5).setMaxWidth(0);
        tableCart.getColumnModel().getColumn(5).setWidth(0);

        JScrollPane cartScroll = new JScrollPane(tableCart);
        cartScroll.setPreferredSize(new Dimension(0, 160));
        Theme.styleScrollPane(cartScroll);

        JPanel duoiCart = new JPanel(new BorderLayout());
        Theme.trongSuot(duoiCart);
        duoiCart.add(buttonHang, BorderLayout.NORTH);
        duoiCart.add(cartScroll, BorderLayout.CENTER);

        JPanel tongVaLuu = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 8));
        Theme.trongSuot(tongVaLuu);
        lblTongTien = Theme.taoNhanDam("Tổng tiền: 0 đ");
        btnLuuPhieu = new JButton("Lưu phiếu nhập");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnLuuPhieu);
        Theme.styleNutNhat(btnLamMoi);
        btnLuuPhieu.setIcon(IconHelper.icon("add"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));
        tongVaLuu.add(lblTongTien);
        tongVaLuu.add(btnLuuPhieu);
        tongVaLuu.add(btnLamMoi);
        duoiCart.add(tongVaLuu, BorderLayout.SOUTH);

        khuVuc.add(duoiCart, BorderLayout.CENTER);

        return khuVuc;
    }

    private JPanel taoKhuVucLichSu() {
        JPanel khuVuc = new JPanel(new BorderLayout(0, 8));
        Theme.trongSuot(khuVuc);

        JPanel timKiemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        Theme.trongSuot(timKiemPanel);
        txtTimKiem = new JTextField(18);
        Theme.styleONhap(txtTimKiem);
        btnTim = new JButton("Tìm kiếm");
        btnXemChiTiet = new JButton("Xem chi tiết");
        btnXoaPhieu = new JButton("Xóa phiếu");
        Theme.styleNutNhat(btnTim);
        Theme.styleNutPhu(btnXemChiTiet);
        Theme.styleNutNguyHiem(btnXoaPhieu);
        btnTim.setIcon(IconHelper.icon("search"));
        btnXoaPhieu.setIcon(IconHelper.icon("delete"));
        timKiemPanel.add(txtTimKiem);
        timKiemPanel.add(btnTim);
        timKiemPanel.add(btnXemChiTiet);
        timKiemPanel.add(btnXoaPhieu);

        JPanel top = new JPanel(new BorderLayout());
        Theme.trongSuot(top);
        top.add(Theme.taoNhanDam("LỊCH SỬ PHIẾU NHẬP"), BorderLayout.NORTH);
        top.add(timKiemPanel, BorderLayout.SOUTH);
        khuVuc.add(top, BorderLayout.NORTH);

        String[] cols = {"ID", "Mã phiếu", "Nhà cung cấp", "Nhân viên", "Ngày nhập", "Tổng tiền"};
        tableLichSuModel = new DefaultTableModel(cols, 0);
        tableLichSu = new JTable(tableLichSuModel);
        Theme.styleBang(tableLichSu);

        JScrollPane sp = new JScrollPane(tableLichSu);
        Theme.styleScrollPane(sp);
        khuVuc.add(sp, BorderLayout.CENTER);

        return khuVuc;
    }

    public JComboBox<String> getCboNhaCungCap() {
        return cboNhaCungCap;
    }

    public JComboBox<String> getCboNhanVien() {
        return cboNhanVien;
    }

    public JComboBox<String> getCboNguyenLieu() {
        return cboNguyenLieu;
    }

    public JTextField getTxtSoLuong() {
        return txtSoLuong;
    }

    public JTextField getTxtDonGia() {
        return txtDonGia;
    }

    public JButton getBtnThemDong() {
        return btnThemDong;
    }

    public JButton getBtnXoaDong() {
        return btnXoaDong;
    }

    public JTable getTableCart() {
        return tableCart;
    }

    public DefaultTableModel getTableCartModel() {
        return tableCartModel;
    }

    public JLabel getLblTongTien() {
        return lblTongTien;
    }

    public JButton getBtnLuuPhieu() {
        return btnLuuPhieu;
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

    public JButton getBtnXemChiTiet() {
        return btnXemChiTiet;
    }

    public JButton getBtnXoaPhieu() {
        return btnXoaPhieu;
    }

    public JTable getTableLichSu() {
        return tableLichSu;
    }

    public DefaultTableModel getTableLichSuModel() {
        return tableLichSuModel;
    }
}
