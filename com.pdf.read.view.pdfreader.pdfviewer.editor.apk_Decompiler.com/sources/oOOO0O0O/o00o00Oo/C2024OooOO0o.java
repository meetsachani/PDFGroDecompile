package oOOO0O0O.o00O00oO;

import android.os.Handler;
import androidx.media3.common.Wja3o2vx62;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.HISPj7KHQ7;
import com.facebook.bolts.SJowARcXwM;
import com.ironsource.f9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o.C1935BsUTWEAMAI;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o00O00o.C1957Wja3o2vx62;
import oOOO0O0O.o00O00o0.C1971OooOo0o;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O00o0.OooO00o;
import oOOO0O0O.o00O00o0.OooOo;
import oOOO0O0O.o00O00o0.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00O00oO.OooOO0o  reason: case insensitive filesystem */
public final class C2024OooOO0o {
    private final Handler handler;
    private final C2026OooOOO0 listener;

    public C2024OooOO0o(Handler handler2, OooOo oooOo) {
        this.handler = handler2;
        this.listener = oooOo;
    }

    public static void BsUTWEAMAI(C2024OooOO0o oooOO0o, long j) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        C1957Wja3o2vx62 OooOooo = oooO0Oo.OooOooo();
        oooO0Oo.Oooo0(OooOooo, 1010, new C1935BsUTWEAMAI(OooOooo, j));
    }

    public static void DxDJysLV5r(C2024OooOO0o oooOO0o, OyIbF7L6XB oyIbF7L6XB) {
        oooOO0o.getClass();
        synchronized (oyIbF7L6XB) {
        }
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1974OooOoOO oooOoOO = ((OooOo) oooOOO0).o0000OO0;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) oooOoOO.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooO(), f9.i, new C1935BsUTWEAMAI(14));
        oooOoOO.audioFormat = null;
        oooOoOO.audioDecoderCounters = null;
    }

    public static void HISPj7KHQ7(C2024OooOO0o oooOO0o, boolean z) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1974OooOoOO oooOoOO = ((OooOo) oooOOO0).o0000OO0;
        if (oooOoOO.skipSilenceEnabled != z) {
            oooOoOO.skipSilenceEnabled = z;
            oooOoOO.listeners.cWbN6pumKk(23, new C1971OooOo0o(z, 0));
        }
    }

    public static void OooO00o(C2024OooOO0o oooOO0o, Exception exc) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooo(), f9.j, new C1935BsUTWEAMAI(22));
    }

    public static void OooO0O0(C2024OooOO0o oooOO0o, String str, long j, long j2) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        C1957Wja3o2vx62 OooOooo = oooO0Oo.OooOooo();
        oooO0Oo.Oooo0(OooOooo, 1008, new C1935BsUTWEAMAI(OooOooo, str, j2, j, 5));
    }

    public static void OooO0OO(C2024OooOO0o oooOO0o, String str) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        C1957Wja3o2vx62 OooOooo = oooO0Oo.OooOooo();
        oooO0Oo.Oooo0(OooOooo, TTAdConstant.IMAGE_MODE_1012, new C1956SJowARcXwM(OooOooo, str));
    }

    public static void OyIbF7L6XB(C2024OooOO0o oooOO0o, C1303OooOO0o oooOO0o2) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooo(), IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new C1956SJowARcXwM(6));
    }

    public static void R7N8DF4OVS(C2024OooOO0o oooOO0o, C1303OooOO0o oooOO0o2) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooo(), IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new C1956SJowARcXwM(9));
    }

    public static void SJowARcXwM(C2024OooOO0o oooOO0o, Wja3o2vx62 wja3o2vx62, OooO00o oooO00o) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1974OooOoOO oooOoOO = ((OooOo) oooOOO0).o0000OO0;
        oooOoOO.audioFormat = wja3o2vx62;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) oooOoOO.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooo(), 1009, new C1935BsUTWEAMAI(18));
    }

    public static void Wja3o2vx62(C2024OooOO0o oooOO0o, int i, long j, long j2) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        C1957Wja3o2vx62 OooOooo = oooO0Oo.OooOooo();
        oooO0Oo.Oooo0(OooOooo, 1011, new C1935BsUTWEAMAI(OooOooo, i, j, j2));
    }

    public static void cWbN6pumKk(C2024OooOO0o oooOO0o, Exception exc) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) ((OooOo) oooOOO0).o0000OO0.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooo(), IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new C1935BsUTWEAMAI(20));
    }

    public static void eyd3OXAZgV(C2024OooOO0o oooOO0o, OyIbF7L6XB oyIbF7L6XB) {
        C2026OooOOO0 oooOOO0 = oooOO0o.listener;
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1974OooOoOO oooOoOO = ((OooOo) oooOOO0).o0000OO0;
        oooOoOO.audioDecoderCounters = oyIbF7L6XB;
        C1942OooO0Oo oooO0Oo = (C1942OooO0Oo) oooOoOO.analyticsCollector;
        oooO0Oo.Oooo0(oooO0Oo.OooOooo(), 1007, new C1956SJowARcXwM(10));
    }

    public final void OooO(String str) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new HISPj7KHQ7(20, this, str));
        }
    }

    public final void OooO0Oo(Exception exc) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2020OooO0oO(this, exc, 0));
        }
    }

    public final void OooO0o(C1303OooOO0o oooOO0o) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2018OooO0o(this, oooOO0o, 0));
        }
    }

    public final void OooO0o0(Exception exc) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2020OooO0oO(this, exc, 1));
        }
    }

    public final void OooO0oO(C1303OooOO0o oooOO0o) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2018OooO0o(this, oooOO0o, 1));
        }
    }

    public final void OooO0oo(String str, long j, long j2) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2021OooO0oo(this, str, j, j2, 0));
        }
    }

    public final void OooOO0(OyIbF7L6XB oyIbF7L6XB) {
        synchronized (oyIbF7L6XB) {
        }
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2019OooO0o0(this, oyIbF7L6XB, 1));
        }
    }

    public final void OooOO0O(OyIbF7L6XB oyIbF7L6XB) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2019OooO0o0(this, oyIbF7L6XB, 0));
        }
    }

    public final void OooOO0o(Wja3o2vx62 wja3o2vx62, OooO00o oooO00o) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new SJowARcXwM(this, 11, wja3o2vx62, oooO00o));
        }
    }

    public final void OooOOO(boolean z) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2023OooOO0O(0, this, z));
        }
    }

    public final void OooOOO0(long j) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2013OooO(this, j, 0));
        }
    }

    public final void OooOOOO(int i, long j, long j2) {
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.post(new C2022OooOO0(this, j, j2, i, 0));
        }
    }
}
