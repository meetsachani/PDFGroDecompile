package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.z8;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

public class ID {
    public static boolean Da(Context context) {
        if (context == null) {
            return false;
        }
        int Eq = Eq(context);
        return Eq == 2 || Eq == 3 || Eq == 4 || Eq == 5 || Eq == 6;
    }

    public static boolean EM(Context context) {
        return Eq(context) == 4;
    }

    public static int Eq(Context context) {
        return SSI.Is(context, (long) ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public static boolean Is(Context context) {
        return Eq(context) != 0;
    }

    public static String bTR(Context context) {
        int Eq = Eq(context);
        return Eq != 2 ? Eq != 3 ? Eq != 4 ? Eq != 5 ? Eq != 6 ? "mobile" : "5g" : "4g" : z8.f5374b : z8.a : "2g";
    }

    public static boolean eV(Context context) {
        return Eq(context) == 5;
    }

    public static boolean rJU(Context context) {
        return Eq(context) == 6;
    }

    public static int vDE(Context context) {
        int Eq = Eq(context);
        if (Eq == 1) {
            return 0;
        }
        if (Eq == 4) {
            return 1;
        }
        if (Eq == 5) {
            return 4;
        }
        if (Eq != 6) {
            return Eq;
        }
        return 6;
    }

    public static boolean Is(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith("http://") || str.startsWith("https://");
        }
        return false;
    }
}
