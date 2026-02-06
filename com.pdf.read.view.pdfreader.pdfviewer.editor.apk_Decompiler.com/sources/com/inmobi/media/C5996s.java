package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.o0oo0OOO.C6550Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.s  reason: case insensitive filesystem */
public final class C5996s {
    public static final C5996s a = new C5996s();

    /* renamed from: b  reason: collision with root package name */
    public static AudioManager f4565b;
    public static C5924n c;
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicReference e = new AtomicReference((Object) null);
    public static ScheduledFuture f;
    public static final Set g = Collections.synchronizedSet(new LinkedHashSet());
    public static C5969q h;

    public static void a(C5810f5 f5Var, Ka ka) {
        C8255OooO0o0.OooOOO0(ka, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).execute(new C6550Oooo(f5Var, ka, 0));
    }

    public static final void b(C5810f5 f5Var, Ka ka) {
        C8255OooO0o0.OooOOO0(ka, "$listener");
        if (f5Var != null) {
            ((C5825g5) f5Var).c("AdAudioTracker", "Adding audio volume change listener. Existing listeners - " + g.size());
        }
        Set<WeakReference> set = g;
        C8255OooO0o0.OooOO0o(set, "listeners");
        for (WeakReference weakReference : set) {
            if (weakReference.get() == null) {
                g.remove(weakReference);
            }
        }
        Set set2 = g;
        boolean isEmpty = set2.isEmpty();
        set2.add(new WeakReference(ka));
        Float f2 = (Float) e.get();
        Float valueOf = f2 != null ? Float.valueOf(C6083y2.a(f2.floatValue() * 100.0f)) : null;
        Ya ya = ka.a;
        ya.b("window.mraidview.broadcastEvent('audioVolumeChange', " + valueOf + ");");
        if (isEmpty) {
            if (f5Var != null) {
                ((C5825g5) f5Var).c("AdAudioTracker", "Starting audio volume change listener");
            }
            Context d2 = Kb.d();
            if (d2 == null) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("AdAudioTracker", "Context is null. Cannot start audio volume tracking");
                }
                a((Float) null);
                return;
            }
            LinkedHashMap linkedHashMap = K2.a;
            Throwable r7 = Result.m4394exceptionOrNullimpl(C6097z2.a(new r(f5Var, d2, ((AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null)).getMraid3Config().getMuteChangeInterval())));
            if (r7 != null) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("AdAudioTracker", OooOOO0.OooO0o0(r7, new StringBuilder("Error starting audio volume tracking - ")));
                }
                a((Float) null);
            }
        } else if (f5Var != null) {
            ((C5825g5) f5Var).c("AdAudioTracker", "Resuming audio volume change listener");
        }
    }

    public static void c(C5810f5 f5Var, Ka ka) {
        C8255OooO0o0.OooOOO0(ka, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).execute(new C6550Oooo(f5Var, ka, 1));
    }

    public static final void d(C5810f5 f5Var, Ka ka) {
        C8255OooO0o0.OooOOO0(ka, "$listener");
        if (f5Var != null) {
            ((C5825g5) f5Var).c("AdAudioTracker", "Removing audio volume change listener");
        }
        Set<WeakReference> set = g;
        C8255OooO0o0.OooOO0o(set, "listeners");
        for (WeakReference weakReference : set) {
            if (C8255OooO0o0.OooO0o(weakReference.get(), ka)) {
                g.remove(weakReference);
            }
        }
        if (g.isEmpty()) {
            if (f5Var != null) {
                ((C5825g5) f5Var).c("AdAudioTracker", "Stopping audio volume change listener");
            }
            Context d2 = Kb.d();
            if (d2 == null) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("AdAudioTracker", "Context is null. Cannot stop audio volume tracking");
                }
                a((Float) null);
            } else if (d.compareAndSet(true, false)) {
                if (f5Var != null) {
                    ((C5825g5) f5Var).c("AdAudioTracker", "Stopping audio volume tracking");
                }
                Throwable r5 = Result.m4394exceptionOrNullimpl(C6097z2.a(new C5954p(d2)));
                if (r5 != null && f5Var != null) {
                    ((C5825g5) f5Var).b("AdAudioTracker", OooOOO0.OooO0o0(r5, new StringBuilder("Error cleaning up audio volume tracker - ")));
                }
            } else if (f5Var != null) {
                ((C5825g5) f5Var).c("AdAudioTracker", "Audio volume tracking is already stopped");
            }
        }
    }

    public static final void e() {
        if (d.get() && b()) {
            a(Float.valueOf(0.0f));
        }
    }

    public static void a(long j) {
        f = ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).scheduleWithFixedDelay(new C6520OooO00o(2), 0, j, TimeUnit.MILLISECONDS);
    }

    public static void c() {
        if (!E3.a.H()) {
            a((Float) null);
        } else {
            ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).execute(new C6520OooO00o(3));
        }
    }

    public final synchronized float a() {
        float f2;
        try {
            boolean b2 = b();
            AudioManager audioManager = f4565b;
            int i = 0;
            int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
            AudioManager audioManager2 = f4565b;
            if (audioManager2 != null) {
                i = audioManager2.getStreamMaxVolume(3);
            }
            if (!b2 && streamVolume >= 0) {
                if (streamVolume > i) {
                    f2 = 1.0f;
                } else if (i != 0) {
                    f2 = ((float) streamVolume) / ((float) i);
                }
            }
            f2 = 0.0f;
        } catch (Throwable th) {
            throw th;
        }
        return f2;
    }

    public static void a(Float f2) {
        Float f3 = (Float) e.getAndSet(f2);
        if (f3 == null) {
            if (f2 == null) {
                return;
            }
        } else if (f2 != null && f3.floatValue() == f2.floatValue()) {
            return;
        }
        for (WeakReference weakReference : g) {
            Ka ka = (Ka) weakReference.get();
            if (ka != null) {
                Float valueOf = f2 != null ? Float.valueOf(C6083y2.a(f2.floatValue() * 100.0f)) : null;
                Ya ya = ka.a;
                ya.b("window.mraidview.broadcastEvent('audioVolumeChange', " + valueOf + ");");
            }
        }
    }

    public static final void d() {
        a(Float.valueOf(a.a()));
    }

    public static boolean b() {
        if (E3.a.H()) {
            AudioManager audioManager = f4565b;
            if (audioManager != null && audioManager.isStreamMute(3)) {
                return true;
            }
        } else {
            AudioManager audioManager2 = f4565b;
            if (audioManager2 != null && audioManager2.getStreamVolume(3) == 0) {
                return true;
            }
        }
        if (Kb.o()) {
            return true;
        }
        return false;
    }
}
