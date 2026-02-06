package com.google.firebase.crashlytics.internal.metadata;

import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EventMetadata {
    @NotNull
    private final Map<String, String> additionalCustomKeys;
    @NotNull
    private final String sessionId;
    private final long timestamp;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public EventMetadata(@NotNull String str, long j) {
        this(str, j, (Map) null, 4, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, "sessionId");
    }

    public static /* synthetic */ EventMetadata copy$default(EventMetadata eventMetadata, String str, long j, Map<String, String> map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventMetadata.sessionId;
        }
        if ((i & 2) != 0) {
            j = eventMetadata.timestamp;
        }
        if ((i & 4) != 0) {
            map = eventMetadata.additionalCustomKeys;
        }
        return eventMetadata.copy(str, j, map);
    }

    @NotNull
    public final String component1() {
        return this.sessionId;
    }

    public final long component2() {
        return this.timestamp;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.additionalCustomKeys;
    }

    @NotNull
    public final EventMetadata copy(@NotNull String str, long j, @NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        C8255OooO0o0.OooOOO0(map, "additionalCustomKeys");
        return new EventMetadata(str, j, map);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventMetadata)) {
            return false;
        }
        EventMetadata eventMetadata = (EventMetadata) obj;
        return C8255OooO0o0.OooO0o(this.sessionId, eventMetadata.sessionId) && this.timestamp == eventMetadata.timestamp && C8255OooO0o0.OooO0o(this.additionalCustomKeys, eventMetadata.additionalCustomKeys);
    }

    @NotNull
    public final Map<String, String> getAdditionalCustomKeys() {
        return this.additionalCustomKeys;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.additionalCustomKeys.hashCode() + C0810OooO0o.DxDJysLV5r(this.sessionId.hashCode() * 31, 31, this.timestamp);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("EventMetadata(sessionId=");
        sb.append(this.sessionId);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", additionalCustomKeys=");
        return C3038OoooO.OooO0oO(sb, this.additionalCustomKeys, ')');
    }

    public EventMetadata(@NotNull String str, long j, @NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        C8255OooO0o0.OooOOO0(map, "additionalCustomKeys");
        this.sessionId = str;
        this.timestamp = j;
        this.additionalCustomKeys = map;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EventMetadata(String str, long j, Map map, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, j, (i & 4) != 0 ? HISPj7KHQ7.BsUTWEAMAI() : map);
    }
}
