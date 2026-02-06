package com.facebook.appevents.codeless;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RCTCodelessLoggingEventListener {
    @NotNull
    public static final RCTCodelessLoggingEventListener INSTANCE = new Object();

    public static final class AutoLoggingOnTouchListener implements View.OnTouchListener {
        @Nullable
        private final View.OnTouchListener existingOnTouchListener;
        @NotNull
        private final WeakReference<View> hostView;
        @NotNull
        private final EventBinding mapping;
        @NotNull
        private final WeakReference<View> rootView;
        private boolean supportCodelessLogging = true;

        public AutoLoggingOnTouchListener(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
            C8255OooO0o0.OooOOO0(eventBinding, "mapping");
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(view2, "hostView");
            this.mapping = eventBinding;
            this.hostView = new WeakReference<>(view2);
            this.rootView = new WeakReference<>(view);
            this.existingOnTouchListener = ViewHierarchy.getExistingOnTouchListener(view2);
        }

        public final boolean getSupportCodelessLogging() {
            return this.supportCodelessLogging;
        }

        public boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            C8255OooO0o0.OooOOO0(view, "view");
            C8255OooO0o0.OooOOO0(motionEvent, "motionEvent");
            View view2 = this.rootView.get();
            View view3 = this.hostView.get();
            if (!(view2 == null || view3 == null || motionEvent.getAction() != 1)) {
                CodelessLoggingEventListener.logEvent$facebook_core_release(this.mapping, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.existingOnTouchListener;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }

        public final void setSupportCodelessLogging(boolean z) {
            this.supportCodelessLogging = z;
        }
    }

    @NotNull
    public static final AutoLoggingOnTouchListener getOnTouchListener(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
        Class<RCTCodelessLoggingEventListener> cls = RCTCodelessLoggingEventListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(eventBinding, "mapping");
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(view2, "hostView");
            return new AutoLoggingOnTouchListener(eventBinding, view, view2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }
}
