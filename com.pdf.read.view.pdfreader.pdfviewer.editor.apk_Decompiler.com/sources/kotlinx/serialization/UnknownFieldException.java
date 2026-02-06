package kotlinx.serialization;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

public final class UnknownFieldException extends SerializationException {
    public UnknownFieldException(@Nullable String str) {
        super(str);
    }

    public UnknownFieldException(int i) {
        this(C2371HISPj7KHQ7.cWbN6pumKk(i, "An unknown field for index "));
    }
}
