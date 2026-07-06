package com.qlcafe.view.menu;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LoaiDoUongPanel extends JPanel {

    private JTextField txtTenLoai;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtTimKiem;
    private JButton btnTim;
    public LoaiDoUongPanel() {
        initUI();
        // loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ LOẠI ĐỒ UỐNG");

        JPanel formPanel = new JPanel(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        inputPanel.add(Theme.taoNhan("Tên loại:"));
        txtTenLoai = new JTextField();
        Theme.styleONhap(txtTenLoai);
        inputPanel.add(txtTenLoai);

        inputPanel.add(Theme.taoNhan("Tìm kiếm:"));
        txtTimKiem = new JTextField();
        Theme.styleONhap(txtTimKiem);
        inputPanel.add(txtTimKiem);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        btnTim = new JButton("Tìm");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);
        Theme.styleNutPhu(btnTim);

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));
        btnTim.setIcon(IconHelper.icon("search"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);
        buttonPanel.add(btnTim);

        formPanel.add(inputPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, inputPanel, buttonPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(formPanel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {"ID", "Tên loại"};

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "Cà phê"});
        tableModel.addRow(new Object[]{2, "Trà sữa"});
        tableModel.addRow(new Object[]{3, "Nước ép"});
        tableModel.addRow(new Object[]{4, "Sinh tố"});
    }

    private void themLoai() {
        String tenLoai = txtTenLoai.getText().trim();

        if (tenLoai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên loại!");
            return;
        }

        int id = tableModel.getRowCount() + 1;
        tableModel.addRow(new Object[]{id, tenLoai});
        lamMoi();
    }

    private void suaLoai() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn loại cần sửa!");
            return;
        }

        String tenLoai = txtTenLoai.getText().trim();

        if (tenLoai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên loại không được rỗng!");
            return;
        }

        tableModel.setValueAt(tenLoai, row, 1);
        JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
    }

    private void xoaLoai() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn loại cần xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa loại này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            lamMoi();
        }
    }

    private void lamMoi() {
        txtTenLoai.setText("");
        table.clearSelection();
    }

    private void hienThiDongDuocChon() {
        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        txtTenLoai.setText(tableModel.getValueAt(row, 1).toString());
    }
public JTextField getTxtTenLoai() {
    return txtTenLoai;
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

public JTable getTable() {
    return table;
}

public DefaultTableModel getTableModel() {
    return tableModel;
}
    public JTextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public JButton getBtnTim() {
        return btnTim;
    }
}