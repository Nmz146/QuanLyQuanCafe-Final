package com.qlcafe.view.menu;

import com.qlcafe.util.HinhAnhDoUongHelper;
import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoUongPanel extends JPanel {

    private static final int KICH_THUOC_PREVIEW = 100;

    private JTextField txtMaMon, txtTenMon, txtDonGia, txtDonViTinh, txtTimKiem;
    private JComboBox<String> cboLoaiDoUong, cboTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim, btnReset, btnChonAnh;
    private JTextField txtHinhAnh;
    private JLabel lblPreviewAnh;
    private String tenFileAnhHienTai = HinhAnhDoUongHelper.ANH_MAC_DINH;
    private JTable table;
    private DefaultTableModel tableModel;
    private JPanel formPanel;
    private JPanel buttonPanel;

    public DoUongPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ ĐỒ UỐNG");

        formPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        txtMaMon = new JTextField();
        txtTenMon = new JTextField();
        txtDonGia = new JTextField();
        txtDonViTinh = new JTextField();
        Theme.styleONhap(txtMaMon);
        Theme.styleONhap(txtTenMon);
        Theme.styleONhap(txtDonGia);
        Theme.styleONhap(txtDonViTinh);

        cboLoaiDoUong = new JComboBox<>();
        cboTrangThai = new JComboBox<>(new String[]{"Đang bán", "Ngừng bán"});
        Theme.styleComboBox(cboLoaiDoUong);
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Mã món:"));
        formPanel.add(txtMaMon);
        formPanel.add(Theme.taoNhan("Tên món:"));
        formPanel.add(txtTenMon);

        formPanel.add(Theme.taoNhan("Loại đồ uống:"));
        formPanel.add(cboLoaiDoUong);
        formPanel.add(Theme.taoNhan("Đơn giá:"));
        formPanel.add(txtDonGia);

        formPanel.add(Theme.taoNhan("Đơn vị tính:"));
        formPanel.add(txtDonViTinh);
        formPanel.add(Theme.taoNhan("Trạng thái:"));
        formPanel.add(cboTrangThai);

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));

        txtTimKiem = new JTextField(20);
        Theme.styleONhap(txtTimKiem);
        btnTim = new JButton("Tìm");
        btnReset = new JButton("Reset");
        Theme.styleNutPhu(btnTim);
        Theme.styleNutNhat(btnReset);
        btnTim.setIcon(IconHelper.icon("search"));
        btnReset.setIcon(IconHelper.icon("refresh"));

        searchPanel.add(Theme.taoNhan("Tìm tên món:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);
        searchPanel.add(btnReset);

        JPanel anhPanel = taoKhuVucAnh();

        JPanel middleWrap = new JPanel(new BorderLayout(16, 0));
        middleWrap.add(formPanel, BorderLayout.CENTER);
        middleWrap.add(anhPanel, BorderLayout.EAST);

        JPanel topContent = new JPanel(new BorderLayout());
        topContent.add(searchPanel, BorderLayout.NORTH);
        topContent.add(middleWrap, BorderLayout.CENTER);
        topContent.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, buttonPanel, searchPanel, topContent, middleWrap, anhPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(topContent, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {
                "ID", "Mã món", "Tên món", "Loại", "Đơn giá", "Đơn vị", "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    /** Khu vực ảnh minh họa: preview 100x100 bo góc + tên file + nút chọn ảnh. */
    private JPanel taoKhuVucAnh() {
        JPanel anhPanel = new JPanel();
        anhPanel.setLayout(new BoxLayout(anhPanel, BoxLayout.Y_AXIS));
        anhPanel.setBorder(new EmptyBorder(0, 4, 0, 4));

        JLabel lblTieuDe = Theme.taoNhan("Ảnh minh họa:");
        lblTieuDe.setIcon(IconHelper.icon("image"));
        lblTieuDe.setIconTextGap(6);
        lblTieuDe.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblPreviewAnh = new JLabel();
        lblPreviewAnh.setHorizontalAlignment(SwingConstants.CENTER);
        lblPreviewAnh.setPreferredSize(new Dimension(KICH_THUOC_PREVIEW, KICH_THUOC_PREVIEW));
        lblPreviewAnh.setMinimumSize(new Dimension(KICH_THUOC_PREVIEW, KICH_THUOC_PREVIEW));
        lblPreviewAnh.setMaximumSize(new Dimension(KICH_THUOC_PREVIEW, KICH_THUOC_PREVIEW));
        lblPreviewAnh.setAlignmentX(Component.CENTER_ALIGNMENT);
        Border vien = new LineBorder(Theme.VIEN, 1, true);
        lblPreviewAnh.setBorder(new CompoundBorder(vien, new EmptyBorder(2, 2, 2, 2)));
        lblPreviewAnh.setOpaque(false);

        txtHinhAnh = new JTextField(14);
        Theme.styleONhap(txtHinhAnh);
        txtHinhAnh.setEditable(false);
        txtHinhAnh.setHorizontalAlignment(SwingConstants.CENTER);
        txtHinhAnh.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtHinhAnh.setMaximumSize(new Dimension(150, txtHinhAnh.getPreferredSize().height));

        btnChonAnh = new JButton("Chọn ảnh");
        Theme.styleNutPhu(btnChonAnh);
        btnChonAnh.setIcon(IconHelper.icon("image"));
        btnChonAnh.setAlignmentX(Component.CENTER_ALIGNMENT);

        anhPanel.add(lblTieuDe);
        anhPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        anhPanel.add(lblPreviewAnh);
        anhPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        anhPanel.add(txtHinhAnh);
        anhPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        anhPanel.add(btnChonAnh);

        setAnhDaChon(HinhAnhDoUongHelper.ANH_MAC_DINH);

        return anhPanel;
    }

    /** Cập nhật preview + tên file ảnh hiện hành (gọi khi chọn ảnh mới, chọn dòng bảng, hoặc làm mới form). */
    public void setAnhDaChon(String tenFile) {
        tenFileAnhHienTai = (tenFile == null || tenFile.isBlank()) ? HinhAnhDoUongHelper.ANH_MAC_DINH : tenFile.trim();
        txtHinhAnh.setText(tenFileAnhHienTai);
        lblPreviewAnh.setIcon(HinhAnhDoUongHelper.anhThumbnail(tenFileAnhHienTai, KICH_THUOC_PREVIEW, KICH_THUOC_PREVIEW));
    }

    public String getTenFileAnhHienTai() {
        return tenFileAnhHienTai;
    }

    public JButton getBtnChonAnh() {
        return btnChonAnh;
    }

    public JTextField getTxtMaMon() {
        return txtMaMon;
    }

    public JTextField getTxtTenMon() {
        return txtTenMon;
    }

    public JTextField getTxtDonGia() {
        return txtDonGia;
    }

    public JTextField getTxtDonViTinh() {
        return txtDonViTinh;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public JComboBox<String> getCboLoaiDoUong() {
        return cboLoaiDoUong;
    }

    public JComboBox<String> getCboTrangThai() {
        return cboTrangThai;
    }

    public JButton getBtnThem() {
        return btnThem;
    }

    public JButton getBtnSua() {
        return btnSua;
    }

    public JButton getBtnXoa() {
        return btnXoa;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }

    public JButton getBtnTim() {
        return btnTim;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
    public JButton getBtnReset() {
        return btnReset;
    }

    // Chỉ xem (tài khoản Nhân viên): ẩn form + nút Thêm/Sửa/Xóa, giữ tìm kiếm + bảng
    public void setCheDoChiXem(boolean chiXem) {
        formPanel.setVisible(!chiXem);
        buttonPanel.setVisible(!chiXem);
    }
}