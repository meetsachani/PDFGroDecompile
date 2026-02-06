package com.google.firebase.sessions;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SessionInfo {
    @NotNull
    private final DataCollectionStatus dataCollectionStatus;
    private final long eventTimestampUs;
    @NotNull
    private final String firebaseAuthenticationToken;
    @NotNull
    private final String firebaseInstallationId;
    @NotNull
    private final String firstSessionId;
    @NotNull
    private final String sessionId;
    private final int sessionIndex;

    public SessionInfo(@NotNull String str, @NotNull String str2, int i, long j, @NotNull DataCollectionStatus dataCollectionStatus2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        C8255OooO0o0.OooOOO0(str2, "firstSessionId");
        C8255OooO0o0.OooOOO0(dataCollectionStatus2, "dataCollectionStatus");
        C8255OooO0o0.OooOOO0(str3, "firebaseInstallationId");
        C8255OooO0o0.OooOOO0(str4, "firebaseAuthenticationToken");
        this.sessionId = str;
        this.firstSessionId = str2;
        this.sessionIndex = i;
        this.eventTimestampUs = j;
        this.dataCollectionStatus = dataCollectionStatus2;
        this.firebaseInstallationId = str3;
        this.firebaseAuthenticationToken = str4;
    }

    public static /* synthetic */ SessionInfo copy$default(SessionInfo sessionInfo, String str, String str2, int i, long j, DataCollectionStatus dataCollectionStatus2, String str3, String str4, int i2, Object obj) {
        SessionInfo sessionInfo2 = sessionInfo;
        return sessionInfo.copy((i2 & 1) != 0 ? sessionInfo2.sessionId : str, (i2 & 2) != 0 ? sessionInfo2.firstSessionId : str2, (i2 & 4) != 0 ? sessionInfo2.sessionIndex : i, (i2 & 8) != 0 ? sessionInfo2.eventTimestampUs : j, (i2 & 16) != 0 ? sessionInfo2.dataCollectionStatus : dataCollectionStatus2, (i2 & 32) != 0 ? sessionInfo2.firebaseInstallationId : str3, (i2 & 64) != 0 ? sessionInfo2.firebaseAuthenticationToken : str4);
    }

    @NotNull
    public final String component1() {
        return this.sessionId;
    }

    @NotNull
    public final String component2() {
        return this.firstSessionId;
    }

    public final int component3() {
        return this.sessionIndex;
    }

    public final long component4() {
        return this.eventTimestampUs;
    }

    @NotNull
    public final DataCollectionStatus component5() {
        return this.dataCollectionStatus;
    }

    @NotNull
    public final String component6() {
        return this.firebaseInstallationId;
    }

    @NotNull
    public final String component7() {
        return this.firebaseAuthenticationToken;
    }

    @NotNull
    public final SessionInfo copy(@NotNull String str, @NotNull String str2, int i, long j, @NotNull DataCollectionStatus dataCollectionStatus2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        C8255OooO0o0.OooOOO0(str2, "firstSessionId");
        DataCollectionStatus dataCollectionStatus3 = dataCollectionStatus2;
        C8255OooO0o0.OooOOO0(dataCollectionStatus3, "dataCollectionStatus");
        String str5 = str3;
        C8255OooO0o0.OooOOO0(str5, "firebaseInstallationId");
        String str6 = str4;
        C8255OooO0o0.OooOOO0(str6, "firebaseAuthenticationToken");
        return new SessionInfo(str, str2, i, j, dataCollectionStatus3, str5, str6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionInfo)) {
            return false;
        }
        SessionInfo sessionInfo = (SessionInfo) obj;
        return C8255OooO0o0.OooO0o(this.sessionId, sessionInfo.sessionId) && C8255OooO0o0.OooO0o(this.firstSessionId, sessionInfo.firstSessionId) && this.sessionIndex == sessionInfo.sessionIndex && this.eventTimestampUs == sessionInfo.eventTimestampUs && C8255OooO0o0.OooO0o(this.dataCollectionStatus, sessionInfo.dataCollectionStatus) && C8255OooO0o0.OooO0o(this.firebaseInstallationId, sessionInfo.firebaseInstallationId) && C8255OooO0o0.OooO0o(this.firebaseAuthenticationToken, sessionInfo.firebaseAuthenticationToken);
    }

    @NotNull
    public final DataCollectionStatus getDataCollectionStatus() {
        return this.dataCollectionStatus;
    }

    public final long getEventTimestampUs() {
        return this.eventTimestampUs;
    }

    @NotNull
    public final String getFirebaseAuthenticationToken() {
        return this.firebaseAuthenticationToken;
    }

    @NotNull
    public final String getFirebaseInstallationId() {
        return this.firebaseInstallationId;
    }

    @NotNull
    public final String getFirstSessionId() {
        return this.firstSessionId;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getSessionIndex() {
        return this.sessionIndex;
    }

    public int hashCode() {
        return this.firebaseAuthenticationToken.hashCode() + OooOOO0.HISPj7KHQ7((this.dataCollectionStatus.hashCode() + C0810OooO0o.DxDJysLV5r(C0810OooO0o.Wja3o2vx62(this.sessionIndex, OooOOO0.HISPj7KHQ7(this.sessionId.hashCode() * 31, 31, this.firstSessionId), 31), 31, this.eventTimestampUs)) * 31, 31, this.firebaseInstallationId);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.sessionId);
        sb.append(", firstSessionId=");
        sb.append(this.firstSessionId);
        sb.append(", sessionIndex=");
        sb.append(this.sessionIndex);
        sb.append(", eventTimestampUs=");
        sb.append(this.eventTimestampUs);
        sb.append(", dataCollectionStatus=");
        sb.append(this.dataCollectionStatus);
        sb.append(", firebaseInstallationId=");
        sb.append(this.firebaseInstallationId);
        sb.append(", firebaseAuthenticationToken=");
        return OooOOO0.OooO0OO(sb, this.firebaseAuthenticationToken, ')');
    }
}
