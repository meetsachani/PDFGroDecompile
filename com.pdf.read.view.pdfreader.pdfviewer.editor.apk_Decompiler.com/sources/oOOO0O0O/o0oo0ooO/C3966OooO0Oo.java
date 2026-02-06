package oOOO0O0O.o0OO0Ooo;

import android.content.Context;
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
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OO0Ooo.OooO0Oo  reason: case insensitive filesystem */
public final class C3966OooO0Oo implements FiveAdInterface {
    public static final String o0000oOo = C3966OooO0Oo.class.toString();
    public final OooO o0000OO;
    public final Context o0000OO0;
    public final C4017HISPj7KHQ7 o0000OOO;
    public final eyd3OXAZgV o0000OOo;
    public final R7N8DF4OVS o0000Oo;
    public final C3982OooO0o0 o0000Oo0;
    public final Wja3o2vx62 o0000OoO;
    public final BsUTWEAMAI o0000o;
    public final Object o0000o0 = new Object();
    public FiveAdState o0000o0O;
    public HISPj7KHQ7 o0000o0o;
    public final OooOO0 o0000oO0;
    public String o0000oOO;

    public C3966OooO0Oo(Context context, OooO oooO, DxDJysLV5r dxDJysLV5r) {
        this.o0000OO = oooO;
        this.o0000OO0 = context;
        C4017HISPj7KHQ7 hISPj7KHQ7 = new C4017HISPj7KHQ7();
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = dxDJysLV5r.eyd3OXAZgV.HISPj7KHQ7;
        C3982OooO0o0 oooO0o0 = new C3982OooO0o0(this, hISPj7KHQ7);
        this.o0000Oo0 = oooO0o0;
        oooO0o0.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooO.OyIbF7L6XB.HISPj7KHQ7());
        this.o0000Oo = r7n8df4ovs;
        Wja3o2vx62 wja3o2vx62 = oooO.HISPj7KHQ7;
        this.o0000OoO = wja3o2vx62;
        this.o0000o0O = FiveAdState.LOADED;
        this.o0000o = null;
        OooOO0 oooOO0 = new OooOO0(this, 3);
        this.o0000oO0 = oooOO0;
        this.o0000o0o = new HISPj7KHQ7(context, oooO, (FrameLayout) null, oooO0o0, r7n8df4ovs, dxDJysLV5r, wja3o2vx62, hISPj7KHQ7);
        hISPj7KHQ7.SJowARcXwM.OooOOo0(oooOO0);
        hISPj7KHQ7.OyIbF7L6XB.OooOOo0(oooOO0);
    }

    public final void enableSound(boolean z) {
        this.o0000Oo.BsUTWEAMAI(z);
    }

    public final CreativeType getCreativeType() {
        HISPj7KHQ7 hISPj7KHQ7;
        synchronized (this.o0000o0) {
            hISPj7KHQ7 = this.o0000o0o;
        }
        return hISPj7KHQ7 != null ? hISPj7KHQ7.OooO0OO.HISPj7KHQ7.HISPj7KHQ7 : CreativeType.NOT_LOADED;
    }

    public final String getFiveAdTag() {
        return this.o0000oOO;
    }

    public final String getSlotId() {
        return this.o0000OOo.Wja3o2vx62;
    }

    public final FiveAdState getState() {
        FiveAdState fiveAdState;
        synchronized (this.o0000o0) {
            fiveAdState = this.o0000o0O;
        }
        return fiveAdState;
    }

    public final boolean isSoundEnabled() {
        return this.o0000Oo.DxDJysLV5r().HISPj7KHQ7();
    }

    public final void setFiveAdTag(String str) {
        this.o0000oOO = str;
    }

    public final void setLoadListener(FiveAdLoadListener fiveAdLoadListener) {
        this.o0000Oo0.Wja3o2vx62.set(fiveAdLoadListener);
    }

    public final void setViewEventListener(FiveAdViewEventListener fiveAdViewEventListener) {
        this.o0000Oo0.eyd3OXAZgV.set(fiveAdViewEventListener);
    }

    public C3966OooO0Oo(Context context, String str) {
        OooO Wja3o2vx62 = BsUTWEAMAI.Wja3o2vx62();
        this.o0000OO = Wja3o2vx62;
        this.o0000OO0 = context;
        C4017HISPj7KHQ7 hISPj7KHQ7 = new C4017HISPj7KHQ7();
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = Wja3o2vx62.BsUTWEAMAI.HISPj7KHQ7(str);
        C3982OooO0o0 oooO0o0 = new C3982OooO0o0(this, hISPj7KHQ7);
        this.o0000Oo0 = oooO0o0;
        oooO0o0.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(Wja3o2vx62.OyIbF7L6XB.HISPj7KHQ7());
        this.o0000Oo = r7n8df4ovs;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.HISPj7KHQ7;
        this.o0000OoO = wja3o2vx62;
        this.o0000o0O = FiveAdState.NOT_LOADED;
        this.o0000o = new BsUTWEAMAI(r7n8df4ovs, wja3o2vx62, hISPj7KHQ7);
        OooOO0 oooOO0 = new OooOO0(this, 3);
        this.o0000oO0 = oooOO0;
        this.o0000o0o = null;
        hISPj7KHQ7.SJowARcXwM.OooOOo0(oooOO0);
        hISPj7KHQ7.OyIbF7L6XB.OooOOo0(oooOO0);
    }
}
