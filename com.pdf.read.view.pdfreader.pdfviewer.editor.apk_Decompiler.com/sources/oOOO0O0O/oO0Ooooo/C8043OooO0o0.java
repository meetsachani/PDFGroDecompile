package oOOO0O0O.oO0OoooO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooO0o0  reason: case insensitive filesystem */
public final class C8043OooO0o0 {
    private C8043OooO0o0() {
    }

    @NotNull
    public final <T> OooO0o error(@Nullable ResponseBody responseBody, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, "rawResponse");
        if (!response.isSuccessful()) {
            return new OooO0o(response, (Object) null, responseBody, (C8263OyIbF7L6XB) null);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response".toString());
    }

    @NotNull
    public final <T> OooO0o success(@Nullable T t, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, "rawResponse");
        if (response.isSuccessful()) {
            return new OooO0o(response, t, (ResponseBody) null, (C8263OyIbF7L6XB) null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response".toString());
    }

    public /* synthetic */ C8043OooO0o0(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
