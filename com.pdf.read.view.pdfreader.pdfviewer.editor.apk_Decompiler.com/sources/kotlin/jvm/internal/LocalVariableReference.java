package kotlin.jvm.internal;

import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LocalVariableReference extends PropertyReference0 {
    @Nullable
    public Object get() {
        throw new UnsupportedOperationException("Not supported for local property reference.");
    }

    @NotNull
    public KDeclarationContainer getOwner() {
        throw new UnsupportedOperationException("Not supported for local property reference.");
    }
}
