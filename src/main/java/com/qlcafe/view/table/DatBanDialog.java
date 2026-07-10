package com.qlcafe.view.table;

import com.qlcafe.model.BanCafe;
import com.qlcafe.model.DatBan;
import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

// Validate xong mới đóng dialog (daXacNhan=true) để controller đọc getKetQua() và ghi DB
public class DatBanDialog extends JDialog {

    private JTextField txtTenKhach;
    private JTextField txtSoDienThoai;
    private JSpinner spnSoNguoi;
    private JSpinner spnNgayHen;
    private JSpinner spnGioHen;
    private JTextArea txtGhiChu;

    private boolean daXacNhan = false;
    private DatBan ketQua;

    public DatBanDialog(Window owner, BanCafe ban) {
        super(owner, "Đặt bàn trước - " + ban.getTenBan(), ModalityType.APPLICATION_MODAL);
        initUI();
        setSize(460, 540);
        setLocationRelativeTo(owner);
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(0, 14));
        root.setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(root);
        root.add(Theme.taoTieuDeTrang("ĐẶT BÀN TRƯỚC"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 12));
        Theme.trongSuot(form);

        txtTenKhach = new JTextField();
        Theme.styleONhap(txtTenKhach);

        txtSoDienThoai = new JTextField();
        Theme.styleONhap(txtSoDienThoai);

        spnSoNguoi = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
        Theme.styleSpinner(spnSoNguoi);

        spnNgayHen = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnNgayHen.setEditor(new JSpinner.DateEditor(spnNgayHen, "yyyy-MM-dd"));
        Theme.styleSpinner(spnNgayHen);

        spnGioHen = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE));
        spnGioHen.setEditor(new JSpinner.DateEditor(spnGioHen, "HH:mm"));
        Theme.styleSpinner(spnGioHen);

        txtGhiChu = new JTextArea(3, 18);
        txtGhiChu.setLineWrap(true);
        txtGhiChu.setWrapStyleWord(true);
        txtGhiChu.setFont(Theme.FONT_THUONG);
        txtGhiChu.setBorder(new EmptyBorder(8, 10, 8, 10));
        JScrollPane scrollGhiChu = new JScrollPane(txtGhiChu);
        scrollGhiChu.setBorder(BorderFactory.createLineBorder(Theme.VIEN, 1, true));

        form.add(Theme.taoNhan("Tên khách:"));
        form.add(txtTenKhach);
        form.add(Theme.taoNhan("Số điện thoại:"));
        form.add(txtSoDienThoai);
        form.add(Theme.taoNhan("Số người:"));
        form.add(spnSoNguoi);
        form.add(Theme.taoNhan("Ngày hẹn:"));
        form.add(spnNgayHen);
        form.add(Theme.taoNhan("Giờ hẹn:"));
        form.add(spnGioHen);
        form.add(Theme.taoNhan("Ghi chú:"));
        form.add(scrollGhiChu);

        root.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        Theme.trongSuot(buttons);

        JButton btnHuy = new JButton("Hủy");
        Theme.styleNutNhat(btnHuy);
        btnHuy.addActionListener(e -> dispose());

        JButton btnLuu = new JButton("Lưu");
        Theme.styleNutChinh(btnLuu);
        btnLuu.setIcon(IconHelper.icon("add"));
        btnLuu.addActionListener(e -> xuLyLuu());

        buttons.add(btnHuy);
        buttons.add(btnLuu);
        root.add(buttons, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void xuLyLuu() {
        String tenKhach = txtTenKhach.getText().trim();
        String soDienThoai = txtSoDienThoai.getText().trim();

        if (tenKhach.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách.",
                    "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (soDienThoai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại.",
                    "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LocalDate ngay = ((Date) spnNgayHen.getValue()).toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();
        LocalTime gio = ((Date) spnGioHen.getValue()).toInstant()
                .atZone(ZoneId.systemDefault()).toLocalTime();
        LocalDateTime thoiGianDat = LocalDateTime.of(ngay, gio.withSecond(0).withNano(0));

        if (!thoiGianDat.isAfter(LocalDateTime.now())) {
            JOptionPane.showMessageDialog(this, "Thời gian hẹn phải lớn hơn thời gian hiện tại.",
                    "Thời gian không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DatBan datBan = new DatBan();
        datBan.setTenKhach(tenKhach);
        datBan.setSoDienThoai(soDienThoai);
        datBan.setSoNguoi((Integer) spnSoNguoi.getValue());
        datBan.setThoiGianDat(thoiGianDat);
        datBan.setGhiChu(txtGhiChu.getText().trim());
        datBan.setTrangThai("DangCho");

        this.ketQua = datBan;
        this.daXacNhan = true;
        dispose();
    }

    public boolean isDaXacNhan() {
        return daXacNhan;
    }

    public DatBan getKetQua() {
        return ketQua;
    }
}
