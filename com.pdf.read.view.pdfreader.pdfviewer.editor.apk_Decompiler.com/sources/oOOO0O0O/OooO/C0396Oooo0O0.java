package oOOO0O0O.OooO;

import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.OooO.Oooo0O0  reason: case insensitive filesystem */
public abstract class C0396Oooo0O0 {
    private static Method a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3628b;

    public static void HISPj7KHQ7(ViewGroup viewGroup, boolean z) {
        String str;
        if (!f3628b) {
            try {
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("suppressLayout", new Class[]{Boolean.TYPE});
                a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("ViewUtilsApi18", "Failed to retrieve suppressLayout method", e);
            }
            f3628b = true;
        }
        Method method = a;
        if (method != null) {
            try {
                method.invoke(viewGroup, new Object[]{Boolean.valueOf(z)});
                return;
            } catch (IllegalAccessException e2) {
                e = e2;
                str = "Failed to invoke suppressLayout method";
            } catch (InvocationTargetException e3) {
                e = e3;
                str = "Error invoking suppressLayout method";
            }
        } else {
            return;
        }
        Log.i("ViewUtilsApi18", str, e);
    }
}
