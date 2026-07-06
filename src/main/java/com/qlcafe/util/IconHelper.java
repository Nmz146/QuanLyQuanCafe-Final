package com.qlcafe.util;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * Nạp icon PNG từ classpath (src/main/resources/icons/) và tự resize về kích thước
 * chuẩn (mặc định 20x20) để dùng cho nút menu sidebar và các nút thao tác (Thêm/Sửa/
 * Xóa/Làm mới/Tìm/Thanh toán...). Các file icon gốc có dấu cách trong tên (vd.
 * "activity history.png", "restaurant table.png") đã được đổi thành
 * "activity_history.png"/"restaurant_table.png" khi copy vào resources - gọi
 * IconHelper bằng tên không dấu cách, không đuôi (vd. "activity_history").
 *
 * Nếu thiếu file icon (chưa copy/đặt sai tên), trả về null thay vì ném lỗi - nút vẫn
 * hoạt động bình thường, chỉ không có icon, để không làm sập giao diện.
 */
public final class IconHelper {

    public static final int KICH_THUOC_MAC_DINH = 20;
    public static final int KICH_THUOC_LON = 22;

    private static final Map<String, ImageIcon> CACHE = new HashMap<>();

    private IconHelper() {
    }

    /** Icon kích thước mặc định 20x20. */
    public static ImageIcon icon(String tenIcon) {
        return icon(tenIcon, KICH_THUOC_MAC_DINH);
    }

    /** Icon với kích thước tùy chỉnh (vd. 22 cho IconHelper.KICH_THUOC_LON). */
    public static ImageIcon icon(String tenIcon, int kichThuoc) {
        if (tenIcon == null) {
            return null;
        }

        String key = tenIcon + "@" + kichThuoc;

        return CACHE.computeIfAbsent(key, k -> taiVaResize(tenIcon, kichThuoc));
    }

    private static ImageIcon taiVaResize(String tenIcon, int kichThuoc) {
        URL url = IconHelper.class.getResource("/icons/" + tenIcon + ".png");

        if (url == null) {
            return null;
        }

        ImageIcon goc = new ImageIcon(url);
        Image daResize = goc.getImage().getScaledInstance(kichThuoc, kichThuoc, Image.SCALE_SMOOTH);
        return new ImageIcon(daResize);
    }
}
