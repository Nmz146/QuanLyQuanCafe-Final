package com.qlcafe.util;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

// Kênh thông báo thay đổi dữ liệu đồ uống/menu cho các màn hình đang mở
public final class DoUongDataBus {

    private static final List<Runnable> nguoiNghe = new CopyOnWriteArrayList<>();

    private DoUongDataBus() {
    }

    public static void dangKy(Runnable nguoiNhan) {
        nguoiNghe.add(nguoiNhan);
    }

    public static void huyDangKy(Runnable nguoiNhan) {
        nguoiNghe.remove(nguoiNhan);
    }

    public static void thongBaoThayDoi() {
        for (Runnable nguoiNhan : nguoiNghe) {
            nguoiNhan.run();
        }
    }
}
