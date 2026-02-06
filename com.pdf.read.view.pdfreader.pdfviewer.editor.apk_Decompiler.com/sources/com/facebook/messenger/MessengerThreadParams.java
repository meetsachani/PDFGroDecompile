package com.facebook.messenger;

import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class MessengerThreadParams {
    @NotNull
    private final String metadata;
    @NotNull
    private final Origin origin;
    @NotNull
    private final List<String> participants;
    @NotNull
    private final String threadToken;

    public enum Origin {
        REPLY_FLOW,
        COMPOSE_FLOW,
        UNKNOWN
    }

    public MessengerThreadParams(@NotNull Origin origin2, @NotNull String str, @NotNull String str2, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(origin2, "origin");
        C8255OooO0o0.OooOOO0(str, "threadToken");
        C8255OooO0o0.OooOOO0(str2, TtmlNode.TAG_METADATA);
        C8255OooO0o0.OooOOO0(list, "participants");
        this.origin = origin2;
        this.threadToken = str;
        this.metadata = str2;
        this.participants = list;
    }

    @NotNull
    public final String getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final Origin getOrigin() {
        return this.origin;
    }

    @NotNull
    public final List<String> getParticipants() {
        return this.participants;
    }

    @NotNull
    public final String getThreadToken() {
        return this.threadToken;
    }
}
