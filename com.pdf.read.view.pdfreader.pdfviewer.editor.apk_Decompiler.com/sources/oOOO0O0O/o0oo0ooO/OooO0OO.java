package oOOO0O0O.o0OO0Ooo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import com.five_corp.ad.CreativeType;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;

public final class OooO0OO implements FiveAdInterface {
    public final OooO o0000OO;
    public final Context o0000OO0;
    public final C4017HISPj7KHQ7 o0000OOO;
    public final eyd3OXAZgV o0000OOo;
    public final R7N8DF4OVS o0000Oo;
    public final C3982OooO0o0 o0000Oo0;
    public final FrameLayout o0000OoO;
    public HISPj7KHQ7 o0000o;
    public final Wja3o2vx62 o0000o0;
    public final Object o0000o0O = new Object();
    public FiveAdState o0000o0o;
    public final BsUTWEAMAI o0000oO0;
    public final OooOO0 o0000oOO;
    public final C3967OooO0o0 o0000oOo;
    public final Handler o0000oo0;
    public String o0000ooO;

    public OooO0OO(Context context, String str) {
        this.o0000OO0 = context;
        OooO Wja3o2vx62 = BsUTWEAMAI.Wja3o2vx62();
        this.o0000OO = Wja3o2vx62;
        C4017HISPj7KHQ7 hISPj7KHQ7 = new C4017HISPj7KHQ7();
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = Wja3o2vx62.BsUTWEAMAI.HISPj7KHQ7(str);
        C3982OooO0o0 oooO0o0 = new C3982OooO0o0(this, hISPj7KHQ7);
        this.o0000Oo0 = oooO0o0;
        oooO0o0.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(Wja3o2vx62.OyIbF7L6XB.HISPj7KHQ7());
        this.o0000Oo = r7n8df4ovs;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.HISPj7KHQ7;
        this.o0000o0 = wja3o2vx62;
        FrameLayout frameLayout = new FrameLayout(context);
        this.o0000OoO = frameLayout;
        this.o0000o0o = FiveAdState.NOT_LOADED;
        this.o0000oO0 = new BsUTWEAMAI(r7n8df4ovs, wja3o2vx62, hISPj7KHQ7);
        OooOO0 oooOO0 = new OooOO0(this, 2);
        this.o0000oOO = oooOO0;
        this.o0000o = null;
        this.o0000oOo = new C3967OooO0o0(context, frameLayout, wja3o2vx62);
        this.o0000oo0 = new Handler(Looper.getMainLooper());
        hISPj7KHQ7.SJowARcXwM.OooOOo0(oooOO0);
        hISPj7KHQ7.OyIbF7L6XB.OooOOo0(oooOO0);
    }

    public final DxDJysLV5r HISPj7KHQ7() {
        HISPj7KHQ7 hISPj7KHQ7;
        synchronized (this.o0000o0O) {
            hISPj7KHQ7 = this.o0000o;
        }
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7.OooO0OO;
        }
        return null;
    }

    public final void enableSound(boolean z) {
        this.o0000Oo.BsUTWEAMAI(z);
    }

    public final CreativeType getCreativeType() {
        HISPj7KHQ7 hISPj7KHQ7;
        synchronized (this.o0000o0O) {
            hISPj7KHQ7 = this.o0000o;
        }
        return hISPj7KHQ7 != null ? hISPj7KHQ7.OooO0OO.HISPj7KHQ7.HISPj7KHQ7 : CreativeType.NOT_LOADED;
    }

    public final String getFiveAdTag() {
        return this.o0000ooO;
    }

    public final String getSlotId() {
        return this.o0000OOo.Wja3o2vx62;
    }

    public final FiveAdState getState() {
        FiveAdState fiveAdState;
        synchronized (this.o0000o0O) {
            fiveAdState = this.o0000o0o;
        }
        return fiveAdState;
    }

    public final boolean isSoundEnabled() {
        return this.o0000Oo.DxDJysLV5r().HISPj7KHQ7();
    }

    public final void setFiveAdTag(String str) {
        this.o0000ooO = str;
    }

    public final void setLoadListener(FiveAdLoadListener fiveAdLoadListener) {
        this.o0000Oo0.Wja3o2vx62.set(fiveAdLoadListener);
    }

    public final void setViewEventListener(FiveAdViewEventListener fiveAdViewEventListener) {
        this.o0000Oo0.eyd3OXAZgV.set(fiveAdViewEventListener);
    }

    public OooO0OO(Context context, OooO oooO, DxDJysLV5r dxDJysLV5r) {
        int i;
        int i2;
        Context context2 = context;
        OooO oooO2 = oooO;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        this.o0000OO0 = context2;
        this.o0000OO = oooO2;
        C4017HISPj7KHQ7 hISPj7KHQ7 = new C4017HISPj7KHQ7();
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = dxDJysLV5r2.eyd3OXAZgV.HISPj7KHQ7;
        C3982OooO0o0 oooO0o0 = new C3982OooO0o0(this, hISPj7KHQ7);
        this.o0000Oo0 = oooO0o0;
        oooO0o0.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooO2.OyIbF7L6XB.HISPj7KHQ7());
        this.o0000Oo = r7n8df4ovs;
        Wja3o2vx62 wja3o2vx62 = oooO2.HISPj7KHQ7;
        this.o0000o0 = wja3o2vx62;
        FrameLayout frameLayout = new FrameLayout(context2);
        this.o0000OoO = frameLayout;
        this.o0000o0o = FiveAdState.LOADED;
        this.o0000oO0 = null;
        OooOO0 oooOO0 = new OooOO0(this, 2);
        this.o0000oOO = oooOO0;
        OooOO0 oooOO02 = oooOO0;
        HISPj7KHQ7 hISPj7KHQ72 = r1;
        HISPj7KHQ7 hISPj7KHQ73 = new HISPj7KHQ7(context, oooO, frameLayout, oooO0o0, r7n8df4ovs, dxDJysLV5r, wja3o2vx62, hISPj7KHQ7);
        this.o0000o = hISPj7KHQ72;
        C3967OooO0o0 oooO0o02 = new C3967OooO0o0(context2, frameLayout, oooO2.HISPj7KHQ7);
        this.o0000oOo = oooO0o02;
        C3993Wja3o2vx62 wja3o2vx622 = dxDJysLV5r2.DxDJysLV5r.Wja3o2vx62;
        if (wja3o2vx622 != null && (i = wja3o2vx622.HISPj7KHQ7) > 0 && (i2 = wja3o2vx622.Wja3o2vx62) > 0) {
            oooO0o02.setConfigHeightToWidthRatio(((double) i2) / ((double) i));
        }
        this.o0000oo0 = new Handler(Looper.getMainLooper());
        OooOO0 oooOO03 = oooOO02;
        hISPj7KHQ7.SJowARcXwM.OooOOo0(oooOO03);
        hISPj7KHQ7.OyIbF7L6XB.OooOOo0(oooOO03);
    }
}
