package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import oOOO0O0O.o00ooOO.OooOo00;

public abstract class r7 {

    public class a implements Animation.AnimationListener {
        final /* synthetic */ View a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f3464b;

        public a(View view, Runnable runnable) {
            this.a = view;
            this.f3464b = runnable;
        }

        public void onAnimationEnd(Animation animation) {
            Runnable runnable = this.f3464b;
            if (runnable != null) {
                runnable.run();
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
            this.a.setVisibility(0);
        }
    }

    public class b implements Animation.AnimationListener {
        final /* synthetic */ View a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f3465b;

        public b(View view, Runnable runnable) {
            this.a = view;
            this.f3465b = runnable;
        }

        public void onAnimationEnd(Animation animation) {
            this.a.setVisibility(4);
            Runnable runnable = this.f3465b;
            if (runnable != null) {
                runnable.run();
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
            this.a.setVisibility(0);
        }
    }

    public static void a(View view, long j, Runnable runnable) {
        view.setVisibility(4);
        view.bringToFront();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setAnimationListener(new a(view, runnable));
        view.startAnimation(alphaAnimation);
    }

    public static boolean b(int i) {
        return i == 0;
    }

    public static void c(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    public static void b(View view, long j, Runnable runnable) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setAnimationListener(new b(view, runnable));
        view.startAnimation(alphaAnimation);
    }

    public static Activity b(View view, k kVar) {
        if (view == null) {
            return null;
        }
        int i = 0;
        while (i < 1000) {
            try {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                ViewParent parent = view.getParent();
                if (!(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
                i++;
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("ViewUtils", "Encountered error while retrieving activity from view", th);
                }
            }
        }
        return null;
    }

    public static boolean a(int i, int i2) {
        return b(i) != b(i2);
    }

    public static String a(int i) {
        if (i == 0) {
            return "VISIBLE";
        }
        if (i == 4) {
            return "INVISIBLE";
        }
        if (i == 8) {
            return "GONE";
        }
        return String.valueOf(i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        if ((r2 & 16) == 16) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0061, code lost:
        if ((r2 & 1) == 1) goto L_0x0063;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int[] a(int r2, int r3, int r4) {
        /*
            if (r2 != 0) goto L_0x0007
            int[] r2 = new int[]{r3, r4}
            return r2
        L_0x0007:
            r0 = r2 & 119(0x77, float:1.67E-43)
            r1 = 119(0x77, float:1.67E-43)
            if (r0 != r1) goto L_0x0014
            r2 = 13
            int[] r2 = new int[]{r2}
            return r2
        L_0x0014:
            r0 = r2 & 112(0x70, float:1.57E-43)
            r1 = 112(0x70, float:1.57E-43)
            if (r0 != r1) goto L_0x001b
            goto L_0x0033
        L_0x001b:
            r0 = r2 & 48
            r1 = 48
            if (r0 != r1) goto L_0x0024
            r3 = 10
            goto L_0x0035
        L_0x0024:
            r0 = r2 & 80
            r1 = 80
            if (r0 != r1) goto L_0x002d
            r3 = 12
            goto L_0x0035
        L_0x002d:
            r0 = r2 & 16
            r1 = 16
            if (r0 != r1) goto L_0x0035
        L_0x0033:
            r3 = 15
        L_0x0035:
            r0 = r2 & 7
            r1 = 7
            if (r0 != r1) goto L_0x003b
            goto L_0x0063
        L_0x003b:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r1 = r2 & r0
            if (r1 != r0) goto L_0x0045
            r4 = 20
            goto L_0x0065
        L_0x0045:
            r0 = r2 & 3
            r1 = 3
            if (r0 != r1) goto L_0x004d
            r4 = 9
            goto L_0x0065
        L_0x004d:
            r0 = 8388613(0x800005, float:1.175495E-38)
            r1 = r2 & r0
            if (r1 != r0) goto L_0x0057
            r4 = 21
            goto L_0x0065
        L_0x0057:
            r0 = r2 & 5
            r1 = 5
            if (r0 != r1) goto L_0x005f
            r4 = 11
            goto L_0x0065
        L_0x005f:
            r0 = 1
            r2 = r2 & r0
            if (r2 != r0) goto L_0x0065
        L_0x0063:
            r4 = 14
        L_0x0065:
            int[] r2 = new int[]{r4, r3}
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.r7.a(int, int, int):int[]");
    }

    public static View b(View view) {
        View rootView;
        if (view == null || (rootView = view.getRootView()) == null) {
            return null;
        }
        View findViewById = rootView.findViewById(16908290);
        return findViewById != null ? findViewById : rootView;
    }

    public static void a(View view, k kVar) {
        if (view != null && kVar != null && k0.b()) {
            view.setOnApplyWindowInsetsListener(new OooOo00(kVar, 0));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ WindowInsets a(k kVar, View view, WindowInsets windowInsets) {
        Insets R7N8DF4OVS = windowInsets.getInsets(((Integer) kVar.a(l4.y2)).intValue());
        view.setPadding(R7N8DF4OVS.left, R7N8DF4OVS.top, R7N8DF4OVS.right, R7N8DF4OVS.bottom);
        return WindowInsets.CONSUMED;
    }

    public static boolean a(View view, Activity activity) {
        if (!(activity == null || view == null)) {
            Window window = activity.getWindow();
            if (window != null) {
                return a(view, window.getDecorView());
            }
            View findViewById = activity.findViewById(16908290);
            if (findViewById != null) {
                return a(view, findViewById.getRootView());
            }
        }
        return false;
    }

    private static boolean a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (a(view, viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String a(View view) {
        return view.getClass().getName() + '@' + Integer.toHexString(view.hashCode());
    }
}
