package com.qlcafe.view.employee;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;

/** Quản lý danh mục ca làm (Ca Sáng/Chiều/Tối...) - khác với CaLamPanel (dùng để phân ca cho nhân viên). */
public class CaLamDanhMucPanel extends JPanel {

    private JTextField txtTenCa;
    private JSpinner spnGioBatDau;
    private JSpinner spnGioKetThuc;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private JTable table;
    private DefaultTableModel tableModel;

    public CaLamDanhMucPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("DANH MỤC CA LÀM VIỆC");
        add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        Theme.trongSuot(formPanel);

        txtTenCa = new JTextField();
        Theme.styleONhap(txtTenCa);

        spnGioBatDau = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE));
        spnGioBatDau.setEditor(new JSpinner.DateEditor(spnGioBatDau, "HH:mm"));
        Theme.styleSpinner(spnGioBatDau);

        spnGioKetThuc = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE));
        spnGioKetThuc.setEditor(new JSpinner.DateEditor(spnGioKetThuc, "HH:mm"));
        Theme.styleSpinner(spnGioKetThuc);

        formPanel.add(Theme.taoNhan("Tên ca"));
        formPanel.add(txtTenCa);

        formPanel.add(Theme.taoNhan("Giờ bắt đầu"));
        formPanel.add(spnGioBatDau);

        formPanel.add(Theme.taoNhan("Giờ kết thúc"));
        formPanel.add(spnGioKetThuc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        Theme.trongSuot(buttonPanel);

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

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(centerPanel);

        add(centerPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Tên ca", "Giờ bắt đầu", "Giờ kết thúc"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(0, 300));
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.SOUTH);
    }

    public JTextField getTxtTenCa() {
        return txtTenCa;
    }

    public JSpinner getSpnGioBatDau() {
        return spnGioBatDau;
    }

    public JSpinner getSpnGioKetThuc() {
        return spnGioKetThuc;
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
}
