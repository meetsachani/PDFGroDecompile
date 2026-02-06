package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.Eq.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class by {
    private static int Eq(View view, int i) {
        if (i == 3) {
            return Ayh.eV(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean Is(View view, int i) {
        float Is = Is(view);
        return Is > 0.0f && Is >= ((float) i) / 100.0f;
    }

    private static boolean vDE(View view) {
        return view != null && view.isShown();
    }

    public static float Is(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0) {
                    if (view.getParent() != null) {
                        Rect rect = new Rect();
                        if (!view.getGlobalVisibleRect(rect)) {
                            return -1.0f;
                        }
                        long height = ((long) rect.height()) * ((long) rect.width());
                        long height2 = ((long) view.getHeight()) * ((long) view.getWidth());
                        if (height2 <= 0) {
                            return -1.0f;
                        }
                        return ((float) height) / ((float) height2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static int vDE(View view, int i) {
        if (i == 3) {
            return (int) (((double) Ayh.Eq(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    private static int vDE(View view, int i, int i2, boolean z) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!vDE(view)) {
            return 1;
        }
        if (!Is(view, i2, z)) {
            return 6;
        }
        return !Is(view, i) ? 3 : 0;
    }

    private static boolean Is(View view, int i, boolean z) {
        return (i != 1 || !z) ? view.getWidth() >= vDE(view, i) && view.getHeight() >= Eq(view, i) : view.getWidth() > 0 && view.getHeight() > 0;
    }

    public static boolean Is(View view, int i, int i2, boolean z) {
        if (i2 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() == 0) {
                        if ((view instanceof ySz) || (view instanceof EM)) {
                            break;
                        }
                        view = (View) view.getParent();
                    } else {
                        return false;
                    }
                } catch (Throwable unused) {
                }
            }
            if (z) {
                i = 0;
            }
        }
        return vDE(view, i, i2, z) == 0;
    }
}
