package oOOO0O0O.OooOoO;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;
import oOOO0O0O.OooOooo.C0512OooO0oO;

/* renamed from: oOOO0O0O.OooOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C0460HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String LOG_TAG = "AppCompatResources";
    private static final ThreadLocal<TypedValue> TL_TYPED_VALUE = new ThreadLocal<>();
    private static final Object sColorStateCacheLock = new Object();
    private static final WeakHashMap<Context, SparseArray<Object>> sColorStateCaches = new WeakHashMap<>(0);

    public static ColorStateList HISPj7KHQ7(Context context, int i) {
        return context.getColorStateList(i);
    }

    public static Drawable Wja3o2vx62(Context context, int i) {
        Drawable OooO0O0;
        C0512OooO0oO OyIbF7L6XB = C0512OooO0oO.OyIbF7L6XB();
        synchronized (OyIbF7L6XB) {
            OooO0O0 = OyIbF7L6XB.OooO0O0(context, i, false);
        }
        return OooO0O0;
    }
}
