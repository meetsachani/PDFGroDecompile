package oOOO0O0O.oOO00o0o;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.Hashtable;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00Ooo.C8941OooO0OO;
import oOOO0O0O.oOO00o0.OooO00o;
import oOOO0O0O.oOOO00oO.C9193R7N8DF4OVS;
import oOOO0O0O.ooooOOo0.C10051OooOOoo;

/* renamed from: oOOO0O0O.oOO00o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8958HISPj7KHQ7 implements C8941OooO0OO {
    private static final byte IPAD = 54;
    private static final byte OPAD = 92;
    private static Hashtable blockLengths;
    private int blockLength = 128;
    private C8939OooO00o digest;
    private int digestSize = 64;
    private byte[] inputPad = new byte[128];
    private C9193R7N8DF4OVS ipadState;
    private C9193R7N8DF4OVS opadState;
    private byte[] outputBuf = new byte[PsExtractor.AUDIO_STREAM];

    static {
        Hashtable hashtable = new Hashtable();
        blockLengths = hashtable;
        hashtable.put("GOST3411", 32);
        blockLengths.put("MD2", 16);
        blockLengths.put("MD4", 64);
        blockLengths.put(SameMD5.TAG, 64);
        blockLengths.put("RIPEMD128", 64);
        blockLengths.put("RIPEMD160", 64);
        blockLengths.put("SHA-1", 64);
        blockLengths.put("SHA-224", 64);
        blockLengths.put("SHA-256", 64);
        blockLengths.put("SHA-384", 128);
        blockLengths.put("SHA-512", 128);
        blockLengths.put("Tiger", 64);
        blockLengths.put("Whirlpool", 64);
    }

    public C8958HISPj7KHQ7(OooO00o oooO00o) {
        this.digest = oooO00o;
    }

    public final void BsUTWEAMAI(C10051OooOOoo oooOOoo) {
        byte[] bArr;
        this.digest.reset();
        byte[] HISPj7KHQ7 = oooOOoo.HISPj7KHQ7();
        int length = HISPj7KHQ7.length;
        if (length > this.blockLength) {
            this.digest.cWbN6pumKk(0, length, HISPj7KHQ7);
            this.digest.R7N8DF4OVS(0, this.inputPad);
            length = this.digestSize;
        } else {
            System.arraycopy(HISPj7KHQ7, 0, this.inputPad, 0, length);
        }
        while (true) {
            bArr = this.inputPad;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.outputBuf, 0, this.blockLength);
        byte[] bArr2 = this.inputPad;
        int i = this.blockLength;
        for (int i2 = 0; i2 < i; i2++) {
            bArr2[i2] = (byte) (bArr2[i2] ^ IPAD);
        }
        byte[] bArr3 = this.outputBuf;
        int i3 = this.blockLength;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr3[i4] = (byte) (bArr3[i4] ^ OPAD);
        }
        C8939OooO00o oooO00o = this.digest;
        if (oooO00o instanceof C9193R7N8DF4OVS) {
            C9193R7N8DF4OVS HISPj7KHQ72 = ((C9193R7N8DF4OVS) oooO00o).HISPj7KHQ7();
            this.opadState = HISPj7KHQ72;
            ((C8939OooO00o) HISPj7KHQ72).cWbN6pumKk(0, this.blockLength, this.outputBuf);
        }
        C8939OooO00o oooO00o2 = this.digest;
        byte[] bArr4 = this.inputPad;
        oooO00o2.cWbN6pumKk(0, bArr4.length, bArr4);
        C8939OooO00o oooO00o3 = this.digest;
        if (oooO00o3 instanceof C9193R7N8DF4OVS) {
            this.ipadState = ((C9193R7N8DF4OVS) oooO00o3).HISPj7KHQ7();
        }
    }

    public final C8939OooO00o DxDJysLV5r() {
        return this.digest;
    }

    public final int HISPj7KHQ7(byte[] bArr) {
        this.digest.R7N8DF4OVS(this.blockLength, this.outputBuf);
        C9193R7N8DF4OVS r7n8df4ovs = this.opadState;
        if (r7n8df4ovs != null) {
            ((C9193R7N8DF4OVS) this.digest).BsUTWEAMAI(r7n8df4ovs);
            C8939OooO00o oooO00o = this.digest;
            oooO00o.cWbN6pumKk(this.blockLength, oooO00o.DxDJysLV5r(), this.outputBuf);
        } else {
            C8939OooO00o oooO00o2 = this.digest;
            byte[] bArr2 = this.outputBuf;
            oooO00o2.cWbN6pumKk(0, bArr2.length, bArr2);
        }
        int R7N8DF4OVS = this.digest.R7N8DF4OVS(0, bArr);
        int i = this.blockLength;
        while (true) {
            byte[] bArr3 = this.outputBuf;
            if (i >= bArr3.length) {
                break;
            }
            bArr3[i] = 0;
            i++;
        }
        C9193R7N8DF4OVS r7n8df4ovs2 = this.ipadState;
        if (r7n8df4ovs2 != null) {
            ((C9193R7N8DF4OVS) this.digest).BsUTWEAMAI(r7n8df4ovs2);
        } else {
            C8939OooO00o oooO00o3 = this.digest;
            byte[] bArr4 = this.inputPad;
            oooO00o3.cWbN6pumKk(0, bArr4.length, bArr4);
        }
        return R7N8DF4OVS;
    }

    public final void R7N8DF4OVS(byte b2) {
        this.digest.Wja3o2vx62(b2);
    }

    public final String Wja3o2vx62() {
        return this.digest.eyd3OXAZgV() + "/HMAC";
    }

    public final void cWbN6pumKk(int i, byte[] bArr) {
        this.digest.cWbN6pumKk(0, i, bArr);
    }

    public final int eyd3OXAZgV() {
        return this.digestSize;
    }
}
