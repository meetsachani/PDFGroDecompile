package oOOO0O0O.o00O00o;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.common.Metadata;
import com.facebook.OyIbF7L6XB;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.login.BsUTWEAMAI;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;
import oOOO0O0O.o00O00.eyd3OXAZgV;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1884OooOooo;
import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O000.C1888Oooo0O0;
import oOOO0O0O.o00O000.C1890Oooo0o;
import oOOO0O0O.o00O000.C1891Oooo0o0;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.C1904Ooooo00;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o00O00O.C1910OooO0oO;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.OooOo00;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o.OooO0Oo  reason: case insensitive filesystem */
public final class C1942OooO0Oo implements C1937HISPj7KHQ7 {
    private final Wja3o2vx62 clock;
    private final SparseArray<C1957Wja3o2vx62> eventTimes;
    private OooO0O0 handler;
    private boolean isSeeking;
    private C1910OooO0oO listeners;
    private final C1941OooO0OO mediaPeriodQueueTracker;
    private final C1897OoooO0O period;
    private C1890Oooo0o player;
    private final C1894OoooO window;

    public C1942OooO0Oo(Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.getClass();
        this.clock = wja3o2vx62;
        int i = C1919OooOo0o.HISPj7KHQ7;
        Looper myLooper = Looper.myLooper();
        this.listeners = new C1910OooO0oO(myLooper == null ? Looper.getMainLooper() : myLooper, wja3o2vx62, new C1935BsUTWEAMAI(12));
        C1897OoooO0O ooooO0O = new C1897OoooO0O();
        this.period = ooooO0O;
        this.window = new C1894OoooO();
        this.mediaPeriodQueueTracker = new C1941OooO0OO(ooooO0O);
        this.eventTimes = new SparseArray<>();
    }

    public static void OooOo(C1942OooO0Oo oooO0Oo) {
        C1957Wja3o2vx62 OooOoO = oooO0Oo.OooOoO();
        oooO0Oo.Oooo0(OooOoO, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new C1935BsUTWEAMAI(OooOoO));
        oooO0Oo.listeners.R7N8DF4OVS();
    }

    public final void BsUTWEAMAI(int i, int i2) {
        Oooo0(OooOooo(), 24, new C1935BsUTWEAMAI(23));
    }

    public final void DxDJysLV5r(boolean z) {
        Oooo0(OooOooo(), 23, new C1956SJowARcXwM(4));
    }

    public final void HISPj7KHQ7(int i) {
        Oooo0(OooOoO(), 6, new C1935BsUTWEAMAI(6));
    }

    public final void OooO(int i, C2091OooOoO0 oooOoO0) {
        Oooo0(OooOoo(i, oooOoO0), IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new C1956SJowARcXwM(3));
    }

    public final void OooO00o(C1891Oooo0o0 oooo0o0, C1891Oooo0o0 oooo0o02, int i) {
        if (i == 1) {
            this.isSeeking = false;
        }
        C1941OooO0OO oooO0OO = this.mediaPeriodQueueTracker;
        C1890Oooo0o oooo0o = this.player;
        oooo0o.getClass();
        oooO0OO.OooO00o(oooo0o);
        C1957Wja3o2vx62 OooOoO = OooOoO();
        Oooo0(OooOoO, 11, new C1958cWbN6pumKk(i, 0, OooOoO, oooo0o0, oooo0o02));
    }

    public final void OooO0O0(C1884OooOooo oooOooo) {
        Oooo0(OooOoO(), 14, new C1956SJowARcXwM(2));
    }

    public final void OooO0OO(int i, C2091OooOoO0 oooOoO0, OooOOOO oooOOOO, C2087OooOo0 oooOo0) {
        Oooo0(OooOoo(i, oooOoO0), 1001, new C1956SJowARcXwM(1));
    }

    public final void OooO0Oo(C1907OooooOO oooooOO) {
        C1957Wja3o2vx62 OooOooo = OooOooo();
        Oooo0(OooOooo, 25, new C1954OyIbF7L6XB(OooOooo, oooooOO));
    }

    public final void OooO0o(int i, C2091OooOoO0 oooOoO0, OooOOOO oooOOOO, C2087OooOo0 oooOo0) {
        Oooo0(OooOoo(i, oooOoO0), 1002, new C1935BsUTWEAMAI(28));
    }

    public final void OooO0o0(int i, C2091OooOoO0 oooOoO0) {
        Oooo0(OooOoo(i, oooOoO0), IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new C1956SJowARcXwM(7));
    }

    public final void OooO0oO(int i, C2091OooOoO0 oooOoO0, OooOOOO oooOOOO, C2087OooOo0 oooOo0) {
        Oooo0(OooOoo(i, oooOoO0), 1000, new C1935BsUTWEAMAI(26));
    }

    public final void OooO0oo(eyd3OXAZgV eyd3oxazgv) {
        Oooo0(OooOoO(), 27, new C1935BsUTWEAMAI(24));
    }

    public final void OooOO0(C1904Ooooo00 ooooo00) {
        Oooo0(OooOoO(), 2, new C1935BsUTWEAMAI(7));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = ((androidx.media3.exoplayer.ExoPlaybackException) r4).mediaPeriodId;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0O(androidx.media3.common.PlaybackException r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof androidx.media3.exoplayer.ExoPlaybackException
            if (r0 == 0) goto L_0x0010
            r0 = r4
            androidx.media3.exoplayer.ExoPlaybackException r0 = (androidx.media3.exoplayer.ExoPlaybackException) r0
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r0.mediaPeriodId
            if (r0 == 0) goto L_0x0010
            oOOO0O0O.o00O00o.Wja3o2vx62 r0 = r3.OooOoo0(r0)
            goto L_0x0014
        L_0x0010:
            oOOO0O0O.o00O00o.Wja3o2vx62 r0 = r3.OooOoO()
        L_0x0014:
            com.facebook.gamingservices.Wja3o2vx62 r1 = new com.facebook.gamingservices.Wja3o2vx62
            r2 = 6
            r1.<init>(r0, r4, r2)
            r4 = 10
            r3.Oooo0(r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o.C1942OooO0Oo.OooOO0O(androidx.media3.common.PlaybackException):void");
    }

    public final void OooOO0o(C1881OooOoo oooOoo, int i) {
        Oooo0(OooOoO(), 1, new OyIbF7L6XB(28));
    }

    public final void OooOOO(int i, C2091OooOoO0 oooOoO0, int i2) {
        C1957Wja3o2vx62 OooOoo = OooOoo(i, oooOoO0);
        Oooo0(OooOoo, IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW, new C1935BsUTWEAMAI(OooOoo, i2));
    }

    public final void OooOOO0(C1888Oooo0O0 oooo0O0) {
        Oooo0(OooOoO(), 13, new C1956SJowARcXwM(13));
    }

    public final void OooOOOO(C1887Oooo00o oooo00o) {
        Oooo0(OooOoO(), 12, new OyIbF7L6XB(27));
    }

    public final void OooOOOo(int i, C2091OooOoO0 oooOoO0, C2087OooOo0 oooOo0) {
        C1957Wja3o2vx62 OooOoo = OooOoo(i, oooOoO0);
        Oooo0(OooOoo, 1004, new BsUTWEAMAI(5, OooOoo, oooOo0));
    }

    public final void OooOOo(int i, C2091OooOoO0 oooOoO0) {
        Oooo0(OooOoo(i, oooOoO0), IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new C1956SJowARcXwM(5));
    }

    public final void OooOOo0(int i, C2091OooOoO0 oooOoO0, Exception exc) {
        Oooo0(OooOoo(i, oooOoO0), 1024, new C1956SJowARcXwM(0));
    }

    public final void OooOOoo(int i, C2091OooOoO0 oooOoO0) {
        Oooo0(OooOoo(i, oooOoO0), IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE, new C1956SJowARcXwM(8));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = ((androidx.media3.exoplayer.ExoPlaybackException) r3).mediaPeriodId;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0(androidx.media3.common.PlaybackException r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof androidx.media3.exoplayer.ExoPlaybackException
            if (r0 == 0) goto L_0x000f
            androidx.media3.exoplayer.ExoPlaybackException r3 = (androidx.media3.exoplayer.ExoPlaybackException) r3
            oOOO0O0O.o00O0OO0.OooOoO0 r3 = r3.mediaPeriodId
            if (r3 == 0) goto L_0x000f
            oOOO0O0O.o00O00o.Wja3o2vx62 r3 = r2.OooOoo0(r3)
            goto L_0x0013
        L_0x000f:
            oOOO0O0O.o00O00o.Wja3o2vx62 r3 = r2.OooOoO()
        L_0x0013:
            oOOO0O0O.o00O00o.BsUTWEAMAI r0 = new oOOO0O0O.o00O00o.BsUTWEAMAI
            r1 = 10
            r0.<init>((int) r1)
            r1 = 10
            r2.Oooo0(r3, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o.C1942OooO0Oo.OooOo0(androidx.media3.common.PlaybackException):void");
    }

    public final void OooOo00(Metadata metadata) {
        Oooo0(OooOoO(), 28, new C1935BsUTWEAMAI(2));
    }

    public final void OooOo0O(int i, C2091OooOoO0 oooOoO0, OooOOOO oooOOOO, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        C1957Wja3o2vx62 OooOoo = OooOoo(i, oooOoO0);
        Oooo0(OooOoo, 1003, new com.facebook.gamingservices.Wja3o2vx62(OooOoo, oooOOOO, oooOo0, iOException, z));
    }

    public final C1957Wja3o2vx62 OooOoO() {
        return OooOoo0(this.mediaPeriodQueueTracker.DxDJysLV5r());
    }

    public final void OooOoO0(C1949OooOO0o oooOO0o) {
        this.listeners.Wja3o2vx62(oooOO0o);
    }

    public final C1957Wja3o2vx62 OooOoOO(C1898OoooOO0 ooooOO0, int i, C2091OooOoO0 oooOoO0) {
        C1898OoooOO0 ooooOO02 = ooooOO0;
        int i2 = i;
        C2091OooOoO0 oooOoO02 = ooooOO0.OooO0oo() ? null : oooOoO0;
        ((C1914OooOOo) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = ooooOO02.equals(((C1974OooOoOO) this.player).OoooOOo()) && i2 == ((C1974OooOoOO) this.player).OoooO();
        long j = 0;
        if (oooOoO02 == null || !oooOoO02.Wja3o2vx62()) {
            if (z) {
                j = ((C1974OooOoOO) this.player).Oooo();
            } else if (!ooooOO0.OooO0oo()) {
                j = C1919OooOo0o.Oooo000(ooooOO02.OooO0o0(i2, this.window, 0).OooO0OO);
            }
        } else if (z && ((C1974OooOoOO) this.player).OoooO0() == oooOoO02.Wja3o2vx62 && ((C1974OooOoOO) this.player).OoooO0O() == oooOoO02.eyd3OXAZgV) {
            j = ((C1974OooOoOO) this.player).o000oOoO();
        }
        return new C1957Wja3o2vx62(elapsedRealtime, ooooOO0, i, oooOoO02, j, ((C1974OooOoOO) this.player).OoooOOo(), ((C1974OooOoOO) this.player).OoooO(), this.mediaPeriodQueueTracker.DxDJysLV5r(), ((C1974OooOoOO) this.player).o000oOoO(), ((C1974OooOoOO) this.player).Oooooo0());
    }

    public final C1957Wja3o2vx62 OooOoo(int i, C2091OooOoO0 oooOoO0) {
        this.player.getClass();
        if (oooOoO0 != null) {
            return this.mediaPeriodQueueTracker.R7N8DF4OVS(oooOoO0) != null ? OooOoo0(oooOoO0) : OooOoOO(C1898OoooOO0.HISPj7KHQ7, i, oooOoO0);
        }
        C1898OoooOO0 OoooOOo = ((C1974OooOoOO) this.player).OoooOOo();
        if (i >= OoooOOo.OooO0oO()) {
            OoooOOo = C1898OoooOO0.HISPj7KHQ7;
        }
        return OooOoOO(OoooOOo, i, (C2091OooOoO0) null);
    }

    public final C1957Wja3o2vx62 OooOoo0(C2091OooOoO0 oooOoO0) {
        this.player.getClass();
        C1898OoooOO0 R7N8DF4OVS = oooOoO0 == null ? null : this.mediaPeriodQueueTracker.R7N8DF4OVS(oooOoO0);
        if (oooOoO0 != null && R7N8DF4OVS != null) {
            return OooOoOO(R7N8DF4OVS, R7N8DF4OVS.SJowARcXwM(oooOoO0.HISPj7KHQ7, this.period).eyd3OXAZgV, oooOoO0);
        }
        int OoooO = ((C1974OooOoOO) this.player).OoooO();
        C1898OoooOO0 OoooOOo = ((C1974OooOoOO) this.player).OoooOOo();
        if (OoooO >= OoooOOo.OooO0oO()) {
            OoooOOo = C1898OoooOO0.HISPj7KHQ7;
        }
        return OooOoOO(OoooOOo, OoooO, (C2091OooOoO0) null);
    }

    public final C1957Wja3o2vx62 OooOooO() {
        return OooOoo0(this.mediaPeriodQueueTracker.cWbN6pumKk());
    }

    public final C1957Wja3o2vx62 OooOooo() {
        return OooOoo0(this.mediaPeriodQueueTracker.SJowARcXwM());
    }

    public final void Oooo0(C1957Wja3o2vx62 wja3o2vx62, int i, C1908OooO0Oo oooO0Oo) {
        this.eventTimes.put(i, wja3o2vx62);
        this.listeners.cWbN6pumKk(i, oooO0Oo);
    }

    public final void Oooo000() {
        if (!this.isSeeking) {
            C1957Wja3o2vx62 OooOoO = OooOoO();
            this.isSeeking = true;
            Oooo0(OooOoO, -1, new C1935BsUTWEAMAI(17));
        }
    }

    public final void Oooo00O(int i, long j, long j2) {
        C1957Wja3o2vx62 OooOoo0 = OooOoo0(this.mediaPeriodQueueTracker.BsUTWEAMAI());
        Oooo0(OooOoo0, 1006, new C1940OooO0O0(OooOoo0, j, j2, i, 0));
    }

    public final void Oooo00o() {
        OooO0O0 oooO0O0 = this.handler;
        C8253OooO0Oo.OooOOOO(oooO0O0);
        ((OooOo00) oooO0O0).SJowARcXwM(new DxDJysLV5r(this, 22));
    }

    public final void Oooo0O0(C1890Oooo0o oooo0o, Looper looper) {
        C8253OooO0Oo.OooOOO0(this.player == null || this.mediaPeriodQueueTracker.mediaPeriodQueue.isEmpty());
        this.player = oooo0o;
        this.handler = ((C1914OooOOo) this.clock).HISPj7KHQ7(looper, (Handler.Callback) null);
        this.listeners = this.listeners.eyd3OXAZgV(looper, new BsUTWEAMAI(4, this, oooo0o));
    }

    public final void Oooo0OO(ImmutableList immutableList, C2091OooOoO0 oooOoO0) {
        C1941OooO0OO oooO0OO = this.mediaPeriodQueueTracker;
        C1890Oooo0o oooo0o = this.player;
        oooo0o.getClass();
        oooO0OO.OooO0O0(immutableList, oooOoO0, oooo0o);
    }

    public final void OyIbF7L6XB(boolean z) {
        Oooo0(OooOoO(), 7, new C1935BsUTWEAMAI(4));
    }

    public final void R7N8DF4OVS(boolean z) {
        C1957Wja3o2vx62 OooOoO = OooOoO();
        Oooo0(OooOoO, 3, new C1956SJowARcXwM(OooOoO, z));
    }

    public final void SJowARcXwM(float f) {
        Oooo0(OooOooo(), 22, new OyIbF7L6XB(29));
    }

    public final void Wja3o2vx62(int i) {
        Oooo0(OooOoO(), 4, new C1935BsUTWEAMAI(15));
    }

    public final void cWbN6pumKk(int i, boolean z) {
        Oooo0(OooOoO(), 5, new C1935BsUTWEAMAI(11));
    }

    public final void eyd3OXAZgV(int i) {
        C1941OooO0OO oooO0OO = this.mediaPeriodQueueTracker;
        C1890Oooo0o oooo0o = this.player;
        oooo0o.getClass();
        oooO0OO.OooO0OO(oooo0o);
        Oooo0(OooOoO(), 0, new C1956SJowARcXwM(14));
    }

    public final void onCues(List list) {
        C1957Wja3o2vx62 OooOoO = OooOoO();
        Oooo0(OooOoO, 27, new C1955R7N8DF4OVS(OooOoO, list, 0));
    }

    public final void onPlayerStateChanged(boolean z, int i) {
        Oooo0(OooOoO(), -1, new C1935BsUTWEAMAI(1));
    }
}
