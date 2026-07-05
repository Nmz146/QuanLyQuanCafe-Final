package com.qlcafe.view.menu;

import javax.swing.*;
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

        JLabel lblTitle = new JLabel("QUẢN LÝ LOẠI ĐỒ UỐNG", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        formPanel.add(new JLabel("Tên loại:"));
        txtTenLoai = new JTextField(25);
        formPanel.add(txtTenLoai);

        formPanel.add(new JLabel("Tìm kiếm:"));
        txtTimKiem = new JTextField(20);
        formPanel.add(txtTimKiem);

        btnTim = new JButton("Tìm");
        formPanel.add(btnTim);

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");

        formPanel.add(btnThem);
        formPanel.add(btnSua);
        formPanel.add(btnXoa);
        formPanel.add(btnLamMoi);

        add(formPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Tên loại"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.SOUTH);

//        btnThem.addActionListener(e -> themLoai());
//        btnSua.addActionListener(e -> suaLoai());
//        btnXoa.addActionListener(e -> xoaLoai());
//        btnLamMoi.addActionListener(e -> lamMoi());
//
//        table.getSelectionModel().addListSelectionListener(e -> {
//            if (!e.getValueIsAdjusting()) {
//                hienThiDongDuocChon();
//            }
//        });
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