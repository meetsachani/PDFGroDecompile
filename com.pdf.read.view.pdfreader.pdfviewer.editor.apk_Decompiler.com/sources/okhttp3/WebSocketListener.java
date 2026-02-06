package okhttp3;

import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class WebSocketListener {
    public void onClosed(@NotNull WebSocket webSocket, int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(webSocket, "webSocket");
        C8255OooO0o0.OooOOO0(str, "reason");
    }

    public void onClosing(@NotNull WebSocket webSocket, int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(webSocket, "webSocket");
        C8255OooO0o0.OooOOO0(str, "reason");
    }

    public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable th, @Nullable Response response) {
        C8255OooO0o0.OooOOO0(webSocket, "webSocket");
        C8255OooO0o0.OooOOO0(th, "t");
    }

    public void onMessage(@NotNull WebSocket webSocket, @NotNull String str) {
        C8255OooO0o0.OooOOO0(webSocket, "webSocket");
        C8255OooO0o0.OooOOO0(str, "text");
    }

    public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(webSocket, "webSocket");
        C8255OooO0o0.OooOOO0(response, qt.n);
    }

    public void onMessage(@NotNull WebSocket webSocket, @NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(webSocket, "webSocket");
        C8255OooO0o0.OooOOO0(byteString, "bytes");
    }
}
