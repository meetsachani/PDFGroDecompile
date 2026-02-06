package io.ktor.serialization;

import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WebsocketDeserializeException extends WebsocketContentConvertException {
    @NotNull
    private final OooO0O0 frame;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WebsocketDeserializeException(String str, Throwable th, OooO0O0 oooO0O0, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? null : th, oooO0O0);
    }

    @NotNull
    public final OooO0O0 getFrame() {
        return this.frame;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebsocketDeserializeException(@NotNull String str, @Nullable Throwable th, @NotNull OooO0O0 oooO0O0) {
        super(str, th);
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(oooO0O0, "frame");
        this.frame = oooO0O0;
    }
}
