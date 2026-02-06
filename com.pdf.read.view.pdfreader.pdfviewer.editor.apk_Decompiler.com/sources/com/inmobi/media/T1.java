package com.inmobi.media;

import android.graphics.Bitmap;
import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class T1 implements C5940o0 {
    public final AdConfig.AdQualityConfig a;

    public T1(AdConfig.AdQualityConfig adQualityConfig) {
        C8255OooO0o0.OooOOO0(adQualityConfig, "adQualityConfig");
        this.a = adQualityConfig;
    }

    public final Bitmap a(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        C8255OooO0o0.OooOOO0(bitmap2, "bitmap");
        double resizedPercentage = (((double) this.a.getResizedPercentage()) / 100.0d) * ((double) bitmap.getWidth());
        double resizedPercentage2 = (((double) this.a.getResizedPercentage()) / 100.0d) * ((double) bitmap.getHeight());
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, (int) resizedPercentage, (int) resizedPercentage2, true);
        C8255OooO0o0.OooOO0o(createScaledBitmap, "createScaledBitmap(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap2.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        int length = byteArrayOutputStream.toByteArray().length;
        if (length <= this.a.getMaxImageSize()) {
            return createScaledBitmap;
        }
        StringBuilder sb = new StringBuilder("resize - original - ");
        sb.append(resizedPercentage);
        String str = "  - ";
        sb.append(str);
        sb.append(resizedPercentage2);
        sb.append(" - size - ");
        sb.append(length);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOOO0(sb2, "message");
        Log.i("BaseScreenShotProcess", sb2);
        while (length > this.a.getMaxImageSize()) {
            String str2 = str;
            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            double sqrt = Math.sqrt(((double) this.a.getMaxImageSize()) / ((double) length));
            resizedPercentage *= sqrt;
            resizedPercentage2 *= sqrt;
            if (Math.floor(resizedPercentage) <= 0.0d && Math.floor(resizedPercentage2) <= 0.0d) {
                return createScaledBitmap;
            }
            createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, (int) Math.floor(resizedPercentage), (int) Math.floor(resizedPercentage2), true);
            C8255OooO0o0.OooOO0o(createScaledBitmap, "createScaledBitmap(...)");
            byteArrayOutputStream2.reset();
            ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream2;
            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream3);
            length = byteArrayOutputStream3.toByteArray().length;
            str = str2;
            byteArrayOutputStream = byteArrayOutputStream3;
        }
        String str3 = "resize - " + resizedPercentage + str + resizedPercentage2 + " - " + byteArrayOutputStream.size();
        C8255OooO0o0.OooOOO0(str3, "message");
        Log.i("BaseScreenShotProcess", str3);
        return createScaledBitmap;
    }
}
