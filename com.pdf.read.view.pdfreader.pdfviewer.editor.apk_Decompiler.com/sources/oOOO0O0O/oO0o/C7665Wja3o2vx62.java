package oOOO0O0O.oO0O;

import com.inmobi.commons.core.configs.AdConfig;
import io.ktor.utils.io.jvm.javaio.DxDJysLV5r;
import java.io.InputStream;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7665Wja3o2vx62 extends InputStream {
    /* access modifiers changed from: private */
    @NotNull
    public final R7N8DF4OVS channel;
    /* access modifiers changed from: private */
    @NotNull
    public final C8355OooOO0O context;
    @NotNull
    private final DxDJysLV5r loop;
    @Nullable
    private byte[] single;

    public C7665Wja3o2vx62(C8395OoooOoO ooooOoO, R7N8DF4OVS r7n8df4ovs) {
        this.channel = r7n8df4ovs;
        this.context = new C8397Ooooo00(ooooOoO);
        this.loop = new DxDJysLV5r(ooooOoO, this);
    }

    public final int available() {
        return this.channel.OooO00o();
    }

    public final synchronized void close() {
        try {
            super.close();
            R7N8DF4OVS r7n8df4ovs = this.channel;
            C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
            r7n8df4ovs.DxDJysLV5r((Throwable) null);
            if (!((OyIbF7L6XB) this.context).OoooO()) {
                ((OyIbF7L6XB) this.context).Wja3o2vx62((CancellationException) null);
            }
            this.loop.SJowARcXwM();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int read() {
        try {
            byte[] bArr = this.single;
            if (bArr == null) {
                bArr = new byte[1];
                this.single = bArr;
            }
            int OyIbF7L6XB = this.loop.OyIbF7L6XB(0, 1, bArr);
            if (OyIbF7L6XB == -1) {
                return -1;
            }
            if (OyIbF7L6XB == 1) {
                return bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            throw new IllegalStateException(("Expected a single byte or EOF. Got " + OyIbF7L6XB + " bytes.").toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int read(byte[] bArr, int i, int i2) {
        DxDJysLV5r dxDJysLV5r;
        dxDJysLV5r = this.loop;
        C8255OooO0o0.OooOO0(bArr);
        return dxDJysLV5r.OyIbF7L6XB(i, i2, bArr);
    }
}
