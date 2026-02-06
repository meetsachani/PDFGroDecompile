package oOOO0O0O.o0OOo0OO;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import oOOO0O0O.o00O00o.C1944OooO0o0;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0Oo0.C4512OooOOo;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

public final class OooO00o implements OooO0o {
    public static final C1944OooO0o0 HISPj7KHQ7 = new C1944OooO0o0(3);
    private static final Random RANDOM = new Random();
    private static final int SESSION_ID_LENGTH = 12;
    @Nullable
    private String currentSessionId;
    private C4204o00000oO currentTimeline = C4204o00000oO.o0000OO0;
    private C4221OooO0o0 listener;
    /* access modifiers changed from: private */
    public final C4203o00000o0 period = new C4203o00000o0();
    private final C5382OooOo sessionIdGenerator = HISPj7KHQ7;
    private final HashMap<String, OyIbF7L6XB> sessions = new HashMap<>();
    /* access modifiers changed from: private */
    public final o0000Ooo window = new o0000Ooo();

    public static String HISPj7KHQ7() {
        byte[] bArr = new byte[12];
        RANDOM.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    public final synchronized String BsUTWEAMAI() {
        return this.currentSessionId;
    }

    public final synchronized void DxDJysLV5r(C4224Wja3o2vx62 wja3o2vx62) {
        C4221OooO0o0 oooO0o0;
        this.currentSessionId = null;
        Iterator<OyIbF7L6XB> it2 = this.sessions.values().iterator();
        while (it2.hasNext()) {
            OyIbF7L6XB next = it2.next();
            it2.remove();
            if (next.isCreated && (oooO0o0 = this.listener) != null) {
                ((C4220OooO0Oo) oooO0o0).OooO0OO(wja3o2vx62, next.sessionId);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0040, code lost:
        if (r7.DxDJysLV5r.DxDJysLV5r < oOOO0O0O.o0OOo0OO.OyIbF7L6XB.Wja3o2vx62(r0)) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0043, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void OooO00o(oOOO0O0O.o0OOo0OO.C4224Wja3o2vx62 r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            oOOO0O0O.o0OOo0OO.OooO0o0 r0 = r6.listener     // Catch:{ all -> 0x0033 }
            r0.getClass()     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0O.o00000oO r0 = r7.Wja3o2vx62     // Catch:{ all -> 0x0033 }
            boolean r0 = r0.OooO0oo()     // Catch:{ all -> 0x0033 }
            if (r0 == 0) goto L_0x0010
            monitor-exit(r6)
            return
        L_0x0010:
            java.util.HashMap<java.lang.String, oOOO0O0O.o0OOo0OO.OyIbF7L6XB> r0 = r6.sessions     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r6.currentSessionId     // Catch:{ all -> 0x0033 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OyIbF7L6XB r0 = (oOOO0O0O.o0OOo0OO.OyIbF7L6XB) r0     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0Oo0.OooOo00 r1 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x0044
            if (r0 == 0) goto L_0x0044
            long r1 = r0.windowSequenceNumber     // Catch:{ all -> 0x0033 }
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0036
            int r0 = r0.windowIndex     // Catch:{ all -> 0x0033 }
            int r1 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0033 }
            if (r0 == r1) goto L_0x0044
            goto L_0x0042
        L_0x0033:
            r7 = move-exception
            goto L_0x00d8
        L_0x0036:
            oOOO0O0O.o0Oo0.OooOo00 r1 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            long r1 = r1.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            long r3 = r0.windowSequenceNumber     // Catch:{ all -> 0x0033 }
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0044
        L_0x0042:
            monitor-exit(r6)
            return
        L_0x0044:
            int r0 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0Oo0.OooOo00 r1 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OyIbF7L6XB r0 = r6.R7N8DF4OVS(r0, r1)     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = r6.currentSessionId     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x0056
            java.lang.String r1 = r0.sessionId     // Catch:{ all -> 0x0033 }
            r6.currentSessionId = r1     // Catch:{ all -> 0x0033 }
        L_0x0056:
            oOOO0O0O.o0Oo0.OooOo00 r1 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x00a8
            boolean r1 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x00a8
            oOOO0O0O.o0Oo0.OooOo00 r1 = new oOOO0O0O.o0Oo0.OooOo00     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0Oo0.OooOo00 r2 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            java.lang.Object r3 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0033 }
            long r4 = r2.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            int r2 = r2.Wja3o2vx62     // Catch:{ all -> 0x0033 }
            r1.<init>(r3, r4, r2)     // Catch:{ all -> 0x0033 }
            int r2 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OyIbF7L6XB r1 = r6.R7N8DF4OVS(r2, r1)     // Catch:{ all -> 0x0033 }
            boolean r2 = r1.isCreated     // Catch:{ all -> 0x0033 }
            if (r2 != 0) goto L_0x00a8
            r1.isCreated = true     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0O.o00000oO r1 = r7.Wja3o2vx62     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0Oo0.OooOo00 r2 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            java.lang.Object r2 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r6.period     // Catch:{ all -> 0x0033 }
            r1.SJowARcXwM(r2, r3)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r6.period     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0Oo0.OooOo00 r2 = r7.DxDJysLV5r     // Catch:{ all -> 0x0033 }
            int r2 = r2.Wja3o2vx62     // Catch:{ all -> 0x0033 }
            long r1 = r1.R7N8DF4OVS(r2)     // Catch:{ all -> 0x0033 }
            long r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r1)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r6.period     // Catch:{ all -> 0x0033 }
            long r3 = r3.o0000Oo0     // Catch:{ all -> 0x0033 }
            long r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r3)     // Catch:{ all -> 0x0033 }
            long r1 = r1 + r3
            r3 = 0
            java.lang.Math.max(r3, r1)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OooO0o0 r1 = r6.listener     // Catch:{ all -> 0x0033 }
            r1.getClass()     // Catch:{ all -> 0x0033 }
        L_0x00a8:
            boolean r1 = r0.isCreated     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x00b6
            r0.isCreated = true     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OooO0o0 r1 = r6.listener     // Catch:{ all -> 0x0033 }
            r1.getClass()     // Catch:{ all -> 0x0033 }
        L_0x00b6:
            java.lang.String r1 = r0.sessionId     // Catch:{ all -> 0x0033 }
            java.lang.String r2 = r6.currentSessionId     // Catch:{ all -> 0x0033 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x00d6
            boolean r1 = r0.isActive     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x00d6
            r0.isActive = true     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OooO0o0 r1 = r6.listener     // Catch:{ all -> 0x0033 }
            java.lang.String r0 = r0.sessionId     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0OOo0OO.OooO0Oo r1 = (oOOO0O0O.o0OOo0OO.C4220OooO0Oo) r1     // Catch:{ all -> 0x0033 }
            r1.OooO0O0(r7, r0)     // Catch:{ all -> 0x0033 }
        L_0x00d6:
            monitor-exit(r6)
            return
        L_0x00d8:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0OO.OooO00o.OooO00o(oOOO0O0O.o0OOo0OO.Wja3o2vx62):void");
    }

    public final synchronized void OooO0O0(C4224Wja3o2vx62 wja3o2vx62, int i) {
        try {
            this.listener.getClass();
            boolean z = i == 0;
            Iterator<OyIbF7L6XB> it2 = this.sessions.values().iterator();
            while (it2.hasNext()) {
                OyIbF7L6XB next = it2.next();
                if (next.OooO00o(wja3o2vx62)) {
                    it2.remove();
                    if (next.isCreated) {
                        boolean equals = next.sessionId.equals(this.currentSessionId);
                        if (z && equals) {
                            boolean R7N8DF4OVS = next.isActive;
                        }
                        if (equals) {
                            this.currentSessionId = null;
                        }
                        ((C4220OooO0Oo) this.listener).OooO0OO(wja3o2vx62, next.sessionId);
                    }
                }
            }
            OyIbF7L6XB(wja3o2vx62);
        } finally {
        }
    }

    public final synchronized void OooO0OO(C4224Wja3o2vx62 wja3o2vx62) {
        try {
            this.listener.getClass();
            C4204o00000oO o00000oo = this.currentTimeline;
            this.currentTimeline = wja3o2vx62.Wja3o2vx62;
            Iterator<OyIbF7L6XB> it2 = this.sessions.values().iterator();
            while (it2.hasNext()) {
                OyIbF7L6XB next = it2.next();
                if (next.OooO0OO(o00000oo, this.currentTimeline)) {
                    if (next.OooO00o(wja3o2vx62)) {
                    }
                }
                it2.remove();
                if (next.isCreated) {
                    if (next.sessionId.equals(this.currentSessionId)) {
                        this.currentSessionId = null;
                    }
                    ((C4220OooO0Oo) this.listener).OooO0OO(wja3o2vx62, next.sessionId);
                }
            }
            OyIbF7L6XB(wja3o2vx62);
        } finally {
        }
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [oOOO0O0O.o0Oo0.OooOo00, oOOO0O0O.o0Oo0.OooOOo] */
    public final void OyIbF7L6XB(C4224Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.Wja3o2vx62.OooO0oo()) {
            this.currentSessionId = null;
            return;
        }
        OyIbF7L6XB oyIbF7L6XB = this.sessions.get(this.currentSessionId);
        int i = wja3o2vx62.eyd3OXAZgV;
        OooOo00 oooOo00 = wja3o2vx62.DxDJysLV5r;
        this.currentSessionId = R7N8DF4OVS(i, oooOo00).sessionId;
        OooO00o(wja3o2vx62);
        if (oooOo00 != null && oooOo00.HISPj7KHQ7()) {
            long j = oooOo00.DxDJysLV5r;
            if (oyIbF7L6XB == null || oyIbF7L6XB.windowSequenceNumber != j || oyIbF7L6XB.adMediaPeriodId == null || oyIbF7L6XB.adMediaPeriodId.Wja3o2vx62 != oooOo00.Wja3o2vx62 || oyIbF7L6XB.adMediaPeriodId.eyd3OXAZgV != oooOo00.eyd3OXAZgV) {
                R7N8DF4OVS(i, new C4512OooOOo(oooOo00.HISPj7KHQ7, j));
                this.listener.getClass();
            }
        }
    }

    public final OyIbF7L6XB R7N8DF4OVS(int i, OooOo00 oooOo00) {
        int i2;
        OyIbF7L6XB oyIbF7L6XB = null;
        long j = Long.MAX_VALUE;
        for (OyIbF7L6XB next : this.sessions.values()) {
            next.OooO0O0(i, oooOo00);
            if (next.OyIbF7L6XB(i, oooOo00)) {
                long Wja3o2vx62 = next.windowSequenceNumber;
                if (Wja3o2vx62 == -1 || Wja3o2vx62 < j) {
                    oyIbF7L6XB = next;
                    j = Wja3o2vx62;
                } else if (i2 == 0) {
                    int i3 = C4650Oooo0o0.HISPj7KHQ7;
                    if (!(oyIbF7L6XB.adMediaPeriodId == null || next.adMediaPeriodId == null)) {
                        oyIbF7L6XB = next;
                    }
                }
            }
        }
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB;
        }
        String str = (String) this.sessionIdGenerator.get();
        OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB(this, str, i, oooOo00);
        this.sessions.put(str, oyIbF7L6XB2);
        return oyIbF7L6XB2;
    }

    public final void SJowARcXwM(C4221OooO0o0 oooO0o0) {
        this.listener = oooO0o0;
    }

    public final synchronized String cWbN6pumKk(C4204o00000oO o00000oo, OooOo00 oooOo00) {
        return R7N8DF4OVS(o00000oo.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period).o0000OOO, oooOo00).sessionId;
    }
}
