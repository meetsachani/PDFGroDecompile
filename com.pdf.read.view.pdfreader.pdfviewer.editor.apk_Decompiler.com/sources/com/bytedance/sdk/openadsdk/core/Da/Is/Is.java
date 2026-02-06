package com.bytedance.sdk.openadsdk.core.Da.Is;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class Is {
    @NonNull
    public static Pair<Float, Float> Is(Window window, int i) {
        View decorView = window.getDecorView();
        float[] fArr = {(float) (decorView.getWidth() - (decorView.getPaddingLeft() * 2)), (float) (decorView.getHeight() - (decorView.getPaddingTop() * 2))};
        fArr[0] = (float) Ayh.Eq(window.getContext(), fArr[0]);
        float Eq = (float) Ayh.Eq(window.getContext(), fArr[1]);
        fArr[1] = Eq;
        if (fArr[0] < 10.0f || Eq < 10.0f) {
            fArr = Is(window.getContext(), Ayh.Eq(window.getContext(), Ayh.Is()), i);
        }
        float max = Math.max(fArr[0], fArr[1]);
        float min = Math.min(fArr[0], fArr[1]);
        if (i == 1) {
            fArr[0] = min;
            fArr[1] = max;
        } else {
            fArr[0] = max;
            fArr[1] = min;
        }
        return new Pair<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
    }

    public static float vDE(Context context) {
        return (float) Ayh.Eq(context, (float) Ayh.eAq(context));
    }

    private static float[] Is(Context context, int i, int i2) {
        float Is = Is(context);
        float vDE = vDE(context);
        if ((i2 == 1) != (Is > vDE)) {
            float f = Is + vDE;
            vDE = f - vDE;
            Is = f - vDE;
        }
        if (i2 == 1) {
            Is -= (float) i;
        } else {
            vDE -= (float) i;
        }
        return new float[]{vDE, Is};
    }

    public static float Is(Context context) {
        return (float) Ayh.Eq(context, (float) Ayh.PLq(context));
    }
}
