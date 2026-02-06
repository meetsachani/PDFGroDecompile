package oOOO0O0O.o0O0OO0O;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Collection;

public abstract class OooO0o {
    private static final int HASH_ACCUMULATOR = 17;
    private static final int HASH_MULTIPLIER = 31;
    private static final char[] HEX_CHAR_ARRAY = "0123456789abcdef".toCharArray();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final char[] SHA_256_CHARS = new char[64];
    @Nullable
    private static volatile Handler mainThreadHandler;

    public static ArrayList BsUTWEAMAI(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object next : collection) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static int DxDJysLV5r(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = C3787OooO0o0.HISPj7KHQ7[config.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2 || i == 3) {
            return 2;
        }
        return i != 4 ? 4 : 8;
    }

    public static void HISPj7KHQ7() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static String OooO00o(byte[] bArr) {
        String str;
        char[] cArr = SHA_256_CHARS;
        synchronized (cArr) {
            for (int i = 0; i < bArr.length; i++) {
                byte b2 = bArr[i];
                byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i2 = i * 2;
                char[] cArr2 = HEX_CHAR_ARRAY;
                cArr[i2] = cArr2[b3 >>> 4];
                cArr[i2 + 1] = cArr2[b2 & 15];
            }
            str = new String(cArr);
        }
        return str;
    }

    public static boolean OyIbF7L6XB(int i, int i2) {
        return (i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE);
    }

    public static Handler R7N8DF4OVS() {
        if (mainThreadHandler == null) {
            synchronized (OooO0o.class) {
                try {
                    if (mainThreadHandler == null) {
                        mainThreadHandler = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mainThreadHandler;
    }

    public static int SJowARcXwM(int i, Object obj) {
        return cWbN6pumKk(obj == null ? 0 : obj.hashCode(), i);
    }

    public static boolean Wja3o2vx62(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int cWbN6pumKk(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static int eyd3OXAZgV(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        } else {
            throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + d9.i.d + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
        }
    }
}
