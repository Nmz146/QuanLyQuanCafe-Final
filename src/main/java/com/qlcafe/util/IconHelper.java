package com.qlcafe.util;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

// Nạp icon PNG từ resources/icons/ và tự resize về 20x20 mặc định. Gọi bằng tên file
// không dấu cách, không đuôi (vd. "activity_history"). Thiếu file thì trả về null,
// không ném lỗi, để nút vẫn hoạt động bình thường mà không có icon.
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
