package oOOO0O0O.o00o0O00;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;

/* renamed from: oOOO0O0O.o00o0O00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2783BsUTWEAMAI implements InvocationHandler {
    private final KClass<Object> clazz;
    private final Function1<Object, Unit> consumer;

    public C2783BsUTWEAMAI(C8267cWbN6pumKk cwbn6pumkk, Function1 function1) {
        this.clazz = cwbn6pumkk;
        this.consumer = function1;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        C8255OooO0o0.OooOOO0(method, "method");
        Object obj2 = null;
        boolean z = false;
        if (C8255OooO0o0.OooO0o(method.getName(), "accept") && objArr != null && objArr.length == 1) {
            KClass<Object> kClass = this.clazz;
            if (objArr != null) {
                obj2 = objArr[0];
            }
            Object cast = KClasses.cast(kClass, obj2);
            C8255OooO0o0.OooOOO0(cast, MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD);
            this.consumer.invoke(cast);
            return Unit.INSTANCE;
        } else if (C8255OooO0o0.OooO0o(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            if (objArr != null) {
                obj2 = objArr[0];
            }
            if (obj == obj2) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (C8255OooO0o0.OooO0o(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(this.consumer.hashCode());
        } else {
            if (C8255OooO0o0.OooO0o(method.getName(), InAppPurchaseConstants.METHOD_TO_STRING) && method.getReturnType().equals(String.class) && objArr == null) {
                return this.consumer.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }
}
