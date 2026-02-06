package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.Set;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BoltsMeasurementEventListener extends BroadcastReceiver {
    @NotNull
    private static final String BOLTS_MEASUREMENT_EVENT_PREFIX = "bf_";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String MEASUREMENT_EVENT_ARGS_KEY = "event_args";
    @NotNull
    private static final String MEASUREMENT_EVENT_NAME_KEY = "event_name";
    @NotNull
    private static final String MEASUREMENT_EVENT_NOTIFICATION_NAME = "com.parse.bolts.measurement_event";
    @Nullable
    private static BoltsMeasurementEventListener singleton;
    @NotNull
    private final Context applicationContext;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static /* synthetic */ void getMEASUREMENT_EVENT_NOTIFICATION_NAME$facebook_core_release$annotations() {
        }

        @Nullable
        public final BoltsMeasurementEventListener getInstance(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            if (BoltsMeasurementEventListener.access$getSingleton$cp() != null) {
                return BoltsMeasurementEventListener.access$getSingleton$cp();
            }
            BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context, (C8263OyIbF7L6XB) null);
            BoltsMeasurementEventListener.access$open(boltsMeasurementEventListener);
            BoltsMeasurementEventListener.access$setSingleton$cp(boltsMeasurementEventListener);
            return BoltsMeasurementEventListener.access$getSingleton$cp();
        }

        @NotNull
        public final String getMEASUREMENT_EVENT_NOTIFICATION_NAME$facebook_core_release() {
            return BoltsMeasurementEventListener.access$getMEASUREMENT_EVENT_NOTIFICATION_NAME$cp();
        }
    }

    public BoltsMeasurementEventListener(Context context, C8263OyIbF7L6XB oyIbF7L6XB) {
        Context applicationContext2 = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext2, "context.applicationContext");
        this.applicationContext = applicationContext2;
    }

    public static final /* synthetic */ String access$getMEASUREMENT_EVENT_NOTIFICATION_NAME$cp() {
        Class<BoltsMeasurementEventListener> cls = BoltsMeasurementEventListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return MEASUREMENT_EVENT_NOTIFICATION_NAME;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ BoltsMeasurementEventListener access$getSingleton$cp() {
        Class<BoltsMeasurementEventListener> cls = BoltsMeasurementEventListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return singleton;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void access$open(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        Class<BoltsMeasurementEventListener> cls = BoltsMeasurementEventListener.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                boltsMeasurementEventListener.getClass();
                if (!CrashShieldHandler.isObjectCrashing(boltsMeasurementEventListener)) {
                    LocalBroadcastManager instance = LocalBroadcastManager.getInstance(boltsMeasurementEventListener.applicationContext);
                    C8255OooO0o0.OooOO0o(instance, "getInstance(applicationContext)");
                    instance.registerReceiver(boltsMeasurementEventListener, new IntentFilter(MEASUREMENT_EVENT_NOTIFICATION_NAME));
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$setSingleton$cp(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        Class<BoltsMeasurementEventListener> cls = BoltsMeasurementEventListener.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                singleton = boltsMeasurementEventListener;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final BoltsMeasurementEventListener getInstance(@NotNull Context context) {
        Class<BoltsMeasurementEventListener> cls = BoltsMeasurementEventListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return Companion.getInstance(context);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final void finalize() throws Throwable {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    LocalBroadcastManager instance = LocalBroadcastManager.getInstance(this.applicationContext);
                    C8255OooO0o0.OooOO0o(instance, "getInstance(applicationContext)");
                    instance.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(context);
                StringBuilder sb = new StringBuilder(BOLTS_MEASUREMENT_EVENT_PREFIX);
                Set<String> set = null;
                sb.append(intent != null ? intent.getStringExtra(MEASUREMENT_EVENT_NAME_KEY) : null);
                String sb2 = sb.toString();
                Bundle bundleExtra = intent != null ? intent.getBundleExtra(MEASUREMENT_EVENT_ARGS_KEY) : null;
                Bundle bundle = new Bundle();
                if (bundleExtra != null) {
                    set = bundleExtra.keySet();
                }
                if (set != null) {
                    for (String next : set) {
                        C8255OooO0o0.OooOO0o(next, "key");
                        bundle.putString(new Regex("[ -]*$").replace((CharSequence) new Regex("^[ -]*").replace((CharSequence) new Regex("[^0-9a-zA-Z _-]").replace((CharSequence) next, "-"), ""), ""), (String) bundleExtra.get(next));
                    }
                }
                internalAppEventsLogger.logEvent(sb2, bundle);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
