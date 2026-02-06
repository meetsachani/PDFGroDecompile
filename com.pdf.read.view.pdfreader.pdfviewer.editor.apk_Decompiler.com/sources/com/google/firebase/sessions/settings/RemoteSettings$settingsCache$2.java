package com.google.firebase.sessions.settings;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

public final class RemoteSettings$settingsCache$2 extends Lambda implements Function0<SettingsCache> {
    final /* synthetic */ C1625cWbN6pumKk $dataStore;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RemoteSettings$settingsCache$2(C1625cWbN6pumKk cwbn6pumkk) {
        super(0);
        this.$dataStore = cwbn6pumkk;
    }

    @NotNull
    public final SettingsCache invoke() {
        return new SettingsCache(this.$dataStore);
    }
}
