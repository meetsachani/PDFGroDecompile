package oOOO0O0O.o0oOOoo;

import com.google.gson.Gson;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOOOOo.C9258HISPj7KHQ7;
import oOOO0O0O.oOOOOo0o.C9283Oooo;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6328HISPj7KHQ7 {
    @NotNull
    private static final String BASE_URL = "https://apiadsdebugger.utils.devserver.site/";
    @NotNull
    private static final C8218SJowARcXwM apiService$delegate = HISPj7KHQ7.Wja3o2vx62(new C2490Oooo0o0(28));
    @NotNull
    private static final OkHttpClient client;
    @NotNull
    private static final HttpLoggingInterceptor logging;

    static {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger) null, 1, (C8263OyIbF7L6XB) null);
        httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.BODY);
        logging = httpLoggingInterceptor;
        OkHttpClient.Builder addInterceptor = new OkHttpClient.Builder().addInterceptor(httpLoggingInterceptor);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        client = addInterceptor.connectTimeout(30, timeUnit).readTimeout(30, timeUnit).build();
    }

    public static C6329Wja3o2vx62 HISPj7KHQ7() {
        C9283Oooo oooo = new C9283Oooo();
        oooo.Wja3o2vx62(BASE_URL);
        oooo.DxDJysLV5r(client);
        oooo.HISPj7KHQ7(new C9258HISPj7KHQ7(new Gson()));
        return (C6329Wja3o2vx62) oooo.eyd3OXAZgV().Wja3o2vx62(C6329Wja3o2vx62.class);
    }

    public static C6329Wja3o2vx62 Wja3o2vx62() {
        Object value = apiService$delegate.getValue();
        C8255OooO0o0.OooOO0o(value, "getValue(...)");
        return (C6329Wja3o2vx62) value;
    }
}
