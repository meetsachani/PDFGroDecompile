package oOOO0O0O.o00oOoOO;

import java.io.IOException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* renamed from: oOOO0O0O.o00oOoOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3170cWbN6pumKk implements Callback, Function1 {
    private final Call call;
    private final C8346OooO00o continuation;

    public C3170cWbN6pumKk(Call call2, C8347OooO0O0 oooO0O0) {
        this.call = call2;
        this.continuation = oooO0O0;
    }

    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        try {
            this.call.cancel();
        } catch (Throwable unused) {
        }
        return Unit.INSTANCE;
    }

    public final void onFailure(Call call2, IOException iOException) {
        if (!call2.isCanceled()) {
            this.continuation.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(iOException)));
        }
    }

    public final void onResponse(Call call2, Response response) {
        this.continuation.resumeWith(Result.m4391constructorimpl(response));
    }
}
