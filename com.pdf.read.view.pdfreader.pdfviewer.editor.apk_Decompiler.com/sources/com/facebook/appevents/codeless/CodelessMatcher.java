package com.facebook.appevents.codeless;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.appevents.codeless.CodelessLoggingEventListener;
import com.facebook.appevents.codeless.RCTCodelessLoggingEventListener;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.appevents.codeless.internal.ParameterComponent;
import com.facebook.appevents.codeless.internal.PathComponent;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.InternalSettings;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CodelessMatcher {
    @NotNull
    private static final String CURRENT_CLASS_NAME = ".";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String PARENT_CLASS_NAME = "..";
    private static final String TAG = CodelessMatcher.class.getCanonicalName();
    @Nullable
    private static CodelessMatcher codelessMatcher;
    @NotNull
    private final Set<Activity> activitiesSet;
    @NotNull
    private final HashMap<Integer, HashSet<String>> activityToListenerMap;
    @NotNull
    private HashSet<String> listenerSet;
    @NotNull
    private final Handler uiThreadHandler = new Handler(Looper.getMainLooper());
    @NotNull
    private final Set<ViewMatcher> viewMatchers;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final synchronized CodelessMatcher getInstance() {
            CodelessMatcher access$getCodelessMatcher$cp;
            try {
                if (CodelessMatcher.access$getCodelessMatcher$cp() == null) {
                    CodelessMatcher.access$setCodelessMatcher$cp(new CodelessMatcher((C8263OyIbF7L6XB) null));
                }
                access$getCodelessMatcher$cp = CodelessMatcher.access$getCodelessMatcher$cp();
                C8255OooO0o0.OooOO0O(access$getCodelessMatcher$cp, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            } catch (Throwable th) {
                throw th;
            }
            return access$getCodelessMatcher$cp;
        }

        @NotNull
        public final Bundle getParameters(@Nullable EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
            List<ParameterComponent> viewParameters;
            List<MatchedView> list;
            C8255OooO0o0.OooOOO0(view, "rootView");
            C8255OooO0o0.OooOOO0(view2, "hostView");
            Bundle bundle = new Bundle();
            if (!(eventBinding == null || (viewParameters = eventBinding.getViewParameters()) == null)) {
                for (ParameterComponent next : viewParameters) {
                    if (next.getValue() == null || next.getValue().length() <= 0) {
                        if (next.getPath().size() > 0) {
                            if (C8255OooO0o0.OooO0o(next.getPathType(), Constants.PATH_TYPE_RELATIVE)) {
                                list = ViewMatcher.Companion.findViewByPath(eventBinding, view2, next.getPath(), 0, -1, view2.getClass().getSimpleName());
                            } else {
                                list = ViewMatcher.Companion.findViewByPath(eventBinding, view, next.getPath(), 0, -1, view.getClass().getSimpleName());
                            }
                            Iterator<MatchedView> it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                MatchedView next2 = it2.next();
                                if (next2.getView() != null) {
                                    String textOfView = ViewHierarchy.getTextOfView(next2.getView());
                                    if (textOfView.length() > 0) {
                                        bundle.putString(next.getName(), textOfView);
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        bundle.putString(next.getName(), next.getValue());
                    }
                }
            }
            return bundle;
        }
    }

    public static final class MatchedView {
        @Nullable
        private final WeakReference<View> view;
        @NotNull
        private final String viewMapKey;

        public MatchedView(@NotNull View view2, @NotNull String str) {
            C8255OooO0o0.OooOOO0(view2, "view");
            C8255OooO0o0.OooOOO0(str, "viewMapKey");
            this.view = new WeakReference<>(view2);
            this.viewMapKey = str;
        }

        @Nullable
        public final View getView() {
            WeakReference<View> weakReference = this.view;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @NotNull
        public final String getViewMapKey() {
            return this.viewMapKey;
        }
    }

    public static final class ViewMatcher implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        private final String activityName;
        @Nullable
        private List<EventBinding> eventBindings;
        @NotNull
        private final Handler handler;
        @NotNull
        private final HashSet<String> listenerSet;
        @NotNull
        private final WeakReference<View> rootView;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            public static ArrayList HISPj7KHQ7(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        arrayList.add(childAt);
                    }
                }
                return arrayList;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:29:0x00f6, code lost:
                if (r17.getClass().getSimpleName().equals((java.lang.String) oOOO0O0O.o00oO0o.C3038OoooO.OooO00o(1, r2)) == false) goto L_0x01d5;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:39:0x013c, code lost:
                if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r9) == false) goto L_0x01d5;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:49:0x0173, code lost:
                if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r9) == false) goto L_0x01d5;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:55:0x019d, code lost:
                if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r9) == false) goto L_0x01d5;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:65:0x01d3, code lost:
                if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r7) == false) goto L_0x01d5;
             */
            @org.jetbrains.annotations.NotNull
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.util.List<com.facebook.appevents.codeless.CodelessMatcher.MatchedView> findViewByPath(@org.jetbrains.annotations.Nullable com.facebook.appevents.codeless.internal.EventBinding r16, @org.jetbrains.annotations.Nullable android.view.View r17, @org.jetbrains.annotations.NotNull java.util.List<com.facebook.appevents.codeless.internal.PathComponent> r18, int r19, int r20, @org.jetbrains.annotations.NotNull java.lang.String r21) {
                /*
                    r15 = this;
                    r0 = r17
                    r1 = r19
                    r2 = r20
                    r3 = r21
                    java.lang.String r4 = "path"
                    r12 = r18
                    oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r4)
                    java.lang.String r4 = "mapKey"
                    oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r4)
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    r4.append(r3)
                    r3 = 46
                    r4.append(r3)
                    r4.append(r2)
                    java.lang.String r3 = r4.toString()
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    if (r0 != 0) goto L_0x0030
                    return r4
                L_0x0030:
                    int r5 = r18.size()
                    r6 = 0
                    r13 = 1
                    if (r1 < r5) goto L_0x0042
                    com.facebook.appevents.codeless.CodelessMatcher$MatchedView r2 = new com.facebook.appevents.codeless.CodelessMatcher$MatchedView
                    r2.<init>(r0, r3)
                    r4.add(r2)
                    goto L_0x01e5
                L_0x0042:
                    java.lang.Object r5 = r18.get(r19)
                    com.facebook.appevents.codeless.internal.PathComponent r5 = (com.facebook.appevents.codeless.internal.PathComponent) r5
                    java.lang.String r7 = r5.getClassName()
                    java.lang.String r8 = ".."
                    boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
                    if (r7 == 0) goto L_0x0086
                    android.view.ViewParent r0 = r17.getParent()
                    boolean r2 = r0 instanceof android.view.ViewGroup
                    if (r2 == 0) goto L_0x0085
                    android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                    java.util.ArrayList r0 = HISPj7KHQ7(r0)
                    int r2 = r0.size()
                    r14 = r6
                L_0x0067:
                    if (r14 >= r2) goto L_0x0085
                    java.lang.Object r5 = r0.get(r14)
                    r7 = r5
                    android.view.View r7 = (android.view.View) r7
                    int r9 = r1 + 1
                    r5 = r15
                    r6 = r16
                    r8 = r18
                    r10 = r14
                    r11 = r3
                    java.util.List r5 = r5.findViewByPath(r6, r7, r8, r9, r10, r11)
                    java.util.Collection r5 = (java.util.Collection) r5
                    r4.addAll(r5)
                    int r14 = r14 + 1
                    goto L_0x0067
                L_0x0085:
                    return r4
                L_0x0086:
                    java.lang.String r7 = r5.getClassName()
                    java.lang.String r8 = "."
                    boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
                    if (r7 == 0) goto L_0x009b
                    com.facebook.appevents.codeless.CodelessMatcher$MatchedView r1 = new com.facebook.appevents.codeless.CodelessMatcher$MatchedView
                    r1.<init>(r0, r3)
                    r4.add(r1)
                    return r4
                L_0x009b:
                    int r7 = r5.getIndex()
                    r9 = -1
                    if (r7 == r9) goto L_0x00aa
                    int r7 = r5.getIndex()
                    if (r2 == r7) goto L_0x00aa
                    goto L_0x01d5
                L_0x00aa:
                    java.lang.Class r2 = r17.getClass()
                    java.lang.String r2 = r2.getCanonicalName()
                    java.lang.String r7 = r5.getClassName()
                    boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r7)
                    if (r2 != 0) goto L_0x00fa
                    java.lang.String r2 = r5.getClassName()
                    kotlin.text.Regex r7 = new kotlin.text.Regex
                    java.lang.String r9 = ".*android\\..*"
                    r7.<init>((java.lang.String) r9)
                    boolean r2 = r7.matches(r2)
                    if (r2 == 0) goto L_0x01d5
                    java.lang.String r2 = r5.getClassName()
                    java.lang.String[] r7 = new java.lang.String[]{r8}
                    r8 = 6
                    java.util.List r2 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r2, r7, r6, r8)
                    r7 = r2
                    java.util.Collection r7 = (java.util.Collection) r7
                    boolean r7 = r7.isEmpty()
                    r7 = r7 ^ r13
                    if (r7 == 0) goto L_0x01d5
                    java.lang.Object r2 = oOOO0O0O.o00oO0o.C3038OoooO.OooO00o(r13, r2)
                    java.lang.String r2 = (java.lang.String) r2
                    java.lang.Class r7 = r17.getClass()
                    java.lang.String r7 = r7.getSimpleName()
                    boolean r2 = r7.equals(r2)
                    if (r2 != 0) goto L_0x00fa
                    goto L_0x01d5
                L_0x00fa:
                    int r2 = r5.getMatchBitmask()
                    com.facebook.appevents.codeless.internal.PathComponent$MatchBitmaskType r7 = com.facebook.appevents.codeless.internal.PathComponent.MatchBitmaskType.ID
                    int r7 = r7.getValue()
                    r2 = r2 & r7
                    if (r2 <= 0) goto L_0x0113
                    int r2 = r5.getId()
                    int r7 = r17.getId()
                    if (r2 == r7) goto L_0x0113
                    goto L_0x01d5
                L_0x0113:
                    int r2 = r5.getMatchBitmask()
                    com.facebook.appevents.codeless.internal.PathComponent$MatchBitmaskType r7 = com.facebook.appevents.codeless.internal.PathComponent.MatchBitmaskType.TEXT
                    int r7 = r7.getValue()
                    r2 = r2 & r7
                    java.lang.String r7 = ""
                    if (r2 <= 0) goto L_0x0140
                    java.lang.String r2 = r5.getText()
                    java.lang.String r8 = com.facebook.appevents.codeless.internal.ViewHierarchy.getTextOfView(r17)
                    java.lang.String r9 = com.facebook.internal.Utility.sha256hash((java.lang.String) r8)
                    java.lang.String r9 = com.facebook.internal.Utility.coerceValueIfNullOrEmpty(r9, r7)
                    boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r8)
                    if (r8 != 0) goto L_0x0140
                    boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r9)
                    if (r2 != 0) goto L_0x0140
                    goto L_0x01d5
                L_0x0140:
                    int r2 = r5.getMatchBitmask()
                    com.facebook.appevents.codeless.internal.PathComponent$MatchBitmaskType r8 = com.facebook.appevents.codeless.internal.PathComponent.MatchBitmaskType.DESCRIPTION
                    int r8 = r8.getValue()
                    r2 = r2 & r8
                    if (r2 <= 0) goto L_0x0176
                    java.lang.String r2 = r5.getDescription()
                    java.lang.CharSequence r8 = r17.getContentDescription()
                    if (r8 != 0) goto L_0x0159
                    r8 = r7
                    goto L_0x0161
                L_0x0159:
                    java.lang.CharSequence r8 = r17.getContentDescription()
                    java.lang.String r8 = r8.toString()
                L_0x0161:
                    java.lang.String r9 = com.facebook.internal.Utility.sha256hash((java.lang.String) r8)
                    java.lang.String r9 = com.facebook.internal.Utility.coerceValueIfNullOrEmpty(r9, r7)
                    boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r8)
                    if (r8 != 0) goto L_0x0176
                    boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r9)
                    if (r2 != 0) goto L_0x0176
                    goto L_0x01d5
                L_0x0176:
                    int r2 = r5.getMatchBitmask()
                    com.facebook.appevents.codeless.internal.PathComponent$MatchBitmaskType r8 = com.facebook.appevents.codeless.internal.PathComponent.MatchBitmaskType.HINT
                    int r8 = r8.getValue()
                    r2 = r2 & r8
                    if (r2 <= 0) goto L_0x01a0
                    java.lang.String r2 = r5.getHint()
                    java.lang.String r8 = com.facebook.appevents.codeless.internal.ViewHierarchy.getHintOfView(r17)
                    java.lang.String r9 = com.facebook.internal.Utility.sha256hash((java.lang.String) r8)
                    java.lang.String r9 = com.facebook.internal.Utility.coerceValueIfNullOrEmpty(r9, r7)
                    boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r8)
                    if (r8 != 0) goto L_0x01a0
                    boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r9)
                    if (r2 != 0) goto L_0x01a0
                    goto L_0x01d5
                L_0x01a0:
                    int r2 = r5.getMatchBitmask()
                    com.facebook.appevents.codeless.internal.PathComponent$MatchBitmaskType r8 = com.facebook.appevents.codeless.internal.PathComponent.MatchBitmaskType.TAG
                    int r8 = r8.getValue()
                    r2 = r2 & r8
                    if (r2 <= 0) goto L_0x01d6
                    java.lang.String r2 = r5.getTag()
                    java.lang.Object r5 = r17.getTag()
                    if (r5 != 0) goto L_0x01b9
                    r5 = r7
                    goto L_0x01c1
                L_0x01b9:
                    java.lang.Object r5 = r17.getTag()
                    java.lang.String r5 = r5.toString()
                L_0x01c1:
                    java.lang.String r8 = com.facebook.internal.Utility.sha256hash((java.lang.String) r5)
                    java.lang.String r7 = com.facebook.internal.Utility.coerceValueIfNullOrEmpty(r8, r7)
                    boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r5)
                    if (r5 != 0) goto L_0x01d6
                    boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r7)
                    if (r2 != 0) goto L_0x01d6
                L_0x01d5:
                    return r4
                L_0x01d6:
                    int r2 = r18.size()
                    int r2 = r2 - r13
                    if (r1 != r2) goto L_0x01e5
                    com.facebook.appevents.codeless.CodelessMatcher$MatchedView r2 = new com.facebook.appevents.codeless.CodelessMatcher$MatchedView
                    r2.<init>(r0, r3)
                    r4.add(r2)
                L_0x01e5:
                    boolean r2 = r0 instanceof android.view.ViewGroup
                    if (r2 == 0) goto L_0x0212
                    android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                    java.util.ArrayList r0 = HISPj7KHQ7(r0)
                    int r2 = r0.size()
                    r14 = r6
                L_0x01f4:
                    if (r14 >= r2) goto L_0x0212
                    java.lang.Object r5 = r0.get(r14)
                    r7 = r5
                    android.view.View r7 = (android.view.View) r7
                    int r9 = r1 + 1
                    r5 = r15
                    r6 = r16
                    r8 = r18
                    r10 = r14
                    r11 = r3
                    java.util.List r5 = r5.findViewByPath(r6, r7, r8, r9, r10, r11)
                    java.util.Collection r5 = (java.util.Collection) r5
                    r4.addAll(r5)
                    int r14 = r14 + 1
                    goto L_0x01f4
                L_0x0212:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.CodelessMatcher.ViewMatcher.Companion.findViewByPath(com.facebook.appevents.codeless.internal.EventBinding, android.view.View, java.util.List, int, int, java.lang.String):java.util.List");
            }
        }

        public ViewMatcher(@Nullable View view, @NotNull Handler handler2, @NotNull HashSet<String> hashSet, @NotNull String str) {
            C8255OooO0o0.OooOOO0(handler2, "handler");
            C8255OooO0o0.OooOOO0(hashSet, "listenerSet");
            C8255OooO0o0.OooOOO0(str, "activityName");
            this.rootView = new WeakReference<>(view);
            this.handler = handler2;
            this.listenerSet = hashSet;
            this.activityName = str;
            handler2.postDelayed(this, 200);
        }

        @NotNull
        public static final List<MatchedView> findViewByPath(@Nullable EventBinding eventBinding, @Nullable View view, @NotNull List<PathComponent> list, int i, int i2, @NotNull String str) {
            return Companion.findViewByPath(eventBinding, view, list, i, i2, str);
        }

        public final void HISPj7KHQ7(MatchedView matchedView, View view, EventBinding eventBinding) {
            boolean z;
            AdapterView adapterView = (AdapterView) matchedView.getView();
            if (adapterView != null) {
                String viewMapKey = matchedView.getViewMapKey();
                AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
                if (onItemClickListener instanceof CodelessLoggingEventListener.AutoLoggingOnItemClickListener) {
                    C8255OooO0o0.OooOO0O(onItemClickListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                    if (((CodelessLoggingEventListener.AutoLoggingOnItemClickListener) onItemClickListener).getSupportCodelessLogging()) {
                        z = true;
                        if (!this.listenerSet.contains(viewMapKey) && !z) {
                            adapterView.setOnItemClickListener(CodelessLoggingEventListener.getOnItemClickListener(eventBinding, view, adapterView));
                            this.listenerSet.add(viewMapKey);
                            return;
                        }
                    }
                }
                z = false;
                if (!this.listenerSet.contains(viewMapKey)) {
                }
            }
        }

        public final void Wja3o2vx62() {
            String activityName2;
            List<EventBinding> list = this.eventBindings;
            if (list != null && this.rootView.get() != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    EventBinding eventBinding = list.get(i);
                    View view = this.rootView.get();
                    if (!(eventBinding == null || view == null || ((activityName2 = eventBinding.getActivityName()) != null && activityName2.length() != 0 && !C8255OooO0o0.OooO0o(eventBinding.getActivityName(), this.activityName)))) {
                        List<PathComponent> viewPath = eventBinding.getViewPath();
                        if (viewPath.size() <= 25) {
                            for (MatchedView next : Companion.findViewByPath(eventBinding, view, viewPath, 0, -1, this.activityName)) {
                                try {
                                    View view2 = next.getView();
                                    if (view2 != null) {
                                        View findRCTRootView = ViewHierarchy.findRCTRootView(view2);
                                        boolean z = true;
                                        if (findRCTRootView != null && ViewHierarchy.INSTANCE.isRCTButton(view2, findRCTRootView)) {
                                            View view3 = next.getView();
                                            if (view3 != null) {
                                                String viewMapKey = next.getViewMapKey();
                                                View.OnTouchListener existingOnTouchListener = ViewHierarchy.getExistingOnTouchListener(view3);
                                                if (existingOnTouchListener instanceof RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener) {
                                                    C8255OooO0o0.OooOO0O(existingOnTouchListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                                                    if (((RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener) existingOnTouchListener).getSupportCodelessLogging()) {
                                                        if (!this.listenerSet.contains(viewMapKey) && !z) {
                                                            view3.setOnTouchListener(RCTCodelessLoggingEventListener.getOnTouchListener(eventBinding, view, view3));
                                                            this.listenerSet.add(viewMapKey);
                                                        }
                                                    }
                                                }
                                                z = false;
                                                view3.setOnTouchListener(RCTCodelessLoggingEventListener.getOnTouchListener(eventBinding, view, view3));
                                                this.listenerSet.add(viewMapKey);
                                            }
                                        } else if (!C8337OooOOo0.o0ooOOo(view2.getClass().getName(), "com.facebook.react", false)) {
                                            if (!(view2 instanceof AdapterView)) {
                                                View view4 = next.getView();
                                                if (view4 != null) {
                                                    String viewMapKey2 = next.getViewMapKey();
                                                    View.OnClickListener existingOnClickListener = ViewHierarchy.getExistingOnClickListener(view4);
                                                    if (existingOnClickListener instanceof CodelessLoggingEventListener.AutoLoggingOnClickListener) {
                                                        C8255OooO0o0.OooOO0O(existingOnClickListener, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                                                        if (((CodelessLoggingEventListener.AutoLoggingOnClickListener) existingOnClickListener).getSupportCodelessLogging()) {
                                                            if (!this.listenerSet.contains(viewMapKey2) && !z) {
                                                                view4.setOnClickListener(CodelessLoggingEventListener.getOnClickListener(eventBinding, view, view4));
                                                                this.listenerSet.add(viewMapKey2);
                                                            }
                                                        }
                                                    }
                                                    z = false;
                                                    view4.setOnClickListener(CodelessLoggingEventListener.getOnClickListener(eventBinding, view, view4));
                                                    this.listenerSet.add(viewMapKey2);
                                                }
                                            } else if (view2 instanceof ListView) {
                                                HISPj7KHQ7(next, view, eventBinding);
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    Utility.logd(CodelessMatcher.access$getTAG$cp(), e);
                                }
                            }
                        }
                    }
                }
            }
        }

        public void onGlobalLayout() {
            Wja3o2vx62();
        }

        public void onScrollChanged() {
            Wja3o2vx62();
        }

        public void run() {
            View view;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
                    if (appSettingsWithoutQuery == null) {
                        return;
                    }
                    if (appSettingsWithoutQuery.getCodelessEventsEnabled()) {
                        List<EventBinding> parseArray = EventBinding.Companion.parseArray(appSettingsWithoutQuery.getEventBindings());
                        this.eventBindings = parseArray;
                        if (parseArray != null && (view = this.rootView.get()) != null) {
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalLayoutListener(this);
                                viewTreeObserver.addOnScrollChangedListener(this);
                            }
                            Wja3o2vx62();
                        }
                    }
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }
    }

    public CodelessMatcher(C8263OyIbF7L6XB oyIbF7L6XB) {
        Set<Activity> newSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        C8255OooO0o0.OooOO0o(newSetFromMap, "newSetFromMap(WeakHashMap())");
        this.activitiesSet = newSetFromMap;
        this.viewMatchers = new LinkedHashSet();
        this.listenerSet = new HashSet<>();
        this.activityToListenerMap = new HashMap<>();
    }

    public static final /* synthetic */ CodelessMatcher access$getCodelessMatcher$cp() {
        Class<CodelessMatcher> cls = CodelessMatcher.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return codelessMatcher;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        Class<CodelessMatcher> cls = CodelessMatcher.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ void access$setCodelessMatcher$cp(CodelessMatcher codelessMatcher2) {
        Class<CodelessMatcher> cls = CodelessMatcher.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                codelessMatcher = codelessMatcher2;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @NotNull
    public static final synchronized CodelessMatcher getInstance() {
        synchronized (CodelessMatcher.class) {
            if (CrashShieldHandler.isObjectCrashing(CodelessMatcher.class)) {
                return null;
            }
            try {
                CodelessMatcher instance = Companion.getInstance();
                return instance;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, CodelessMatcher.class);
                return null;
            }
        }
    }

    @NotNull
    public static final Bundle getParameters(@Nullable EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
        Class<CodelessMatcher> cls = CodelessMatcher.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return Companion.getParameters(eventBinding, view, view2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final void HISPj7KHQ7() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                for (Activity next : this.activitiesSet) {
                    if (next != null) {
                        this.viewMatchers.add(new ViewMatcher(AppEventUtility.getRootView(next), this.uiThreadHandler, this.listenerSet, next.getClass().getSimpleName()));
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void add(@org.jetbrains.annotations.NotNull android.app.Activity r3) {
        /*
            r2 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            java.lang.String r0 = "activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)     // Catch:{ all -> 0x0040 }
            boolean r0 = com.facebook.internal.InternalSettings.isUnityApp()     // Catch:{ all -> 0x0040 }
            if (r0 == 0) goto L_0x0013
            return
        L_0x0013:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0040 }
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x0040 }
            java.lang.Thread r1 = r1.getThread()     // Catch:{ all -> 0x0040 }
            if (r0 != r1) goto L_0x006e
            java.util.Set<android.app.Activity> r0 = r2.activitiesSet     // Catch:{ all -> 0x0040 }
            r0.add(r3)     // Catch:{ all -> 0x0040 }
            java.util.HashSet<java.lang.String> r0 = r2.listenerSet     // Catch:{ all -> 0x0040 }
            r0.clear()     // Catch:{ all -> 0x0040 }
            java.util.HashMap<java.lang.Integer, java.util.HashSet<java.lang.String>> r0 = r2.activityToListenerMap     // Catch:{ all -> 0x0040 }
            int r3 = r3.hashCode()     // Catch:{ all -> 0x0040 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0040 }
            java.lang.Object r3 = r0.get(r3)     // Catch:{ all -> 0x0040 }
            java.util.HashSet r3 = (java.util.HashSet) r3     // Catch:{ all -> 0x0040 }
            if (r3 == 0) goto L_0x0042
            r2.listenerSet = r3     // Catch:{ all -> 0x0040 }
            goto L_0x0042
        L_0x0040:
            r3 = move-exception
            goto L_0x0076
        L_0x0042:
            boolean r3 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)     // Catch:{ all -> 0x0040 }
            if (r3 == 0) goto L_0x0049
            goto L_0x006d
        L_0x0049:
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x005b }
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch:{ all -> 0x005b }
            java.lang.Thread r0 = r0.getThread()     // Catch:{ all -> 0x005b }
            if (r3 != r0) goto L_0x005d
            r2.HISPj7KHQ7()     // Catch:{ all -> 0x005b }
            goto L_0x006d
        L_0x005b:
            r3 = move-exception
            goto L_0x006a
        L_0x005d:
            android.os.Handler r3 = r2.uiThreadHandler     // Catch:{ all -> 0x005b }
            oOOO0O0O.o00ooOO.OooO0Oo r0 = new oOOO0O0O.o00ooOO.OooO0Oo     // Catch:{ all -> 0x005b }
            r1 = 21
            r0.<init>(r2, r1)     // Catch:{ all -> 0x005b }
            r3.post(r0)     // Catch:{ all -> 0x005b }
            goto L_0x006d
        L_0x006a:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r2)     // Catch:{ all -> 0x0040 }
        L_0x006d:
            return
        L_0x006e:
            com.facebook.FacebookException r3 = new com.facebook.FacebookException     // Catch:{ all -> 0x0040 }
            java.lang.String r0 = "Can't add activity to CodelessMatcher on non-UI thread"
            r3.<init>((java.lang.String) r0)     // Catch:{ all -> 0x0040 }
            throw r3     // Catch:{ all -> 0x0040 }
        L_0x0076:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.CodelessMatcher.add(android.app.Activity):void");
    }

    public final void destroy(@NotNull Activity activity) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(activity, "activity");
                this.activityToListenerMap.remove(Integer.valueOf(activity.hashCode()));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void remove(@NotNull Activity activity) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(activity, "activity");
                if (!InternalSettings.isUnityApp()) {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        this.activitiesSet.remove(activity);
                        this.viewMatchers.clear();
                        HashMap<Integer, HashSet<String>> hashMap = this.activityToListenerMap;
                        Integer valueOf = Integer.valueOf(activity.hashCode());
                        Object clone = this.listenerSet.clone();
                        C8255OooO0o0.OooOO0O(clone, "null cannot be cast to non-null type java.util.HashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.HashSet<kotlin.String> }");
                        hashMap.put(valueOf, (HashSet) clone);
                        this.listenerSet.clear();
                        return;
                    }
                    throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
