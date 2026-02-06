package oOOO0O0O.Oooooo0;

import androidx.compose.foundation.lazy.R7N8DF4OVS;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.List;

/* renamed from: oOOO0O0O.Oooooo0.OooOOOO  reason: case insensitive filesystem */
public abstract class C1033OooOOOO {
    /* access modifiers changed from: private */
    public static final float BoundDistance = ((float) 1500);
    private static final boolean DEBUG = false;
    /* access modifiers changed from: private */
    public static final float TargetDistance = ((float) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS);

    public static final C1021OooO0O0 HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, int i) {
        Object obj;
        List Wja3o2vx62 = r7n8df4ovs.OooO0Oo().Wja3o2vx62();
        int size = Wja3o2vx62.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = Wja3o2vx62.get(i2);
            if (((C1029OooOO0O) ((C1021OooO0O0) obj)).eyd3OXAZgV() == i) {
                break;
            }
            i2++;
        }
        return (C1021OooO0O0) obj;
    }
}
