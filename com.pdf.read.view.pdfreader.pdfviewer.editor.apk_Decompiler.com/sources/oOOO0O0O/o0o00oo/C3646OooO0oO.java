package oOOO0O0O.o0O00Oo;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.Log;
import com.itextpdf.text.pdf.PdfFormField;

/* renamed from: oOOO0O0O.o0O00Oo.OooO0oO  reason: case insensitive filesystem */
public final class C3646OooO0oO {
    private static final int LOW_MEMORY_BYTE_ARRAY_POOL_DIVISOR = 2;
    private static final String TAG = "MemorySizeCalculator";
    private final int arrayPoolSize;
    private final int bitmapPoolSize;
    private final Context context;
    private final int memoryCacheSize;

    public C3646OooO0oO(C3645OooO0o0 oooO0o0) {
        Context context2 = oooO0o0.HISPj7KHQ7;
        this.context = context2;
        ActivityManager activityManager = oooO0o0.Wja3o2vx62;
        int i = activityManager.isLowRamDevice() ? 2097152 : PdfFormField.FF_DONOTSPELLCHECK;
        this.arrayPoolSize = i;
        int round = Math.round(((float) (activityManager.getMemoryClass() * 1048576)) * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        C3644OooO0o oooO0o = oooO0o0.eyd3OXAZgV;
        float HISPj7KHQ7 = (float) (oooO0o.HISPj7KHQ7() * oooO0o.Wja3o2vx62() * 4);
        float f = oooO0o0.DxDJysLV5r;
        int round2 = Math.round(HISPj7KHQ7 * f);
        int round3 = Math.round(HISPj7KHQ7 * 2.0f);
        int i2 = round - i;
        int i3 = round3 + round2;
        if (i3 <= i2) {
            this.memoryCacheSize = round3;
            this.bitmapPoolSize = round2;
        } else {
            float f2 = ((float) i2) / (f + 2.0f);
            this.memoryCacheSize = Math.round(2.0f * f2);
            this.bitmapPoolSize = Math.round(f2 * f);
        }
        if (Log.isLoggable(TAG, 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context2, (long) this.memoryCacheSize));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context2, (long) this.bitmapPoolSize));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context2, (long) i));
            sb.append(", memory class limited? ");
            sb.append(i3 > round);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context2, (long) round));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d(TAG, sb.toString());
        }
    }

    public final int HISPj7KHQ7() {
        return this.arrayPoolSize;
    }

    public final int Wja3o2vx62() {
        return this.bitmapPoolSize;
    }

    public final int eyd3OXAZgV() {
        return this.memoryCacheSize;
    }
}
