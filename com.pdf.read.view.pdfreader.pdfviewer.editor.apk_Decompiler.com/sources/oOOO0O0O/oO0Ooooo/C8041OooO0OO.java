package oOOO0O0O.oO0OoooO;

import androidx.core.app.NotificationCompat;
import com.ironsource.qt;
import java.io.IOException;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoooO.OooO0OO  reason: case insensitive filesystem */
public final class C8041OooO0OO implements Callback {
    final /* synthetic */ C8057Wja3o2vx62 $callback;
    final /* synthetic */ C8042OooO0Oo this$0;

    public C8041OooO0OO(C8042OooO0Oo oooO0Oo, C8057Wja3o2vx62 wja3o2vx62) {
        this.this$0 = oooO0Oo;
        this.$callback = wja3o2vx62;
    }

    private final void callFailure(Throwable th) {
        try {
            this.$callback.onFailure(this.this$0, th);
        } catch (Throwable th2) {
            C8042OooO0Oo.Companion.throwIfFatal(th2);
            OooO.Companion.e("OkHttpCall", "Cannot pass failure to callback", th2);
        }
    }

    public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "e");
        callFailure(iOException);
    }

    public void onResponse(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
        try {
            try {
                this.$callback.onResponse(this.this$0, this.this$0.parseResponse(response));
            } catch (Throwable th) {
                C8042OooO0Oo.Companion.throwIfFatal(th);
                OooO.Companion.e("OkHttpCall", "Cannot pass response to callback", th);
            }
        } catch (Throwable th2) {
            C8042OooO0Oo.Companion.throwIfFatal(th2);
            callFailure(th2);
        }
    }
}
