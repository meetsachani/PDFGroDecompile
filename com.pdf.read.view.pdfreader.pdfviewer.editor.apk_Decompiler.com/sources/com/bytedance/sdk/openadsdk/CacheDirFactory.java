package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0OOo.C3796Wja3o2vx62;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;

public class CacheDirFactory {
    private static String Is = null;
    public static volatile C3796Wja3o2vx62 MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;

    private static C3796Wja3o2vx62 Is() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        C3820Wja3o2vx62 wja3o2vx62 = new C3820Wja3o2vx62();
                        MEDIA_CACHE_DIR = wja3o2vx62;
                        wja3o2vx62.DxDJysLV5r(getRootDir());
                        ((C3820Wja3o2vx62) MEDIA_CACHE_DIR).HISPj7KHQ7();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(getRootDir());
        return C2371HISPj7KHQ7.OooO0oO(sb, File.separator, str);
    }

    public static C3796Wja3o2vx62 getICacheDir(int i) {
        return Is();
    }

    public static String getImageCacheDir(String str) {
        if (Is == null) {
            Is = getDiskCacheDirPath(str);
        }
        return Is;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File Is2 = bTR.Is(uQ.Is(), vDE.Eq(), "tt_ad");
        if (Is2.isFile()) {
            Is2.delete();
        }
        if (!Is2.exists()) {
            Is2.mkdirs();
        }
        String absolutePath = Is2.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }
}
