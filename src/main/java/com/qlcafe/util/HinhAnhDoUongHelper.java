package com.qlcafe.util;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

// DB chỉ lưu tên file, ảnh thật nằm trong resources/images/drinks/. Ảnh đã tải được
// cache theo (tên file, kích thước, thời gian sửa đổi) để khỏi đọc lại đĩa mỗi lần repaint
public final class HinhAnhDoUongHelper {

    public static final String ANH_MAC_DINH = "default_drink.png";
    private static final String THU_MUC_ANH = "src/main/resources/images/drinks";
    private static final String THU_MUC_CLASSPATH = "/images/drinks/";
    private static final int BO_GOC_ANH_MAC_DINH = 14;

    private static final Map<String, BufferedImage> CACHE_ANH_GOC = new ConcurrentHashMap<>();
    private static final Map<String, ImageIcon> CACHE_THUMBNAIL = new ConcurrentHashMap<>();

    private HinhAnhDoUongHelper() {
    }

    /** Thư mục vật lý chứa ảnh đồ uống, tự tạo nếu chưa tồn tại. */
    public static File thuMucAnh() {
        File dir = new File(THU_MUC_ANH);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    // Trùng tên ảnh khác đã có thì tự thêm hậu tố _1, _2... để không ghi đè.
    // Trả về tên file để lưu vào cột hinh_anh trong DB.
    public static String copyVaoThuMuc(File nguon) throws IOException {
        File dir = thuMucAnh();
        String tenGoc = nguon.getName();
        File dich = new File(dir, tenGoc);

        if (dich.exists()) {
            if (dich.getCanonicalFile().equals(nguon.getCanonicalFile())) {
                return tenGoc;
            }
            String phanTen = tenGoc;
            String duoiFile = "";
            int idx = tenGoc.lastIndexOf('.');
            if (idx > 0) {
                phanTen = tenGoc.substring(0, idx);
                duoiFile = tenGoc.substring(idx);
            }
            int dem = 1;
            do {
                tenGoc = phanTen + "_" + dem + duoiFile;
                dich = new File(dir, tenGoc);
                dem++;
            } while (dich.exists());
        }

        Files.copy(nguon.toPath(), dich.toPath());
        return tenGoc;
    }

    // Thiếu file/tên rỗng thì tự dùng default_drink.png
    public static ImageIcon anhThumbnail(String tenFile, int w, int h) {
        return anhThumbnail(tenFile, w, h, BO_GOC_ANH_MAC_DINH);
    }

    public static ImageIcon anhThumbnail(String tenFile, int w, int h, int bankinh) {
        String ten = (tenFile == null || tenFile.isBlank()) ? ANH_MAC_DINH : tenFile.trim();
        File file = timFileTrenDia(ten);
        String bienDang = file != null ? String.valueOf(file.lastModified()) : "cp";
        String key = ten + "@" + w + "x" + h + "x" + bankinh + "@" + bienDang;

        return CACHE_THUMBNAIL.computeIfAbsent(key, k -> {
            BufferedImage goc = taiAnhGocCoDuPhong(ten);
            BufferedImage boTron = taoAnhBoTronCoverFit(goc, w, h, bankinh);
            return new ImageIcon(boTron);
        });
    }

    private static File timFileTrenDia(String tenFile) {
        if (tenFile == null || tenFile.isBlank()) {
            return null;
        }
        File f = new File(thuMucAnh(), tenFile);
        return f.exists() ? f : null;
    }

    private static BufferedImage taiAnhGocCoDuPhong(String tenFile) {
        BufferedImage anh = taiAnhGoc(tenFile);
        if (anh != null) {
            return anh;
        }
        if (!ANH_MAC_DINH.equals(tenFile)) {
            anh = taiAnhGoc(ANH_MAC_DINH);
            if (anh != null) {
                return anh;
            }
        }
        return taoAnhTrongRong();
    }

    private static BufferedImage taiAnhGoc(String tenFile) {
        File file = timFileTrenDia(tenFile);
        String key = file != null
                ? file.getAbsolutePath() + "@" + file.lastModified()
                : THU_MUC_CLASSPATH + tenFile;

        return CACHE_ANH_GOC.computeIfAbsent(key, k -> docAnhTuFileHoacClasspath(file, tenFile));
    }

    private static BufferedImage docAnhTuFileHoacClasspath(File file, String tenFile) {
        try {
            if (file != null) {
                return ImageIO.read(file);
            }
            URL url = HinhAnhDoUongHelper.class.getResource(THU_MUC_CLASSPATH + tenFile);
            if (url != null) {
                try (InputStream in = url.openStream()) {
                    return ImageIO.read(in);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /** Ảnh trống dự phòng cuối cùng, dùng khi cả default_drink.png cũng không đọc được. */
    private static BufferedImage taoAnhTrongRong() {
        BufferedImage anh = new BufferedImage(240, 240, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = anh.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Theme.NEN_HOVER);
        g2.fillRect(0, 0, 240, 240);
        g2.setColor(Theme.CHU_PHU);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        FontMetrics fm = g2.getFontMetrics();
        String chu = "?";
        g2.drawString(chu, (240 - fm.stringWidth(chu)) / 2, 130);
        g2.dispose();
        return anh;
    }

    private static BufferedImage taoAnhBoTronCoverFit(BufferedImage nguon, int w, int h, int bankinh) {
        BufferedImage ket = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = ket.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, bankinh, bankinh));

        double tiLe = Math.max((double) w / nguon.getWidth(), (double) h / nguon.getHeight());
        int scaledW = Math.max(1, (int) Math.ceil(nguon.getWidth() * tiLe));
        int scaledH = Math.max(1, (int) Math.ceil(nguon.getHeight() * tiLe));
        int x = (w - scaledW) / 2;
        int y = (h - scaledH) / 2;

        g2.drawImage(nguon, x, y, scaledW, scaledH, null);
        g2.dispose();
        return ket;
    }
}
