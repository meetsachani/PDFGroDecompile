package com.bytedance.adsdk.vDE.Is;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.vDE.rJU.eV;

public class Is extends Paint {
    public Is() {
    }

    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT < 29) {
            setColor((eV.Is(i, 0, 255) << 24) | (getColor() & 16777215));
            return;
        }
        super.setAlpha(eV.Is(i, 0, 255));
    }

    public void setTextLocales(LocaleList localeList) {
    }

    public Is(int i) {
        super(i);
    }

    public Is(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public Is(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
