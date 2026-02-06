package com.facebook.appevents.codeless;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CodelessLoggingEventListener {
    @NotNull
    public static final CodelessLoggingEventListener INSTANCE = new Object();

    public static final class AutoLoggingOnClickListener implements View.OnClickListener {
        @Nullable
        private View.OnClickListener existingOnClickListener;
        @NotNull
        private WeakReference<View> hostView;
        @NotNull
        private EventBinding mapping;
        @NotNull
        private WeakReference<View> rootView;
        private boolean supportCodelessLogging = true;

        public AutoLoggingOnClickListener(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
            C8255OooO0o0.OooOOO0(eventBinding, "mapping");
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(view2, "hostView");
            this.mapping = eventBinding;
            this.hostView = new WeakReference<>(view2);
            this.rootView = new WeakReference<>(view);
            this.existingOnClickListener = ViewHierarchy.getExistingOnClickListener(view2);
        }

        public final boolean getSupportCodelessLogging() {
            return this.supportCodelessLogging;
        }

        public void onClick(@NotNull View view) {
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    C8255OooO0o0.OooOOO0(view, "view");
                    View.OnClickListener onClickListener = this.existingOnClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View view2 = this.rootView.get();
                    View view3 = this.hostView.get();
                    if (view2 != null && view3 != null) {
                        EventBinding eventBinding = this.mapping;
                        C8255OooO0o0.OooOO0O(eventBinding, "null cannot be cast to non-null type com.facebook.appevents.codeless.internal.EventBinding");
                        CodelessLoggingEventListener.logEvent$facebook_core_release(eventBinding, view2, view3);
                    }
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }

        public final void setSupportCodelessLogging(boolean z) {
            this.supportCodelessLogging = z;
        }
    }

    public static final class AutoLoggingOnItemClickListener implements AdapterView.OnItemClickListener {
        @Nullable
        private AdapterView.OnItemClickListener existingOnItemClickListener;
        @NotNull
        private WeakReference<AdapterView<?>> hostView;
        @NotNull
        private EventBinding mapping;
        @NotNull
        private WeakReference<View> rootView;
        private boolean supportCodelessLogging = true;

        public AutoLoggingOnItemClickListener(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull AdapterView<?> adapterView) {
            C8255OooO0o0.OooOOO0(eventBinding, "mapping");
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(adapterView, "hostView");
            this.mapping = eventBinding;
            this.hostView = new WeakReference<>(adapterView);
            this.rootView = new WeakReference<>(view);
            this.existingOnItemClickListener = adapterView.getOnItemClickListener();
        }

        public final boolean getSupportCodelessLogging() {
            return this.supportCodelessLogging;
        }

        public void onItemClick(@Nullable AdapterView<?> adapterView, @NotNull View view, int i, long j) {
            C8255OooO0o0.OooOOO0(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.existingOnItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
            View view2 = this.rootView.get();
            AdapterView adapterView2 = this.hostView.get();
            if (view2 != null && adapterView2 != null) {
                CodelessLoggingEventListener.logEvent$facebook_core_release(this.mapping, view2, adapterView2);
            }
        }

        public final void setSupportCodelessLogging(boolean z) {
            this.supportCodelessLogging = z;
        }
    }

    @NotNull
    public static final AutoLoggingOnClickListener getOnClickListener(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
        Class<CodelessLoggingEventListener> cls = CodelessLoggingEventListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(eventBinding, "mapping");
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(view2, "hostView");
            return new AutoLoggingOnClickListener(eventBinding, view, view2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final AutoLoggingOnItemClickListener getOnItemClickListener(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull AdapterView<?> adapterView) {
        Class<CodelessLoggingEventListener> cls = CodelessLoggingEventListener.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(eventBinding, "mapping");
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(adapterView, "hostView");
            return new AutoLoggingOnItemClickListener(eventBinding, view, adapterView);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void logEvent$facebook_core_release(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
        Class<CodelessLoggingEventListener> cls = CodelessLoggingEventListener.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(eventBinding, "mapping");
                C8255OooO0o0.OooOOO0(view, "rootView");
                C8255OooO0o0.OooOOO0(view2, "hostView");
                String eventName = eventBinding.getEventName();
                Bundle parameters = CodelessMatcher.Companion.getParameters(eventBinding, view, view2);
                INSTANCE.updateParameters$facebook_core_release(parameters);
                FacebookSdk.getExecutor().execute(new C3419BsUTWEAMAI(13, eventName, parameters));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void updateParameters$facebook_core_release(@NotNull Bundle bundle) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(bundle, "parameters");
                String string = bundle.getString(AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);
                if (string != null) {
                    bundle.putDouble(AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM, AppEventUtility.normalizePrice(string));
                }
                bundle.putString(Constants.IS_CODELESS_EVENT_KEY, "1");
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
