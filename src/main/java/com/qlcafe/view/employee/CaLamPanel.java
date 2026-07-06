package com.qlcafe.view.employee;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;

public class CaLamPanel extends JPanel {

    private JComboBox<String> cboNhanVien;
    private JComboBox<String> cboCaLam;
    private JSpinner spnNgayLam;
    private JTextField txtGhiChu;
    private JButton btnPhanCa;
    private JButton btnXoa;
    private JButton btnLamMoi;
    private JTable table;
    private DefaultTableModel tableModel;
    private JPanel formPanel;
    private JLabel lblTitle;

    public CaLamPanel() {
        initUI();
    }

    /**
     * Bố cục: khối tiêu đề + form phân ca + nút hành động (chiều cao cố định) nằm ở
     * NORTH, bảng phân ca nằm ở CENTER để co giãn chiếm phần không gian còn lại -
     * tránh tình trạng form bị kéo giãn còn bảng bị dồn nhỏ/che khuất như trước.
     */
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        add(taoKhuVucTieuDeVaForm(), BorderLayout.NORTH);

        String[] columns = {"ID", "Nhân viên", "Ca làm", "Ngày làm", "Ghi chú"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Tiêu đề + form (Nhân viên/Ca làm/Ngày làm/Ghi chú) xếp theo 4 hàng x 2 cột
     * (thay vì 2 hàng x 4 cột trước đây) để mỗi combo/ô nhập có đủ chiều rộng,
     * không bị cắt chữ ("Ca Chiều (12:00 - 18:00)", "3 - Nguyễn Văn An"...).
     */
    private JPanel taoKhuVucTieuDeVaForm() {
        JPanel khuVuc = new JPanel(new BorderLayout(0, 14));
        Theme.trongSuot(khuVuc);

        lblTitle = Theme.taoTieuDeTrang("CA LÀM VIỆC");
        khuVuc.add(lblTitle, BorderLayout.NORTH);

        formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        Theme.trongSuot(formPanel);

        cboNhanVien = new JComboBox<>();
        cboCaLam = new JComboBox<>();
        Theme.styleComboBox(cboNhanVien);
        Theme.styleComboBox(cboCaLam);

        spnNgayLam = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnNgayLam.setEditor(new JSpinner.DateEditor(spnNgayLam, "yyyy-MM-dd"));
        Theme.styleSpinner(spnNgayLam);

        txtGhiChu = new JTextField();
        Theme.styleONhap(txtGhiChu);

        formPanel.add(Theme.taoNhan("Nhân viên:"));
        formPanel.add(cboNhanVien);
        formPanel.add(Theme.taoNhan("Ca làm:"));
        formPanel.add(cboCaLam);
        formPanel.add(Theme.taoNhan("Ngày làm:"));
        formPanel.add(spnNgayLam);
        formPanel.add(Theme.taoNhan("Ghi chú:"));
        formPanel.add(txtGhiChu);

        khuVuc.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        Theme.trongSuot(buttonPanel);

        btnPhanCa = new JButton("Phân ca");
        btnXoa = new JButton("Xóa ca đã chọn");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnPhanCa);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);

        btnPhanCa.setIcon(IconHelper.icon("add"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));
        buttonPanel.add(btnPhanCa);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        khuVuc.add(buttonPanel, BorderLayout.SOUTH);

        return khuVuc;
    }

    /** Ẩn phần xếp ca (chỉ Admin mới được xếp), nhân viên chỉ xem bảng ca của mình. */
    public void setCheDoChiXem(boolean chiXem) {
        formPanel.setVisible(!chiXem);
        btnPhanCa.setVisible(!chiXem);
        btnXoa.setVisible(!chiXem);
        if (chiXem) {
            lblTitle.setText("CA LÀM CỦA TÔI");
        }
    }

    public JComboBox<String> getCboNhanVien() {
        return cboNhanVien;
    }

    public JComboBox<String> getCboCaLam() {
        return cboCaLam;
    }

    public JSpinner getSpnNgayLam() {
        return spnNgayLam;
    }

    public JTextField getTxtGhiChu() {
        return txtGhiChu;
    }

    public JButton getBtnPhanCa() {
        return btnPhanCa;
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
