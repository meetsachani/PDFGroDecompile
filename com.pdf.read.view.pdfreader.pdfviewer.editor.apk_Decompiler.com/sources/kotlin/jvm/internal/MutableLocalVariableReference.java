package kotlin.jvm.internal;

import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MutableLocalVariableReference extends MutablePropertyReference0 {
    @Nullable
    public Object get() {
        throw new UnsupportedOperationException("Not supported for local property reference.");
    }

    @NotNull
    public KDeclarationContainer getOwner() {
        throw new UnsupportedOperationException("Not supported for local property reference.");
    }

    public void set(@Nullable Object obj) {
        throw new UnsupportedOperationException("Not supported for local property reference.");
    }
}
