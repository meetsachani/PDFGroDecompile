package oOOO0O0O.o000Oooo;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

public final class o00Oo0 extends oo000o {
    private static Constructor<WindowInsets> sConstructor = null;
    private static boolean sConstructorFetched = false;
    private static Field sConsumedField = null;
    private static boolean sConsumedFieldFetched = false;
    private WindowInsets mPlatformInsets;
    private eyd3OXAZgV mStableInsets;

    public o00Oo0() {
        this.mPlatformInsets = OyIbF7L6XB();
    }

    private static WindowInsets OyIbF7L6XB() {
        Class<WindowInsets> cls = WindowInsets.class;
        if (!sConsumedFieldFetched) {
            try {
                sConsumedField = cls.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            }
            sConsumedFieldFetched = true;
        }
        Field field = sConsumedField;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get((Object) null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e2);
            }
        }
        if (!sConstructorFetched) {
            try {
                sConstructor = cls.getConstructor(new Class[]{Rect.class});
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
            }
            sConstructorFetched = true;
        }
        Constructor<WindowInsets> constructor = sConstructor;
        if (constructor != null) {
            try {
                return constructor.newInstance(new Object[]{new Rect()});
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
            }
        }
        return null;
    }

    public void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv) {
        this.mStableInsets = eyd3oxazgv;
    }

    public oo0o0Oo Wja3o2vx62() {
        HISPj7KHQ7();
        oo0o0Oo OooOOO = oo0o0Oo.OooOOO((View) null, this.mPlatformInsets);
        OooOOO.OooOO0(this.HISPj7KHQ7);
        OooOOO.OooOO0o(this.mStableInsets);
        return OooOOO;
    }

    public void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv) {
        WindowInsets windowInsets = this.mPlatformInsets;
        if (windowInsets != null) {
            this.mPlatformInsets = windowInsets.replaceSystemWindowInsets(eyd3oxazgv.HISPj7KHQ7, eyd3oxazgv.Wja3o2vx62, eyd3oxazgv.eyd3OXAZgV, eyd3oxazgv.DxDJysLV5r);
        }
    }

    public o00Oo0(oo0o0Oo oo0o0oo) {
        super(oo0o0oo);
        this.mPlatformInsets = oo0o0oo.OooOOO0();
    }
}
