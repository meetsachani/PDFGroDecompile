package oOOO0O0O.o0OO0Ooo;

import android.widget.FrameLayout;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.adselector.b;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.hub.ad_instance.c;
import com.five_corp.ad.internal.hub.ad_instance.j;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import java.util.Iterator;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;

public final class OooOO0 implements b, com.five_corp.ad.internal.hub.ad_instance.b, j {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ FiveAdInterface Wja3o2vx62;

    public /* synthetic */ OooOO0(FiveAdInterface fiveAdInterface, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = fiveAdInterface;
    }

    private final void HISPj7KHQ7(DxDJysLV5r dxDJysLV5r) {
        OooO0OO oooO0OO;
        OooO0OO oooO0OO2;
        C3993Wja3o2vx62 wja3o2vx62 = dxDJysLV5r.DxDJysLV5r.Wja3o2vx62;
        if (wja3o2vx62 == null || wja3o2vx62.HISPj7KHQ7 == 0 || wja3o2vx62.Wja3o2vx62 == 0) {
            synchronized (((OooO0OO) this.Wja3o2vx62).o0000o0O) {
                oooO0OO = (OooO0OO) this.Wja3o2vx62;
                oooO0OO.o0000o0o = FiveAdState.ERROR;
            }
            BsUTWEAMAI bsUTWEAMAI = oooO0OO.o0000oO0;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.OooO00o(oooO0OO.o0000OOo, g.f4089b, new cWbN6pumKk(n.FIVE_AD_NATIVE_CONFIG_HEIGHT_TO_WIDTH_RATIO_UNAVAILABLE, (String) null, (Throwable) null));
            } else {
                oooO0OO.o0000o0.eyd3OXAZgV(new OyIbF7L6XB(4, "notifyLoadError failed @ FiveAdInterstitial.onAdSuccessfullySelected"));
            }
        } else {
            OooO0OO oooO0OO3 = (OooO0OO) this.Wja3o2vx62;
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooO0OO3.o0000OO0, oooO0OO3.o0000OO, oooO0OO3.o0000OoO, oooO0OO3.o0000Oo0, oooO0OO3.o0000Oo, dxDJysLV5r, oooO0OO3.o0000o0, oooO0OO3.o0000OOO);
            synchronized (((OooO0OO) this.Wja3o2vx62).o0000o0O) {
                oooO0OO2 = (OooO0OO) this.Wja3o2vx62;
                oooO0OO2.o0000o = hISPj7KHQ7;
                oooO0OO2.o0000o0o = FiveAdState.LOADED;
            }
            oooO0OO2.o0000oOo.setConfigHeightToWidthRatio(((double) wja3o2vx62.Wja3o2vx62) / ((double) wja3o2vx62.HISPj7KHQ7));
            Iterator it2 = ((OooO0OO) this.Wja3o2vx62).o0000OOO.R7N8DF4OVS.OooOOOo().iterator();
            while (it2.hasNext()) {
                ((c) it2.next()).b();
            }
        }
    }

    public final void a() {
        switch (this.HISPj7KHQ7) {
            case 0:
                synchronized (((OyIbF7L6XB) this.Wja3o2vx62).o0000o0o) {
                    OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.Wja3o2vx62;
                    oyIbF7L6XB.o0000oO0 = null;
                    oyIbF7L6XB.o0000o = FiveAdState.CLOSED;
                }
                return;
            case 1:
                synchronized (((OooO00o) this.Wja3o2vx62).o0000o0) {
                    OooO00o oooO00o = (OooO00o) this.Wja3o2vx62;
                    oooO00o.o0000o0o = null;
                    oooO00o.o0000o0O = FiveAdState.CLOSED;
                }
                return;
            case 2:
                synchronized (((OooO0OO) this.Wja3o2vx62).o0000o0O) {
                    OooO0OO oooO0OO = (OooO0OO) this.Wja3o2vx62;
                    oooO0OO.o0000o = null;
                    oooO0OO.o0000o0o = FiveAdState.CLOSED;
                }
                return;
            default:
                synchronized (((C3966OooO0Oo) this.Wja3o2vx62).o0000o0) {
                    C3966OooO0Oo oooO0Oo = (C3966OooO0Oo) this.Wja3o2vx62;
                    oooO0Oo.o0000o0o = null;
                    oooO0Oo.o0000o0O = FiveAdState.CLOSED;
                }
                return;
        }
    }

    public final void b() {
        switch (this.HISPj7KHQ7) {
            case 0:
                synchronized (((OyIbF7L6XB) this.Wja3o2vx62).o0000o0o) {
                    ((OyIbF7L6XB) this.Wja3o2vx62).o0000o = FiveAdState.ERROR;
                }
                return;
            case 1:
                synchronized (((OooO00o) this.Wja3o2vx62).o0000o0) {
                    OooO00o oooO00o = (OooO00o) this.Wja3o2vx62;
                    oooO00o.o0000o0o = null;
                    oooO00o.o0000o0O = FiveAdState.ERROR;
                }
                return;
            case 2:
                synchronized (((OooO0OO) this.Wja3o2vx62).o0000o0O) {
                    ((OooO0OO) this.Wja3o2vx62).o0000o0o = FiveAdState.ERROR;
                }
                return;
            default:
                synchronized (((C3966OooO0Oo) this.Wja3o2vx62).o0000o0) {
                    C3966OooO0Oo oooO0Oo = (C3966OooO0Oo) this.Wja3o2vx62;
                    oooO0Oo.o0000o0o = null;
                    oooO0Oo.o0000o0O = FiveAdState.ERROR;
                }
                return;
        }
    }

    public final void a(DxDJysLV5r dxDJysLV5r) {
        OyIbF7L6XB oyIbF7L6XB;
        OooO00o oooO00o;
        C3966OooO0Oo oooO0Oo;
        switch (this.HISPj7KHQ7) {
            case 0:
                OyIbF7L6XB oyIbF7L6XB2 = (OyIbF7L6XB) this.Wja3o2vx62;
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oyIbF7L6XB2.o0000OO, oyIbF7L6XB2.o0000OOO, oyIbF7L6XB2.o0000o0, oyIbF7L6XB2.o0000Oo, oyIbF7L6XB2.o0000OoO, dxDJysLV5r, oyIbF7L6XB2.o0000o0O, oyIbF7L6XB2.o0000OOo);
                synchronized (((OyIbF7L6XB) this.Wja3o2vx62).o0000o0o) {
                    oyIbF7L6XB = (OyIbF7L6XB) this.Wja3o2vx62;
                    oyIbF7L6XB.o0000oO0 = hISPj7KHQ7;
                    oyIbF7L6XB.o0000o = FiveAdState.LOADED;
                }
                Iterator it2 = oyIbF7L6XB.o0000OOo.R7N8DF4OVS.OooOOOo().iterator();
                while (it2.hasNext()) {
                    ((c) it2.next()).b();
                }
                return;
            case 1:
                OooO00o oooO00o2 = (OooO00o) this.Wja3o2vx62;
                HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7(oooO00o2.o0000OO0, oooO00o2.o0000OO, (FrameLayout) null, oooO00o2.o0000Oo0, oooO00o2.o0000Oo, dxDJysLV5r, oooO00o2.o0000OoO, oooO00o2.o0000OOO);
                synchronized (((OooO00o) this.Wja3o2vx62).o0000o0) {
                    oooO00o = (OooO00o) this.Wja3o2vx62;
                    oooO00o.o0000o0o = hISPj7KHQ72;
                    oooO00o.o0000o0O = FiveAdState.LOADED;
                }
                Iterator it3 = oooO00o.o0000OOO.R7N8DF4OVS.OooOOOo().iterator();
                while (it3.hasNext()) {
                    ((c) it3.next()).b();
                }
                return;
            case 2:
                HISPj7KHQ7(dxDJysLV5r);
                return;
            default:
                C3966OooO0Oo oooO0Oo2 = (C3966OooO0Oo) this.Wja3o2vx62;
                HISPj7KHQ7 hISPj7KHQ73 = new HISPj7KHQ7(oooO0Oo2.o0000OO0, oooO0Oo2.o0000OO, (FrameLayout) null, oooO0Oo2.o0000Oo0, oooO0Oo2.o0000Oo, dxDJysLV5r, oooO0Oo2.o0000OoO, oooO0Oo2.o0000OOO);
                synchronized (((C3966OooO0Oo) this.Wja3o2vx62).o0000o0) {
                    oooO0Oo = (C3966OooO0Oo) this.Wja3o2vx62;
                    oooO0Oo.o0000o0o = hISPj7KHQ73;
                    oooO0Oo.o0000o0O = FiveAdState.LOADED;
                }
                Iterator it4 = oooO0Oo.o0000OOO.R7N8DF4OVS.OooOOOo().iterator();
                while (it4.hasNext()) {
                    ((c) it4.next()).b();
                }
                return;
        }
    }

    public final void a(cWbN6pumKk cwbn6pumkk) {
        OyIbF7L6XB oyIbF7L6XB;
        OooO00o oooO00o;
        OooO0OO oooO0OO;
        C3966OooO0Oo oooO0Oo;
        switch (this.HISPj7KHQ7) {
            case 0:
                synchronized (((OyIbF7L6XB) this.Wja3o2vx62).o0000o0o) {
                    oyIbF7L6XB = (OyIbF7L6XB) this.Wja3o2vx62;
                    oyIbF7L6XB.o0000o = FiveAdState.ERROR;
                }
                BsUTWEAMAI bsUTWEAMAI = oyIbF7L6XB.o0000oOO;
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.OooO00o(oyIbF7L6XB.o0000Oo0, g.a, cwbn6pumkk);
                    return;
                } else {
                    oyIbF7L6XB.o0000o0O.eyd3OXAZgV(new OyIbF7L6XB(4, "notifyLoadError failed @ FiveAdInterstitial.onFailureToSelectAd"));
                    return;
                }
            case 1:
                synchronized (((OooO00o) this.Wja3o2vx62).o0000o0) {
                    oooO00o = (OooO00o) this.Wja3o2vx62;
                    oooO00o.o0000o0O = FiveAdState.ERROR;
                }
                BsUTWEAMAI bsUTWEAMAI2 = oooO00o.o0000o;
                if (bsUTWEAMAI2 != null) {
                    bsUTWEAMAI2.OooO00o(oooO00o.o0000OOo, g.c, cwbn6pumkk);
                    return;
                } else {
                    oooO00o.o0000OoO.eyd3OXAZgV(new OyIbF7L6XB(4, "notifyLoadError failed @ FiveAdInterstitial.onFailureToSelectAd"));
                    return;
                }
            case 2:
                synchronized (((OooO0OO) this.Wja3o2vx62).o0000o0O) {
                    oooO0OO = (OooO0OO) this.Wja3o2vx62;
                    oooO0OO.o0000o0o = FiveAdState.ERROR;
                }
                BsUTWEAMAI bsUTWEAMAI3 = oooO0OO.o0000oO0;
                if (bsUTWEAMAI3 != null) {
                    bsUTWEAMAI3.OooO00o(oooO0OO.o0000OOo, g.f4089b, cwbn6pumkk);
                    return;
                } else {
                    oooO0OO.o0000o0.eyd3OXAZgV(new OyIbF7L6XB(4, "notifyLoadError failed @ FiveAdInterstitial.onFailureToSelectAd"));
                    return;
                }
            default:
                synchronized (((C3966OooO0Oo) this.Wja3o2vx62).o0000o0) {
                    oooO0Oo = (C3966OooO0Oo) this.Wja3o2vx62;
                    oooO0Oo.o0000o0O = FiveAdState.ERROR;
                }
                BsUTWEAMAI bsUTWEAMAI4 = oooO0Oo.o0000o;
                if (bsUTWEAMAI4 != null) {
                    bsUTWEAMAI4.OooO00o(oooO0Oo.o0000OOo, g.d, cwbn6pumkk);
                    return;
                } else {
                    oooO0Oo.o0000OoO.eyd3OXAZgV(new OyIbF7L6XB(4, "notifyLoadError failed @ FiveAdVideoReward.onFailureToSelectAd"));
                    return;
                }
        }
    }
}
