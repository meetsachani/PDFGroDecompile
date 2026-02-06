package com.facebook.appevents.gps;

import android.content.Context;
import android.os.Bundle;
import com.facebook.appevents.InternalAppEventsLogger;
import kotlin.random.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GpsDebugLogger {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String GPS_PREFIX = "gps";
    private static final double LOGGING_SAMPLING_RATE = 1.0E-4d;
    private static final boolean shouldLog = (HISPj7KHQ7.Default.nextDouble() <= LOGGING_SAMPLING_RATE);
    @NotNull
    private final InternalAppEventsLogger internalAppEventsLogger;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public GpsDebugLogger(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.internalAppEventsLogger = new InternalAppEventsLogger(context);
    }

    public final void log(@Nullable String str, @Nullable Bundle bundle) {
        if (shouldLog) {
            boolean z = false;
            if (str != null) {
                z = OooOO0.o0Oo0oo(str, GPS_PREFIX, false);
            }
            if (z) {
                this.internalAppEventsLogger.logEventImplicitly(str, bundle);
            }
        }
    }
}
