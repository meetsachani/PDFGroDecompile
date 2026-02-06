package com.google.firebase.sessions;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Messenger;
import android.os.Process;
import android.util.Log;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class SessionLifecycleServiceBinderImpl implements SessionLifecycleServiceBinder {
    @NotNull
    private static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    @Deprecated
    public static final String TAG = "LifecycleServiceBinder";
    @NotNull
    private final Context appContext;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public SessionLifecycleServiceBinderImpl(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "appContext");
        this.appContext = context;
    }

    private final Object unbindServiceSafely(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
            return Unit.INSTANCE;
        } catch (IllegalArgumentException e) {
            return Integer.valueOf(Log.w(TAG, "Session lifecycle service binding failed.", e));
        }
    }

    public void bindToService(@NotNull Messenger messenger, @NotNull ServiceConnection serviceConnection) {
        boolean z;
        C8255OooO0o0.OooOOO0(messenger, "callback");
        C8255OooO0o0.OooOOO0(serviceConnection, "serviceConnection");
        Intent intent = new Intent(this.appContext, SessionLifecycleService.class);
        Log.d(TAG, "Binding service to application.");
        intent.setAction(String.valueOf(Process.myPid()));
        intent.putExtra(SessionLifecycleService.CLIENT_CALLBACK_MESSENGER, messenger);
        intent.setPackage(this.appContext.getPackageName());
        try {
            z = this.appContext.bindService(intent, serviceConnection, 65);
        } catch (SecurityException e) {
            Log.w(TAG, "Failed to bind session lifecycle service to application.", e);
            z = false;
        }
        if (!z) {
            unbindServiceSafely(this.appContext, serviceConnection);
            Log.i(TAG, "Session lifecycle service binding failed.");
        }
    }
}
