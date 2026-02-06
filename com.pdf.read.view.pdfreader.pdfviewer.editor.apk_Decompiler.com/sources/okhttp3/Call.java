package okhttp3;

import java.io.IOException;
import oOOO0O0O.oO0oooOO.Oooo0;
import org.jetbrains.annotations.NotNull;

public interface Call extends Cloneable {

    public interface Factory {
        @NotNull
        Call newCall(@NotNull Request request);
    }

    void cancel();

    @NotNull
    Call clone();

    void enqueue(@NotNull Callback callback);

    @NotNull
    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    @NotNull
    Request request();

    @NotNull
    Oooo0 timeout();
}
