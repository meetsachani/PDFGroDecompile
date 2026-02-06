package oOOO0O0O.o00OOO;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OOO.OooOOoo  reason: case insensitive filesystem */
public final class C2304OooOOoo {
    public byte[] HISPj7KHQ7;
    public int Wja3o2vx62;
    private boolean isCompleted;
    private boolean isFilling;
    private final int targetType;

    public C2304OooOOoo(int i) {
        this.targetType = i;
        byte[] bArr = new byte[Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE];
        this.HISPj7KHQ7 = bArr;
        bArr[2] = 1;
    }

    public final void BsUTWEAMAI(int i) {
        boolean z = true;
        C8253OooO0Oo.OooOOO0(!this.isFilling);
        if (i != this.targetType) {
            z = false;
        }
        this.isFilling = z;
        if (z) {
            this.Wja3o2vx62 = 3;
            this.isCompleted = false;
        }
    }

    public final void DxDJysLV5r() {
        this.isFilling = false;
        this.isCompleted = false;
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2) {
        if (this.isFilling) {
            int i3 = i2 - i;
            byte[] bArr2 = this.HISPj7KHQ7;
            int length = bArr2.length;
            int i4 = this.Wja3o2vx62;
            if (length < i4 + i3) {
                this.HISPj7KHQ7 = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.HISPj7KHQ7, this.Wja3o2vx62, i3);
            this.Wja3o2vx62 += i3;
        }
    }

    public final boolean Wja3o2vx62(int i) {
        if (!this.isFilling) {
            return false;
        }
        this.Wja3o2vx62 -= i;
        this.isFilling = false;
        this.isCompleted = true;
        return true;
    }

    public final boolean eyd3OXAZgV() {
        return this.isCompleted;
    }
}
