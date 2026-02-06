package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class InternetConnectivity {
    @NotNull
    private final String connectionSpeed;
    @NotNull
    private final String connectionType;
    private final boolean isConnected;
    private final long latency;
    private final int signalStrength;
    private final long timestamp;

    public InternetConnectivity() {
        this(false, (String) null, (String) null, 0, 0, 0, 63, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ InternetConnectivity copy$default(InternetConnectivity internetConnectivity, boolean z, String str, String str2, long j, int i, long j2, int i2, Object obj) {
        InternetConnectivity internetConnectivity2 = internetConnectivity;
        return internetConnectivity.copy((i2 & 1) != 0 ? internetConnectivity2.isConnected : z, (i2 & 2) != 0 ? internetConnectivity2.connectionType : str, (i2 & 4) != 0 ? internetConnectivity2.connectionSpeed : str2, (i2 & 8) != 0 ? internetConnectivity2.latency : j, (i2 & 16) != 0 ? internetConnectivity2.signalStrength : i, (i2 & 32) != 0 ? internetConnectivity2.timestamp : j2);
    }

    public final boolean component1() {
        return this.isConnected;
    }

    @NotNull
    public final String component2() {
        return this.connectionType;
    }

    @NotNull
    public final String component3() {
        return this.connectionSpeed;
    }

    public final long component4() {
        return this.latency;
    }

    public final int component5() {
        return this.signalStrength;
    }

    public final long component6() {
        return this.timestamp;
    }

    @NotNull
    public final InternetConnectivity copy(boolean z, @NotNull String str, @NotNull String str2, long j, int i, long j2) {
        C8255OooO0o0.OooOOO0(str, d9.i.t);
        C8255OooO0o0.OooOOO0(str2, "connectionSpeed");
        return new InternetConnectivity(z, str, str2, j, i, j2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternetConnectivity)) {
            return false;
        }
        InternetConnectivity internetConnectivity = (InternetConnectivity) obj;
        return this.isConnected == internetConnectivity.isConnected && C8255OooO0o0.OooO0o(this.connectionType, internetConnectivity.connectionType) && C8255OooO0o0.OooO0o(this.connectionSpeed, internetConnectivity.connectionSpeed) && this.latency == internetConnectivity.latency && this.signalStrength == internetConnectivity.signalStrength && this.timestamp == internetConnectivity.timestamp;
    }

    @NotNull
    public final String getConnectionSpeed() {
        return this.connectionSpeed;
    }

    @NotNull
    public final String getConnectionType() {
        return this.connectionType;
    }

    public final long getLatency() {
        return this.latency;
    }

    public final int getSignalStrength() {
        return this.signalStrength;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + C0810OooO0o.Wja3o2vx62(this.signalStrength, C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(Boolean.hashCode(this.isConnected) * 31, 31, this.connectionType), 31, this.connectionSpeed), 31, this.latency), 31);
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    @NotNull
    public String toString() {
        boolean z = this.isConnected;
        String str = this.connectionType;
        String str2 = this.connectionSpeed;
        long j = this.latency;
        int i = this.signalStrength;
        long j2 = this.timestamp;
        StringBuilder sb = new StringBuilder("InternetConnectivity(isConnected=");
        sb.append(z);
        sb.append(", connectionType=");
        sb.append(str);
        sb.append(", connectionSpeed=");
        sb.append(str2);
        sb.append(", latency=");
        sb.append(j);
        sb.append(", signalStrength=");
        sb.append(i);
        sb.append(", timestamp=");
        return C2371HISPj7KHQ7.OooO0o(sb, j2, ")");
    }

    public InternetConnectivity(boolean z, @NotNull String str, @NotNull String str2, long j, int i, long j2) {
        C8255OooO0o0.OooOOO0(str, d9.i.t);
        C8255OooO0o0.OooOOO0(str2, "connectionSpeed");
        this.isConnected = z;
        this.connectionType = str;
        this.connectionSpeed = str2;
        this.latency = j;
        this.signalStrength = i;
        this.timestamp = j2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ InternetConnectivity(boolean r6, java.lang.String r7, java.lang.String r8, long r9, int r11, long r12, int r14, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r15) {
        /*
            r5 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r6
        L_0x0008:
            r6 = r14 & 2
            java.lang.String r1 = ""
            if (r6 == 0) goto L_0x0010
            r2 = r1
            goto L_0x0011
        L_0x0010:
            r2 = r7
        L_0x0011:
            r6 = r14 & 4
            if (r6 == 0) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r1 = r8
        L_0x0017:
            r6 = r14 & 8
            if (r6 == 0) goto L_0x001d
            r9 = 0
        L_0x001d:
            r3 = r9
            r6 = r14 & 16
            if (r6 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r0 = r11
        L_0x0024:
            r6 = r14 & 32
            if (r6 == 0) goto L_0x002c
            long r12 = java.lang.System.currentTimeMillis()
        L_0x002c:
            r13 = r12
            r6 = r5
            r7 = r15
            r8 = r2
            r9 = r1
            r10 = r3
            r12 = r0
            r6.<init>(r7, r8, r9, r10, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.InternetConnectivity.<init>(boolean, java.lang.String, java.lang.String, long, int, long, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
