package oOOO0O0O.o0O0oOo;

import android.content.Context;
import android.graphics.Bitmap;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.j;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o0O0oOo0.C3940HISPj7KHQ7;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.o0O0oOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3939eyd3OXAZgV implements C3936HISPj7KHQ7 {
    private final Picasso.a a;

    public C3939eyd3OXAZgV(Context context) {
        this.a = new Picasso.a(context);
    }

    public final C3936HISPj7KHQ7 HISPj7KHQ7(OkHttpClient okHttpClient) {
        this.a.a((j) new C3940HISPj7KHQ7(okHttpClient));
        return this;
    }

    public final C3936HISPj7KHQ7 Wja3o2vx62(ExecutorService executorService) {
        this.a.a(executorService);
        return this;
    }

    public final C3938Wja3o2vx62 a() {
        return new C3935DxDJysLV5r(this.a.a());
    }

    public final C3936HISPj7KHQ7 eyd3OXAZgV(Bitmap.Config config) {
        this.a.a(config);
        return this;
    }
}
