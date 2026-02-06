package com.grow.common.utilities.debug.model;

import androidx.annotation.Keep;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class SessionInfo {
    private final long appLaunches;
    private final long backgroundTime;
    private final int crashCount;
    private final boolean isAdFree;
    private final long memoryUsage;
    private final long sessionDuration;
    @NotNull
    private final String sessionId;
    private final long sessionStartTime;
    private final long totalScreenTime;

    public SessionInfo() {
        this((String) null, 0, 0, 0, 0, 0, 0, 0, false, 511, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ SessionInfo copy$default(SessionInfo sessionInfo, String str, long j, long j2, long j3, long j4, int i, long j5, long j6, boolean z, int i2, Object obj) {
        SessionInfo sessionInfo2 = sessionInfo;
        int i3 = i2;
        return sessionInfo.copy((i3 & 1) != 0 ? sessionInfo2.sessionId : str, (i3 & 2) != 0 ? sessionInfo2.sessionStartTime : j, (i3 & 4) != 0 ? sessionInfo2.sessionDuration : j2, (i3 & 8) != 0 ? sessionInfo2.totalScreenTime : j3, (i3 & 16) != 0 ? sessionInfo2.appLaunches : j4, (i3 & 32) != 0 ? sessionInfo2.crashCount : i, (i3 & 64) != 0 ? sessionInfo2.backgroundTime : j5, (i3 & 128) != 0 ? sessionInfo2.memoryUsage : j6, (i3 & 256) != 0 ? sessionInfo2.isAdFree : z);
    }

    @NotNull
    public final String component1() {
        return this.sessionId;
    }

    public final long component2() {
        return this.sessionStartTime;
    }

    public final long component3() {
        return this.sessionDuration;
    }

    public final long component4() {
        return this.totalScreenTime;
    }

    public final long component5() {
        return this.appLaunches;
    }

    public final int component6() {
        return this.crashCount;
    }

    public final long component7() {
        return this.backgroundTime;
    }

    public final long component8() {
        return this.memoryUsage;
    }

    public final boolean component9() {
        return this.isAdFree;
    }

    @NotNull
    public final SessionInfo copy(@NotNull String str, long j, long j2, long j3, long j4, int i, long j5, long j6, boolean z) {
        String str2 = str;
        C8255OooO0o0.OooOOO0(str2, "sessionId");
        return new SessionInfo(str2, j, j2, j3, j4, i, j5, j6, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionInfo)) {
            return false;
        }
        SessionInfo sessionInfo = (SessionInfo) obj;
        return C8255OooO0o0.OooO0o(this.sessionId, sessionInfo.sessionId) && this.sessionStartTime == sessionInfo.sessionStartTime && this.sessionDuration == sessionInfo.sessionDuration && this.totalScreenTime == sessionInfo.totalScreenTime && this.appLaunches == sessionInfo.appLaunches && this.crashCount == sessionInfo.crashCount && this.backgroundTime == sessionInfo.backgroundTime && this.memoryUsage == sessionInfo.memoryUsage && this.isAdFree == sessionInfo.isAdFree;
    }

    public final long getAppLaunches() {
        return this.appLaunches;
    }

    public final long getBackgroundTime() {
        return this.backgroundTime;
    }

    public final int getCrashCount() {
        return this.crashCount;
    }

    public final long getMemoryUsage() {
        return this.memoryUsage;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public final long getTotalScreenTime() {
        return this.totalScreenTime;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isAdFree) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.Wja3o2vx62(this.crashCount, C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(this.sessionId.hashCode() * 31, 31, this.sessionStartTime), 31, this.sessionDuration), 31, this.totalScreenTime), 31, this.appLaunches), 31), 31, this.backgroundTime), 31, this.memoryUsage);
    }

    public final boolean isAdFree() {
        return this.isAdFree;
    }

    @NotNull
    public String toString() {
        String str = this.sessionId;
        long j = this.sessionStartTime;
        long j2 = this.sessionDuration;
        long j3 = this.totalScreenTime;
        long j4 = this.appLaunches;
        int i = this.crashCount;
        long j5 = this.backgroundTime;
        long j6 = this.memoryUsage;
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(str);
        sb.append(", sessionStartTime=");
        sb.append(j);
        OooOOO0.OooOOo(sb, ", sessionDuration=", j2, ", totalScreenTime=");
        sb.append(j3);
        OooOOO0.OooOOo(sb, ", appLaunches=", j4, ", crashCount=");
        sb.append(i);
        sb.append(", backgroundTime=");
        sb.append(j5);
        OooOOO0.OooOOo(sb, ", memoryUsage=", j6, ", isAdFree=");
        return C2371HISPj7KHQ7.OooO0O0(")", sb, this.isAdFree);
    }

    public SessionInfo(@NotNull String str, long j, long j2, long j3, long j4, int i, long j5, long j6, boolean z) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        this.sessionId = str;
        this.sessionStartTime = j;
        this.sessionDuration = j2;
        this.totalScreenTime = j3;
        this.appLaunches = j4;
        this.crashCount = i;
        this.backgroundTime = j5;
        this.memoryUsage = j6;
        this.isAdFree = z;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SessionInfo(java.lang.String r18, long r19, long r21, long r23, long r25, int r27, long r28, long r30, boolean r32, int r33, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r34) {
        /*
            r17 = this;
            r0 = r33
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            java.lang.String r1 = ""
            goto L_0x000b
        L_0x0009:
            r1 = r18
        L_0x000b:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x0012
            r4 = 0
            goto L_0x0014
        L_0x0012:
            r4 = r19
        L_0x0014:
            r2 = r0 & 4
            if (r2 == 0) goto L_0x001b
            r6 = 0
            goto L_0x001d
        L_0x001b:
            r6 = r21
        L_0x001d:
            r2 = r0 & 8
            if (r2 == 0) goto L_0x0024
            r8 = 0
            goto L_0x0026
        L_0x0024:
            r8 = r23
        L_0x0026:
            r2 = r0 & 16
            if (r2 == 0) goto L_0x002d
            r10 = 0
            goto L_0x002f
        L_0x002d:
            r10 = r25
        L_0x002f:
            r2 = r0 & 32
            r12 = 0
            if (r2 == 0) goto L_0x0036
            r2 = r12
            goto L_0x0038
        L_0x0036:
            r2 = r27
        L_0x0038:
            r13 = r0 & 64
            if (r13 == 0) goto L_0x003f
            r13 = 0
            goto L_0x0041
        L_0x003f:
            r13 = r28
        L_0x0041:
            r3 = r0 & 128(0x80, float:1.794E-43)
            if (r3 == 0) goto L_0x0048
            r15 = 0
            goto L_0x004a
        L_0x0048:
            r15 = r30
        L_0x004a:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x004f
            goto L_0x0051
        L_0x004f:
            r12 = r32
        L_0x0051:
            r18 = r17
            r19 = r1
            r20 = r4
            r22 = r6
            r24 = r8
            r26 = r10
            r28 = r2
            r29 = r13
            r31 = r15
            r33 = r12
            r18.<init>(r19, r20, r22, r24, r26, r28, r29, r31, r33)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.debug.model.SessionInfo.<init>(java.lang.String, long, long, long, long, int, long, long, boolean, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
