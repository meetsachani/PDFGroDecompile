package oOOO0O0O.o0OoooOo;

import com.google.common.collect.ImmutableList;
import com.google.common.reflect.eyd3OXAZgV;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* renamed from: oOOO0O0O.o0OoooOo.OooOOOo  reason: case insensitive filesystem */
public final class C5507OooOOOo {
    private final ImmutableList<Type> bounds;
    private final GenericDeclaration genericDeclaration;
    private final String name;

    public C5507OooOOOo(GenericDeclaration genericDeclaration2, String str, Type[] typeArr) {
        eyd3OXAZgV.Wja3o2vx62(typeArr, "bound for type variable");
        genericDeclaration2.getClass();
        this.genericDeclaration = genericDeclaration2;
        str.getClass();
        this.name = str;
        this.bounds = ImmutableList.copyOf((E[]) typeArr);
    }

    public final boolean equals(Object obj) {
        if (C5506OooOOOO.HISPj7KHQ7) {
            if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof C5508OooOOo0)) {
                return false;
            }
            C5507OooOOOo HISPj7KHQ7 = ((C5508OooOOo0) Proxy.getInvocationHandler(obj)).typeVariableImpl;
            return this.name.equals(HISPj7KHQ7.name) && this.genericDeclaration.equals(HISPj7KHQ7.genericDeclaration) && this.bounds.equals(HISPj7KHQ7.bounds);
        } else if (!(obj instanceof TypeVariable)) {
            return false;
        } else {
            TypeVariable typeVariable = (TypeVariable) obj;
            return this.name.equals(typeVariable.getName()) && this.genericDeclaration.equals(typeVariable.getGenericDeclaration());
        }
    }

    public final int hashCode() {
        return this.genericDeclaration.hashCode() ^ this.name.hashCode();
    }

    public final String toString() {
        return this.name;
    }
}
