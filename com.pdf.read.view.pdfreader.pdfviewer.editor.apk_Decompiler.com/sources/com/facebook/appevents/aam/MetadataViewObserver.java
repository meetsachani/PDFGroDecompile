package com.facebook.appevents.aam;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Regex;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MetadataViewObserver implements ViewTreeObserver.OnGlobalFocusChangeListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int MAX_TEXT_LENGTH = 100;
    @NotNull
    private static final Map<Integer, MetadataViewObserver> observers = new HashMap();
    @NotNull
    private final WeakReference<Activity> activityWeakReference;
    @NotNull
    private final AtomicBoolean isTracking;
    @NotNull
    private final Set<String> processedText = new LinkedHashSet();
    @NotNull
    private final Handler uiThreadHandler = new Handler(Looper.getMainLooper());

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final String access$preNormalize(Companion companion, String str, String str2) {
            companion.getClass();
            return "r2".equals(str) ? new Regex("[^\\d.]").replace((CharSequence) str2, "") : str2;
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0043, code lost:
            if (r4.equals("r4") == false) goto L_0x0079;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0046, code lost:
            r5 = new kotlin.text.Regex("[^a-z]+").replace((java.lang.CharSequence) r5, "");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x003a, code lost:
            if (r4.equals("r5") == false) goto L_0x0079;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final void access$putUserData(com.facebook.appevents.aam.MetadataViewObserver.Companion r2, java.util.Map r3, java.lang.String r4, java.lang.String r5) {
            /*
                r2.getClass()
                int r2 = r4.hashCode()
                r0 = 0
                switch(r2) {
                    case 3585: goto L_0x0054;
                    case 3586: goto L_0x003d;
                    case 3587: goto L_0x0034;
                    case 3588: goto L_0x000d;
                    default: goto L_0x000b;
                }
            L_0x000b:
                goto L_0x0079
            L_0x000d:
                java.lang.String r2 = "r6"
                boolean r2 = r4.equals(r2)
                if (r2 != 0) goto L_0x0016
                goto L_0x0079
            L_0x0016:
                java.lang.String r2 = "-"
                boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r5, r2, r0)
                if (r1 == 0) goto L_0x0079
                kotlin.text.Regex r1 = new kotlin.text.Regex
                r1.<init>((java.lang.String) r2)
                java.util.List r2 = r1.split(r5, r0)
                java.util.Collection r2 = (java.util.Collection) r2
                java.lang.String[] r5 = new java.lang.String[r0]
                java.lang.Object[] r2 = r2.toArray(r5)
                java.lang.String[] r2 = (java.lang.String[]) r2
                r5 = r2[r0]
                goto L_0x0079
            L_0x0034:
                java.lang.String r2 = "r5"
                boolean r2 = r4.equals(r2)
                if (r2 != 0) goto L_0x0046
                goto L_0x0079
            L_0x003d:
                java.lang.String r2 = "r4"
                boolean r2 = r4.equals(r2)
                if (r2 != 0) goto L_0x0046
                goto L_0x0079
            L_0x0046:
                kotlin.text.Regex r2 = new kotlin.text.Regex
                java.lang.String r0 = "[^a-z]+"
                r2.<init>((java.lang.String) r0)
                java.lang.String r0 = ""
                java.lang.String r5 = r2.replace((java.lang.CharSequence) r5, (java.lang.String) r0)
                goto L_0x0079
            L_0x0054:
                java.lang.String r2 = "r3"
                boolean r2 = r4.equals(r2)
                if (r2 != 0) goto L_0x005d
                goto L_0x0079
            L_0x005d:
                java.lang.String r2 = "m"
                boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r5, r2, r0)
                if (r1 != 0) goto L_0x0078
                java.lang.String r1 = "b"
                boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r5, r1, r0)
                if (r1 != 0) goto L_0x0078
                java.lang.String r1 = "ge"
                boolean r5 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r5, r1, r0)
                if (r5 == 0) goto L_0x0076
                goto L_0x0078
            L_0x0076:
                java.lang.String r2 = "f"
            L_0x0078:
                r5 = r2
            L_0x0079:
                r3.put(r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.aam.MetadataViewObserver.Companion.access$putUserData(com.facebook.appevents.aam.MetadataViewObserver$Companion, java.util.Map, java.lang.String, java.lang.String):void");
        }

        public final void startTrackingActivity(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            int hashCode = activity.hashCode();
            Map access$getObservers$cp = MetadataViewObserver.access$getObservers$cp();
            Integer valueOf = Integer.valueOf(hashCode);
            Object obj = access$getObservers$cp.get(valueOf);
            if (obj == null) {
                obj = new MetadataViewObserver(activity, (C8263OyIbF7L6XB) null);
                access$getObservers$cp.put(valueOf, obj);
            }
            MetadataViewObserver.access$startTracking((MetadataViewObserver) obj);
        }

        public final void stopTrackingActivity(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            MetadataViewObserver metadataViewObserver = (MetadataViewObserver) MetadataViewObserver.access$getObservers$cp().remove(Integer.valueOf(activity.hashCode()));
            if (metadataViewObserver != null) {
                MetadataViewObserver.access$stopTracking(metadataViewObserver);
            }
        }
    }

    public MetadataViewObserver(Activity activity, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.activityWeakReference = new WeakReference<>(activity);
        this.isTracking = new AtomicBoolean(false);
    }

    public static final /* synthetic */ Map access$getObservers$cp() {
        Class<MetadataViewObserver> cls = MetadataViewObserver.class;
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

    public static final void access$startTracking(MetadataViewObserver metadataViewObserver) {
        Class<MetadataViewObserver> cls = MetadataViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                metadataViewObserver.getClass();
                if (!CrashShieldHandler.isObjectCrashing(metadataViewObserver)) {
                    if (!metadataViewObserver.isTracking.getAndSet(true)) {
                        View rootView = AppEventUtility.getRootView(metadataViewObserver.activityWeakReference.get());
                        if (rootView != null) {
                            ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalFocusChangeListener(metadataViewObserver);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void access$stopTracking(MetadataViewObserver metadataViewObserver) {
        Class<MetadataViewObserver> cls = MetadataViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                metadataViewObserver.getClass();
                if (!CrashShieldHandler.isObjectCrashing(metadataViewObserver)) {
                    if (metadataViewObserver.isTracking.getAndSet(false)) {
                        View rootView = AppEventUtility.getRootView(metadataViewObserver.activityWeakReference.get());
                        if (rootView != null) {
                            ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnGlobalFocusChangeListener(metadataViewObserver);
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
        Class<MetadataViewObserver> cls = MetadataViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Companion.startTrackingActivity(activity);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void stopTrackingActivity(@NotNull Activity activity) {
        Class<MetadataViewObserver> cls = MetadataViewObserver.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Companion.stopTrackingActivity(activity);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void HISPj7KHQ7(View view) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C3419BsUTWEAMAI bsUTWEAMAI = new C3419BsUTWEAMAI(12, view, this);
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        bsUTWEAMAI.run();
                    } else {
                        this.uiThreadHandler.post(bsUTWEAMAI);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void Wja3o2vx62(View view) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOO0O(view, "null cannot be cast to non-null type android.widget.EditText");
                String lowerCase = OooOO0.o0000ooO(((EditText) view).getText().toString()).toString().toLowerCase();
                C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                if (lowerCase.length() != 0) {
                    if (this.processedText.contains(lowerCase)) {
                        return;
                    }
                    if (lowerCase.length() <= 100) {
                        this.processedText.add(lowerCase);
                        HashMap hashMap = new HashMap();
                        List<String> currentViewIndicators = MetadataMatcher.getCurrentViewIndicators(view);
                        List<String> list = null;
                        for (MetadataRule next : MetadataRule.Companion.getRules()) {
                            Companion companion = Companion;
                            String access$preNormalize = Companion.access$preNormalize(companion, next.getName(), lowerCase);
                            if (next.getValRule().length() <= 0 || MetadataMatcher.matchValue(access$preNormalize, next.getValRule())) {
                                if (MetadataMatcher.matchIndicator(currentViewIndicators, next.getKeyRules())) {
                                    Companion.access$putUserData(companion, hashMap, next.getName(), access$preNormalize);
                                } else {
                                    if (list == null) {
                                        list = MetadataMatcher.getAroundViewIndicators(view);
                                    }
                                    if (MetadataMatcher.matchIndicator(list, next.getKeyRules())) {
                                        Companion.access$putUserData(companion, hashMap, next.getName(), access$preNormalize);
                                    }
                                }
                            }
                        }
                        InternalAppEventsLogger.Companion.setInternalUserData(hashMap);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public void onGlobalFocusChanged(@Nullable View view, @Nullable View view2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            if (view != null) {
                try {
                    HISPj7KHQ7(view);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                    return;
                }
            }
            if (view2 != null) {
                HISPj7KHQ7(view2);
            }
        }
    }
}
