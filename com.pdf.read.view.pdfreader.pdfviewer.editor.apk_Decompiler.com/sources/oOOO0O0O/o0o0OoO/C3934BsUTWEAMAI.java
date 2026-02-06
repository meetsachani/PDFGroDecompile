package oOOO0O0O.o0O0oOo;

import android.content.Context;
import android.graphics.Bitmap;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.j;
import java.util.concurrent.ExecutorService;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.o0O0oOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3934BsUTWEAMAI implements C3936HISPj7KHQ7 {
    private Picasso.a a;

    public C3934BsUTWEAMAI(Context context) {
        this.a = new Picasso.a(context);
    }

    public final C3936HISPj7KHQ7 HISPj7KHQ7(OkHttpClient okHttpClient) {
        this.a.a((j) new OkHttp3Downloader(okHttpClient));
        return this;
    }

    public final C3936HISPj7KHQ7 Wja3o2vx62(ExecutorService executorService) {
        this.a.a(executorService);
        return this;
    }

    public final C3938Wja3o2vx62 a() {
        return new C3937R7N8DF4OVS(this.a.a());
    }

    public final C3936HISPj7KHQ7 eyd3OXAZgV(Bitmap.Config config) {
        this.a.a(config);
        return this;
    }
}
