package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.ID.Is.Is;
import com.bytedance.sdk.openadsdk.ID.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.util.Objects;

public class uQ {

    public interface Is {
        void Is();

        void Is(vDE vde);
    }

    public static void Is(com.bytedance.sdk.openadsdk.ID.Is is, int i, int i2, Is is2, String str) {
        Is(is, i, i2, is2, str, 0);
    }

    public static void Is(com.bytedance.sdk.openadsdk.ID.Is is, int i, int i2, final Is is2, String str, int i3) {
        Objects.toString(is);
        com.bytedance.sdk.openadsdk.ID.vDE.Is().Eq().Is(is, new Is.C0066Is() {
            public void Is(String str, vDE vde) {
                Is is;
                if (!vde.eV() || (is = is2) == null) {
                    Is is2 = is2;
                    if (is2 != null) {
                        is2.Is();
                        return;
                    }
                    return;
                }
                is.Is(vde);
            }

            public void Is(int i, String str, Throwable th) {
                Is is = is2;
                if (is != null) {
                    is.Is();
                }
            }
        }, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, (feP) null);
    }

    public static Drawable Is(byte[] bArr, int i) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable unused) {
            return new ColorDrawable(0);
        }
    }
}
