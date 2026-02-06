package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class SavedStateViewModelFactoryKt {
    /* access modifiers changed from: private */
    public static final List<Class<?>> ANDROID_VIEWMODEL_SIGNATURE;
    /* access modifiers changed from: private */
    public static final List<Class<?>> VIEWMODEL_SIGNATURE;

    static {
        Class<SavedStateHandle> cls = SavedStateHandle.class;
        ANDROID_VIEWMODEL_SIGNATURE = OooOO0O.o00Ooo(Application.class, cls);
        VIEWMODEL_SIGNATURE = C8368OooOo0o.Oooo0o0(cls);
    }

    public static final <T> Constructor<T> findMatchingConstructor(Class<T> cls, List<? extends Class<?>> list) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(list, "signature");
        Constructor<T>[] constructors = cls.getConstructors();
        C8255OooO0o0.OooOO0o(constructors, "modelClass.constructors");
        int length = constructors.length;
        int i = 0;
        while (i < length) {
            Constructor<T> constructor = constructors[i];
            Class[] parameterTypes = constructor.getParameterTypes();
            C8255OooO0o0.OooOO0o(parameterTypes, "constructor.parameterTypes");
            List o000000 = C8179OooO0oO.o000000(parameterTypes);
            if (list.equals(o000000)) {
                return constructor;
            }
            if (list.size() != o000000.size() || !o000000.containsAll(list)) {
                i++;
            } else {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final <T extends ViewModel> T newInstance(Class<T> cls, Constructor<T> constructor, Object... objArr) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(constructor, "constructor");
        C8255OooO0o0.OooOOO0(objArr, "params");
        try {
            return (ViewModel) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(C0810OooO0o.OooO00o(cls, "A ", " cannot be instantiated."), e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
