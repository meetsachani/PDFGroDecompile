package com.facebook.appevents.suggestedevents;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.appevents.codeless.internal.SensitiveUserDataUtils;
import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.appevents.suggestedevents.ViewOnClickListener;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ViewObserver implements ViewTreeObserver.OnGlobalLayoutListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int MAX_TEXT_LENGTH = 300;
    @NotNull
    private static final Map<Integer, ViewObserver> observers = new HashMap();
    @NotNull
    private final WeakReference<Activity> activityWeakReference;
    @NotNull
    private final AtomicBoolean isTracking = new AtomicBoolean(false);
    @NotNull
    private final Handler uiThreadHandler = new Handler(Looper.getMainLooper());

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public final void startTrackingActivity(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            int hashCode = activity.hashCode();
            Map access$getObservers$cp = ViewObserver.access$getObservers$cp();
            Integer valueOf = Integer.valueOf(hashCode);
            Object obj = access$getObservers$cp.get(valueOf);
            if (obj == null) {
                obj = new ViewObserver(activity, (C8263OyIbF7L6XB) null);
                access$getObservers$cp.put(valueOf, obj);
            }
            ViewObserver.access$startTracking((ViewObserver) obj);
        }

        public final void stopTrackingActivity(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            ViewObserver viewObserver = (ViewObserver) ViewObserver.access$getObservers$cp().remove(Integer.valueOf(activity.hashCode()));
            if (viewObserver != null) {
                ViewObserver.access$stopTracking(viewObserver);
            }
        }
    }

    public ViewObserver(Activity activity, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.activityWeakReference = new WeakReference<>(activity);
    }

    public static void HISPj7KHQ7(ViewObserver viewObserver) {
        Class<ViewObserver> cls = ViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(viewObserver, "this$0");
                try {
                    View rootView = AppEventUtility.getRootView(viewObserver.activityWeakReference.get());
                    Activity activity = viewObserver.activityWeakReference.get();
                    if (rootView == null) {
                        return;
                    }
                    if (activity != null) {
                        for (View next : SuggestedEventViewHierarchy.getAllClickableViews(rootView)) {
                            if (!SensitiveUserDataUtils.isSensitiveUserData(next)) {
                                String textOfViewRecursively = SuggestedEventViewHierarchy.getTextOfViewRecursively(next);
                                if (textOfViewRecursively.length() > 0 && textOfViewRecursively.length() <= 300) {
                                    ViewOnClickListener.Companion companion = ViewOnClickListener.Companion;
                                    String localClassName = activity.getLocalClassName();
                                    C8255OooO0o0.OooOO0o(localClassName, "activity.localClassName");
                                    companion.attachListener$facebook_core_release(next, rootView, localClassName);
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ Map access$getObservers$cp() {
        Class<ViewObserver> cls = ViewObserver.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return observers;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void access$startTracking(ViewObserver viewObserver) {
        Class<ViewObserver> cls = ViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                viewObserver.getClass();
                if (!CrashShieldHandler.isObjectCrashing(viewObserver)) {
                    if (!viewObserver.isTracking.getAndSet(true)) {
                        View rootView = AppEventUtility.getRootView(viewObserver.activityWeakReference.get());
                        if (rootView != null) {
                            ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalLayoutListener(viewObserver);
                                viewObserver.Wja3o2vx62();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void access$stopTracking(ViewObserver viewObserver) {
        Class<ViewObserver> cls = ViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                viewObserver.getClass();
                if (!CrashShieldHandler.isObjectCrashing(viewObserver)) {
                    if (viewObserver.isTracking.getAndSet(false)) {
                        View rootView = AppEventUtility.getRootView(viewObserver.activityWeakReference.get());
                        if (rootView != null) {
                            ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnGlobalLayoutListener(viewObserver);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void startTrackingActivity(@NotNull Activity activity) {
        Class<ViewObserver> cls = ViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Companion.startTrackingActivity(activity);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void stopTrackingActivity(@NotNull Activity activity) {
        Class<ViewObserver> cls = ViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Companion.stopTrackingActivity(activity);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void Wja3o2vx62() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C3381OooO0Oo oooO0Oo = new C3381OooO0Oo(this, 22);
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    oooO0Oo.run();
                } else {
                    this.uiThreadHandler.post(oooO0Oo);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public void onGlobalLayout() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Wja3o2vx62();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
