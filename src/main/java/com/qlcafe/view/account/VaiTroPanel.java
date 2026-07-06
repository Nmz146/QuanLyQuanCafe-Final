package com.qlcafe.view.account;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VaiTroPanel extends JPanel {

    private JTextField txtTimKiem;
    private JButton btnTim;

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private JTextField txtTenVaiTro;
    private JTextField txtMoTa;
    private JComboBox<String> cboTrangThai;

    /** Nội dung (từng tab theo nhóm quyền + checkbox) do VaiTroController nạp động từ DB. */
    private JTabbedPane tabQuyen;
    private JButton btnLuuQuyen;

    public VaiTroPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        add(Theme.taoTieuDeTrang("QUẢN LÝ VAI TRÒ / PHÂN QUYỀN"), BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, taoKhuVucDanhSach(), taoKhuVucChiTiet());
        split.setResizeWeight(0.34);
        split.setOpaque(false);
        split.setBorder(null);

        add(split, BorderLayout.CENTER);
    }

    /** Bên trái: tìm kiếm + bảng danh sách vai trò + Thêm/Sửa/Xóa/Làm mới. */
    private JPanel taoKhuVucDanhSach() {
        JPanel khuVuc = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(khuVuc);
        khuVuc.setBorder(new EmptyBorder(0, 0, 0, 10));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        Theme.trongSuot(searchPanel);

        txtTimKiem = new JTextField(14);
        Theme.styleONhap(txtTimKiem);
        btnTim = new JButton("Tìm");
        Theme.styleNutPhu(btnTim);
        btnTim.setIcon(IconHelper.icon("search"));

        searchPanel.add(Theme.taoNhan("Tìm:"));
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);
        khuVuc.add(searchPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Tên vai trò", "Mô tả", "Trạng thái"};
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
        khuVuc.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        Theme.trongSuot(buttonPanel);

        btnThem = new JButton("Thêm vai trò");
        btnSua = new JButton("Sửa vai trò");
        btnXoa = new JButton("Xóa vai trò");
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

        khuVuc.add(buttonPanel, BorderLayout.SOUTH);

        return khuVuc;
    }

    /** Bên phải: form thông tin vai trò + tab quyền theo nhóm + nút Lưu quyền. */
    private JPanel taoKhuVucChiTiet() {
        JPanel khuVuc = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(khuVuc);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        Theme.trongSuot(formPanel);

        txtTenVaiTro = new JTextField();
        txtMoTa = new JTextField();
        cboTrangThai = new JComboBox<>(new String[]{"Hoạt động", "Ngừng hoạt động"});
        Theme.styleONhap(txtTenVaiTro);
        Theme.styleONhap(txtMoTa);
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Tên vai trò:"));
        formPanel.add(txtTenVaiTro);
        formPanel.add(Theme.taoNhan("Mô tả:"));
        formPanel.add(txtMoTa);
        formPanel.add(Theme.taoNhan("Trạng thái:"));
        formPanel.add(cboTrangThai);

        khuVuc.add(formPanel, BorderLayout.NORTH);

        JPanel khuVucQuyen = new JPanel(new BorderLayout(0, 8));
        Theme.trongSuot(khuVucQuyen);
        khuVucQuyen.add(Theme.taoNhanDam("QUYỀN HẠN"), BorderLayout.NORTH);

        tabQuyen = new JTabbedPane();
        khuVucQuyen.add(tabQuyen, BorderLayout.CENTER);

        JPanel duoiQuyen = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        Theme.trongSuot(duoiQuyen);
        btnLuuQuyen = new JButton("Lưu quyền");
        Theme.styleNutChinh(btnLuuQuyen);
        duoiQuyen.add(btnLuuQuyen);
        khuVucQuyen.add(duoiQuyen, BorderLayout.SOUTH);

        khuVuc.add(khuVucQuyen, BorderLayout.CENTER);

        return khuVuc;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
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

    public JTextField getTxtTenVaiTro() {
        return txtTenVaiTro;
    }

    public JTextField getTxtMoTa() {
        return txtMoTa;
    }

    public JComboBox<String> getCboTrangThai() {
        return cboTrangThai;
    }

    public JTabbedPane getTabQuyen() {
        return tabQuyen;
    }

    public JButton getBtnLuuQuyen() {
        return btnLuuQuyen;
    }
}
