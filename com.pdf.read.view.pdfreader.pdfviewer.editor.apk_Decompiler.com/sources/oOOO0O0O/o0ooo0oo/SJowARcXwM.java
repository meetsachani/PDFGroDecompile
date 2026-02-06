package oOOO0O0O.o0OOo0OO;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.facebook.login.BsUTWEAMAI;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;
import oOOO0O0O.o00O00o.C1940OooO0O0;
import oOOO0O0O.o00O00o.C1955R7N8DF4OVS;
import oOOO0O0O.o00O00o.C1958cWbN6pumKk;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4150OooOO0;
import oOOO0O0O.o0OOo0O.C4156OooOOoo;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.C4186Ooooo00;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.C4208o00ooo;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0O.o0000;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0OOo0O.o00Ooo;
import oOOO0O0O.o0OOo0O.o00oO0O;
import oOOO0O0O.o0OOo0O.oo000o;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0O0.C4558BsUTWEAMAI;
import oOOO0O0O.o0Oo0Oo.C4646Oooo00O;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4652eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.OooOO0;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.o0Oo0Oo.OooOOO;
import oOOO0O0O.o0Oo0Oo.Oooo0;
import oOOO0O0O.o0Oo0OoO.C4697OooOOOO;
import oOOO0O0O.o0oOoo00.OooOOOO;

public final class SJowARcXwM implements C4219HISPj7KHQ7 {
    private final C4652eyd3OXAZgV clock;
    private final SparseArray<C4224Wja3o2vx62> eventTimes;
    private OooOO0 handler;
    private boolean isSeeking;
    private OooOOO listeners;
    private final cWbN6pumKk mediaPeriodQueueTracker;
    private final C4203o00000o0 period;
    private C4209o0ooOO0 player;
    private final o0000Ooo window;

    public SJowARcXwM(C4652eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.getClass();
        this.clock = eyd3oxazgv;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Looper myLooper = Looper.myLooper();
        this.listeners = new OooOOO(myLooper == null ? Looper.getMainLooper() : myLooper, eyd3oxazgv, new BsUTWEAMAI(10));
        C4203o00000o0 o00000o0 = new C4203o00000o0();
        this.period = o00000o0;
        this.window = new o0000Ooo();
        this.mediaPeriodQueueTracker = new cWbN6pumKk(o00000o0);
        this.eventTimes = new SparseArray<>();
    }

    public static void OooOoo0(SJowARcXwM sJowARcXwM) {
        C4224Wja3o2vx62 OooOooO = sJowARcXwM.OooOooO();
        sJowARcXwM.Oooo0o(OooOooO, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new R7N8DF4OVS(OooOooO));
        sJowARcXwM.listeners.R7N8DF4OVS();
    }

    public final void BsUTWEAMAI(int i, int i2) {
        Oooo0o(Oooo0(), 24, new BsUTWEAMAI(1));
    }

    public final void DxDJysLV5r(boolean z) {
        Oooo0o(Oooo0(), 23, new R7N8DF4OVS(6));
    }

    public final void HISPj7KHQ7(int i) {
        Oooo0o(OooOooO(), 6, new BsUTWEAMAI(18));
    }

    public final void OooO(C4558BsUTWEAMAI bsUTWEAMAI) {
        Oooo0o(OooOooO(), 27, new BsUTWEAMAI(3));
    }

    public final void OooO00o(C4208o00ooo o00ooo) {
        Oooo0o(OooOooO(), 13, new BsUTWEAMAI(5));
    }

    public final void OooO0O0(int i, OooOo00 oooOo00, Exception exc) {
        Oooo0o(Oooo00O(i, oooOo00), 1024, new R7N8DF4OVS(8));
    }

    public final void OooO0OO(int i, OooOo00 oooOo00, int i2) {
        C4224Wja3o2vx62 Oooo00O = Oooo00O(i, oooOo00);
        Oooo0o(Oooo00O, IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW, new R7N8DF4OVS(Oooo00O, i2));
    }

    public final void OooO0Oo(o00oO0O o00oo0o, o00oO0O o00oo0o2, int i) {
        if (i == 1) {
            this.isSeeking = false;
        }
        cWbN6pumKk cwbn6pumkk = this.mediaPeriodQueueTracker;
        C4209o0ooOO0 o0oooo0 = this.player;
        o0oooo0.getClass();
        cwbn6pumkk.OooO00o(o0oooo0);
        C4224Wja3o2vx62 OooOooO = OooOooO();
        Oooo0o(OooOooO, 11, new C1958cWbN6pumKk(i, 2, OooOooO, o00oo0o, o00oo0o2));
    }

    public final void OooO0o(OooOOOO oooOOOO) {
        Oooo0o(OooOooO(), 19, new R7N8DF4OVS(5));
    }

    public final void OooO0o0(C4186Ooooo00 ooooo00) {
        Oooo0o(OooOooO(), 14, new R7N8DF4OVS(17));
    }

    public final void OooO0oO(o0000 o0000) {
        Oooo0o(OooOooO(), 2, new BsUTWEAMAI(15));
    }

    public final void OooO0oo(Metadata metadata) {
        Oooo0o(OooOooO(), 28, new BsUTWEAMAI(27));
    }

    public final void OooOO0(int i, boolean z) {
        Oooo0o(OooOooO(), 30, new BsUTWEAMAI(26));
    }

    public final void OooOO0O(int i, OooOo00 oooOo00) {
        Oooo0o(Oooo00O(i, oooOo00), IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new R7N8DF4OVS(11));
    }

    public final void OooOO0o(int i, OooOo00 oooOo00, oOOO0O0O.o0Oo0.OooOO0 oooOO0, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        C4224Wja3o2vx62 Oooo00O = Oooo00O(i, oooOo00);
        Oooo0o(Oooo00O, 1003, new R7N8DF4OVS(Oooo00O, oooOO0, oooOo0, iOException, z));
    }

    public final void OooOOO(o00Ooo o00ooo) {
        Oooo0o(OooOooO(), 12, new C3962HISPj7KHQ7(27));
    }

    public final void OooOOO0(int i, OooOo00 oooOo00, C2087OooOo0 oooOo0) {
        C4224Wja3o2vx62 Oooo00O = Oooo00O(i, oooOo00);
        Oooo0o(Oooo00O, 1004, new BsUTWEAMAI(24, Oooo00O, oooOo0));
    }

    public final void OooOOOO(int i, OooOo00 oooOo00) {
        Oooo0o(Oooo00O(i, oooOo00), IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE, new R7N8DF4OVS(12));
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0Oo0.OooOo00, oOOO0O0O.o0Oo0.OooOOo] */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = ((com.google.android.exoplayer2.ExoPlaybackException) r3).mediaPeriodId;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOo(com.google.android.exoplayer2.PlaybackException r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.exoplayer2.ExoPlaybackException
            if (r0 == 0) goto L_0x0014
            com.google.android.exoplayer2.ExoPlaybackException r3 = (com.google.android.exoplayer2.ExoPlaybackException) r3
            oOOO0O0O.o0Oo0.OooOOo r3 = r3.mediaPeriodId
            if (r3 == 0) goto L_0x0014
            oOOO0O0O.o0Oo0.OooOo00 r0 = new oOOO0O0O.o0Oo0.OooOo00
            r0.<init>(r3)
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r3 = r2.Oooo000(r0)
            goto L_0x0018
        L_0x0014:
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r3 = r2.OooOooO()
        L_0x0018:
            oOOO0O0O.o0OOo0OO.BsUTWEAMAI r0 = new oOOO0O0O.o0OOo0OO.BsUTWEAMAI
            r1 = 17
            r0.<init>(r1)
            r1 = 10
            r2.Oooo0o(r3, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0OO.SJowARcXwM.OooOOOo(com.google.android.exoplayer2.PlaybackException):void");
    }

    public final void OooOOo(int i, OooOo00 oooOo00, oOOO0O0O.o0Oo0.OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        Oooo0o(Oooo00O(i, oooOo00), 1001, new R7N8DF4OVS(3));
    }

    public final void OooOOo0(C4184OoooOoO ooooOoO, int i) {
        Oooo0o(OooOooO(), 1, new BsUTWEAMAI(2));
    }

    public final void OooOOoo(C4150OooOO0 oooOO0) {
        Oooo0o(OooOooO(), 29, new BsUTWEAMAI(25));
    }

    public final void OooOo(int i, OooOo00 oooOo00, oOOO0O0O.o0Oo0.OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        Oooo0o(Oooo00O(i, oooOo00), 1000, new BsUTWEAMAI(29));
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0Oo0.OooOo00, oOOO0O0O.o0Oo0.OooOOo] */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = ((com.google.android.exoplayer2.ExoPlaybackException) r4).mediaPeriodId;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0(com.google.android.exoplayer2.PlaybackException r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.exoplayer2.ExoPlaybackException
            if (r0 == 0) goto L_0x0015
            r0 = r4
            com.google.android.exoplayer2.ExoPlaybackException r0 = (com.google.android.exoplayer2.ExoPlaybackException) r0
            oOOO0O0O.o0Oo0.OooOOo r0 = r0.mediaPeriodId
            if (r0 == 0) goto L_0x0015
            oOOO0O0O.o0Oo0.OooOo00 r1 = new oOOO0O0O.o0Oo0.OooOo00
            r1.<init>(r0)
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r0 = r3.Oooo000(r1)
            goto L_0x0019
        L_0x0015:
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r0 = r3.OooOooO()
        L_0x0019:
            oOOO0O0O.o0OO.R7N8DF4OVS r1 = new oOOO0O0O.o0OO.R7N8DF4OVS
            r2 = 20
            r1.<init>(r0, r4, r2)
            r4 = 10
            r3.Oooo0o(r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0OO.SJowARcXwM.OooOo0(com.google.android.exoplayer2.PlaybackException):void");
    }

    public final void OooOo00(C4697OooOOOO oooOOOO) {
        C4224Wja3o2vx62 Oooo0 = Oooo0();
        Oooo0o(Oooo0, 25, new C4156OooOOoo(Oooo0, oooOOOO));
    }

    public final void OooOo0O(int i, OooOo00 oooOo00, oOOO0O0O.o0Oo0.OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        Oooo0o(Oooo00O(i, oooOo00), 1002, new R7N8DF4OVS(0));
    }

    public final void OooOo0o(int i, OooOo00 oooOo00) {
        Oooo0o(Oooo00O(i, oooOo00), IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new R7N8DF4OVS(13));
    }

    public final void OooOoO(oo000o oo000o) {
    }

    public final void OooOoO0(int i, OooOo00 oooOo00) {
        Oooo0o(Oooo00O(i, oooOo00), IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new R7N8DF4OVS(7));
    }

    public final void OooOoo(C4220OooO0Oo oooO0Oo) {
        this.listeners.Wja3o2vx62(oooO0Oo);
    }

    public final C4224Wja3o2vx62 OooOooO() {
        return Oooo000(this.mediaPeriodQueueTracker.DxDJysLV5r());
    }

    public final C4224Wja3o2vx62 OooOooo(C4204o00000oO o00000oo, int i, OooOo00 oooOo00) {
        C4204o00000oO o00000oo2 = o00000oo;
        int i2 = i;
        OooOo00 oooOo002 = o00000oo.OooO0oo() ? null : oooOo00;
        ((C4646Oooo00O) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = o00000oo2.equals(((C4159OooOo0o) this.player).Oooooo()) && i2 == ((C4159OooOo0o) this.player).OooooO0();
        long j = 0;
        if (oooOo002 == null || !oooOo002.HISPj7KHQ7()) {
            if (z) {
                j = ((C4159OooOo0o) this.player).OoooOoO();
            } else if (!o00000oo.OooO0oo()) {
                j = C4650Oooo0o0.OooOoOO(o00000oo2.OooO0o0(i2, this.window, 0).o0000oOO);
            }
        } else if (z && ((C4159OooOo0o) this.player).OoooOoo() == oooOo002.Wja3o2vx62 && ((C4159OooOo0o) this.player).Ooooo00() == oooOo002.eyd3OXAZgV) {
            j = ((C4159OooOo0o) this.player).OooooOo();
        }
        return new C4224Wja3o2vx62(elapsedRealtime, o00000oo, i, oooOo002, j, ((C4159OooOo0o) this.player).Oooooo(), ((C4159OooOo0o) this.player).OooooO0(), this.mediaPeriodQueueTracker.DxDJysLV5r(), ((C4159OooOo0o) this.player).OooooOo(), ((C4159OooOo0o) this.player).o0ooOoO());
    }

    public final C4224Wja3o2vx62 Oooo0() {
        return Oooo000(this.mediaPeriodQueueTracker.SJowARcXwM());
    }

    public final C4224Wja3o2vx62 Oooo000(OooOo00 oooOo00) {
        this.player.getClass();
        C4204o00000oO R7N8DF4OVS = oooOo00 == null ? null : this.mediaPeriodQueueTracker.R7N8DF4OVS(oooOo00);
        if (oooOo00 != null && R7N8DF4OVS != null) {
            return OooOooo(R7N8DF4OVS, R7N8DF4OVS.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period).o0000OOO, oooOo00);
        }
        int OooooO0 = ((C4159OooOo0o) this.player).OooooO0();
        C4204o00000oO Oooooo = ((C4159OooOo0o) this.player).Oooooo();
        if (OooooO0 >= Oooooo.OooO0oO()) {
            Oooooo = C4204o00000oO.o0000OO0;
        }
        return OooOooo(Oooooo, OooooO0, (OooOo00) null);
    }

    public final C4224Wja3o2vx62 Oooo00O(int i, OooOo00 oooOo00) {
        this.player.getClass();
        C4204o00000oO o00000oo = C4204o00000oO.o0000OO0;
        if (oooOo00 != null) {
            return this.mediaPeriodQueueTracker.R7N8DF4OVS(oooOo00) != null ? Oooo000(oooOo00) : OooOooo(o00000oo, i, oooOo00);
        }
        C4204o00000oO Oooooo = ((C4159OooOo0o) this.player).Oooooo();
        if (i < Oooooo.OooO0oO()) {
            o00000oo = Oooooo;
        }
        return OooOooo(o00000oo, i, (OooOo00) null);
    }

    public final C4224Wja3o2vx62 Oooo00o() {
        return Oooo000(this.mediaPeriodQueueTracker.cWbN6pumKk());
    }

    public final void Oooo0O0() {
        if (!this.isSeeking) {
            C4224Wja3o2vx62 OooOooO = OooOooO();
            this.isSeeking = true;
            Oooo0o(OooOooO, -1, new C3962HISPj7KHQ7(29));
        }
    }

    public final void Oooo0OO(int i, long j, long j2) {
        C4224Wja3o2vx62 Oooo000 = Oooo000(this.mediaPeriodQueueTracker.BsUTWEAMAI());
        Oooo0o(Oooo000, 1006, new C1940OooO0O0(Oooo000, j, j2, i, 2));
    }

    public final void Oooo0o(C4224Wja3o2vx62 wja3o2vx62, int i, OooOO0O oooOO0O) {
        this.eventTimes.put(i, wja3o2vx62);
        this.listeners.SJowARcXwM(i, oooOO0O);
    }

    public final void Oooo0o0() {
        OooOO0 oooOO0 = this.handler;
        C3607eyd3OXAZgV.OooO0o0(oooOO0);
        ((Oooo0) oooOO0).cWbN6pumKk(new C3381OooO0Oo(this, 29));
    }

    public final void Oooo0oO(C4209o0ooOO0 o0oooo0, Looper looper) {
        C3607eyd3OXAZgV.OooO0Oo(this.player == null || this.mediaPeriodQueueTracker.mediaPeriodQueue.isEmpty());
        this.player = o0oooo0;
        this.handler = ((C4646Oooo00O) this.clock).HISPj7KHQ7(looper, (Handler.Callback) null);
        this.listeners = this.listeners.eyd3OXAZgV(looper, new BsUTWEAMAI(23, this, o0oooo0));
    }

    public final void Oooo0oo(ImmutableList immutableList, OooOo00 oooOo00) {
        cWbN6pumKk cwbn6pumkk = this.mediaPeriodQueueTracker;
        C4209o0ooOO0 o0oooo0 = this.player;
        o0oooo0.getClass();
        cwbn6pumkk.OooO0O0(immutableList, oooOo00, o0oooo0);
    }

    public final void OyIbF7L6XB(boolean z) {
        Oooo0o(OooOooO(), 7, new R7N8DF4OVS(2));
    }

    public final void R7N8DF4OVS(boolean z) {
        C4224Wja3o2vx62 OooOooO = OooOooO();
        Oooo0o(OooOooO, 3, new BsUTWEAMAI(OooOooO, z));
    }

    public final void SJowARcXwM(float f) {
        Oooo0o(Oooo0(), 22, new BsUTWEAMAI(24));
    }

    public final void Wja3o2vx62(int i) {
        Oooo0o(OooOooO(), 4, new BsUTWEAMAI(8));
    }

    public final void cWbN6pumKk(int i, boolean z) {
        Oooo0o(OooOooO(), 5, new BsUTWEAMAI(4));
    }

    public final void eyd3OXAZgV(int i) {
        cWbN6pumKk cwbn6pumkk = this.mediaPeriodQueueTracker;
        C4209o0ooOO0 o0oooo0 = this.player;
        o0oooo0.getClass();
        cwbn6pumkk.OooO0OO(o0oooo0);
        Oooo0o(OooOooO(), 0, new BsUTWEAMAI(22));
    }

    public final void onCues(List list) {
        C4224Wja3o2vx62 OooOooO = OooOooO();
        Oooo0o(OooOooO, 27, new C1955R7N8DF4OVS(OooOooO, list, 4));
    }

    public final void onPlayerStateChanged(boolean z, int i) {
        Oooo0o(OooOooO(), -1, new C3962HISPj7KHQ7(28));
    }

    public final void onRenderedFirstFrame() {
    }

    public final void onRepeatModeChanged(int i) {
        Oooo0o(OooOooO(), 8, new BsUTWEAMAI(13));
    }

    public final void onSeekProcessed() {
        Oooo0o(OooOooO(), -1, new BsUTWEAMAI(0));
    }

    public final void onShuffleModeEnabledChanged(boolean z) {
        Oooo0o(OooOooO(), 9, new R7N8DF4OVS(15));
    }
}
