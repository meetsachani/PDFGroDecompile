package oOOO0O0O.o00000Oo;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000Oo.OooO0oo  reason: case insensitive filesystem */
public abstract class C1092OooO0oo {
    private static Method inorderBarrierMethod;
    private static boolean orderMethodsFetched;
    private static Method reorderBarrierMethod;

    public static void HISPj7KHQ7(Canvas canvas, boolean z) {
        Method method;
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            OooO.HISPj7KHQ7.HISPj7KHQ7(canvas, z);
            return;
        }
        if (!orderMethodsFetched) {
            Class<Canvas> cls = Canvas.class;
            if (i == 28) {
                try {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", new Class[]{String.class, new Class[0].getClass()});
                    reorderBarrierMethod = (Method) declaredMethod.invoke(cls, new Object[]{"insertReorderBarrier", new Class[0]});
                    inorderBarrierMethod = (Method) declaredMethod.invoke(cls, new Object[]{"insertInorderBarrier", new Class[0]});
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
            } else {
                reorderBarrierMethod = cls.getDeclaredMethod("insertReorderBarrier", (Class[]) null);
                inorderBarrierMethod = cls.getDeclaredMethod("insertInorderBarrier", (Class[]) null);
            }
            Method method2 = reorderBarrierMethod;
            if (method2 != null) {
                method2.setAccessible(true);
            }
            Method method3 = inorderBarrierMethod;
            if (method3 != null) {
                method3.setAccessible(true);
            }
            orderMethodsFetched = true;
        }
        if (z) {
            try {
                Method method4 = reorderBarrierMethod;
                if (method4 != null) {
                    method4.invoke(canvas, (Object[]) null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (!z && (method = inorderBarrierMethod) != null) {
            method.invoke(canvas, (Object[]) null);
        }
    }
}
