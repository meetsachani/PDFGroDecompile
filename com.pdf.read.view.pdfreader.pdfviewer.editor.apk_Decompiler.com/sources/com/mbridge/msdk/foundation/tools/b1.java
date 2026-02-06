package com.mbridge.msdk.foundation.tools;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

public class b1 {
    private static boolean a = false;

    private static int a(View view, ViewGroup viewGroup) {
        int i = 0;
        while (i < viewGroup.getChildCount() && viewGroup.getChildAt(i) != view) {
            i++;
        }
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0049, code lost:
        if (((r7 * r3) * 2) < (r6.getMeasuredWidth() * r6.getMeasuredHeight())) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean a(android.view.View r6, android.view.View r7, int r8) {
        /*
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.getGlobalVisibleRect(r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r7.getGlobalVisibleRect(r1)
            boolean r7 = android.graphics.Rect.intersects(r0, r1)
            r2 = 0
            if (r7 == 0) goto L_0x005a
            int r7 = r0.right
            int r3 = r1.right
            int r7 = java.lang.Math.min(r7, r3)
            int r3 = r0.left
            int r4 = r1.left
            int r3 = java.lang.Math.max(r3, r4)
            int r7 = r7 - r3
            int r3 = r0.bottom
            int r4 = r1.bottom
            int r3 = java.lang.Math.min(r3, r4)
            int r0 = r0.top
            int r1 = r1.top
            int r0 = java.lang.Math.max(r0, r1)
            int r3 = r3 - r0
            r0 = 1
            if (r8 == r0) goto L_0x004b
            int r1 = r7 * r3
            int r1 = r1 * 2
            int r4 = r6.getMeasuredHeight()
            int r5 = r6.getMeasuredWidth()
            int r5 = r5 * r4
            if (r1 >= r5) goto L_0x0059
        L_0x004b:
            if (r8 != r0) goto L_0x005a
            int r7 = r7 * r3
            int r8 = r6.getMeasuredHeight()
            int r6 = r6.getMeasuredWidth()
            int r6 = r6 * r8
            if (r7 < r6) goto L_0x005a
        L_0x0059:
            r2 = r0
        L_0x005a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.b1.a(android.view.View, android.view.View, int):boolean");
    }

    private static boolean a(View view, ViewGroup viewGroup, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            o0.b("ViewUtils", "View Judge : Start Loop");
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0 && a(view, childAt, i)) {
                if ((childAt instanceof WebView) && childAt.getVisibility() == 0) {
                    o0.b("ViewUtils", "View Judge : View Covered by WebView.");
                    a = true;
                }
                if (a(childAt)) {
                    o0.b("ViewUtils", "View Judge : View Covered and Cover ViewGroup is not transparent.");
                    a = true;
                }
                if (a) {
                    break;
                } else if (childAt instanceof ViewGroup) {
                    a(view, (ViewGroup) childAt, i);
                }
            }
        }
        return a;
    }

    public static boolean a(View view, int i) {
        if (view == null) {
            return true;
        }
        if (view.getVisibility() != 0) {
            o0.b("ViewUtils", "Banner Judge : Banner's not visible.");
            return true;
        }
        float f = 0.5f;
        if (view.getAlpha() < 0.5f) {
            o0.b("ViewUtils", "Banner Judge : Banner's alpha must set up 50%.");
            return true;
        } else if (view.getParent() == null || !(view.getParent() instanceof ViewGroup) || ((ViewGroup) view.getParent()).getVisibility() == 0) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            if (i == 1) {
                f = 0.0f;
            }
            boolean z = ((float) ((rect.right - rect.left) * (rect.bottom - rect.top))) > ((float) (view.getMeasuredWidth() * view.getMeasuredHeight())) * f;
            boolean z2 = globalVisibleRect && z;
            o0.b("ViewUtils", "View Judge : partVisible is " + globalVisibleRect + " halfPercentVisible is " + z);
            StringBuilder sb = new StringBuilder("View Judge : totalViewVisible is ");
            sb.append(z2);
            o0.b("ViewUtils", sb.toString());
            if (!z2) {
                return true;
            }
            ViewGroup viewGroup = view;
            while (viewGroup.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
                for (int a2 = a(viewGroup, viewGroup2) + 1; a2 < viewGroup2.getChildCount(); a2++) {
                    View childAt = viewGroup2.getChildAt(a2);
                    if (childAt.getVisibility() == 0 && a(view, childAt, i)) {
                        if (childAt instanceof ViewGroup) {
                            ViewGroup viewGroup3 = (ViewGroup) childAt;
                            if (viewGroup3.getChildCount() > 0) {
                                o0.b("ViewUtils", "View Judge : Covered by ViewGroup.");
                                boolean a3 = a(view, viewGroup3, i);
                                a = false;
                                if (a3) {
                                    return true;
                                }
                            }
                        }
                        if (a(childAt)) {
                            o0.b("ViewUtils", "View Judge : View Covered and Cover View is not transparent.");
                            return true;
                        }
                    }
                }
                viewGroup = viewGroup2;
            }
            o0.b("ViewUtils", "View Judge : Well done, View is not covered.");
            return false;
        } else {
            o0.b("ViewUtils", "View Judge : View's container is not visible.");
            return true;
        }
    }

    public static boolean a(View view) {
        if ((view == null || !(view.getTag() instanceof String) || !"mb_wm".equals(view.getTag())) && view.getBackground() != null && view.getBackground().getAlpha() > 127 && view.getAlpha() > 0.5f) {
            return true;
        }
        return false;
    }
}
