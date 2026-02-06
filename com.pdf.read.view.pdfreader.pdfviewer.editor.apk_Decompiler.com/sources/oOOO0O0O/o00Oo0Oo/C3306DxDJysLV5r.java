package oOOO0O0O.o00oo0oO;

import com.airbnb.lottie.network.FileExtension;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00o0Oo.C2811OooO0oo;

/* renamed from: oOOO0O0O.o00oo0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3306DxDJysLV5r {
    private final C3309Wja3o2vx62 cacheProvider;

    public C3306DxDJysLV5r(C3309Wja3o2vx62 wja3o2vx62) {
        this.cacheProvider = wja3o2vx62;
    }

    public static String HISPj7KHQ7(String str, FileExtension fileExtension, boolean z) {
        String tempExtension = z ? fileExtension.tempExtension() : fileExtension.extension;
        String replaceAll = str.replaceAll("\\W+", "");
        int length = 242 - tempExtension.length();
        if (replaceAll.length() > length) {
            try {
                byte[] digest = MessageDigest.getInstance(SameMD5.TAG).digest(replaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte valueOf : digest) {
                    sb.append(String.format("%02x", new Object[]{Byte.valueOf(valueOf)}));
                }
                replaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                replaceAll = replaceAll.substring(0, length);
            }
        }
        return OooOOO0.OooO00o("lottie_cache_", replaceAll, tempExtension);
    }

    public final File DxDJysLV5r(String str, InputStream inputStream, FileExtension fileExtension) {
        FileOutputStream fileOutputStream;
        File file = new File(eyd3OXAZgV(), HISPj7KHQ7(str, fileExtension, true));
        try {
            fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStream.close();
                    return file;
                }
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    public final File Wja3o2vx62(String str) {
        File file = new File(eyd3OXAZgV(), HISPj7KHQ7(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(eyd3OXAZgV(), HISPj7KHQ7(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(eyd3OXAZgV(), HISPj7KHQ7(str, FileExtension.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public final File eyd3OXAZgV() {
        C2811OooO0oo oooO0oo = (C2811OooO0oo) this.cacheProvider;
        oooO0oo.getClass();
        File file = new File(oooO0oo.o0000OO0.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
