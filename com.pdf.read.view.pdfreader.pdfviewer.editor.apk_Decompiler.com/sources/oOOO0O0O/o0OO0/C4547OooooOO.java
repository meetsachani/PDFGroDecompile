package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4668OooOoO;
import oOOO0O0O.o0Oo0Oo0.C4675Oooo00O;

/* renamed from: oOOO0O0O.o0Oo0.OooooOO  reason: case insensitive filesystem */
public final class C4547OooooOO implements C4668OooOoO {
    public final C4658OooO0oO HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final C4675Oooo00O dataSource;
    /* access modifiers changed from: private */
    @Nullable
    public byte[] sampleData;

    public C4547OooooOO(C4658OooO0oO oooO0oO, C4656OooO0Oo oooO0Oo) {
        OooOO0.HISPj7KHQ7();
        this.HISPj7KHQ7 = oooO0oO;
        this.dataSource = new C4675Oooo00O(oooO0Oo);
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
                C4675Oooo00O oooo00O = this.dataSource;
                byte[] bArr2 = this.sampleData;
                i = oooo00O.read(bArr2, DxDJysLV5r, bArr2.length - DxDJysLV5r);
            }
            C4675Oooo00O oooo00O2 = this.dataSource;
            if (oooo00O2 != null) {
                try {
                    oooo00O2.close();
                } catch (IOException unused) {
                }
            }
        } catch (Throwable th) {
            C4675Oooo00O oooo00O3 = this.dataSource;
            if (oooo00O3 != null) {
                try {
                    oooo00O3.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }
}
