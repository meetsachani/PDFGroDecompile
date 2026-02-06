package oOOO0O0O.oO00ooo0;

import androidx.core.app.NotificationCompat;
import io.grpc.okhttp.HISPj7KHQ7;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo000oo.C9747HISPj7KHQ7;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.oO00ooo0.OooOOo0  reason: case insensitive filesystem */
public final class C7654OooOOo0 {
    /* access modifiers changed from: private */
    public final OooOOOO connectionState = new OooOOOO(this, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (OooOOO) null);
    /* access modifiers changed from: private */
    public final C9747HISPj7KHQ7 frameWriter;
    private int initialWindowSize = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    private final C7652OooOOOo transport;

    public C7654OooOOo0(C7652OooOOOo oooOOOo, HISPj7KHQ7 hISPj7KHQ7) {
        C5505OooOOO0.OoooO0O(oooOOOo, NotificationCompat.CATEGORY_TRANSPORT);
        this.transport = oooOOOo;
        this.frameWriter = hISPj7KHQ7;
    }

    public final boolean BsUTWEAMAI(int i) {
        if (i >= 0) {
            int i2 = i - this.initialWindowSize;
            this.initialWindowSize = i;
            for (OooOOOO R7N8DF4OVS : ((OooO0o) this.transport).Oooo00o()) {
                R7N8DF4OVS.R7N8DF4OVS(i2);
            }
            return i2 > 0;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Invalid initial window size: "));
    }

    public final void DxDJysLV5r(boolean z, OooOOOO oooOOOO, C8803OyIbF7L6XB oyIbF7L6XB, boolean z2) {
        C5505OooOOO0.OoooO0O(oyIbF7L6XB, "source");
        int OyIbF7L6XB = oooOOOO.OyIbF7L6XB();
        boolean BsUTWEAMAI = oooOOOO.BsUTWEAMAI();
        int o000oOoO = (int) oyIbF7L6XB.o000oOoO();
        if (BsUTWEAMAI || OyIbF7L6XB < o000oOoO) {
            if (!BsUTWEAMAI && OyIbF7L6XB > 0) {
                oooOOOO.OooO00o(OyIbF7L6XB, false, oyIbF7L6XB);
            }
            oooOOOO.DxDJysLV5r((int) oyIbF7L6XB.o000oOoO(), z, oyIbF7L6XB);
        } else {
            oooOOOO.OooO00o(o000oOoO, z, oyIbF7L6XB);
        }
        if (z2) {
            try {
                this.frameWriter.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Object, oOOO0O0O.o00O000.Oooo000] */
    public final void R7N8DF4OVS(OooOOOO oooOOOO, int i) {
        if (oooOOOO == null) {
            this.connectionState.R7N8DF4OVS(i);
            cWbN6pumKk();
            return;
        }
        oooOOOO.R7N8DF4OVS(i);
        ? obj = new Object();
        oooOOOO.OooO0O0(oooOOOO.OyIbF7L6XB(), obj);
        if (obj.o0000OO0 > 0) {
            try {
                this.frameWriter.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o00O000.Oooo000] */
    public final void cWbN6pumKk() {
        int i;
        OooOOOO[] Oooo00o = ((OooO0o) this.transport).Oooo00o();
        Collections.shuffle(Arrays.asList(Oooo00o));
        int SJowARcXwM = this.connectionState.SJowARcXwM();
        int length = Oooo00o.length;
        while (true) {
            i = 0;
            if (length <= 0 || SJowARcXwM <= 0) {
                ? obj = new Object();
                OooOOOO[] Oooo00o2 = ((OooO0o) this.transport).Oooo00o();
                int length2 = Oooo00o2.length;
            } else {
                int ceil = (int) Math.ceil((double) (((float) SJowARcXwM) / ((float) length)));
                for (int i2 = 0; i2 < length && SJowARcXwM > 0; i2++) {
                    OooOOOO oooOOOO = Oooo00o[i2];
                    int min = Math.min(SJowARcXwM, Math.min(oooOOOO.cWbN6pumKk(), ceil));
                    if (min > 0) {
                        oooOOOO.HISPj7KHQ7(min);
                        SJowARcXwM -= min;
                    }
                    if (oooOOOO.cWbN6pumKk() > 0) {
                        Oooo00o[i] = oooOOOO;
                        i++;
                    }
                }
                length = i;
            }
        }
        ? obj2 = new Object();
        OooOOOO[] Oooo00o22 = ((OooO0o) this.transport).Oooo00o();
        int length22 = Oooo00o22.length;
        while (i < length22) {
            OooOOOO oooOOOO2 = Oooo00o22[i];
            oooOOOO2.OooO0O0(oooOOOO2.Wja3o2vx62(), obj2);
            oooOOOO2.eyd3OXAZgV();
            i++;
        }
        if (obj2.o0000OO0 > 0) {
            try {
                this.frameWriter.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final OooOOOO eyd3OXAZgV(OooOOO oooOOO, int i) {
        int i2 = this.initialWindowSize;
        C5505OooOOO0.OoooO0O(oooOOO, "stream");
        return new OooOOOO(this, i, i2, oooOOO);
    }
}
