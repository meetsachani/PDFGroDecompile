package oOOO0O0O.o0OoooOo;

import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OoooOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C5511SJowARcXwM {
    private final TypeVariable<?> var;

    public C5511SJowARcXwM(TypeVariable typeVariable) {
        typeVariable.getClass();
        this.var = typeVariable;
    }

    public final boolean HISPj7KHQ7(TypeVariable typeVariable) {
        return this.var.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.var.getName().equals(typeVariable.getName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5511SJowARcXwM) {
            return HISPj7KHQ7(((C5511SJowARcXwM) obj).var);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.var.getGenericDeclaration(), this.var.getName()});
    }

    public final String toString() {
        return this.var.toString();
    }
}
