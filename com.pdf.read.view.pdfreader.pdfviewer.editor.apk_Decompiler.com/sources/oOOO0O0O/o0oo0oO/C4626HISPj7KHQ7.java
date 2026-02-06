package oOOO0O0O.o0Oo0Oo;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import oOOO0O0O.o0OOo0O.C4195OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0Oo0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4626HISPj7KHQ7 {
    private static final String TAG = "BundleUtil";
    @Nullable
    private static Method getIBinderMethod;
    @Nullable
    private static Method putIBinderMethod;

    public static void HISPj7KHQ7(Bundle bundle, String str, C4195OyIbF7L6XB oyIbF7L6XB) {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 18) {
            bundle.putBinder(str, oyIbF7L6XB);
            return;
        }
        Method method = putIBinderMethod;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", new Class[]{String.class, IBinder.class});
                putIBinderMethod = method2;
                method2.setAccessible(true);
                method = putIBinderMethod;
            } catch (NoSuchMethodException e) {
                C4632OooOOOo.BsUTWEAMAI(TAG, C4632OooOOOo.HISPj7KHQ7("Failed to retrieve putIBinder method", e));
                return;
            }
        }
        try {
            method.invoke(bundle, new Object[]{str, oyIbF7L6XB});
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
            C4632OooOOOo.BsUTWEAMAI(TAG, C4632OooOOOo.HISPj7KHQ7("Failed to invoke putIBinder via reflection", e2));
        }
    }
}
