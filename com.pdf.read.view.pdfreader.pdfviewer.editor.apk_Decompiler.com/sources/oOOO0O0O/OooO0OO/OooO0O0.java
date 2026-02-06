package oOOO0O0O.OooO0oo;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public final class OooO0O0 {
    private static OooO0O0 a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3631b = new Object();
    private final Handler c = new Handler(Looper.getMainLooper(), new OyIbF7L6XB(this, 0));
    private OooO00o d;
    private OooO00o e;

    public static OooO0O0 HISPj7KHQ7() {
        if (a == null) {
            a = new OooO0O0();
        }
        return a;
    }

    public final boolean BsUTWEAMAI(OooO00o oooO00o, int i) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) oooO00o.HISPj7KHQ7.get();
        if (wja3o2vx62 == null) {
            return false;
        }
        this.c.removeCallbacksAndMessages(oooO00o);
        Handler handler = DxDJysLV5r.Wja3o2vx62;
        handler.sendMessage(handler.obtainMessage(1, i, 0, wja3o2vx62.HISPj7KHQ7));
        return true;
    }

    public final void DxDJysLV5r(OooO00o oooO00o) {
        synchronized (this.f3631b) {
            try {
                if (this.d != oooO00o) {
                    if (this.e == oooO00o) {
                    }
                }
                BsUTWEAMAI(oooO00o, 2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean OyIbF7L6XB(Wja3o2vx62 wja3o2vx62) {
        OooO00o oooO00o = this.d;
        return (oooO00o == null || wja3o2vx62 == null || oooO00o.HISPj7KHQ7.get() != wja3o2vx62) ? false : true;
    }

    public final void R7N8DF4OVS(Wja3o2vx62 wja3o2vx62) {
        OooO00o oooO00o;
        synchronized (this.f3631b) {
            try {
                if (OyIbF7L6XB(wja3o2vx62)) {
                    oooO00o = this.d;
                } else {
                    OooO00o oooO00o2 = this.e;
                    if (!(oooO00o2 == null || wja3o2vx62 == null || oooO00o2.HISPj7KHQ7.get() != wja3o2vx62)) {
                        oooO00o = this.e;
                    }
                }
                BsUTWEAMAI(oooO00o, 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void SJowARcXwM(OooO00o oooO00o) {
        int i = oooO00o.Wja3o2vx62;
        if (i != -2) {
            if (i <= 0) {
                i = i == -1 ? 1500 : 2750;
            }
            this.c.removeCallbacksAndMessages(oooO00o);
            Handler handler = this.c;
            handler.sendMessageDelayed(Message.obtain(handler, 0, oooO00o), (long) i);
        }
    }

    public final void Wja3o2vx62(int i, Wja3o2vx62 wja3o2vx62) {
        synchronized (this.f3631b) {
            try {
                if (OyIbF7L6XB(wja3o2vx62)) {
                    OooO00o oooO00o = this.d;
                    oooO00o.Wja3o2vx62 = i;
                    this.c.removeCallbacksAndMessages(oooO00o);
                    SJowARcXwM(this.d);
                    return;
                }
                OooO00o oooO00o2 = this.e;
                if (oooO00o2 == null || wja3o2vx62 == null || oooO00o2.HISPj7KHQ7.get() != wja3o2vx62) {
                    this.e = new OooO00o(i, wja3o2vx62);
                } else {
                    this.e.Wja3o2vx62 = i;
                }
                OooO00o oooO00o3 = this.d;
                if (oooO00o3 == null || !BsUTWEAMAI(oooO00o3, 4)) {
                    this.d = null;
                    cWbN6pumKk();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cWbN6pumKk() {
        OooO00o oooO00o = this.e;
        if (oooO00o != null) {
            this.d = oooO00o;
            this.e = null;
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) oooO00o.HISPj7KHQ7.get();
            if (wja3o2vx62 != null) {
                Handler handler = DxDJysLV5r.Wja3o2vx62;
                handler.sendMessage(handler.obtainMessage(0, wja3o2vx62.HISPj7KHQ7));
                return;
            }
            this.d = null;
        }
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        synchronized (this.f3631b) {
            try {
                if (OyIbF7L6XB(wja3o2vx62)) {
                    this.d = null;
                    if (this.e != null) {
                        cWbN6pumKk();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
