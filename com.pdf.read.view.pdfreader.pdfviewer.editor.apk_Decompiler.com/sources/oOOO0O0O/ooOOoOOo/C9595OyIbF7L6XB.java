package oOOO0O0O.oOOoOoOO;

import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* renamed from: oOOO0O0O.oOOoOoOO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C9595OyIbF7L6XB {
    private final TypeVariable<?> var;

    public C9595OyIbF7L6XB(TypeVariable typeVariable) {
        typeVariable.getClass();
        this.var = typeVariable;
    }

    public final boolean HISPj7KHQ7(TypeVariable typeVariable) {
        return this.var.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.var.getName().equals(typeVariable.getName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9595OyIbF7L6XB) {
            return HISPj7KHQ7(((C9595OyIbF7L6XB) obj).var);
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
