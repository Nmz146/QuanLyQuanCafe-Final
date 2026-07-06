package com.qlcafe.view.pos;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class POSPanel extends JPanel {

    private JComboBox<String> cboBan, cboDoUong;
    private JTextField txtSoLuong;
    private JLabel lblTongTien, lblBanDangChon;
    private JButton btnThemMon, btnXoaMon, btnThanhToan, btnLamMoi;
    private JTable table;

    private DefaultTableModel tableModel;

    public POSPanel() {
        initUI();
    }
    /**
     * Bố cục: khối tiêu đề/hóa đơn/form chọn món (chiều cao cố định) nằm ở NORTH,
     * bảng chi tiết hóa đơn nằm ở CENTER để nó chiếm phần không gian còn lại và
     * co giãn đúng, thanh tổng tiền + hành động nằm ở SOUTH (chiều cao cố định).
     * Bố cục cũ đặt form ở CENTER (được co giãn chiếm hết chỗ trống) và cả bảng
     * lẫn nút bấm bị dồn vào SOUTH (chỉ được đúng bằng preferred size, rất nhỏ khi
     * bảng đang rỗng) khiến bảng gần như biến mất / đè lên các thành phần khác.
     */
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        add(taoKhuVucTieuDe(), BorderLayout.NORTH);

        String[] columns = {"STT", "Tên món", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);

        add(taoKhuVucHanhDong(), BorderLayout.SOUTH);
    }

    /** Tiêu đề màn hình + nhãn hóa đơn/bàn đang chọn + form chọn món/số lượng/nút thêm. */
    private JPanel taoKhuVucTieuDe() {
        JPanel khuVuc = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(khuVuc);

        JLabel lblTitle = Theme.taoTieuDeTrang("BÁN HÀNG / POS");
        khuVuc.add(lblTitle, BorderLayout.NORTH);

        JPanel thongTinVaForm = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(thongTinVaForm);

        lblBanDangChon = Theme.taoNhanDam("Hóa đơn: ");
        thongTinVaForm.add(lblBanDangChon, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        Theme.trongSuot(formPanel);

        cboBan = new JComboBox<>();
        cboDoUong = new JComboBox<>();
        Theme.styleComboBox(cboBan);
        Theme.styleComboBox(cboDoUong);

        txtSoLuong = new JTextField();
        Theme.styleONhap(txtSoLuong);
        btnThemMon = new JButton("Thêm vào hóa đơn");
        Theme.styleNutChinh(btnThemMon);
        btnThemMon.setIcon(IconHelper.icon("add"));

        formPanel.add(Theme.taoNhan("Chọn bàn:"));
        formPanel.add(cboBan);
        formPanel.add(Theme.taoNhan("Chọn món:"));
        formPanel.add(cboDoUong);

        formPanel.add(Theme.taoNhan("Số lượng:"));
        formPanel.add(txtSoLuong);
        formPanel.add(new JLabel(""));
        formPanel.add(btnThemMon);

        thongTinVaForm.add(formPanel, BorderLayout.CENTER);
        khuVuc.add(thongTinVaForm, BorderLayout.CENTER);

        return khuVuc;
    }

    /** Tổng tiền + các nút hành động: Xóa món, Làm mới hóa đơn, Thanh toán. */
    private JPanel taoKhuVucHanhDong() {
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        Theme.trongSuot(actionPanel);

        lblTongTien = Theme.taoNhanDam("Tổng tiền: 0 VNĐ");

        btnXoaMon = new JButton("Xóa món");
        btnLamMoi = new JButton("Làm mới hóa đơn");
        btnThanhToan = new JButton("Thanh toán");
        Theme.styleNutNguyHiem(btnXoaMon);
        Theme.styleNutNhat(btnLamMoi);
        Theme.styleNutChinh(btnThanhToan);

        btnXoaMon.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));
        btnThanhToan.setIcon(IconHelper.icon("payment"));

        actionPanel.add(lblTongTien);
        actionPanel.add(btnXoaMon);
        actionPanel.add(btnLamMoi);
        actionPanel.add(btnThanhToan);

        return actionPanel;
    }

    public JComboBox<String> getCboBan() {
    return cboBan;
}

public JComboBox<String> getCboDoUong() {
    return cboDoUong;
}

public JTextField getTxtSoLuong() {
    return txtSoLuong;
}

public JLabel getLblTongTien() {
    return lblTongTien;
}

public JLabel getLblBanDangChon() {
    return lblBanDangChon;
}

public JButton getBtnThemMon() {
    return btnThemMon;
}

public JButton getBtnXoaMon() {
    return btnXoaMon;
}

public JButton getBtnThanhToan() {
    return btnThanhToan;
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