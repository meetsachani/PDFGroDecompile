package oOOO0O0O.o000Oo00;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import oOOO0O0O.o000OOoO.R7N8DF4OVS;
import oOOO0O0O.o000OOoO.cWbN6pumKk;

public abstract class OyIbF7L6XB extends C1450OooO0Oo {
    private static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String TAG = "TypefaceCompatApi21Impl";
    private static Method sAddFontWeightStyle = null;
    private static Method sCreateFromFamiliesWithDefault = null;
    private static Class<?> sFontFamily = null;
    private static Constructor<?> sFontFamilyCtor = null;
    private static boolean sHasInitBeenCalled = false;

    public static boolean R7N8DF4OVS(Object obj, String str, int i, boolean z) {
        cWbN6pumKk();
        try {
            return ((Boolean) sAddFontWeightStyle.invoke(obj, new Object[]{str, Integer.valueOf(i), Boolean.valueOf(z)})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void cWbN6pumKk() {
        Method method;
        Class<?> cls;
        Method method2;
        if (!sHasInitBeenCalled) {
            sHasInitBeenCalled = true;
            Constructor<?> constructor = null;
            try {
                cls = Class.forName(FONT_FAMILY_CLASS);
                Constructor<?> constructor2 = cls.getConstructor((Class[]) null);
                method = cls.getMethod(ADD_FONT_WEIGHT_STYLE_METHOD, new Class[]{String.class, Integer.TYPE, Boolean.TYPE});
                method2 = Typeface.class.getMethod(CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD, new Class[]{Array.newInstance(cls, 1).getClass()});
                constructor = constructor2;
            } catch (ClassNotFoundException | NoSuchMethodException e) {
                Log.e(TAG, e.getClass().getName(), e);
                method2 = null;
                cls = null;
                method = null;
            }
            sFontFamilyCtor = constructor;
            sFontFamily = cls;
            sAddFontWeightStyle = method;
            sCreateFromFamiliesWithDefault = method2;
        }
    }

    public Typeface HISPj7KHQ7(Context context, R7N8DF4OVS r7n8df4ovs, Resources resources, int i) {
        cWbN6pumKk();
        try {
            Object newInstance = sFontFamilyCtor.newInstance((Object[]) null);
            cWbN6pumKk[] HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            int length = HISPj7KHQ7.length;
            int i2 = 0;
            while (i2 < length) {
                cWbN6pumKk cwbn6pumkk = HISPj7KHQ7[i2];
                File DxDJysLV5r = C1451OooO0o0.DxDJysLV5r(context);
                if (DxDJysLV5r == null) {
                    return null;
                }
                try {
                    if (!C1451OooO0o0.Wja3o2vx62(DxDJysLV5r, resources, cwbn6pumkk.Wja3o2vx62())) {
                        DxDJysLV5r.delete();
                        return null;
                    } else if (!R7N8DF4OVS(newInstance, DxDJysLV5r.getPath(), cwbn6pumkk.BsUTWEAMAI(), cwbn6pumkk.R7N8DF4OVS())) {
                        return null;
                    } else {
                        DxDJysLV5r.delete();
                        i2++;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    DxDJysLV5r.delete();
                }
            }
            cWbN6pumKk();
            try {
                Object newInstance2 = Array.newInstance(sFontFamily, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) sCreateFromFamiliesWithDefault.invoke((Object) null, new Object[]{newInstance2});
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
