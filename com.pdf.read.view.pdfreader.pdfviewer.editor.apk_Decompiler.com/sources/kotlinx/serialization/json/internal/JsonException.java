package kotlinx.serialization.json.internal;

import kotlinx.serialization.SerializationException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public class JsonException extends SerializationException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonException(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "message");
    }
}
