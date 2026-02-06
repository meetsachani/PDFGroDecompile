package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public final class ke {

    /* renamed from: ｋ  reason: contains not printable characters */
    private static Rect f2877 = new Rect();

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static <E extends View> void m3894(Activity activity, Class<E> cls, int i, String str, boolean z, boolean z2, List<Integer> list, List<String> list2, List<E> list3) {
        Activity activity2 = activity;
        if (i != -1) {
            View findViewById = activity.findViewById(i);
            Class<E> cls2 = cls;
            List<E> list4 = list3;
            if (cls.isInstance(findViewById)) {
                list4.add(findViewById);
                if (z) {
                    return;
                }
            }
            m3902(findViewById, cls, str, z, z2, list, list2, list3);
            if (list3.size() > 0 && z) {
                return;
            }
        } else {
            Class<E> cls3 = cls;
            List<E> list5 = list3;
        }
        View findViewById2 = activity.findViewById(16908290);
        if (findViewById2 != null) {
            m3897(findViewById2, cls, str, z, z2, list, list2, list3);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static <E extends View> E m3895(Activity activity, Class<E> cls, int i, List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        m3894(activity, cls, i, str, true, false, (List<Integer>) null, list, arrayList);
        if (arrayList.size() > 0) {
            return (View) arrayList.get(0);
        }
        return null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static <E extends View> void m3902(View view, Class<E> cls, String str, boolean z, boolean z2, List<Integer> list, List<String> list2, List<E> list3) {
        View view2 = view;
        List<E> list4 = list3;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (m3905(childAt, cls, str, list, list2)) {
                    list4.add(childAt);
                    if (!z) {
                        if (z2) {
                            m3902(childAt, cls, str, z, z2, list, list2, list3);
                        }
                    } else {
                        return;
                    }
                } else {
                    m3902(childAt, cls, str, z, z2, list, list2, list3);
                    if (list4 != null && list3.size() > 0 && z) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static View m3904(Activity activity) {
        return activity.findViewById(16908290);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static <E extends View> void m3907(Activity activity, Class<E> cls, boolean z, List<Integer> list, List<String> list2, List<E> list3) {
        m3894(activity, cls, -1, (String) null, false, z, list, list2, list3);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static <E extends View> boolean m3905(View view, Class<E> cls, String str, List<Integer> list, List<String> list2) {
        if (!cls.isInstance(view)) {
            return false;
        }
        if ((m3900((List) list) || list.contains(Integer.valueOf(view.getId()))) && !m3903(list2, view)) {
            return str == null || view.getClass().getName().startsWith(str);
        }
        return false;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Activity m3906(View view) {
        if (view != null) {
            View view2 = view;
            while (view2.getId() != 16908290 && (view2.getParent() instanceof View)) {
                view2 = (View) view2.getParent();
            }
            for (Context context = view2.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            View findViewById = view.findViewById(16908290);
            if (findViewById != null && (findViewById.getContext() instanceof Activity)) {
                return (Activity) findViewById.getContext();
            }
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r8v4, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <E extends android.view.View> void m3897(android.view.View r8, java.lang.Class<E> r9, java.lang.String r10, boolean r11, boolean r12, java.util.List<java.lang.Integer> r13, java.util.List<java.lang.String> r14, java.util.List<E> r15) {
        /*
            r0 = r8
        L_0x0001:
            android.view.ViewParent r8 = r0.getParent()
            if (r8 == 0) goto L_0x0017
            android.view.ViewParent r8 = r0.getParent()
            boolean r8 = r8 instanceof android.view.ViewGroup
            if (r8 == 0) goto L_0x0017
            android.view.ViewParent r8 = r0.getParent()
            r0 = r8
            android.view.View r0 = (android.view.View) r0
            goto L_0x0001
        L_0x0017:
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            m3902(r0, r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ke.m3897(android.view.View, java.lang.Class, java.lang.String, boolean, boolean, java.util.List, java.util.List, java.util.List):void");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static <E extends View> E m3896(View view, Class<E> cls, boolean z) {
        ArrayList arrayList = new ArrayList();
        m3898(view, cls, true, z, (List<Integer>) null, (List<String>) null, arrayList);
        if (!arrayList.isEmpty()) {
            return (View) arrayList.get(0);
        }
        return null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean m3903(List<String> list, View view) {
        return list != null && list.contains(view.getClass().getName());
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static View m3901(View view) {
        while (view.getParent() instanceof View) {
            view = (View) view.getParent();
        }
        return view;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static <E extends View> void m3898(View view, Class<E> cls, boolean z, boolean z2, List<Integer> list, List<String> list2, List<E> list3) {
        m3902(view, cls, (String) null, z, z2, list, list2, list3);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static boolean m3900(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static boolean m3899(View view) {
        view.getHitRect(f2877);
        return view.getGlobalVisibleRect(f2877);
    }
}
