package oOOO0O0O.oOOOOoo;

import oOOO0O0O.oOOOOo0o.C9283Oooo;
import oOOO0O0O.oOOOOo0o.C9294OoooO00;
import oOOO0O0O.oOOOOooO.C9472OooO0oO;
import okhttp3.OkHttpClient;

public final class o000OOO implements C9437o000oOoO {
    private final OkHttpClient coreOkHttpClient;
    private final OkHttpClient mediaHttpClient;
    private final C9294OoooO00 retrofit;
    private final OkHttpClient standardOkHttpClient;

    public o000OOO(C9294OoooO00 ooooO00, OkHttpClient okHttpClient, OkHttpClient okHttpClient2, OkHttpClient okHttpClient3) {
        this.retrofit = ooooO00;
        this.mediaHttpClient = okHttpClient;
        this.standardOkHttpClient = okHttpClient2;
        this.coreOkHttpClient = okHttpClient3;
    }

    public final Object HISPj7KHQ7(Class cls) {
        C9294OoooO00 ooooO00 = this.retrofit;
        ooooO00.getClass();
        C9283Oooo oooo = new C9283Oooo(ooooO00);
        oooo.DxDJysLV5r(this.standardOkHttpClient.newBuilder().addInterceptor(new C9379Ooooooo("3.0.1", "Support")).build());
        return oooo.eyd3OXAZgV().Wja3o2vx62(cls);
    }

    public final Object Wja3o2vx62(Class cls, C9472OooO0oO oooO0oO) {
        OkHttpClient.Builder newBuilder = this.standardOkHttpClient.newBuilder();
        oooO0oO.HISPj7KHQ7(newBuilder);
        newBuilder.addInterceptor(new C9379Ooooooo("3.0.1", "Support"));
        C9294OoooO00 ooooO00 = this.retrofit;
        ooooO00.getClass();
        C9283Oooo oooo = new C9283Oooo(ooooO00);
        oooo.DxDJysLV5r(newBuilder.build());
        return oooo.eyd3OXAZgV().Wja3o2vx62(cls);
    }

    public final OkHttpClient eyd3OXAZgV() {
        return this.mediaHttpClient;
    }
}
