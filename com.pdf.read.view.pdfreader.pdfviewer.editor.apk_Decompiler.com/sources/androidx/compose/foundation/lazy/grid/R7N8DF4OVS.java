package androidx.compose.foundation.lazy.grid;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.List;
import oOOO0O0O.Oooooo.C1011R7N8DF4OVS;
import oOOO0O0O.Oooooo.OooO0o;

public abstract class R7N8DF4OVS {
    /* access modifiers changed from: private */
    public static final float BoundDistance = ((float) 1500);
    private static final boolean DEBUG = false;
    /* access modifiers changed from: private */
    public static final float TargetDistance = ((float) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS);

    public static final int HISPj7KHQ7(List list) {
        LazyGridScrollingKt$calculateLineAverageMainAxisSize$lineOf$1 lazyGridScrollingKt$calculateLineAverageMainAxisSize$lineOf$1 = new LazyGridScrollingKt$calculateLineAverageMainAxisSize$lineOf$1(true, list);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < list.size()) {
            int intValue = ((Number) lazyGridScrollingKt$calculateLineAverageMainAxisSize$lineOf$1.invoke(Integer.valueOf(i))).intValue();
            if (intValue == -1) {
                i++;
            } else {
                int i4 = 0;
                while (i < list.size() && ((Number) lazyGridScrollingKt$calculateLineAverageMainAxisSize$lineOf$1.invoke(Integer.valueOf(i))).intValue() == intValue) {
                    i4 = Math.max(i4, (int) (((OooO0o) ((C1011R7N8DF4OVS) list.get(i))).OooO0oO() & 4294967295L));
                    i++;
                }
                i2 += i4;
                i3++;
            }
        }
        return i2 / i3;
    }

    public static final C1011R7N8DF4OVS Wja3o2vx62(SJowARcXwM sJowARcXwM, int i) {
        Object obj;
        List Wja3o2vx62 = sJowARcXwM.OooO0Oo().Wja3o2vx62();
        int size = Wja3o2vx62.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = Wja3o2vx62.get(i2);
            if (((OooO0o) ((C1011R7N8DF4OVS) obj)).R7N8DF4OVS() == i) {
                break;
            }
            i2++;
        }
        return (C1011R7N8DF4OVS) obj;
    }
}
