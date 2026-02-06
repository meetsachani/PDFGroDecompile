package oOOO0O0O.o0Oooo0o;

import com.google.common.hash.Funnel;
import com.google.common.hash.Wja3o2vx62;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o0Oooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C5460Wja3o2vx62 implements C5458R7N8DF4OVS {
    public Wja3o2vx62 hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public Wja3o2vx62 hashInt(int i) {
        return newHasher(4).HISPj7KHQ7(i).BsUTWEAMAI();
    }

    public Wja3o2vx62 hashLong(long j) {
        return newHasher(8).Wja3o2vx62(j).BsUTWEAMAI();
    }

    public <T> Wja3o2vx62 hashObject(T t, Funnel<? super T> funnel) {
        C8253OooO0Oo oooO0Oo = (C8253OooO0Oo) newHasher();
        oooO0Oo.getClass();
        funnel.funnel(t, oooO0Oo);
        return oooO0Oo.BsUTWEAMAI();
    }

    public Wja3o2vx62 hashString(CharSequence charSequence, Charset charset) {
        return newHasher().SJowARcXwM(charSequence, charset).BsUTWEAMAI();
    }

    public Wja3o2vx62 hashUnencodedChars(CharSequence charSequence) {
        C8253OooO0Oo oooO0Oo = (C8253OooO0Oo) newHasher(charSequence.length() * 2);
        oooO0Oo.getClass();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            oooO0Oo.OooOooo(charSequence.charAt(i));
        }
        return oooO0Oo.BsUTWEAMAI();
    }

    public C5461cWbN6pumKk newHasher(int i) {
        C5505OooOOO0.Oooo0OO(i, "expectedInputSize must be >= 0 but was %s", i >= 0);
        return newHasher();
    }

    public Wja3o2vx62 hashBytes(byte[] bArr, int i, int i2) {
        C5505OooOOO0.OoooOO0(i, i + i2, bArr.length);
        return newHasher(i2).DxDJysLV5r(i, i2, bArr).BsUTWEAMAI();
    }

    public Wja3o2vx62 hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).cWbN6pumKk(byteBuffer).BsUTWEAMAI();
    }
}
