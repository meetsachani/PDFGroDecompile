package kotlin.reflect;

import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;

interface TypeImpl extends Type {
    @NotNull
    String getTypeName();
}
