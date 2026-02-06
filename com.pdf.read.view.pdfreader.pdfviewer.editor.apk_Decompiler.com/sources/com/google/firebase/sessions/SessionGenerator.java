package com.google.firebase.sessions;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseKt;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class SessionGenerator {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private SessionDetails currentSession;
    @NotNull
    private final String firstSessionId;
    private int sessionIndex;
    @NotNull
    private final TimeProvider timeProvider;
    @NotNull
    private final Function0<UUID> uuidGenerator;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final SessionGenerator getInstance() {
            return ((FirebaseSessionsComponent) FirebaseKt.getApp(Firebase.INSTANCE).get(FirebaseSessionsComponent.class)).getSessionGenerator();
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public SessionGenerator(@NotNull TimeProvider timeProvider2, @NotNull Function0<UUID> function0) {
        C8255OooO0o0.OooOOO0(timeProvider2, "timeProvider");
        C8255OooO0o0.OooOOO0(function0, "uuidGenerator");
        this.timeProvider = timeProvider2;
        this.uuidGenerator = function0;
        this.firstSessionId = generateSessionId();
        this.sessionIndex = -1;
    }

    private final String generateSessionId() {
        String uuid = this.uuidGenerator.invoke().toString();
        C8255OooO0o0.OooOO0o(uuid, "uuidGenerator().toString()");
        String lowerCase = C8337OooOOo0.o00oO0o(uuid, "-", "", false).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    public final SessionDetails generateNewSession() {
        int i = this.sessionIndex + 1;
        this.sessionIndex = i;
        this.currentSession = new SessionDetails(i == 0 ? this.firstSessionId : generateSessionId(), this.firstSessionId, this.sessionIndex, this.timeProvider.currentTimeUs());
        return getCurrentSession();
    }

    @NotNull
    public final SessionDetails getCurrentSession() {
        SessionDetails sessionDetails = this.currentSession;
        if (sessionDetails != null) {
            return sessionDetails;
        }
        C8255OooO0o0.Ooooo00("currentSession");
        throw null;
    }

    public final boolean getHasGenerateSession() {
        return this.currentSession != null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SessionGenerator(TimeProvider timeProvider2, Function0 function0, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(timeProvider2, (i & 2) != 0 ? AnonymousClass1.INSTANCE : function0);
    }
}
