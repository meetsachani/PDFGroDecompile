package oOOO0O0O.o00O0OOo;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import oOOO0O0O.o0oOoo00.OooO0o;

public final class OooO0OO implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ OooO0OO(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                int i = OooO.Wja3o2vx62;
                ((OooO) obj).OooO0Oo();
                return;
            default:
                int i2 = OooO0o.Wja3o2vx62;
                ((OooO0o) obj).OooO0oO();
                return;
        }
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        Object obj = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                int i = OooO.Wja3o2vx62;
                ((OooO) obj).OooO0Oo();
                return;
            default:
                int i2 = OooO0o.Wja3o2vx62;
                ((OooO0o) obj).OooO0oO();
                return;
        }
    }
}
