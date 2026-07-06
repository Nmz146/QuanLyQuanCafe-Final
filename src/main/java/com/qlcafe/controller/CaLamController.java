package com.qlcafe.controller;

import com.qlcafe.dao.CaLamDAO;
import com.qlcafe.dao.NhanVienDAO;
import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.dao.PhanCaDAO;
import com.qlcafe.model.CaLam;
import com.qlcafe.model.NhanVien;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.model.PhanCa;
import com.qlcafe.util.Session;
import com.qlcafe.view.employee.CaLamPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CaLamController {

    private final CaLamPanel view;
    private final CaLamDAO caLamDAO = new CaLamDAO();
    private final NhanVienDAO nhanVienDAO = new NhanVienDAO();
    private final PhanCaDAO phanCaDAO = new PhanCaDAO();
    private final NhatKyHoatDongDAO nhatKyDAO = new NhatKyHoatDongDAO();

    private final List<NhanVien> danhSachNhanVien = new ArrayList<>();
    private final List<CaLam> danhSachCaLam = new ArrayList<>();
    private List<PhanCa> danhSachPhanCaDangHienThi = new ArrayList<>();

    private final boolean laAdmin;

    public CaLamController(CaLamPanel view) {
        this.view = view;
        this.laAdmin = Session.laAdmin();

        view.setCheDoChiXem(!(Session.hasPermission("PHAN_CA_THEM") || Session.hasPermission("PHAN_CA_SUA") || Session.hasPermission("PHAN_CA_XOA")));
        view.getBtnPhanCa().setEnabled(Session.hasPermission("PHAN_CA_THEM"));
        view.getBtnXoa().setEnabled(Session.hasPermission("PHAN_CA_XOA"));

        initEvents();

        if (laAdmin) {
            loadNhanVien();
            loadCaLam();
        }

        loadBangPhanCa();
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("phan_ca");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    private void initEvents() {
        view.getBtnPhanCa().addActionListener(e -> phanCa());
        view.getBtnXoa().addActionListener(e -> xoaPhanCaDaChon());
        view.getBtnLamMoi().addActionListener(e -> loadBangPhanCa());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadNhanVien() {
        view.getCboNhanVien().removeAllItems();
        danhSachNhanVien.clear();

        for (NhanVien nv : nhanVienDAO.getAll()) {
            danhSachNhanVien.add(nv);
            view.getCboNhanVien().addItem(nv.getNhanVienId() + " - " + nv.getHoTen());
        }
    }

    private void loadCaLam() {
        view.getCboCaLam().removeAllItems();
        danhSachCaLam.clear();

        for (CaLam ca : caLamDAO.getAll()) {
            danhSachCaLam.add(ca);
            view.getCboCaLam().addItem(ca.toString());
        }
    }

    private void loadBangPhanCa() {
        if (laAdmin) {
            danhSachPhanCaDangHienThi = phanCaDAO.getAll();
        } else {
            danhSachPhanCaDangHienThi = phanCaDAO.getTheoNhanVien(Session.getNhanVienId());
        }

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        for (PhanCa pc : danhSachPhanCaDangHienThi) {
            model.addRow(new Object[]{
                    pc.getPhanCaId(),
                    pc.getTenNhanVien(),
                    pc.getTenCa(),
                    pc.getNgayLam(),
                    pc.getGhiChu()
            });
        }
    }

    private void phanCa() {
        int viTriNv = view.getCboNhanVien().getSelectedIndex();
        int viTriCa = view.getCboCaLam().getSelectedIndex();

        if (viTriNv < 0 || viTriNv >= danhSachNhanVien.size()) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên!");
            return;
        }

        if (viTriCa < 0 || viTriCa >= danhSachCaLam.size()) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn ca làm!");
            return;
        }

        LocalDate ngayLam = layNgayTuSpinner();

        int nhanVienId = danhSachNhanVien.get(viTriNv).getNhanVienId();
        int caLamId = danhSachCaLam.get(viTriCa).getCaLamId();
        String ghiChu = view.getTxtGhiChu().getText().trim();

        boolean ok = phanCaDAO.insert(nhanVienId, caLamId, ngayLam, ghiChu);

        if (ok) {
            ghiNhatKy("Phân ca", 0, "Phân ca nhân viên ID " + nhanVienId + " - ca ID " + caLamId + " ngày " + ngayLam);
            JOptionPane.showMessageDialog(view, "Phân ca thành công!");
            view.getTxtGhiChu().setText("");
            loadBangPhanCa();
        } else {
            JOptionPane.showMessageDialog(view, "Phân ca thất bại!");
        }
    }

    private void xoaPhanCaDaChon() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn 1 dòng để xóa!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Xác nhận xóa ca làm này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int phanCaId = (int) view.getTableModel().getValueAt(row, 0);

        if (phanCaDAO.delete(phanCaId)) {
            ghiNhatKy("Xóa phân ca", phanCaId, "Xóa phân ca ID " + phanCaId);
            loadBangPhanCa();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại!");
        }
    }

    /** Khi chọn 1 dòng trong bảng, nạp lại đúng nhân viên/ca làm/ngày làm/ghi chú vào form. */
    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();

        if (row < 0 || row >= danhSachPhanCaDangHienThi.size()) {
            return;
        }

        PhanCa pc = danhSachPhanCaDangHienThi.get(row);

        for (int i = 0; i < danhSachNhanVien.size(); i++) {
            if (danhSachNhanVien.get(i).getNhanVienId() == pc.getNhanVienId()) {
                view.getCboNhanVien().setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < danhSachCaLam.size(); i++) {
            if (danhSachCaLam.get(i).getCaLamId() == pc.getCaLamId()) {
                view.getCboCaLam().setSelectedIndex(i);
                break;
            }
        }

        datNgayVaoSpinner(pc.getNgayLam());
        view.getTxtGhiChu().setText(pc.getGhiChu() != null ? pc.getGhiChu() : "");
    }

    /** Đọc giá trị JSpinner (java.util.Date) và convert đúng sang LocalDate. */
    private LocalDate layNgayTuSpinner() {
        Object value = view.getSpnNgayLam().getValue();
        Date ngay = (value instanceof Date) ? (Date) value : new Date();
        return ngay.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /** Convert LocalDate ngược lại sang java.util.Date để gán vào JSpinner. */
    private void datNgayVaoSpinner(LocalDate ngayLam) {
        if (ngayLam == null) {
            return;
        }
        view.getSpnNgayLam().setValue(Date.from(ngayLam.atStartOfDay(ZoneId.systemDefault()).toInstant()));
    }
}
