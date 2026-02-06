package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodecInfo;
import java.util.List;
import oOOO0O0O.o000Oooo.o00Ooo;
import oOOO0O0O.o00O0O00.C2068OooO0oO;

/* renamed from: oOOO0O0O.o0OOoo0O.OooO0Oo  reason: case insensitive filesystem */
public abstract class C4476OooO0Oo {
    public static int HISPj7KHQ7(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        List OooO00o = videoCapabilities.getSupportedPerformancePoints();
        if (OooO00o == null || OooO00o.isEmpty()) {
            return 0;
        }
        o00Ooo.OooO0O0();
        MediaCodecInfo.VideoCapabilities.PerformancePoint cWbN6pumKk = C2068OooO0oO.cWbN6pumKk(i, i2, (int) d);
        for (int i3 = 0; i3 < OooO00o.size(); i3++) {
            if (o00Ooo.DxDJysLV5r(OooO00o.get(i3)).covers(cWbN6pumKk)) {
                return 2;
            }
        }
        return 1;
    }
}
