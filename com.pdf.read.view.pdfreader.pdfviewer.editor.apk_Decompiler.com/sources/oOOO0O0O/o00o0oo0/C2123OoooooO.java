package oOOO0O0O.o00O0OO0;

import java.io.IOException;
import java.util.Arrays;
import oOOO0O0O.o00O00OO.C1924OooOO0o;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;
import oOOO0O0O.o00O0Oo0.C2156OooO0oo;

/* renamed from: oOOO0O0O.o00O0OO0.OoooooO  reason: case insensitive filesystem */
public final class C2123OoooooO implements C2156OooO0oo {
    public final OyIbF7L6XB HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final C1924OooOO0o dataSource;
    /* access modifiers changed from: private */
    public byte[] sampleData;

    public C2123OoooooO(OyIbF7L6XB oyIbF7L6XB, R7N8DF4OVS r7n8df4ovs) {
        OooOOOO.HISPj7KHQ7();
        this.HISPj7KHQ7 = oyIbF7L6XB;
        this.dataSource = new C1924OooOO0o(r7n8df4ovs);
    }

    public final void cancelLoad() {
    }

    public final void load() {
        this.dataSource.R7N8DF4OVS();
        try {
            this.dataSource.eyd3OXAZgV(this.HISPj7KHQ7);
            int i = 0;
            while (i != -1) {
                int DxDJysLV5r = (int) this.dataSource.DxDJysLV5r();
                byte[] bArr = this.sampleData;
                if (bArr == null) {
                    this.sampleData = new byte[1024];
                } else if (DxDJysLV5r == bArr.length) {
                    this.sampleData = Arrays.copyOf(bArr, bArr.length * 2);
                }
                C1924OooOO0o oooOO0o = this.dataSource;
                byte[] bArr2 = this.sampleData;
                i = oooOO0o.read(bArr2, DxDJysLV5r, bArr2.length - DxDJysLV5r);
            }
            C1924OooOO0o oooOO0o2 = this.dataSource;
            if (oooOO0o2 != null) {
                try {
                    oooOO0o2.close();
                } catch (IOException unused) {
                }
            }
        } catch (Throwable th) {
            C1924OooOO0o oooOO0o3 = this.dataSource;
            if (oooOO0o3 != null) {
                try {
                    oooOO0o3.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }
}
