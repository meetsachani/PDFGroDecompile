package oOOO0O0O.OoooO0;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.OoooO0.OooooO0  reason: case insensitive filesystem */
public abstract class C0715OooooO0 {
    private static boolean sHasMethods = true;
    private static Method sPositionSelector;
    private static Method sSetNextSelectedPositionInt;
    private static Method sSetSelectedPositionInt;

    static {
        Class<AdapterView> cls = AdapterView.class;
        Class<AbsListView> cls2 = AbsListView.class;
        try {
            Class cls3 = Integer.TYPE;
            Class cls4 = Boolean.TYPE;
            Class cls5 = Float.TYPE;
            Method declaredMethod = cls2.getDeclaredMethod("positionSelector", new Class[]{cls3, View.class, cls4, cls5, cls5});
            sPositionSelector = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = cls.getDeclaredMethod("setSelectedPositionInt", new Class[]{cls3});
            sSetSelectedPositionInt = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = cls.getDeclaredMethod("setNextSelectedPositionInt", new Class[]{cls3});
            sSetNextSelectedPositionInt = declaredMethod3;
            declaredMethod3.setAccessible(true);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    public static boolean HISPj7KHQ7() {
        return sHasMethods;
    }

    public static void Wja3o2vx62(C0718Oooooo oooooo, int i, View view) {
        try {
            sPositionSelector.invoke(oooooo, new Object[]{Integer.valueOf(i), view, Boolean.FALSE, -1, -1});
            sSetSelectedPositionInt.invoke(oooooo, new Object[]{Integer.valueOf(i)});
            sSetNextSelectedPositionInt.invoke(oooooo, new Object[]{Integer.valueOf(i)});
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }
}
