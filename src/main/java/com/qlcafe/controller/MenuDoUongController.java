package com.qlcafe.controller;

import com.qlcafe.dao.DoUongDAO;
import com.qlcafe.dao.LoaiDoUongDAO;
import com.qlcafe.model.DoUong;
import com.qlcafe.model.LoaiDoUong;
import com.qlcafe.util.DoUongDataBus;
import com.qlcafe.view.menu.MenuDoUongPanel;

import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Nạp dữ liệu Menu đồ uống (chỉ xem) từ DB, tự nạp lại khi Quản lý đồ uống/loại đồ
// uống có thay đổi (qua DoUongDataBus), chỉ vẽ lại khi dữ liệu thực sự đổi
public class MenuDoUongController {

    private final MenuDoUongPanel view;
    private final DoUongDAO doUongDAO;
    private final LoaiDoUongDAO loaiDoUongDAO;
    private final Runnable lamMoiKhiCoThayDoi = this::loadData;
    private String dauVetDuLieuTruoc;

    public MenuDoUongController(MenuDoUongPanel view) {
        this.view = view;
        this.doUongDAO = new DoUongDAO();
        this.loaiDoUongDAO = new LoaiDoUongDAO();

        view.getBtnReset().addActionListener(e -> reset());

        DoUongDataBus.dangKy(lamMoiKhiCoThayDoi);
        view.addAncestorListener(new AncestorListener() {
            @Override
            public void ancestorAdded(AncestorEvent event) {
            }

            @Override
            public void ancestorRemoved(AncestorEvent event) {
                // Rời màn hình thì hủy đăng ký, tránh rò rỉ và nạp dữ liệu thừa
                DoUongDataBus.huyDangKy(lamMoiKhiCoThayDoi);
            }

            @Override
            public void ancestorMoved(AncestorEvent event) {
            }
        });

        loadData();
    }

    /** Nạp dữ liệu mới nhất; chỉ vẽ lại giao diện nếu nội dung thực sự thay đổi. */
    private void loadData() {
        Map<LoaiDoUong, List<DoUong>> duLieu = napDuLieuTuDB();

        String dauVetMoi = taoDauVet(duLieu);
        if (dauVetMoi.equals(dauVetDuLieuTruoc)) {
            return;
        }
        dauVetDuLieuTruoc = dauVetMoi;
        view.hienThiMenu(duLieu);
    }

    /** Nút Reset: luôn nạp lại toàn bộ từ DB, luôn vẽ lại, rồi cuộn mọi thứ về đầu. */
    private void reset() {
        dauVetDuLieuTruoc = null;
        loadData();
        view.cuonVeDau();
    }

    private Map<LoaiDoUong, List<DoUong>> napDuLieuTuDB() {
        List<LoaiDoUong> danhSachLoai = loaiDoUongDAO.getAll();
        List<DoUong> danhSachDangBan = doUongDAO.getDangBan();

        Map<LoaiDoUong, List<DoUong>> duLieu = new LinkedHashMap<>();

        for (LoaiDoUong loai : danhSachLoai) {
            List<DoUong> monTheoLoai = new ArrayList<>();
            for (DoUong du : danhSachDangBan) {
                if (du.getLoaiId() == loai.getLoaiId()) {
                    monTheoLoai.add(du);
                }
            }
            if (!monTheoLoai.isEmpty()) {
                duLieu.put(loai, monTheoLoai);
            }
        }

        return duLieu;
    }

    /** Chuỗi đại diện nội dung menu hiện tại - dùng để biết dữ liệu có thực sự đổi hay không. */
    private String taoDauVet(Map<LoaiDoUong, List<DoUong>> duLieu) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<LoaiDoUong, List<DoUong>> entry : duLieu.entrySet()) {
            LoaiDoUong loai = entry.getKey();
            sb.append(loai.getLoaiId()).append(':').append(loai.getTenLoai()).append('|');
            for (DoUong du : entry.getValue()) {
                sb.append(du.getDoUongId()).append(',')
                        .append(du.getTenMon()).append(',')
                        .append(du.getDonGia()).append(',')
                        .append(du.getHinhAnh()).append(';');
            }
            sb.append('#');
        }
        return sb.toString();
    }
}
