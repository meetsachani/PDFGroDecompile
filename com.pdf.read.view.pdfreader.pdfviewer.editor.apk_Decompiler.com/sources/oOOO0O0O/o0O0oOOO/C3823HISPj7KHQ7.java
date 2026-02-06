package oOOO0O0O.o0O0Oooo;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0O0OoO0.C3819HISPj7KHQ7;
import oOOO0O0O.o0O0OoO0.C3821eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0Oooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3823HISPj7KHQ7 extends MediaDataSource {
    public static final ConcurrentHashMap o0000OO0 = new ConcurrentHashMap();
    private final Context EM;
    private long Eq = -2147483648L;
    private final Eq eV;
    private final C3819HISPj7KHQ7 vDE;

    public C3823HISPj7KHQ7(Context context, Eq eq) {
        this.EM = context;
        this.eV = eq;
        this.vDE = new C3821eyd3OXAZgV(eq);
    }

    public final Eq Wja3o2vx62() {
        return this.eV;
    }

    public final void close() {
        this.eV.YWK();
        C3819HISPj7KHQ7 hISPj7KHQ7 = this.vDE;
        if (hISPj7KHQ7 != null) {
            ((C3821eyd3OXAZgV) hISPj7KHQ7).OooO0o();
        }
        o0000OO0.remove(this.eV.uQ());
    }

    public final long getSize() {
        if (this.Eq == -2147483648L) {
            if (this.EM == null || TextUtils.isEmpty(this.eV.YWK())) {
                return -1;
            }
            this.Eq = ((C3821eyd3OXAZgV) this.vDE).eyd3OXAZgV();
        }
        return this.Eq;
    }

    public final int readAt(long j, byte[] bArr, int i, int i2) {
        int BsUTWEAMAI = ((C3821eyd3OXAZgV) this.vDE).BsUTWEAMAI(j, bArr, i, i2);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return BsUTWEAMAI;
    }
}
