package oOOO0O0O.o0OOOOo;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;
import oOOO0O0O.o0OO0ooo.C4012Wja3o2vx62;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.eyd3OXAZgV;
import oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7;

public final class OooO0O0 extends FrameLayout {
    public final eyd3OXAZgV o0000OO0;

    static {
        OooO0O0.class.toString();
    }

    public OooO0O0(Activity activity, C3648OyIbF7L6XB oyIbF7L6XB, C4017HISPj7KHQ7 hISPj7KHQ7, C4029OooO0oO oooO0oO, DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx622, C4039HISPj7KHQ7 hISPj7KHQ72, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx623) {
        super(activity);
        this.o0000OO0 = new eyd3OXAZgV(this, activity, oyIbF7L6XB, hISPj7KHQ7, oooO0oO, dxDJysLV5r, wja3o2vx62, wja3o2vx622, hISPj7KHQ72, wja3o2vx623);
    }

    public final void HISPj7KHQ7() {
        eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        eyd3oxazgv.cWbN6pumKk.o0000OO.Wja3o2vx62();
        FrameLayout frameLayout = eyd3oxazgv.HISPj7KHQ7;
        int width = frameLayout.getWidth();
        int height = frameLayout.getHeight();
        Wja3o2vx62 wja3o2vx62 = eyd3oxazgv.eyd3OXAZgV;
        C3979cWbN6pumKk cwbn6pumkk = width > height ? (C3979cWbN6pumKk) wja3o2vx62.R7N8DF4OVS : (C3979cWbN6pumKk) wja3o2vx62.BsUTWEAMAI;
        if (cwbn6pumkk != null) {
            C4012Wja3o2vx62 OooO0O0 = eyd3oxazgv.BsUTWEAMAI.OooO0O0(eyd3oxazgv.Wja3o2vx62, cwbn6pumkk);
            eyd3oxazgv.SJowARcXwM = OooO0O0;
            frameLayout.addView(OooO0O0, new FrameLayout.LayoutParams(-1, -1, 17));
            eyd3oxazgv.SJowARcXwM.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        frameLayout.addView(eyd3oxazgv.cWbN6pumKk, new FrameLayout.LayoutParams(0, 0, 17));
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
            eyd3oxazgv.getClass();
            OooO00o oooO00o = eyd3oxazgv.cWbN6pumKk;
            try {
                C3993Wja3o2vx62 customLayoutConfig = oooO00o.getCustomLayoutConfig();
                Wja3o2vx62 wja3o2vx62 = eyd3oxazgv.eyd3OXAZgV;
                C3993Wja3o2vx62 wja3o2vx622 = (C3993Wja3o2vx62) (i5 > i6 ? wja3o2vx62.DxDJysLV5r : wja3o2vx62.eyd3OXAZgV);
                if (customLayoutConfig != wja3o2vx622) {
                    oOOO0O0O.o0OOO0oO.Wja3o2vx62 wja3o2vx623 = oooO00o.o0000OO;
                    wja3o2vx623.HISPj7KHQ7.isInLayout();
                    wja3o2vx623.cWbN6pumKk = wja3o2vx622;
                    HashMap hashMap = wja3o2vx623.BsUTWEAMAI;
                    for (Map.Entry value : hashMap.entrySet()) {
                        oOOO0O0O.oOOO0OO0.Wja3o2vx62.cWbN6pumKk((View) value.getValue());
                    }
                    hashMap.clear();
                }
                C3993Wja3o2vx62 customLayoutConfig2 = oooO00o.getCustomLayoutConfig();
                if (customLayoutConfig2 == null) {
                    layoutParams = new FrameLayout.LayoutParams(0, 0);
                } else {
                    int i7 = customLayoutConfig2.Wja3o2vx62;
                    int i8 = i5 * i7;
                    int i9 = customLayoutConfig2.HISPj7KHQ7;
                    int i10 = i6 * i9;
                    layoutParams = i8 < i10 ? new FrameLayout.LayoutParams(i5, i8 / i9, 17) : new FrameLayout.LayoutParams(i10 / i7, i6, 17);
                }
                oooO00o.setLayoutParams(layoutParams);
                eyd3oxazgv.HISPj7KHQ7(i5);
            } catch (Throwable th) {
                String stackTraceString = Log.getStackTraceString(th);
                Iterator it2 = eyd3oxazgv.OooO00o.OooO0O0.OooOOOo().iterator();
                while (it2.hasNext()) {
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                    C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
                }
            }
        }
    }
}
