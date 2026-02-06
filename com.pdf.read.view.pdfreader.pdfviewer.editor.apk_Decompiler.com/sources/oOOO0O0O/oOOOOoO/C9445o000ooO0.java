package oOOO0O0O.oOOOOoo;

import okhttp3.Interceptor;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOoo.o000ooO0  reason: case insensitive filesystem */
public final class C9445o000ooO0 implements Interceptor {
    private final C9370OoooOoo sessionStorage;

    public C9445o000ooO0(C9370OoooOoo ooooOoo) {
        this.sessionStorage = ooooOoo;
    }

    public final Response intercept(Interceptor.Chain chain) {
        Response proceed = chain.proceed(chain.request());
        if (!proceed.isSuccessful() && 401 == proceed.code()) {
            ((o000OOo0) this.sessionStorage).HISPj7KHQ7();
        }
        return proceed;
    }
}
