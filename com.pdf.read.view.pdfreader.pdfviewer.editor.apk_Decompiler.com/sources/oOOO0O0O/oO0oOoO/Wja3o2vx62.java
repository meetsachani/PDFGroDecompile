package oOOO0O0O.oo0OOoo;

import android.content.Context;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.eAq;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OoO.C2380OooO0O0;
import oOOO0O0O.o0O0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0O0OOoo.C3799HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class Wja3o2vx62 {
    /* access modifiers changed from: private */
    public File EM = null;
    /* access modifiers changed from: private */
    public volatile boolean Eq = false;
    private Context Is;
    private volatile boolean bTR = false;
    private File eV = null;
    private final List<C3799HISPj7KHQ7> rJU = new ArrayList();
    /* access modifiers changed from: private */
    public Eq vDE;

    public Wja3o2vx62(Context context, Eq eq) {
        this.Is = context;
        this.vDE = eq;
        this.EM = C9591OooOO0o.OoooO0(eq.eV(), eq.uQ());
        this.eV = C9591OooOO0o.Wja3o2vx62(eq.eV(), eq.uQ());
    }

    public static void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.getClass();
        try {
            if (!wja3o2vx62.EM.renameTo(wja3o2vx62.eV)) {
                throw new IOException("Error renaming file " + wja3o2vx62.EM + " to " + wja3o2vx62.eV + " for completion!");
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void OooO00o(Wja3o2vx62 wja3o2vx62, Closeable closeable) {
        wja3o2vx62.getClass();
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void OooO0O0(Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.getClass();
        try {
            wja3o2vx62.eV.delete();
            wja3o2vx62.EM.delete();
        } catch (Throwable unused) {
        }
    }

    public static void OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, Eq eq, int i, String str) {
        wja3o2vx62.getClass();
        synchronized (C3799HISPj7KHQ7.class) {
            try {
                for (C3799HISPj7KHQ7 next : wja3o2vx62.rJU) {
                    if (next != null) {
                        next.Is(eq, i, str);
                    }
                }
            } finally {
            }
        }
    }

    public static void SJowARcXwM(Wja3o2vx62 wja3o2vx62, Eq eq, int i) {
        wja3o2vx62.getClass();
        synchronized (C3799HISPj7KHQ7.class) {
            try {
                for (C3799HISPj7KHQ7 next : wja3o2vx62.rJU) {
                    if (next != null) {
                        next.vDE(eq, i);
                    }
                }
            } finally {
            }
        }
    }

    public final void BsUTWEAMAI() {
        this.Eq = true;
    }

    public final void R7N8DF4OVS(Eq eq, int i) {
        synchronized (C3799HISPj7KHQ7.class) {
            try {
                for (C3799HISPj7KHQ7 next : this.rJU) {
                    if (next != null) {
                        next.Is(eq, i);
                    }
                }
            } finally {
            }
        }
    }

    public final void cWbN6pumKk(C3799HISPj7KHQ7 hISPj7KHQ7) {
        if (this.bTR) {
            synchronized (C3799HISPj7KHQ7.class) {
                this.rJU.add(hISPj7KHQ7);
            }
            return;
        }
        this.rJU.add(hISPj7KHQ7);
        boolean z = true;
        if (!this.eV.exists() && (this.vDE.vZ() || (this.EM.length() < ((long) this.vDE.rJU()) && (this.vDE.EM() <= 0 || this.EM.length() < ((long) this.vDE.EM()))))) {
            this.bTR = true;
            this.vDE.Da(0);
            PLq.Is vDE2 = HISPj7KHQ7.HISPj7KHQ7() != null ? HISPj7KHQ7.HISPj7KHQ7().vDE() : new PLq.Is("v_preload");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            vDE2.Is((long) this.vDE.Dv(), timeUnit).vDE((long) this.vDE.ySz(), timeUnit).Eq((long) this.vDE.feP(), timeUnit);
            PLq Is2 = vDE2.Is();
            eAq.Is is = new eAq.Is();
            long length = this.EM.length();
            int rJU2 = this.vDE.rJU();
            boolean vZ = this.vDE.vZ();
            int EM2 = this.vDE.EM();
            if (EM2 <= 0) {
                z = vZ;
            } else if (((long) EM2) < this.vDE.eAq()) {
                z = vZ;
                rJU2 = EM2;
            }
            is.Is("videoPreload").Is(6);
            if (z) {
                is.Is("RANGE", C0810OooO0o.OooO0oO("bytes=", "-", length)).vDE(this.vDE.YWK()).Is().vDE();
            } else {
                is.Is("RANGE", "bytes=" + length + "-" + rJU2).vDE(this.vDE.YWK()).Is().vDE();
            }
            Is2.Is(is.vDE()).Is(new C2380OooO0O0(this, length, 2));
            return;
        }
        this.vDE.Da(1);
        R7N8DF4OVS(this.vDE, 200);
        HISPj7KHQ7.HISPj7KHQ7(this.vDE);
    }

    public final Eq eyd3OXAZgV() {
        return this.vDE;
    }
}
