package oOOO0O0O.OooOOO0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Process;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.OooOO0o.C0423Wja3o2vx62;
import oOOO0O0O.OooOO0o.C0424eyd3OXAZgV;

public abstract class R7N8DF4OVS {
    private static final String CACHE_FILE_PREFIX = "cached_font_";
    private static final String TAG = "TypefaceCompatBaseImpl";

    public static Object DxDJysLV5r(Object[] objArr, int i, HISPj7KHQ7 hISPj7KHQ7) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        Object obj = null;
        int i3 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int abs = (Math.abs(hISPj7KHQ7.OooO0OO(obj2) - i2) * 2) + (hISPj7KHQ7.OooO0Oo(obj2) == z ? 0 : 1);
            if (obj == null || i3 > abs) {
                obj = obj2;
                i3 = abs;
            }
        }
        return obj;
    }

    public Typeface HISPj7KHQ7(Context context, C0423Wja3o2vx62 wja3o2vx62, Resources resources, int i) {
        C0424eyd3OXAZgV eyd3oxazgv = (C0424eyd3OXAZgV) DxDJysLV5r(wja3o2vx62.HISPj7KHQ7(), i, new HISPj7KHQ7(16));
        if (eyd3oxazgv == null) {
            return null;
        }
        return Wja3o2vx62.eyd3OXAZgV(context, resources, eyd3oxazgv.Wja3o2vx62(), eyd3oxazgv.HISPj7KHQ7(), i);
    }

    public abstract Typeface Wja3o2vx62(Context context, oOOO0O0O.OooOOoo.R7N8DF4OVS[] r7n8df4ovsArr, int i);

    public Typeface eyd3OXAZgV(Context context, Resources resources, int i, String str, int i2) {
        File file;
        InputStream inputStream;
        String str2 = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        int i3 = 0;
        while (true) {
            if (i3 >= 100) {
                file = null;
                break;
            }
            file = new File(context.getCacheDir(), str2 + i3);
            try {
                if (file.createNewFile()) {
                    break;
                }
                i3++;
            } catch (IOException unused) {
            }
        }
        if (file == null) {
            return null;
        }
        try {
            inputStream = resources.openRawResource(i);
            try {
                boolean Wja3o2vx62 = cWbN6pumKk.Wja3o2vx62(inputStream, file);
                try {
                    cWbN6pumKk.HISPj7KHQ7(inputStream);
                    if (!Wja3o2vx62) {
                        return null;
                    }
                    Typeface createFromFile = Typeface.createFromFile(file.getPath());
                    file.delete();
                    return createFromFile;
                } catch (RuntimeException unused2) {
                    return null;
                } finally {
                    file.delete();
                }
            } catch (Throwable th) {
                th = th;
                cWbN6pumKk.HISPj7KHQ7(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            cWbN6pumKk.HISPj7KHQ7(inputStream);
            throw th;
        }
    }
}
