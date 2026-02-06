package com.google.firebase.sessions;

import android.util.Log;
import com.google.android.datatransport.Priority;
import com.google.firebase.inject.Provider;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4042HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.o0OOOo.C4047Wja3o2vx62;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoOo.C4101OooOOo0;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class EventGDTLogger implements EventGDTLoggerInterface {
    @NotNull
    private static final String AQS_LOG_SOURCE = "FIREBASE_APPQUALITY_SESSION";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "EventGDTLogger";
    @NotNull
    private final Provider<C4044OyIbF7L6XB> transportFactoryProvider;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public EventGDTLogger(@NotNull Provider<C4044OyIbF7L6XB> provider) {
        C8255OooO0o0.OooOOO0(provider, "transportFactoryProvider");
        this.transportFactoryProvider = provider;
    }

    /* access modifiers changed from: private */
    public final byte[] encode(SessionEvent sessionEvent) {
        String encode = SessionEvents.INSTANCE.getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions().encode(sessionEvent);
        C8255OooO0o0.OooOO0o(encode, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        Log.d(TAG, "Session Event Type: " + sessionEvent.getEventType().name());
        byte[] bytes = encode.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
        return bytes;
    }

    public void log(@NotNull SessionEvent sessionEvent) {
        C8255OooO0o0.OooOOO0(sessionEvent, "sessionEvent");
        ((C4101OooOOo0) this.transportFactoryProvider.get()).HISPj7KHQ7(AQS_LOG_SOURCE, new C4049eyd3OXAZgV("json"), new C4762BsUTWEAMAI(this, 10)).Wja3o2vx62(new C4042HISPj7KHQ7(sessionEvent, Priority.DEFAULT, (C4047Wja3o2vx62) null), new C3962HISPj7KHQ7(4));
    }
}
