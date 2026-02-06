package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.sessions.settings.SettingsProvider;
import kotlin.Unit;
import kotlin.time.DurationUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LocalOverrideSettings implements SettingsProvider {
    @NotNull
    private static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    @Deprecated
    public static final String SAMPLING_RATE = "firebase_sessions_sampling_rate";
    @NotNull
    @Deprecated
    public static final String SESSIONS_ENABLED = "firebase_sessions_enabled";
    @NotNull
    @Deprecated
    public static final String SESSION_RESTART_TIMEOUT = "firebase_sessions_sessions_restart_timeout";
    private final Bundle metadata;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public LocalOverrideSettings(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.metadata = bundle == null ? Bundle.EMPTY : bundle;
    }

    private static /* synthetic */ void getMetadata$annotations() {
    }

    @Nullable
    public Double getSamplingRate() {
        if (this.metadata.containsKey(SAMPLING_RATE)) {
            return Double.valueOf(this.metadata.getDouble(SAMPLING_RATE));
        }
        return null;
    }

    @Nullable
    public Boolean getSessionEnabled() {
        if (this.metadata.containsKey(SESSIONS_ENABLED)) {
            return Boolean.valueOf(this.metadata.getBoolean(SESSIONS_ENABLED));
        }
        return null;
    }

    @Nullable
    /* renamed from: getSessionRestartTimeout-FghU774  reason: not valid java name */
    public C8326HISPj7KHQ7 m250getSessionRestartTimeoutFghU774() {
        if (this.metadata.containsKey(SESSION_RESTART_TIMEOUT)) {
            return new C8326HISPj7KHQ7(C8328eyd3OXAZgV.cWbN6pumKk(this.metadata.getInt(SESSION_RESTART_TIMEOUT), DurationUnit.SECONDS));
        }
        return null;
    }

    public boolean isSettingsStale() {
        return SettingsProvider.DefaultImpls.isSettingsStale(this);
    }

    @Nullable
    public Object updateSettings(@NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return SettingsProvider.DefaultImpls.updateSettings(this, eyd3oxazgv);
    }
}
