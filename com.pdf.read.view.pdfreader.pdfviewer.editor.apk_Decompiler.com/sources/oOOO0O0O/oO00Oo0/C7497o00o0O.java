package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.o00o0O  reason: case insensitive filesystem */
public final class C7497o00o0O {
    @NotNull
    public static final o00Ooo Companion = new o00Ooo((C8263OyIbF7L6XB) null);
    @Nullable
    private final String adsEndpoint;
    @Nullable
    private final String errorLogsEndpoint;
    @Nullable
    private final String metricsEndpoint;
    @Nullable
    private final String mraidEndpoint;
    @Nullable
    private final String riEndpoint;

    public C7497o00o0O() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7497o00o0O copy$default(C7497o00o0O o00o0o, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o00o0o.adsEndpoint;
        }
        if ((i & 2) != 0) {
            str2 = o00o0o.riEndpoint;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = o00o0o.errorLogsEndpoint;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = o00o0o.metricsEndpoint;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = o00o0o.mraidEndpoint;
        }
        return o00o0o.copy(str, str6, str7, str8, str5);
    }

    public static /* synthetic */ void getAdsEndpoint$annotations() {
    }

    public static /* synthetic */ void getErrorLogsEndpoint$annotations() {
    }

    public static /* synthetic */ void getMetricsEndpoint$annotations() {
    }

    public static /* synthetic */ void getMraidEndpoint$annotations() {
    }

    public static /* synthetic */ void getRiEndpoint$annotations() {
    }

    public static final void write$Self(@NotNull C7497o00o0O o00o0o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o00o0o, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o00o0o.adsEndpoint != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, o00o0o.adsEndpoint);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00o0o.riEndpoint != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, o00o0o.riEndpoint);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00o0o.errorLogsEndpoint != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00O0O.HISPj7KHQ7, o00o0o.errorLogsEndpoint);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00o0o.metricsEndpoint != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, o00O0O.HISPj7KHQ7, o00o0o.metricsEndpoint);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00o0o.mraidEndpoint != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, o00O0O.HISPj7KHQ7, o00o0o.mraidEndpoint);
        }
    }

    @Nullable
    public final String component1() {
        return this.adsEndpoint;
    }

    @Nullable
    public final String component2() {
        return this.riEndpoint;
    }

    @Nullable
    public final String component3() {
        return this.errorLogsEndpoint;
    }

    @Nullable
    public final String component4() {
        return this.metricsEndpoint;
    }

    @Nullable
    public final String component5() {
        return this.mraidEndpoint;
    }

    @NotNull
    public final C7497o00o0O copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        return new C7497o00o0O(str, str2, str3, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7497o00o0O)) {
            return false;
        }
        C7497o00o0O o00o0o = (C7497o00o0O) obj;
        return C8255OooO0o0.OooO0o(this.adsEndpoint, o00o0o.adsEndpoint) && C8255OooO0o0.OooO0o(this.riEndpoint, o00o0o.riEndpoint) && C8255OooO0o0.OooO0o(this.errorLogsEndpoint, o00o0o.errorLogsEndpoint) && C8255OooO0o0.OooO0o(this.metricsEndpoint, o00o0o.metricsEndpoint) && C8255OooO0o0.OooO0o(this.mraidEndpoint, o00o0o.mraidEndpoint);
    }

    @Nullable
    public final String getAdsEndpoint() {
        return this.adsEndpoint;
    }

    @Nullable
    public final String getErrorLogsEndpoint() {
        return this.errorLogsEndpoint;
    }

    @Nullable
    public final String getMetricsEndpoint() {
        return this.metricsEndpoint;
    }

    @Nullable
    public final String getMraidEndpoint() {
        return this.mraidEndpoint;
    }

    @Nullable
    public final String getRiEndpoint() {
        return this.riEndpoint;
    }

    public int hashCode() {
        String str = this.adsEndpoint;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.riEndpoint;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorLogsEndpoint;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metricsEndpoint;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mraidEndpoint;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Endpoints(adsEndpoint=");
        sb.append(this.adsEndpoint);
        sb.append(", riEndpoint=");
        sb.append(this.riEndpoint);
        sb.append(", errorLogsEndpoint=");
        sb.append(this.errorLogsEndpoint);
        sb.append(", metricsEndpoint=");
        sb.append(this.metricsEndpoint);
        sb.append(", mraidEndpoint=");
        return OooOOO0.OooO0OO(sb, this.mraidEndpoint, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7497o00o0O(int i, String str, String str2, String str3, String str4, String str5, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.adsEndpoint = null;
        } else {
            this.adsEndpoint = str;
        }
        if ((i & 2) == 0) {
            this.riEndpoint = null;
        } else {
            this.riEndpoint = str2;
        }
        if ((i & 4) == 0) {
            this.errorLogsEndpoint = null;
        } else {
            this.errorLogsEndpoint = str3;
        }
        if ((i & 8) == 0) {
            this.metricsEndpoint = null;
        } else {
            this.metricsEndpoint = str4;
        }
        if ((i & 16) == 0) {
            this.mraidEndpoint = null;
        } else {
            this.mraidEndpoint = str5;
        }
    }

    public C7497o00o0O(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.adsEndpoint = str;
        this.riEndpoint = str2;
        this.errorLogsEndpoint = str3;
        this.metricsEndpoint = str4;
        this.mraidEndpoint = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ C7497o00o0O(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7497o00o0O.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
