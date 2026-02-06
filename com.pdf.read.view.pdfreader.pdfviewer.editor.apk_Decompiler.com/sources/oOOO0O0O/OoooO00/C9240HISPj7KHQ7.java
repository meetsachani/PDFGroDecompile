package oOOO0O0O.oOOOO00;

import com.moloco.sdk.acm.db.eyd3OXAZgV;
import oOOO0O0O.oOOOO0OO.HISPj7KHQ7;
import oOOO0O0O.oOOOO0OO.Wja3o2vx62;
import org.jetbrains.annotations.Nullable;
import org.koin.core.error.KoinAppAlreadyStartedException;

/* renamed from: oOOO0O0O.oOOOO00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9240HISPj7KHQ7 {
    public static final C9240HISPj7KHQ7 HISPj7KHQ7 = new Object();
    @Nullable
    private static HISPj7KHQ7 _koin;
    @Nullable
    private static Wja3o2vx62 _koinApplication;

    public final HISPj7KHQ7 HISPj7KHQ7() {
        HISPj7KHQ7 hISPj7KHQ7 = _koin;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        throw new IllegalStateException("KoinApplication has not been started".toString());
    }

    public final Wja3o2vx62 Wja3o2vx62(eyd3OXAZgV eyd3oxazgv) {
        Wja3o2vx62 wja3o2vx62;
        synchronized (this) {
            wja3o2vx62 = new Wja3o2vx62();
            if (_koin == null) {
                _koinApplication = wja3o2vx62;
                _koin = wja3o2vx62.Wja3o2vx62();
                eyd3oxazgv.invoke(wja3o2vx62);
                wja3o2vx62.HISPj7KHQ7();
            } else {
                throw new KoinAppAlreadyStartedException("A Koin Application has already been started");
            }
        }
        return wja3o2vx62;
    }
}
