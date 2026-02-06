package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.five_corp.ad.internal.layouter.d;
import java.util.Iterator;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.Wja3o2vx62;
import oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7;

public final class OooO00o extends FrameLayout {
    public final Wja3o2vx62 o0000OO;
    public final C4039HISPj7KHQ7 o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO00o(Context context, C4017HISPj7KHQ7 hISPj7KHQ7, C4029OooO0oO oooO0oO, d dVar, DxDJysLV5r dxDJysLV5r, String str, C4039HISPj7KHQ7 hISPj7KHQ72, C3993Wja3o2vx62 wja3o2vx62, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx622) {
        super(context);
        C4039HISPj7KHQ7 hISPj7KHQ73 = hISPj7KHQ72;
        this.o0000OO0 = hISPj7KHQ73;
        this.o0000OO = new Wja3o2vx62(this, context, hISPj7KHQ7, oooO0oO, dVar, dxDJysLV5r, str, hISPj7KHQ73, wja3o2vx62, wja3o2vx622);
    }

    public C3993Wja3o2vx62 getCustomLayoutConfig() {
        return this.o0000OO.cWbN6pumKk;
    }

    public final void onMeasure(int i, int i2) {
        Wja3o2vx62 wja3o2vx62 = this.o0000OO;
        wja3o2vx62.getClass();
        try {
            if (wja3o2vx62.OyIbF7L6XB == i) {
                if (wja3o2vx62.OooO00o != i2) {
                }
                super.onMeasure(i, i2);
            }
            wja3o2vx62.OyIbF7L6XB = i;
            wja3o2vx62.OooO00o = i2;
            wja3o2vx62.eyd3OXAZgV(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        } catch (Exception e) {
            String stackTraceString = Log.getStackTraceString(e);
            Iterator it2 = wja3o2vx62.DxDJysLV5r.OooO0O0.OooOOOo().iterator();
            while (it2.hasNext()) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
            }
        }
        super.onMeasure(i, i2);
    }

    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C4039HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        synchronized (hISPj7KHQ7.cWbN6pumKk) {
            hISPj7KHQ7.SJowARcXwM = z;
        }
    }
}
