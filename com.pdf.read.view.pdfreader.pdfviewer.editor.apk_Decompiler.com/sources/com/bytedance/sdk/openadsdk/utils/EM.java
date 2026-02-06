package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class EM {

    public static class Is implements View.OnLayoutChangeListener {
        private int Eq;
        private final Drawable Is;
        private int vDE;

        public Is(Drawable drawable) {
            this.Is = drawable;
        }

        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 != this.vDE || i10 != this.Eq) {
                this.vDE = i9;
                this.Eq = i10;
                this.Is.setBounds(0, 0, i9, i10);
            }
        }
    }

    public static void Is(ViewGroup viewGroup, feP fep) {
        if (viewGroup != null && fep != null && !TextUtils.isEmpty(fep.iEF())) {
            try {
                int i = YWK.QOR;
                if (viewGroup.getTag(i) == null) {
                    viewGroup.setTag(i, Integer.valueOf(i));
                    Drawable Is2 = Is(viewGroup.getResources(), fep);
                    if (Is2 != null) {
                        viewGroup.setForeground(Is2);
                    }
                }
            } catch (Throwable th) {
                ySz.Eq("add overlay fail", th.getMessage());
            }
        }
    }

    public static void Is(Activity activity, feP fep) {
        if (activity != null && fep != null && !TextUtils.isEmpty(fep.iEF())) {
            try {
                View decorView = activity.getWindow().getDecorView();
                int i = YWK.QOR;
                if (decorView.getTag(i) == null) {
                    activity.getWindow().getDecorView().setTag(i, Integer.valueOf(i));
                    Drawable Is2 = Is(activity.getResources(), fep);
                    if (Is2 != null) {
                        activity.getWindow().getDecorView().setForeground(Is2);
                    }
                }
            } catch (Throwable th) {
                ySz.Eq("add overlay fail", th.getMessage());
            }
        }
    }

    @Nullable
    private static Drawable Is(Resources resources, feP fep) {
        try {
            String iEF = fep.iEF();
            if (TextUtils.isEmpty(iEF)) {
                return null;
            }
            byte[] decode = Base64.decode(iEF, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(decode, 0, decode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
