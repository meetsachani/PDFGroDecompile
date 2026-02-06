package oOOO0O0O.o00o0O00;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;

/* renamed from: oOOO0O0O.o00o0O00.OooO0O0  reason: case insensitive filesystem */
public abstract class C2787OooO0O0 implements InvocationHandler {
    private final KClass<Object> clazz;

    public C2787OooO0O0(C8267cWbN6pumKk cwbn6pumkk) {
        this.clazz = cwbn6pumkk;
    }

    public abstract boolean HISPj7KHQ7(Object obj, Object obj2);

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        C8255OooO0o0.OooOOO0(method, "method");
        Object obj2 = null;
        boolean z = false;
        if (C8255OooO0o0.OooO0o(method.getName(), "test") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            KClass<Object> kClass = this.clazz;
            if (objArr != null) {
                obj2 = objArr[0];
            }
            return Boolean.valueOf(HISPj7KHQ7(obj, KClasses.cast(kClass, obj2)));
        } else if (C8255OooO0o0.OooO0o(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            if (objArr != null) {
                obj2 = objArr[0];
            }
            C8255OooO0o0.OooOO0(obj2);
            if (obj == obj2) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (C8255OooO0o0.OooO0o(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(hashCode());
        } else {
            if (C8255OooO0o0.OooO0o(method.getName(), InAppPurchaseConstants.METHOD_TO_STRING) && method.getReturnType().equals(String.class) && objArr == null) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }
}
