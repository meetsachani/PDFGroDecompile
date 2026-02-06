package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import okhttp3.Call;
import okhttp3.Response;
import retrofit2.HISPj7KHQ7;
import retrofit2.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOOOo0o.OoooO0  reason: case insensitive filesystem */
public abstract class C9293OoooO0 {
    public static OooO Wja3o2vx62(C9294OoooO00 ooooO00, Method method) {
        Type type;
        boolean z;
        C9288Oooo0o Wja3o2vx62 = new C9289Oooo0o0(ooooO00, method).Wja3o2vx62();
        Type genericReturnType = method.getGenericReturnType();
        if (C9298OoooOOo.cWbN6pumKk(genericReturnType)) {
            throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        } else if (genericReturnType != Void.TYPE) {
            Annotation[] annotations = method.getAnnotations();
            boolean z2 = Wja3o2vx62.Wja3o2vx62;
            Class<C9290Oooo0oO> cls = C9290Oooo0oO.class;
            if (z2) {
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                Type type2 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getLowerBounds()[0];
                }
                if (C9298OoooOOo.BsUTWEAMAI(type2) != cls || !(type2 instanceof ParameterizedType)) {
                    z = false;
                } else {
                    type2 = C9298OoooOOo.DxDJysLV5r(0, (ParameterizedType) type2);
                    z = true;
                }
                type = new o000oOoO((Type) null, C9300eyd3OXAZgV.class, type2);
                annotations = C9292OoooO.HISPj7KHQ7(annotations);
            } else {
                type = method.getGenericReturnType();
                z = false;
            }
            try {
                BsUTWEAMAI HISPj7KHQ7 = ooooO00.HISPj7KHQ7(type, annotations);
                Type eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV();
                if (eyd3OXAZgV == Response.class) {
                    throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "'" + C9298OoooOOo.BsUTWEAMAI(eyd3OXAZgV).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                } else if (eyd3OXAZgV == cls) {
                    throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                } else if (!Wja3o2vx62.HISPj7KHQ7.equals("HEAD") || Void.class.equals(eyd3OXAZgV)) {
                    try {
                        C9265OooO0o0 BsUTWEAMAI = ooooO00.BsUTWEAMAI(eyd3OXAZgV, method.getAnnotations());
                        Call.Factory factory = ooooO00.HISPj7KHQ7;
                        return !z2 ? new C9267OooO0oo(Wja3o2vx62, factory, BsUTWEAMAI, HISPj7KHQ7) : z ? new Wja3o2vx62(Wja3o2vx62, factory, BsUTWEAMAI, HISPj7KHQ7) : new HISPj7KHQ7(Wja3o2vx62, factory, BsUTWEAMAI, HISPj7KHQ7);
                    } catch (RuntimeException e) {
                        throw C9298OoooOOo.OyIbF7L6XB(method, e, "Unable to create converter for %s", eyd3OXAZgV);
                    }
                } else {
                    throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "HEAD method must use Void as response type.", new Object[0]);
                }
            } catch (RuntimeException e2) {
                throw C9298OoooOOo.OyIbF7L6XB(method, e2, "Unable to create call adapter for %s", type);
            }
        } else {
            throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "Service methods cannot return void.", new Object[0]);
        }
    }

    public abstract Object HISPj7KHQ7(Object[] objArr);
}
