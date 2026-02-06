package oOOO0O0O.oOOOOooO;

import android.content.Context;
import android.graphics.Bitmap;
import com.f.a.Wja3o2vx62;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.oOOOOooO.o00o0O  reason: case insensitive filesystem */
public final class C9535o00o0O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 contextProvider;
    private final C2954HISPj7KHQ7 executorServiceProvider;
    private final C9515OoooooO module;
    private final C2954HISPj7KHQ7 okHttpClientProvider;

    public C9535o00o0O(C9515OoooooO ooooooO, C2954HISPj7KHQ7 hISPj7KHQ7, C9509Ooooo0o ooooo0o, C2954HISPj7KHQ7 hISPj7KHQ72) {
        this.module = ooooooO;
        this.contextProvider = hISPj7KHQ7;
        this.okHttpClientProvider = ooooo0o;
        this.executorServiceProvider = hISPj7KHQ72;
    }

    public final Object get() {
        this.module.getClass();
        return Wja3o2vx62.HISPj7KHQ7((Context) this.contextProvider.get()).HISPj7KHQ7((OkHttpClient) this.okHttpClientProvider.get()).Wja3o2vx62((ExecutorService) this.executorServiceProvider.get()).eyd3OXAZgV(Bitmap.Config.RGB_565).a();
    }
}
