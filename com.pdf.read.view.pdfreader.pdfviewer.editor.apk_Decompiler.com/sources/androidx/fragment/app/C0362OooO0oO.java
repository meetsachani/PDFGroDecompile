package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: androidx.fragment.app.OooO0oO  reason: case insensitive filesystem */
public abstract class C0362OooO0oO {
    private static final C0787OooOOo sClassCacheMap = new C0787OooOOo();

    public static Class DxDJysLV5r(ClassLoader classLoader, String str) {
        try {
            return eyd3OXAZgV(classLoader, str);
        } catch (ClassNotFoundException e) {
            throw new Fragment.InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": make sure class name exists"), e);
        } catch (ClassCastException e2) {
            throw new Fragment.InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e2);
        }
    }

    public static Class eyd3OXAZgV(ClassLoader classLoader, String str) {
        C0787OooOOo oooOOo = sClassCacheMap;
        C0787OooOOo oooOOo2 = (C0787OooOOo) oooOOo.get(classLoader);
        if (oooOOo2 == null) {
            oooOOo2 = new C0787OooOOo();
            oooOOo.put(classLoader, oooOOo2);
        }
        Class cls = (Class) oooOOo2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        oooOOo2.put(str, cls2);
        return cls2;
    }

    public abstract Fragment Wja3o2vx62(ClassLoader classLoader, String str);
}
