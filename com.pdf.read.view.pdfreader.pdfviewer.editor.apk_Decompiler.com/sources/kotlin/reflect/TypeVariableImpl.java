package kotlin.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import kotlin.NotImplementedError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class TypeVariableImpl implements TypeVariable<GenericDeclaration>, TypeImpl {
    @NotNull
    private final KTypeParameter typeParameter;

    public TypeVariableImpl(@NotNull KTypeParameter kTypeParameter) {
        C8255OooO0o0.OooOOO0(kTypeParameter, "typeParameter");
        this.typeParameter = kTypeParameter;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) obj;
            return C8255OooO0o0.OooO0o(getName(), typeVariable.getName()) && C8255OooO0o0.OooO0o(getGenericDeclaration(), typeVariable.getGenericDeclaration());
        }
    }

    @Nullable
    public final <T extends Annotation> T getAnnotation(@NotNull Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "annotationClass");
        return null;
    }

    @NotNull
    public final Annotation[] getAnnotations() {
        return new Annotation[0];
    }

    @NotNull
    public Type[] getBounds() {
        Iterable<KType> upperBounds = this.typeParameter.getUpperBounds();
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(upperBounds, 10));
        for (KType access$computeJavaType : upperBounds) {
            arrayList.add(TypesJVMKt.computeJavaType(access$computeJavaType, true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @NotNull
    public final Annotation[] getDeclaredAnnotations() {
        return new Annotation[0];
    }

    @NotNull
    public GenericDeclaration getGenericDeclaration() {
        throw new NotImplementedError(C0810OooO0o.OooO0o("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.typeParameter));
    }

    @NotNull
    public String getName() {
        return this.typeParameter.getName();
    }

    @NotNull
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
