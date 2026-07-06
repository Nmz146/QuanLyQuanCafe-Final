package com.qlcafe.controller;

import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.dao.QuyenDAO;
import com.qlcafe.dao.VaiTroDAO;
import com.qlcafe.dao.VaiTroQuyenDAO;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.model.Quyen;
import com.qlcafe.model.VaiTro;
import com.qlcafe.util.Session;
import com.qlcafe.util.Theme;
import com.qlcafe.view.account.VaiTroPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class VaiTroController {

    private final VaiTroPanel view;
    private final VaiTroDAO dao;
    private final QuyenDAO quyenDAO;
    private final VaiTroQuyenDAO vaiTroQuyenDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    /** Checkbox tương ứng từng quyen_id, dựng động 1 lần từ danh mục quyền trong DB. */
    private final Map<Integer, JCheckBox> checkboxTheoQuyenId = new LinkedHashMap<>();
    /** Checkbox theo từng nhóm (tên tab) - dùng cho Chọn tất cả nhóm/Bỏ chọn nhóm. */
    private final Map<String, List<JCheckBox>> checkboxTheoNhom = new LinkedHashMap<>();

    public VaiTroController(VaiTroPanel view) {
        this.view = view;
        this.dao = new VaiTroDAO();
        this.quyenDAO = new QuyenDAO();
        this.vaiTroQuyenDAO = new VaiTroQuyenDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

        xayDungGiaoDienQuyen();
        initEvents();
        apDungPhanQuyen();
        loadData();
    }

    /** Disable các nút thao tác mà tài khoản đang đăng nhập không có quyền tương ứng. */
    private void apDungPhanQuyen() {
        view.getBtnThem().setEnabled(Session.hasPermission("VAI_TRO_THEM"));
        view.getBtnSua().setEnabled(Session.hasPermission("VAI_TRO_SUA"));
        view.getBtnXoa().setEnabled(Session.hasPermission("VAI_TRO_XOA"));
        view.getBtnLuuQuyen().setEnabled(Session.hasPermission("VAI_TRO_CAP_QUYEN"));
        view.getBtnChonTatCa().setEnabled(Session.hasPermission("VAI_TRO_CAP_QUYEN"));
        view.getBtnBoChonTatCa().setEnabled(Session.hasPermission("VAI_TRO_CAP_QUYEN"));
        view.getBtnSaoChepQuyen().setEnabled(Session.hasPermission("VAI_TRO_SAO_CHEP_QUYEN"));
    }

    private void ghiNhatKy(String hanhDong, int doiTuongId, String noiDung) {
        NhatKyHoatDong log = new NhatKyHoatDong();
        log.setTaiKhoanId(Session.getTaiKhoanId());
        log.setHanhDong(hanhDong);
        log.setDoiTuong("vai_tro");
        log.setDoiTuongId(doiTuongId);
        log.setNoiDung(noiDung);
        nhatKyDAO.insert(log);
    }

    /** Dựng các tab checkbox theo nhóm quyền - dữ liệu lấy từ bảng quyen trong DB, không hardcode. */
    private void xayDungGiaoDienQuyen() {
        Map<String, List<Quyen>> quyenTheoNhom = new LinkedHashMap<>();

        for (Quyen q : quyenDAO.getAll()) {
            quyenTheoNhom.computeIfAbsent(q.getNhomQuyen(), k -> new ArrayList<>()).add(q);
        }

        view.getTabQuyen().removeAll();
        checkboxTheoQuyenId.clear();
        checkboxTheoNhom.clear();

        for (Map.Entry<String, List<Quyen>> nhom : quyenTheoNhom.entrySet()) {
            JPanel panelNhom = new JPanel();
            panelNhom.setLayout(new BoxLayout(panelNhom, BoxLayout.Y_AXIS));
            panelNhom.setBorder(new EmptyBorder(12, 14, 12, 14));
            panelNhom.setBackground(Color.WHITE);

            List<JCheckBox> checkboxCuaNhomNay = new ArrayList<>();

            for (Quyen q : nhom.getValue()) {
                JCheckBox cb = new JCheckBox(q.getTenQuyen());
                cb.setOpaque(false);
                cb.setFont(Theme.FONT_THUONG);
                cb.setForeground(Theme.CHU_CHINH);
                cb.setAlignmentX(Component.LEFT_ALIGNMENT);
                cb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                checkboxTheoQuyenId.put(q.getQuyenId(), cb);
                checkboxCuaNhomNay.add(cb);
                panelNhom.add(cb);
                panelNhom.add(Box.createRigidArea(new Dimension(0, 4)));
            }

            checkboxTheoNhom.put(nhom.getKey(), checkboxCuaNhomNay);

            JScrollPane scrollPane = new JScrollPane(panelNhom);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);

            view.getTabQuyen().addTab(nhom.getKey(), scrollPane);
        }
    }

    private void initEvents() {
        view.getBtnThem().addActionListener(e -> themVaiTro());
        view.getBtnSua().addActionListener(e -> suaVaiTro());
        view.getBtnXoa().addActionListener(e -> xoaVaiTro());
        view.getBtnLamMoi().addActionListener(e -> {
            lamMoi();
            loadData();
        });
        view.getBtnTim().addActionListener(e -> timKiem());
        view.getBtnLuuQuyen().addActionListener(e -> luuQuyen());
        view.getBtnChonTatCa().addActionListener(e -> chonTatCaNhomDangMo(true));
        view.getBtnBoChonTatCa().addActionListener(e -> chonTatCaNhomDangMo(false));
        view.getBtnSaoChepQuyen().addActionListener(e -> saoChepQuyen());

        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiDongDuocChon();
            }
        });
    }

    private void loadData() {
        hienThiDanhSach(dao.getAll());
        loadDanhSachVaiTroSaoChep();
    }

    private void hienThiDanhSach(List<VaiTro> danhSach) {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        for (VaiTro vt : danhSach) {
            model.addRow(new Object[]{
                    vt.getVaiTroId(),
                    vt.getTenVaiTro(),
                    vt.getMoTa(),
                    hienThiTrangThai(vt.getTrangThai())
            });
        }
    }

    private void themVaiTro() {
        String tenVaiTro = view.getTxtTenVaiTro().getText().trim();
        String moTa = view.getTxtMoTa().getText().trim();

        if (tenVaiTro.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên vai trò!");
            return;
        }

        if (dao.existsTenVaiTro(tenVaiTro)) {
            JOptionPane.showMessageDialog(view, "Tên vai trò đã tồn tại!");
            return;
        }

        VaiTro vt = new VaiTro();
        vt.setTenVaiTro(tenVaiTro);
        vt.setMoTa(moTa);
        vt.setTrangThai(chuyenTrangThaiSangDB(view.getCboTrangThai().getSelectedItem().toString()));

        boolean result = dao.insert(vt);

        if (result) {
            ghiNhatKy("Thêm vai trò", 0, "Thêm vai trò " + tenVaiTro);
            JOptionPane.showMessageDialog(view,
                    "Thêm vai trò thành công!\nHãy chọn vai trò vừa tạo trong danh sách để gán quyền hạn.");
            loadData();
            chonDongTheoTen(tenVaiTro);
        } else {
            JOptionPane.showMessageDialog(view, "Thêm vai trò thất bại!");
        }
    }

    private void suaVaiTro() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò cần sửa!");
            return;
        }

        String tenVaiTro = view.getTxtTenVaiTro().getText().trim();
        String moTa = view.getTxtMoTa().getText().trim();

        if (tenVaiTro.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập tên vai trò!");
            return;
        }

        int vaiTroId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.existsTenVaiTroKhacId(tenVaiTro, vaiTroId)) {
            JOptionPane.showMessageDialog(view, "Tên vai trò đã tồn tại!");
            return;
        }

        VaiTro vt = new VaiTro();
        vt.setVaiTroId(vaiTroId);
        vt.setTenVaiTro(tenVaiTro);
        vt.setMoTa(moTa);
        vt.setTrangThai(chuyenTrangThaiSangDB(view.getCboTrangThai().getSelectedItem().toString()));

        boolean result = dao.update(vt);

        if (result) {
            ghiNhatKy("Cập nhật vai trò", vaiTroId, "Cập nhật vai trò " + tenVaiTro);
            JOptionPane.showMessageDialog(view, "Cập nhật vai trò thành công!");
            loadData();
            chonDongTheoTen(tenVaiTro);
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật vai trò thất bại!");
        }
    }

    private void xoaVaiTro() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò cần xóa!");
            return;
        }

        int vaiTroId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        if (dao.isUsedByTaiKhoan(vaiTroId)) {
            JOptionPane.showMessageDialog(
                    view,
                    "Không thể xóa! Vai trò này đang được gán cho ít nhất 1 tài khoản."
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa vai trò này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean result = dao.delete(vaiTroId);

        if (result) {
            ghiNhatKy("Xóa vai trò", vaiTroId, "Xóa vai trò ID " + vaiTroId);
            JOptionPane.showMessageDialog(view, "Xóa vai trò thành công!");
            loadData();
            lamMoi();
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Xóa thất bại! Có thể vai trò đang được sử dụng."
            );
        }
    }

    private void luuQuyen() {
        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò cần gán quyền!");
            return;
        }

        int vaiTroId = Integer.parseInt(
                view.getTableModel().getValueAt(row, 0).toString()
        );

        List<Integer> quyenIdsDaTick = new ArrayList<>();
        for (Map.Entry<Integer, JCheckBox> entry : checkboxTheoQuyenId.entrySet()) {
            if (entry.getValue().isSelected()) {
                quyenIdsDaTick.add(entry.getKey());
            }
        }

        boolean result = vaiTroQuyenDAO.updatePermissions(vaiTroId, quyenIdsDaTick);

        if (result) {
            ghiNhatKy("Cập nhật quyền hạn", vaiTroId,
                    "Gán " + quyenIdsDaTick.size() + " quyền cho vai trò ID " + vaiTroId);
            JOptionPane.showMessageDialog(view, "Lưu quyền hạn thành công!");
        } else {
            JOptionPane.showMessageDialog(view, "Lưu quyền hạn thất bại!");
        }
    }

    private void timKiem() {
        String keyword = view.getTxtTimKiem().getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }

        List<VaiTro> ketQua = new ArrayList<>();
        for (VaiTro vt : dao.getAll()) {
            if (vt.getTenVaiTro().toLowerCase().contains(keyword)
                    || (vt.getMoTa() != null && vt.getMoTa().toLowerCase().contains(keyword))) {
                ketQua.add(vt);
            }
        }

        hienThiDanhSach(ketQua);
    }

    private void lamMoi() {
        view.getTxtTenVaiTro().setText("");
        view.getTxtMoTa().setText("");
        view.getTxtTimKiem().setText("");
        view.getCboTrangThai().setSelectedIndex(0);
        view.getTable().clearSelection();

        for (JCheckBox cb : checkboxTheoQuyenId.values()) {
            cb.setSelected(false);
        }
    }

    private void hienThiDongDuocChon() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) return;

        DefaultTableModel model = view.getTableModel();
        int vaiTroId = Integer.parseInt(model.getValueAt(row, 0).toString());

        view.getTxtTenVaiTro().setText(model.getValueAt(row, 1).toString());
        Object moTa = model.getValueAt(row, 2);
        view.getTxtMoTa().setText(moTa == null ? "" : moTa.toString());
        view.getCboTrangThai().setSelectedItem(model.getValueAt(row, 3).toString());

        Set<Integer> quyenDaGan = new HashSet<>();
        for (Quyen q : quyenDAO.getByVaiTroId(vaiTroId)) {
            quyenDaGan.add(q.getQuyenId());
        }

        for (Map.Entry<Integer, JCheckBox> entry : checkboxTheoQuyenId.entrySet()) {
            entry.getValue().setSelected(quyenDaGan.contains(entry.getKey()));
        }
    }

    /** Tick/bỏ tick toàn bộ checkbox thuộc đúng tab (nhóm quyền) đang mở - không đụng các tab khác. */
    private void chonTatCaNhomDangMo(boolean chon) {
        int viTriTab = view.getTabQuyen().getSelectedIndex();
        if (viTriTab == -1) return;

        String tenNhom = view.getTabQuyen().getTitleAt(viTriTab);
        List<JCheckBox> danhSach = checkboxTheoNhom.get(tenNhom);
        if (danhSach == null) return;

        for (JCheckBox cb : danhSach) {
            cb.setSelected(chon);
        }
    }

    private void loadDanhSachVaiTroSaoChep() {
        view.getCboSaoChepTuVaiTro().removeAllItems();
        for (VaiTro vt : dao.getAll()) {
            view.getCboSaoChepTuVaiTro().addItem(vt.getVaiTroId() + " - " + vt.getTenVaiTro());
        }
    }

    /**
     * Nạp lại checkbox theo đúng quyền của vai trò được chọn ở combo "Sao chép quyền từ".
     * CHỈ cập nhật các checkbox đang hiển thị - phải bấm "Lưu quyền" mới thật sự ghi xuống DB,
     * để admin còn cơ hội xem lại/chỉnh sửa trước khi lưu.
     */
    private void saoChepQuyen() {
        int row = view.getTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò đích (bên trái) cần áp dụng quyền sao chép!");
            return;
        }

        Object selected = view.getCboSaoChepTuVaiTro().getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(view, "Vui lòng chọn vai trò nguồn cần sao chép quyền!");
            return;
        }

        int nguonVaiTroId;
        try {
            nguonVaiTroId = Integer.parseInt(selected.toString().split(" - ")[0]);
        } catch (Exception ex) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Sao chép toàn bộ quyền từ \"" + selected + "\" vào form đang chỉnh sửa?\n"
                        + "(Chưa lưu xuống CSDL - bấm \"Lưu quyền\" sau khi kiểm tra lại.)",
                "Xác nhận sao chép quyền",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        Set<Integer> quyenNguon = new HashSet<>();
        for (Quyen q : quyenDAO.getByVaiTroId(nguonVaiTroId)) {
            quyenNguon.add(q.getQuyenId());
        }

        for (Map.Entry<Integer, JCheckBox> entry : checkboxTheoQuyenId.entrySet()) {
            entry.getValue().setSelected(quyenNguon.contains(entry.getKey()));
        }

        JOptionPane.showMessageDialog(view,
                "Đã sao chép " + quyenNguon.size() + " quyền vào form. Bấm \"Lưu quyền\" để áp dụng.");
    }

    /** Chọn lại đúng dòng vừa thêm/sửa theo tên (tên vai trò là duy nhất) để nạp lại quyền. */
    private void chonDongTheoTen(String tenVaiTro) {
        DefaultTableModel model = view.getTableModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            if (tenVaiTro.equals(model.getValueAt(i, 1))) {
                view.getTable().setRowSelectionInterval(i, i);
                return;
            }
        }
    }

    private String chuyenTrangThaiSangDB(String trangThaiUI) {
        return "Ngừng hoạt động".equals(trangThaiUI) ? "NgungHoatDong" : "HoatDong";
    }

    private String hienThiTrangThai(String trangThaiDB) {
        return "NgungHoatDong".equals(trangThaiDB) ? "Ngừng hoạt động" : "Hoạt động";
    }
}
