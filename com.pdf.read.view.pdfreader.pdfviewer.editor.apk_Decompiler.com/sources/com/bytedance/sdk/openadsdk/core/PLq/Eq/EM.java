package com.bytedance.sdk.openadsdk.core.PLq.Eq;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;

public class EM {
    public static final List<String> Is = Arrays.asList(new String[]{MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_H263});

    public static double Is(int i, double d, int i2, int i3, int i4, @Nullable String str) {
        double Is2 = Is(i, d, i2, i3);
        return (1.0d / ((Is2 + 1.0d) + Is(i4))) * Is(str);
    }

    private static double Is(int i, double d, int i2, int i3) {
        double d2 = 0.0d;
        double abs = d > 0.0d ? Math.abs(d - (i3 > 0 ? ((double) i2) / ((double) i3) : 0.0d)) : 0.0d;
        if (i > 0) {
            d2 = (double) Math.abs((i - i2) / i);
        }
        return abs + d2;
    }

    private static double Is(int i) {
        int max = Math.max(i, 0);
        if (700 > max || max > 1500) {
            return Math.min((double) (((float) Math.abs(700 - max)) / 700.0f), (double) (((float) Math.abs(1500 - max)) / 1500.0f));
        }
        return 0.0d;
    }

    private static double Is(String str) {
        if (str == null) {
            str = "";
        }
        int hashCode = str.hashCode();
        if (hashCode != -1664118616) {
            return (hashCode == 1331848029 && str.equals(MimeTypes.VIDEO_MP4)) ? 1.5d : 1.0d;
        }
        str.equals(MimeTypes.VIDEO_H263);
        return 1.0d;
    }
}
