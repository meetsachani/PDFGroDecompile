package oOOO0O0O.oO00oOOo;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00oO0.o0000OOO;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7527eyd3OXAZgV {
    @NotNull
    public static final C7525Wja3o2vx62 Companion = new C7525Wja3o2vx62((C8263OyIbF7L6XB) null);
    private final int sessionCount;
    private long sessionCreationTime;
    private int sessionDepthCounter;
    private long sessionDuration;
    @NotNull
    private final String sessionId;
    @NotNull
    private List<C7524SJowARcXwM> signaledAd;
    @NotNull
    private List<o0000OOO> unclosedAd;

    public C7527eyd3OXAZgV(int i) {
        this.sessionCount = i;
        this.sessionId = OooOOO0.cWbN6pumKk("randomUUID().toString()");
        this.sessionCreationTime = System.currentTimeMillis() / 1000;
        this.signaledAd = new ArrayList();
        this.unclosedAd = new ArrayList();
    }

    public static /* synthetic */ C7527eyd3OXAZgV copy$default(C7527eyd3OXAZgV eyd3oxazgv, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = eyd3oxazgv.sessionCount;
        }
        return eyd3oxazgv.copy(i);
    }

    public static /* synthetic */ void getSessionCount$annotations() {
    }

    public static /* synthetic */ void getSessionCreationTime$annotations() {
    }

    public static /* synthetic */ void getSessionDepthCounter$annotations() {
    }

    public static /* synthetic */ void getSessionDuration$annotations() {
    }

    public static /* synthetic */ void getSessionId$annotations() {
    }

    public static /* synthetic */ void getSignaledAd$annotations() {
    }

    public static /* synthetic */ void getUnclosedAd$annotations() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x002f, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1) == false) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void write$Self(@org.jetbrains.annotations.NotNull oOOO0O0O.oO00oOOo.C7527eyd3OXAZgV r6, @org.jetbrains.annotations.NotNull oOOO0O0O.oO0oo.C8535Wja3o2vx62 r7, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.SerialDescriptor r8) {
        /*
            java.lang.String r0 = "self"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "output"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "serialDesc"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            r0 = 0
            int r1 = r6.sessionCount
            r7.OooOOO0(r0, r1, r8)
            boolean r0 = r7.OooO0o(r8)
            if (r0 == 0) goto L_0x001c
            goto L_0x0031
        L_0x001c:
            java.lang.String r0 = r6.sessionId
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "randomUUID().toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 != 0) goto L_0x0037
        L_0x0031:
            java.lang.String r0 = r6.sessionId
            r1 = 1
            r7.OooOOo0(r8, r1, r0)
        L_0x0037:
            boolean r0 = r7.OooO0o(r8)
            if (r0 == 0) goto L_0x003e
            goto L_0x004b
        L_0x003e:
            long r0 = r6.sessionCreationTime
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0051
        L_0x004b:
            long r0 = r6.sessionCreationTime
            r2 = 2
            r7.OooOo0O(r8, r2, r0)
        L_0x0051:
            boolean r0 = r7.OooO0o(r8)
            if (r0 == 0) goto L_0x0058
            goto L_0x0065
        L_0x0058:
            java.util.List<oOOO0O0O.oO00oOOo.SJowARcXwM> r0 = r6.signaledAd
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 != 0) goto L_0x0072
        L_0x0065:
            oOOO0O0O.oO0ooO00.DxDJysLV5r r0 = new oOOO0O0O.oO0ooO00.DxDJysLV5r
            oOOO0O0O.oO00oOOo.R7N8DF4OVS r1 = oOOO0O0O.oO00oOOo.C7523R7N8DF4OVS.INSTANCE
            r0.<init>(r1)
            java.util.List<oOOO0O0O.oO00oOOo.SJowARcXwM> r1 = r6.signaledAd
            r2 = 3
            r7.cWbN6pumKk(r8, r2, r0, r1)
        L_0x0072:
            boolean r0 = r7.OooO0o(r8)
            if (r0 == 0) goto L_0x0079
            goto L_0x0081
        L_0x0079:
            long r0 = r6.sessionDuration
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0087
        L_0x0081:
            long r0 = r6.sessionDuration
            r2 = 4
            r7.OooOo0O(r8, r2, r0)
        L_0x0087:
            boolean r0 = r7.OooO0o(r8)
            if (r0 == 0) goto L_0x008e
            goto L_0x0092
        L_0x008e:
            int r0 = r6.sessionDepthCounter
            if (r0 == 0) goto L_0x0098
        L_0x0092:
            int r0 = r6.sessionDepthCounter
            r1 = 5
            r7.OooOOO0(r1, r0, r8)
        L_0x0098:
            boolean r0 = r7.OooO0o(r8)
            if (r0 == 0) goto L_0x009f
            goto L_0x00ac
        L_0x009f:
            java.util.List<oOOO0O0O.oO00oO0.o0000OOO> r0 = r6.unclosedAd
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 != 0) goto L_0x00b9
        L_0x00ac:
            oOOO0O0O.oO0ooO00.DxDJysLV5r r0 = new oOOO0O0O.oO0ooO00.DxDJysLV5r
            oOOO0O0O.oO00oO0.o0000OO0 r1 = oOOO0O0O.oO00oO0.o0000OO0.INSTANCE
            r0.<init>(r1)
            java.util.List<oOOO0O0O.oO00oO0.o0000OOO> r6 = r6.unclosedAd
            r1 = 6
            r7.cWbN6pumKk(r8, r1, r0, r6)
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oOOo.C7527eyd3OXAZgV.write$Self(oOOO0O0O.oO00oOOo.eyd3OXAZgV, oOOO0O0O.oO0oo.Wja3o2vx62, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    public final int component1() {
        return this.sessionCount;
    }

    @NotNull
    public final C7527eyd3OXAZgV copy(int i) {
        return new C7527eyd3OXAZgV(i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7527eyd3OXAZgV) && this.sessionCount == ((C7527eyd3OXAZgV) obj).sessionCount;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionCreationTime() {
        return this.sessionCreationTime;
    }

    public final int getSessionDepthCounter() {
        return this.sessionDepthCounter;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final List<C7524SJowARcXwM> getSignaledAd() {
        return this.signaledAd;
    }

    @NotNull
    public final List<o0000OOO> getUnclosedAd() {
        return this.unclosedAd;
    }

    public int hashCode() {
        return Integer.hashCode(this.sessionCount);
    }

    public final void setSessionCreationTime(long j) {
        this.sessionCreationTime = j;
    }

    public final void setSessionDepthCounter(int i) {
        this.sessionDepthCounter = i;
    }

    public final void setSessionDuration(long j) {
        this.sessionDuration = j;
    }

    public final void setSignaledAd(@NotNull List<C7524SJowARcXwM> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.signaledAd = list;
    }

    public final void setUnclosedAd(@NotNull List<o0000OOO> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.unclosedAd = list;
    }

    @NotNull
    public String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("SessionData(sessionCount="), this.sessionCount, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7527eyd3OXAZgV(int i, int i2, String str, long j, List list, long j2, int i3, List list2, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.sessionCount = i2;
            if ((i & 2) == 0) {
                this.sessionId = OooOOO0.cWbN6pumKk("randomUUID().toString()");
            } else {
                this.sessionId = str;
            }
            if ((i & 4) == 0) {
                this.sessionCreationTime = System.currentTimeMillis() / 1000;
            } else {
                this.sessionCreationTime = j;
            }
            if ((i & 8) == 0) {
                this.signaledAd = new ArrayList();
            } else {
                this.signaledAd = list;
            }
            if ((i & 16) == 0) {
                this.sessionDuration = 0;
            } else {
                this.sessionDuration = j2;
            }
            if ((i & 32) == 0) {
                this.sessionDepthCounter = 0;
            } else {
                this.sessionDepthCounter = i3;
            }
            if ((i & 64) == 0) {
                this.unclosedAd = new ArrayList();
            } else {
                this.unclosedAd = list2;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, C7522HISPj7KHQ7.INSTANCE.getDescriptor());
            throw null;
        }
    }
}
