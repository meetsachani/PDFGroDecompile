package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;

public class a0 {
    private static volatile DisplayManager.DisplayListener a = null;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f6817b = false;
    private static String c = null;
    private static String d = null;
    private static String e = null;
    private static volatile boolean f = false;
    private static volatile boolean g = false;
    private static DisplayManager h;

    public static class a implements DisplayManager.DisplayListener {
        public void onDisplayAdded(int i) {
            a0.b(i, 1);
        }

        public void onDisplayChanged(int i) {
            a0.b(i, 3);
        }

        public void onDisplayRemoved(int i) {
            a0.b(i, 2);
        }
    }

    public static void b(Context context) {
        Handler b2;
        if (!f6817b) {
            if (a == null) {
                a = new a();
            }
            if (h == null) {
                h = (DisplayManager) context.getSystemService("display");
            }
            if (h != null && (b2 = r0.b()) != null) {
                try {
                    h.registerDisplayListener(a, b2);
                    f6817b = true;
                } catch (Exception unused) {
                }
            }
        }
    }

    private static String a(Display display) {
        String name = display.getName();
        boolean z = false;
        Object a2 = v0.a(display, display.getClass(), "getType", new Class[0], new Object[0]);
        Object a3 = v0.a(display, display.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object a4 = v0.a((Object) null, display.getClass(), "TYPE_VIRTUAL", (Object) null);
        if (!(a2 == null || a4 == null || ((Integer) a2).intValue() != ((Integer) a4).intValue())) {
            z = true;
        }
        return String.format("%s#%s#%b", new Object[]{a3, name, Boolean.valueOf(z)});
    }

    private static String a(int i) {
        Display display = h.getDisplay(i);
        return display != null ? a(display) : "pd";
    }

    /* access modifiers changed from: private */
    public static void b(int i, int i2) {
        if (i != 0) {
            try {
                String a2 = a(i);
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3 && !a2.equals(e)) {
                            e = a2;
                        }
                    } else if (!a2.equals(d)) {
                        d = a2;
                    }
                } else if (!a2.equals(c)) {
                    c = a2;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(Context context) {
        Display[] displays;
        if (f6817b && (c != null || d != null || e != null)) {
            return true;
        }
        if (f6817b && f) {
            return g;
        }
        int i = 0;
        if (context == null) {
            return false;
        }
        if (h == null) {
            h = (DisplayManager) context.getSystemService("display");
        }
        DisplayManager displayManager = h;
        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
            int length = displays.length;
            while (true) {
                if (i < length) {
                    Display display = displays[i];
                    if (display != null && display.getDisplayId() != 0) {
                        g = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        f = true;
        return g;
    }
}
