package oOOO0O0O.o0OOO00;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.five_corp.ad.AdActivity;
import com.five_corp.ad.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OOO.C2318Oooo0OO;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0oO0.eyd3OXAZgV;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOo.C4029OooO0oO;
import oOOO0O0O.o0OOOOo.OooO0O0;
import oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7;

public final class Wja3o2vx62 {
    public final C3648OyIbF7L6XB BsUTWEAMAI;
    public final C2318Oooo0OO DxDJysLV5r;
    public final AdActivity HISPj7KHQ7;
    public final C4039HISPj7KHQ7 OooO00o;
    public OooO0O0 OooO0O0;
    public OooO0O0 OooO0OO;
    public final AtomicBoolean OooO0Oo = new AtomicBoolean(false);
    public final com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 OooO0o0;
    public final HISPj7KHQ7 OyIbF7L6XB;
    public final C4017HISPj7KHQ7 R7N8DF4OVS;
    public final Handler SJowARcXwM;
    public final C4029OooO0oO Wja3o2vx62;
    public final FrameLayout cWbN6pumKk;
    public final DxDJysLV5r eyd3OXAZgV;

    public Wja3o2vx62(AdActivity adActivity, C4029OooO0oO oooO0oO, DxDJysLV5r dxDJysLV5r, C2318Oooo0OO oooo0OO, HISPj7KHQ7 hISPj7KHQ7, C3648OyIbF7L6XB oyIbF7L6XB, C4017HISPj7KHQ7 hISPj7KHQ72, C4039HISPj7KHQ7 hISPj7KHQ73, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = adActivity;
        this.Wja3o2vx62 = oooO0oO;
        this.eyd3OXAZgV = dxDJysLV5r;
        this.DxDJysLV5r = oooo0OO;
        this.OyIbF7L6XB = hISPj7KHQ7;
        this.BsUTWEAMAI = oyIbF7L6XB;
        this.R7N8DF4OVS = hISPj7KHQ72;
        this.OooO00o = hISPj7KHQ73;
        int eyd3OXAZgV2 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.eyd3OXAZgV(oooo0OO.Wja3o2vx62);
        FrameLayout frameLayout = new FrameLayout(adActivity);
        this.cWbN6pumKk = frameLayout;
        frameLayout.setBackgroundColor(eyd3OXAZgV2);
        C3962HISPj7KHQ7 hISPj7KHQ74 = new C3962HISPj7KHQ7(2);
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1545OoooO00.OooO0Oo(frameLayout, hISPj7KHQ74);
        this.SJowARcXwM = new Handler(Looper.getMainLooper());
        this.OooO0o0 = wja3o2vx62;
    }

    public static int HISPj7KHQ7(Activity activity, int i) {
        int rotation = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getRotation();
        int HISPj7KHQ72 = C3968OooO0oO.HISPj7KHQ7(i);
        if (HISPj7KHQ72 != 0) {
            if (HISPj7KHQ72 == 1) {
                return rotation != 3 ? 0 : 8;
            }
            if (HISPj7KHQ72 != 2) {
                return -1;
            }
            return rotation != 2 ? 1 : 9;
        } else if (rotation == 1) {
            return 0;
        } else {
            if (rotation != 2) {
                return rotation != 3 ? 1 : 8;
            }
            return 9;
        }
    }

    public final void Wja3o2vx62() {
        this.cWbN6pumKk.removeAllViews();
        this.OooO0OO = null;
        C2318Oooo0OO oooo0OO = this.DxDJysLV5r;
        this.OooO0O0 = new OooO0O0(this.HISPj7KHQ7, this.BsUTWEAMAI, this.R7N8DF4OVS, this.Wja3o2vx62, this.eyd3OXAZgV, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62((eyd3OXAZgV) ((SJowARcXwM) oooo0OO.eyd3OXAZgV).o0000OO), this, this.OooO00o, this.OooO0o0);
        int i = oooo0OO.HISPj7KHQ7;
        if (i == 0) {
            i = ((eyd3OXAZgV) ((SJowARcXwM) oooo0OO.eyd3OXAZgV).o0000OO).HISPj7KHQ7;
        }
        AdActivity adActivity = this.HISPj7KHQ7;
        adActivity.setRequestedOrientation(HISPj7KHQ7(adActivity, i));
        this.SJowARcXwM.post(new HISPj7KHQ7(this, 0));
    }
}
