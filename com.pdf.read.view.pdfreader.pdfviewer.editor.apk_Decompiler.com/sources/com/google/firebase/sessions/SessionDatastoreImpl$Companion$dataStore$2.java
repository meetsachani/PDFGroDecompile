package com.google.firebase.sessions;

import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.core.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SessionDatastoreImpl$Companion$dataStore$2 extends Lambda implements Function1<CorruptionException, C1643DxDJysLV5r> {
    public static final SessionDatastoreImpl$Companion$dataStore$2 INSTANCE = new SessionDatastoreImpl$Companion$dataStore$2();

    public SessionDatastoreImpl$Companion$dataStore$2() {
        super(1);
    }

    @NotNull
    public final C1643DxDJysLV5r invoke(@NotNull CorruptionException corruptionException) {
        C8255OooO0o0.OooOOO0(corruptionException, "ex");
        Log.w("FirebaseSessionsRepo", "CorruptionException in sessions DataStore in " + ProcessDetailsProvider.INSTANCE.getProcessName$com_google_firebase_firebase_sessions() + '.', corruptionException);
        return new HISPj7KHQ7(true);
    }
}
