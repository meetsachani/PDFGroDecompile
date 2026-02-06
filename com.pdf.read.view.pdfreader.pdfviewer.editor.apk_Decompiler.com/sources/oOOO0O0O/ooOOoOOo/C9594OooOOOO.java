package oOOO0O0O.oOOoOoOO;

import com.ping.comed.collect.ImmutableList;
import com.ping.comed.reflect.eyd3OXAZgV;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* renamed from: oOOO0O0O.oOOoOoOO.OooOOOO  reason: case insensitive filesystem */
public final class C9594OooOOOO implements TypeVariable {
    private final ImmutableList<Type> bounds;
    private final GenericDeclaration genericDeclaration;
    private final String name;

    public C9594OooOOOO(GenericDeclaration genericDeclaration2, String str, Type[] typeArr) {
        eyd3OXAZgV.Wja3o2vx62(typeArr, "bound for type variable");
        genericDeclaration2.getClass();
        this.genericDeclaration = genericDeclaration2;
        str.getClass();
        this.name = str;
        this.bounds = ImmutableList.copyOf((E[]) typeArr);
    }

    public final boolean equals(Object obj) {
        if (C9592OooOOO.HISPj7KHQ7) {
            if (!(obj instanceof C9594OooOOOO)) {
                return false;
            }
            C9594OooOOOO oooOOOO = (C9594OooOOOO) obj;
            return this.name.equals(oooOOOO.name) && this.genericDeclaration.equals(oooOOOO.genericDeclaration) && this.bounds.equals(oooOOOO.bounds);
        } else if (!(obj instanceof TypeVariable)) {
            return false;
        } else {
            TypeVariable typeVariable = (TypeVariable) obj;
            return this.name.equals(typeVariable.getName()) && this.genericDeclaration.equals(typeVariable.getGenericDeclaration());
        }
    }

    public final Type[] getBounds() {
        ImmutableList<Type> immutableList = this.bounds;
        return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
    }

    public final GenericDeclaration getGenericDeclaration() {
        return this.genericDeclaration;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.genericDeclaration.hashCode() ^ this.name.hashCode();
    }

    public final String toString() {
        return this.name;
    }
}
