package com.qlcafe.view.table;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BanCafePanel extends JPanel {

    private JTextField txtMaBan, txtTenBan, txtKhuVuc, txtSucChua;
    private JComboBox<String> cboTrangThai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;

    public BanCafePanel() {
        initUI();
//        loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ BÀN CAFE");

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        txtMaBan = new JTextField();
        txtTenBan = new JTextField();
        txtKhuVuc = new JTextField();
        txtSucChua = new JTextField();
        Theme.styleONhap(txtMaBan);
        Theme.styleONhap(txtTenBan);
        Theme.styleONhap(txtKhuVuc);
        Theme.styleONhap(txtSucChua);

        cboTrangThai = new JComboBox<>(new String[]{
                "Trống", "Đang sử dụng", "Đặt trước"
        });
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Mã bàn:"));
        formPanel.add(txtMaBan);
        formPanel.add(Theme.taoNhan("Tên bàn:"));
        formPanel.add(txtTenBan);

        formPanel.add(Theme.taoNhan("Khu vực:"));
        formPanel.add(txtKhuVuc);
        formPanel.add(Theme.taoNhan("Sức chứa:"));
        formPanel.add(txtSucChua);

        formPanel.add(Theme.taoNhan("Trạng thái:"));
        formPanel.add(cboTrangThai);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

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

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, buttonPanel, topPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(topPanel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {
                "ID", "Mã bàn", "Tên bàn", "Khu vực", "Sức chứa", "Trạng thái"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);

//        btnThem.addActionListener(e -> themBan());
//        btnSua.addActionListener(e -> suaBan());
//        btnXoa.addActionListener(e -> xoaBan());
//        btnLamMoi.addActionListener(e -> lamMoi());
//
//        table.getSelectionModel().addListSelectionListener(e -> {
//            if (!e.getValueIsAdjusting()) {
//                hienThiDongDuocChon();
//            }
//        });
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "B01", "Bàn 1", "Tầng 1", 4, "Trống"});
        tableModel.addRow(new Object[]{2, "B02", "Bàn 2", "Tầng 1", 4, "Đang sử dụng"});
        tableModel.addRow(new Object[]{3, "B03", "Bàn 3", "Tầng 2", 6, "Đặt trước"});
    }

    private void themBan() {
        String maBan = txtMaBan.getText().trim();
        String tenBan = txtTenBan.getText().trim();
        String khuVuc = txtKhuVuc.getText().trim();
        String sucChua = txtSucChua.getText().trim();

        if (maBan.isEmpty() || tenBan.isEmpty() || sucChua.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã bàn, tên bàn và sức chứa!");
            return;
        }

        int id = tableModel.getRowCount() + 1;

        tableModel.addRow(new Object[]{
                id,
                maBan,
                tenBan,
                khuVuc,
                sucChua,
                cboTrangThai.getSelectedItem()
        });

        lamMoi();
    }

    private void suaBan() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bàn cần sửa!");
            return;
        }

        tableModel.setValueAt(txtMaBan.getText().trim(), row, 1);
        tableModel.setValueAt(txtTenBan.getText().trim(), row, 2);
        tableModel.setValueAt(txtKhuVuc.getText().trim(), row, 3);
        tableModel.setValueAt(txtSucChua.getText().trim(), row, 4);
        tableModel.setValueAt(cboTrangThai.getSelectedItem(), row, 5);

        JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
    }

    private void xoaBan() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bàn cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa bàn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            lamMoi();
        }
    }

    private void lamMoi() {
        txtMaBan.setText("");
        txtTenBan.setText("");
        txtKhuVuc.setText("");
        txtSucChua.setText("");
        cboTrangThai.setSelectedIndex(0);
        table.clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = table.getSelectedRow();

        if (row == -1) return;

        txtMaBan.setText(tableModel.getValueAt(row, 1).toString());
        txtTenBan.setText(tableModel.getValueAt(row, 2).toString());
        txtKhuVuc.setText(tableModel.getValueAt(row, 3).toString());
        txtSucChua.setText(tableModel.getValueAt(row, 4).toString());
        cboTrangThai.setSelectedItem(tableModel.getValueAt(row, 5).toString());
    }
    public JTextField getTxtMaBan() { return txtMaBan; }
    public JTextField getTxtTenBan() { return txtTenBan; }
    public JTextField getTxtKhuVuc() { return txtKhuVuc; }
    public JTextField getTxtSucChua() { return txtSucChua; }

    public JComboBox<String> getCboTrangThai() { return cboTrangThai; }

    public JButton getBtnThem() { return btnThem; }
    public JButton getBtnSua() { return btnSua; }
    public JButton getBtnXoa() { return btnXoa; }
    public JButton getBtnLamMoi() { return btnLamMoi; }

    public JTable getTable() { return table; }
    public DefaultTableModel getTableModel() { return tableModel; }
}