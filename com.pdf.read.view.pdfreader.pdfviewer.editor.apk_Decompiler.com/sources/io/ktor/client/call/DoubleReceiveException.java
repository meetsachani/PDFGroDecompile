package io.ktor.client.call;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DoubleReceiveException extends IllegalStateException {
    @NotNull
    private final String message;

    public DoubleReceiveException(@NotNull HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, NotificationCompat.CATEGORY_CALL);
        this.message = "Response already received: " + hISPj7KHQ7;
    }

    @NotNull
    public String getMessage() {
        return this.message;
    }
}
