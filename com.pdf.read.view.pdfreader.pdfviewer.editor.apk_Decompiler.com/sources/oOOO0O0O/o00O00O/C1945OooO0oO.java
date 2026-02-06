package oOOO0O0O.o00O00o;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

/* renamed from: oOOO0O0O.o00O00o.OooO0oO  reason: case insensitive filesystem */
public final class C1945OooO0oO implements C1950OooOOO {
    public static final C1944OooO0o0 HISPj7KHQ7 = new C1944OooO0o0(0);
    private static final Random RANDOM = new Random();
    private static final int SESSION_ID_LENGTH = 12;
    private String currentSessionId;
    private C1898OoooOO0 currentTimeline = C1898OoooOO0.HISPj7KHQ7;
    private long lastRemovedCurrentWindowSequenceNumber = -1;
    private C1951OooOOO0 listener;
    /* access modifiers changed from: private */
    public final C1897OoooO0O period = new C1897OoooO0O();
    private final C5382OooOo sessionIdGenerator = HISPj7KHQ7;
    private final HashMap<String, C1943OooO0o> sessions = new HashMap<>();
    /* access modifiers changed from: private */
    public final C1894OoooO window = new C1894OoooO();

    public static String HISPj7KHQ7() {
        byte[] bArr = new byte[12];
        RANDOM.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    public final synchronized void BsUTWEAMAI(C1957Wja3o2vx62 wja3o2vx62) {
        C1951OooOOO0 oooOOO0;
        try {
            String str = this.currentSessionId;
            if (str != null) {
                C1943OooO0o oooO0o = this.sessions.get(str);
                oooO0o.getClass();
                DxDJysLV5r(oooO0o);
            }
            Iterator<C1943OooO0o> it2 = this.sessions.values().iterator();
            while (it2.hasNext()) {
                C1943OooO0o next = it2.next();
                it2.remove();
                if (next.isCreated && (oooOOO0 = this.listener) != null) {
                    ((C1949OooOO0o) oooOOO0).OooO0OO(wja3o2vx62, next.sessionId);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void DxDJysLV5r(C1943OooO0o oooO0o) {
        if (oooO0o.windowSequenceNumber != -1) {
            this.lastRemovedCurrentWindowSequenceNumber = oooO0o.windowSequenceNumber;
        }
        this.currentSessionId = null;
    }

    public final void OooO00o(C1951OooOOO0 oooOOO0) {
        this.listener = oooOOO0;
    }

    public final void OooO0O0(C1957Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.Wja3o2vx62.OooO0oo()) {
            String str = this.currentSessionId;
            if (str != null) {
                C1943OooO0o oooO0o = this.sessions.get(str);
                oooO0o.getClass();
                DxDJysLV5r(oooO0o);
                return;
            }
            return;
        }
        C1943OooO0o oooO0o2 = this.sessions.get(this.currentSessionId);
        int i = wja3o2vx62.eyd3OXAZgV;
        C2091OooOoO0 oooOoO0 = wja3o2vx62.DxDJysLV5r;
        this.currentSessionId = SJowARcXwM(i, oooOoO0).sessionId;
        OooO0OO(wja3o2vx62);
        if (oooOoO0 != null && oooOoO0.Wja3o2vx62()) {
            long j = oooOoO0.DxDJysLV5r;
            if (oooO0o2 == null || oooO0o2.windowSequenceNumber != j || oooO0o2.adMediaPeriodId == null || oooO0o2.adMediaPeriodId.Wja3o2vx62 != oooOoO0.Wja3o2vx62 || oooO0o2.adMediaPeriodId.eyd3OXAZgV != oooOoO0.eyd3OXAZgV) {
                SJowARcXwM(i, new C2091OooOoO0(oooOoO0.HISPj7KHQ7, j));
                this.listener.getClass();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d6, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void OooO0OO(oOOO0O0O.o00O00o.C1957Wja3o2vx62 r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            oOOO0O0O.o00O00o.OooOOO0 r0 = r6.listener     // Catch:{ all -> 0x0040 }
            r0.getClass()     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O000.OoooOO0 r0 = r7.Wja3o2vx62     // Catch:{ all -> 0x0040 }
            boolean r0 = r0.OooO0oo()     // Catch:{ all -> 0x0040 }
            if (r0 == 0) goto L_0x0010
            monitor-exit(r6)
            return
        L_0x0010:
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r7.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            if (r0 == 0) goto L_0x0043
            long r0 = r0.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            long r2 = r6.cWbN6pumKk()     // Catch:{ all -> 0x0040 }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0020
            monitor-exit(r6)
            return
        L_0x0020:
            java.util.HashMap<java.lang.String, oOOO0O0O.o00O00o.OooO0o> r0 = r6.sessions     // Catch:{ all -> 0x0040 }
            java.lang.String r1 = r6.currentSessionId     // Catch:{ all -> 0x0040 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooO0o r0 = (oOOO0O0O.o00O00o.C1943OooO0o) r0     // Catch:{ all -> 0x0040 }
            if (r0 == 0) goto L_0x0043
            long r1 = r0.windowSequenceNumber     // Catch:{ all -> 0x0040 }
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0043
            int r0 = r0.windowIndex     // Catch:{ all -> 0x0040 }
            int r1 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0040 }
            if (r0 == r1) goto L_0x0043
            monitor-exit(r6)
            return
        L_0x0040:
            r7 = move-exception
            goto L_0x00d7
        L_0x0043:
            int r0 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r7.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooO0o r0 = r6.SJowARcXwM(r0, r1)     // Catch:{ all -> 0x0040 }
            java.lang.String r1 = r6.currentSessionId     // Catch:{ all -> 0x0040 }
            if (r1 != 0) goto L_0x0055
            java.lang.String r1 = r0.sessionId     // Catch:{ all -> 0x0040 }
            r6.currentSessionId = r1     // Catch:{ all -> 0x0040 }
        L_0x0055:
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r7.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            if (r1 == 0) goto L_0x00a7
            boolean r1 = r1.Wja3o2vx62()     // Catch:{ all -> 0x0040 }
            if (r1 == 0) goto L_0x00a7
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = new oOOO0O0O.o00O0OO0.OooOoO0     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r7.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            java.lang.Object r3 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0040 }
            long r4 = r2.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            int r2 = r2.Wja3o2vx62     // Catch:{ all -> 0x0040 }
            r1.<init>(r3, r4, r2)     // Catch:{ all -> 0x0040 }
            int r2 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooO0o r1 = r6.SJowARcXwM(r2, r1)     // Catch:{ all -> 0x0040 }
            boolean r2 = r1.isCreated     // Catch:{ all -> 0x0040 }
            if (r2 != 0) goto L_0x00a7
            r1.isCreated = true     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O000.OoooOO0 r1 = r7.Wja3o2vx62     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r7.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            java.lang.Object r2 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O000.OoooO0O r3 = r6.period     // Catch:{ all -> 0x0040 }
            r1.SJowARcXwM(r2, r3)     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O000.OoooO0O r1 = r6.period     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r7.DxDJysLV5r     // Catch:{ all -> 0x0040 }
            int r2 = r2.Wja3o2vx62     // Catch:{ all -> 0x0040 }
            long r1 = r1.R7N8DF4OVS(r2)     // Catch:{ all -> 0x0040 }
            long r1 = oOOO0O0O.o00O00O.C1919OooOo0o.Oooo000(r1)     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O000.OoooO0O r3 = r6.period     // Catch:{ all -> 0x0040 }
            long r3 = r3.BsUTWEAMAI     // Catch:{ all -> 0x0040 }
            long r3 = oOOO0O0O.o00O00O.C1919OooOo0o.Oooo000(r3)     // Catch:{ all -> 0x0040 }
            long r1 = r1 + r3
            r3 = 0
            java.lang.Math.max(r3, r1)     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooOOO0 r1 = r6.listener     // Catch:{ all -> 0x0040 }
            r1.getClass()     // Catch:{ all -> 0x0040 }
        L_0x00a7:
            boolean r1 = r0.isCreated     // Catch:{ all -> 0x0040 }
            if (r1 != 0) goto L_0x00b5
            r0.isCreated = true     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooOOO0 r1 = r6.listener     // Catch:{ all -> 0x0040 }
            r1.getClass()     // Catch:{ all -> 0x0040 }
        L_0x00b5:
            java.lang.String r1 = r0.sessionId     // Catch:{ all -> 0x0040 }
            java.lang.String r2 = r6.currentSessionId     // Catch:{ all -> 0x0040 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0040 }
            if (r1 == 0) goto L_0x00d5
            boolean r1 = r0.isActive     // Catch:{ all -> 0x0040 }
            if (r1 != 0) goto L_0x00d5
            r0.isActive = true     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooOOO0 r1 = r6.listener     // Catch:{ all -> 0x0040 }
            java.lang.String r0 = r0.sessionId     // Catch:{ all -> 0x0040 }
            oOOO0O0O.o00O00o.OooOO0o r1 = (oOOO0O0O.o00O00o.C1949OooOO0o) r1     // Catch:{ all -> 0x0040 }
            r1.OooO0O0(r7, r0)     // Catch:{ all -> 0x0040 }
        L_0x00d5:
            monitor-exit(r6)
            return
        L_0x00d7:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o.C1945OooO0oO.OooO0OO(oOOO0O0O.o00O00o.Wja3o2vx62):void");
    }

    public final synchronized void OooO0Oo(C1957Wja3o2vx62 wja3o2vx62, int i) {
        try {
            this.listener.getClass();
            boolean z = i == 0;
            Iterator<C1943OooO0o> it2 = this.sessions.values().iterator();
            while (it2.hasNext()) {
                C1943OooO0o next = it2.next();
                if (next.OooO00o(wja3o2vx62)) {
                    it2.remove();
                    if (next.isCreated) {
                        boolean equals = next.sessionId.equals(this.currentSessionId);
                        if (z && equals) {
                            boolean R7N8DF4OVS = next.isActive;
                        }
                        if (equals) {
                            DxDJysLV5r(next);
                        }
                        ((C1949OooOO0o) this.listener).OooO0OO(wja3o2vx62, next.sessionId);
                    }
                }
            }
            OooO0O0(wja3o2vx62);
        } finally {
        }
    }

    public final synchronized void OooO0o0(C1957Wja3o2vx62 wja3o2vx62) {
        try {
            this.listener.getClass();
            C1898OoooOO0 ooooOO0 = this.currentTimeline;
            this.currentTimeline = wja3o2vx62.Wja3o2vx62;
            Iterator<C1943OooO0o> it2 = this.sessions.values().iterator();
            while (it2.hasNext()) {
                C1943OooO0o next = it2.next();
                if (next.OooO0OO(ooooOO0, this.currentTimeline)) {
                    if (next.OooO00o(wja3o2vx62)) {
                    }
                }
                it2.remove();
                if (next.isCreated) {
                    if (next.sessionId.equals(this.currentSessionId)) {
                        DxDJysLV5r(next);
                    }
                    ((C1949OooOO0o) this.listener).OooO0OO(wja3o2vx62, next.sessionId);
                }
            }
            OooO0O0(wja3o2vx62);
        } finally {
        }
    }

    public final synchronized String OyIbF7L6XB(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0) {
        return SJowARcXwM(ooooOO0.SJowARcXwM(oooOoO0.HISPj7KHQ7, this.period).eyd3OXAZgV, oooOoO0).sessionId;
    }

    public final synchronized String R7N8DF4OVS() {
        return this.currentSessionId;
    }

    public final C1943OooO0o SJowARcXwM(int i, C2091OooOoO0 oooOoO0) {
        int i2;
        C1943OooO0o oooO0o = null;
        long j = Long.MAX_VALUE;
        for (C1943OooO0o next : this.sessions.values()) {
            next.OooO0O0(i, oooOoO0);
            if (next.OyIbF7L6XB(i, oooOoO0)) {
                long Wja3o2vx62 = next.windowSequenceNumber;
                if (Wja3o2vx62 == -1 || Wja3o2vx62 < j) {
                    oooO0o = next;
                    j = Wja3o2vx62;
                } else if (i2 == 0) {
                    int i3 = C1919OooOo0o.HISPj7KHQ7;
                    if (!(oooO0o.adMediaPeriodId == null || next.adMediaPeriodId == null)) {
                        oooO0o = next;
                    }
                }
            }
        }
        if (oooO0o != null) {
            return oooO0o;
        }
        String str = (String) this.sessionIdGenerator.get();
        C1943OooO0o oooO0o2 = new C1943OooO0o(this, str, i, oooOoO0);
        this.sessions.put(str, oooO0o2);
        return oooO0o2;
    }

    public final long cWbN6pumKk() {
        C1943OooO0o oooO0o = this.sessions.get(this.currentSessionId);
        return (oooO0o == null || oooO0o.windowSequenceNumber == -1) ? this.lastRemovedCurrentWindowSequenceNumber + 1 : oooO0o.windowSequenceNumber;
    }
}
