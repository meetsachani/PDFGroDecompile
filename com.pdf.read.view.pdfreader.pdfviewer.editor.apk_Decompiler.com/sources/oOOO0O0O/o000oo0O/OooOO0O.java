package oOOO0O0O.o000oo0o;

import android.content.Context;
import com.facebook.bolts.SJowARcXwM;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public final class OooOO0O implements C1771OooO0o0 {
    private final Context mContext;

    public OooOO0O(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static void Wja3o2vx62(OooOO0O oooOO0O, C4651Wja3o2vx62 wja3o2vx62, ThreadPoolExecutor threadPoolExecutor) {
        oooOO0O.getClass();
        try {
            C1781OooOo0o HISPj7KHQ7 = new C1795eyd3OXAZgV().HISPj7KHQ7(oooOO0O.mContext);
            if (HISPj7KHQ7 != null) {
                C1771OooO0o0 oooO0o0 = HISPj7KHQ7.HISPj7KHQ7;
                ((C1779OooOo0) oooO0o0).R7N8DF4OVS(threadPoolExecutor);
                oooO0o0.HISPj7KHQ7(new OooOO0(wja3o2vx62, threadPoolExecutor));
                return;
            }
            throw new RuntimeException("EmojiCompat font provider not available on this device.");
        } catch (Throwable th) {
            wja3o2vx62.OoooO00(th);
            threadPoolExecutor.shutdown();
        }
    }

    public final void HISPj7KHQ7(C4651Wja3o2vx62 wja3o2vx62) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new C1767HISPj7KHQ7("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new SJowARcXwM(this, 5, wja3o2vx62, threadPoolExecutor));
    }
}
