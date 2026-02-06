package com.google.firebase.sessions;

import com.google.firebase.encoders.annotations.Encodable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Encodable
public final class SessionEvent {
    @NotNull
    private final ApplicationInfo applicationInfo;
    @NotNull
    private final EventType eventType;
    @NotNull
    private final SessionInfo sessionData;

    public SessionEvent(@NotNull EventType eventType2, @NotNull SessionInfo sessionInfo, @NotNull ApplicationInfo applicationInfo2) {
        C8255OooO0o0.OooOOO0(eventType2, "eventType");
        C8255OooO0o0.OooOOO0(sessionInfo, "sessionData");
        C8255OooO0o0.OooOOO0(applicationInfo2, "applicationInfo");
        this.eventType = eventType2;
        this.sessionData = sessionInfo;
        this.applicationInfo = applicationInfo2;
    }

    public static /* synthetic */ SessionEvent copy$default(SessionEvent sessionEvent, EventType eventType2, SessionInfo sessionInfo, ApplicationInfo applicationInfo2, int i, Object obj) {
        if ((i & 1) != 0) {
            eventType2 = sessionEvent.eventType;
        }
        if ((i & 2) != 0) {
            sessionInfo = sessionEvent.sessionData;
        }
        if ((i & 4) != 0) {
            applicationInfo2 = sessionEvent.applicationInfo;
        }
        return sessionEvent.copy(eventType2, sessionInfo, applicationInfo2);
    }

    @NotNull
    public final EventType component1() {
        return this.eventType;
    }

    @NotNull
    public final SessionInfo component2() {
        return this.sessionData;
    }

    @NotNull
    public final ApplicationInfo component3() {
        return this.applicationInfo;
    }

    @NotNull
    public final SessionEvent copy(@NotNull EventType eventType2, @NotNull SessionInfo sessionInfo, @NotNull ApplicationInfo applicationInfo2) {
        C8255OooO0o0.OooOOO0(eventType2, "eventType");
        C8255OooO0o0.OooOOO0(sessionInfo, "sessionData");
        C8255OooO0o0.OooOOO0(applicationInfo2, "applicationInfo");
        return new SessionEvent(eventType2, sessionInfo, applicationInfo2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionEvent)) {
            return false;
        }
        SessionEvent sessionEvent = (SessionEvent) obj;
        return this.eventType == sessionEvent.eventType && C8255OooO0o0.OooO0o(this.sessionData, sessionEvent.sessionData) && C8255OooO0o0.OooO0o(this.applicationInfo, sessionEvent.applicationInfo);
    }

    @NotNull
    public final ApplicationInfo getApplicationInfo() {
        return this.applicationInfo;
    }

    @NotNull
    public final EventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final SessionInfo getSessionData() {
        return this.sessionData;
    }

    public int hashCode() {
        int hashCode = this.sessionData.hashCode();
        return this.applicationInfo.hashCode() + ((hashCode + (this.eventType.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "SessionEvent(eventType=" + this.eventType + ", sessionData=" + this.sessionData + ", applicationInfo=" + this.applicationInfo + ')';
    }
}
