package com.qlcafe.view.bill;

import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ThanhToanPanel extends JPanel {

    private JComboBox<String> cboHoaDon;
    private JTextField txtTienKhachDua;
    private JLabel lblTongTien, lblTienThua;
    private JButton btnTinhTienThua, btnXacNhanThanhToan, btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;

    private double tongTien = 55000;

    public ThanhToanPanel() {
        initUI();
//        loadFakeData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("THANH TOÁN HÓA ĐƠN");
        add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        Theme.trongSuot(topPanel);

        cboHoaDon = new JComboBox<>(new String[]{"HD001 - Bàn 1", "HD002 - Bàn 2"});
        Theme.styleComboBox(cboHoaDon);
        txtTienKhachDua = new JTextField();
        Theme.styleONhap(txtTienKhachDua);

        lblTongTien = Theme.taoNhanDam("Tổng tiền: 55,000 VNĐ");
        lblTienThua = Theme.taoNhanDam("Tiền thừa: 0 VNĐ");

        btnTinhTienThua = new JButton("Tính tiền thừa");
        btnXacNhanThanhToan = new JButton("Xác nhận thanh toán");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutPhu(btnTinhTienThua);
        Theme.styleNutChinh(btnXacNhanThanhToan);
        Theme.styleNutNhat(btnLamMoi);

        topPanel.add(Theme.taoNhan("Chọn hóa đơn:"));
        topPanel.add(cboHoaDon);
        topPanel.add(lblTongTien);
        topPanel.add(new JLabel(""));

        topPanel.add(Theme.taoNhan("Tiền khách đưa:"));
        topPanel.add(txtTienKhachDua);
        topPanel.add(lblTienThua);
        topPanel.add(btnTinhTienThua);

        topPanel.add(btnXacNhanThanhToan);
        topPanel.add(btnLamMoi);

        add(topPanel, BorderLayout.CENTER);

        String[] columns = {"STT", "Tên món", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.SOUTH);

//        btnTinhTienThua.addActionListener(e -> tinhTienThua());
//        btnXacNhanThanhToan.addActionListener(e -> xacNhanThanhToan());
//        btnLamMoi.addActionListener(e -> lamMoi());
    }

    private void loadFakeData() {
        tableModel.addRow(new Object[]{1, "Cà phê sữa", 1, 25000, 25000});
        tableModel.addRow(new Object[]{2, "Trà sữa trân châu", 1, 30000, 30000});
    }

    private void tinhTienThua() {
        String tienKhachDuaText = txtTienKhachDua.getText().trim();

        if (tienKhachDuaText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tiền khách đưa!");
            return;
        }

        try {
            double tienKhachDua = Double.parseDouble(tienKhachDuaText);

            if (tienKhachDua < tongTien) {
                JOptionPane.showMessageDialog(this, "Tiền khách đưa chưa đủ!");
                return;
            }

            double tienThua = tienKhachDua - tongTien;
            lblTienThua.setText("Tiền thừa: " + tienThua + " VNĐ");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Tiền khách đưa phải là số!");
        }
    }

    private void xacNhanThanhToan() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận thanh toán hóa đơn này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Thanh toán thành công!");
            lamMoi();
        }
    }

    private void lamMoi() {
        txtTienKhachDua.setText("");
        lblTienThua.setText("Tiền thừa: 0 VNĐ");
    }
    public JComboBox<String> getCboHoaDon() {
    return cboHoaDon;
}

public JTextField getTxtTienKhachDua() {
        return txtTienKhachDua;
    }

    public JLabel getLblTongTien() {
        return lblTongTien;
    }

    public JLabel getLblTienThua() {
        return lblTienThua;
    }

    public JButton getBtnTinhTienThua() {
        return btnTinhTienThua;
    }

    public JButton getBtnXacNhanThanhToan() {
        return btnXacNhanThanhToan;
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
}