package oOOO0O0O.o0Ooooo0;

import com.google.common.collect.o0Oo0oo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O00o0.C1964OooOO0o;

/* renamed from: oOOO0O0O.o0Ooooo0.OooOo0O  reason: case insensitive filesystem */
public abstract class C5533OooOo0O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final o0Oo0oo ORDERING_BY_CONSTRUCTOR_PARAMETER_LIST;
    private static final o0Oo0oo WITH_STRING_PARAM_THEN_WITH_THROWABLE_PARAM;

    static {
        o0Oo0oo reverse = o0Oo0oo.natural().onResultOf(new C1964OooOO0o(11)).compound(o0Oo0oo.natural().onResultOf(new C1964OooOO0o(12))).reverse();
        ORDERING_BY_CONSTRUCTOR_PARAMETER_LIST = reverse;
        WITH_STRING_PARAM_THEN_WITH_THROWABLE_PARAM = reverse.onResultOf(new C1964OooOO0o(13));
    }

    public static void HISPj7KHQ7(Class cls, Exception exc) {
        Object obj;
        for (Constructor constructor : WITH_STRING_PARAM_THEN_WITH_THROWABLE_PARAM.sortedCopy(Arrays.asList(cls.getConstructors()))) {
            Class[] parameterTypes = constructor.getParameterTypes();
            Object[] objArr = new Object[parameterTypes.length];
            int i = 0;
            while (true) {
                obj = null;
                if (i < parameterTypes.length) {
                    Class cls2 = parameterTypes[i];
                    if (!cls2.equals(String.class)) {
                        if (!cls2.equals(Throwable.class)) {
                            break;
                        }
                        objArr[i] = exc;
                    } else {
                        objArr[i] = exc.toString();
                    }
                    i++;
                } else {
                    try {
                        obj = constructor.newInstance(objArr);
                        break;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            Exception exc2 = (Exception) obj;
            if (exc2 != null) {
                if (exc2.getCause() == null) {
                    exc2.initCause(exc);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO00o(cls, "No appropriate constructor for exception of type ", " in response to chained exception"), exc);
    }
}
