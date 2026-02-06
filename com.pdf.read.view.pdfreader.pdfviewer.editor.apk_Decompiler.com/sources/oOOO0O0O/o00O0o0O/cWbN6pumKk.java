package oOOO0O0O.o00o0O0O;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import oOOO0O0O.o000Oooo.o00O0O;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00o0O00.C2796eyd3OXAZgV;
import oOOO0O0O.o00o0OOO.C2804HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements R7N8DF4OVS {
    private static final String TAG = "cWbN6pumKk";
    public static final cWbN6pumKk Wja3o2vx62 = new Object();
    private static final ArrayList<Integer> insetsTypeMasks = OooOO0O.ooOO(1, 2, 4, 8, 16, 32, 64, 128);

    public static Rect Wja3o2vx62(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", (Class[]) null).invoke(obj, (Object[]) null);
                C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", (Class[]) null).invoke(obj, (Object[]) null);
                C8255OooO0o0.OooOO0O(invoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) invoke2);
            }
        } catch (NoSuchFieldException e) {
            Log.w(TAG, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e2) {
            Log.w(TAG, e2);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (IllegalAccessException e3) {
            Log.w(TAG, e3);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e4) {
            Log.w(TAG, e4);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor((Class[]) null);
                constructor.setAccessible(true);
                Object newInstance = constructor.newInstance((Object[]) null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", new Class[]{newInstance.getClass()});
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, new Object[]{newInstance});
                Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(newInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (ClassNotFoundException e5) {
                Log.w(TAG, e5);
            } catch (NoSuchMethodException e6) {
                Log.w(TAG, e6);
            } catch (NoSuchFieldException e7) {
                Log.w(TAG, e7);
            } catch (IllegalAccessException e8) {
                Log.w(TAG, e8);
            } catch (InvocationTargetException e9) {
                Log.w(TAG, e9);
            } catch (InstantiationException e10) {
                Log.w(TAG, e10);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    public final BsUTWEAMAI HISPj7KHQ7(Context context) {
        Rect rect;
        oo0o0Oo oo0o0oo;
        C8255OooO0o0.OooOOO0(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            oo0o0Oo OooOOO = oo0o0Oo.OooOOO((View) null, windowManager.getCurrentWindowMetrics().getWindowInsets());
            Rect cWbN6pumKk = windowManager.getCurrentWindowMetrics().getBounds();
            C8255OooO0o0.OooOO0o(cWbN6pumKk, "wm.currentWindowMetrics.bounds");
            return new BsUTWEAMAI(cWbN6pumKk, OooOOO);
        }
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            boolean z = context2 instanceof Activity;
            if (!z && !(context2 instanceof InputMethodService)) {
                ContextWrapper contextWrapper = (ContextWrapper) context2;
                if (contextWrapper.getBaseContext() != null) {
                    context2 = contextWrapper.getBaseContext();
                    C8255OooO0o0.OooOO0o(context2, "iterator.baseContext");
                }
            }
            if (z) {
                Activity activity = (Activity) context2;
                C8255OooO0o0.OooOOO0(activity, "activity");
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    rect = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
                    C8255OooO0o0.OooOO0o(rect, "wm.currentWindowMetrics.bounds");
                } else if (i >= 29) {
                    Configuration configuration = activity.getResources().getConfiguration();
                    try {
                        Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(configuration);
                        Object invoke = obj.getClass().getDeclaredMethod("getBounds", (Class[]) null).invoke(obj, (Object[]) null);
                        C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                        rect = new Rect((Rect) invoke);
                    } catch (NoSuchFieldException e) {
                        Log.w(TAG, e);
                        rect = Wja3o2vx62(activity);
                    } catch (NoSuchMethodException e2) {
                        Log.w(TAG, e2);
                        rect = Wja3o2vx62(activity);
                    } catch (IllegalAccessException e3) {
                        Log.w(TAG, e3);
                        rect = Wja3o2vx62(activity);
                    } catch (InvocationTargetException e4) {
                        Log.w(TAG, e4);
                        rect = Wja3o2vx62(activity);
                    }
                } else {
                    rect = Wja3o2vx62(activity);
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 30) {
                    oo0o0oo = new o00O0O().HISPj7KHQ7();
                    C8255OooO0o0.OooOO0o(oo0o0oo, "{\n            WindowInse…ilder().build()\n        }");
                } else if (i2 >= 30) {
                    oo0o0oo = C2804HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7(activity);
                } else {
                    throw new Exception("Incompatible SDK version");
                }
                return new BsUTWEAMAI(new C2796eyd3OXAZgV(rect), oo0o0oo);
            } else if (context2 instanceof InputMethodService) {
                Object systemService = context.getSystemService("window");
                C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                C8255OooO0o0.OooOO0o(defaultDisplay, "wm.defaultDisplay");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect2 = new Rect(0, 0, point.x, point.y);
                oo0o0Oo HISPj7KHQ7 = new o00O0O().HISPj7KHQ7();
                C8255OooO0o0.OooOO0o(HISPj7KHQ7, "Builder().build()");
                return new BsUTWEAMAI(rect2, HISPj7KHQ7);
            } else {
                throw new IllegalArgumentException(context + " is not a UiContext");
            }
        }
        throw new IllegalArgumentException("Context " + context + " is not a UiContext");
    }
}
