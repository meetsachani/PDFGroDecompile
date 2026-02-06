package oOOO0O0O.ooOOoOOo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.hash.Funnel;
import com.ping.comed.hash.Wja3o2vx62;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.ooOOoOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C9987eyd3OXAZgV {
    public Wja3o2vx62 hashBytes(byte[] bArr) {
        return newHasher().eyd3OXAZgV(bArr).BsUTWEAMAI();
    }

    public Wja3o2vx62 hashInt(int i) {
        return newHasher().HISPj7KHQ7(i).BsUTWEAMAI();
    }

    public Wja3o2vx62 hashLong(long j) {
        return newHasher().Wja3o2vx62(j).BsUTWEAMAI();
    }

    public <T> Wja3o2vx62 hashObject(T t, Funnel<? super T> funnel) {
        return newHasher().SJowARcXwM(t, funnel).BsUTWEAMAI();
    }

    public Wja3o2vx62 hashString(CharSequence charSequence, Charset charset) {
        C8368OooOo0o oooOo0o = (C8368OooOo0o) newHasher();
        oooOo0o.getClass();
        try {
            return oooOo0o.eyd3OXAZgV(charSequence.toString().getBytes(charset.name())).BsUTWEAMAI();
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public Wja3o2vx62 hashUnencodedChars(CharSequence charSequence) {
        return newHasher().R7N8DF4OVS(charSequence).BsUTWEAMAI();
    }

    public abstract C9983R7N8DF4OVS newHasher();

    public C9983R7N8DF4OVS newHasher(int i) {
        C6887OooO0oo.OooO(i >= 0);
        return newHasher();
    }

    public Wja3o2vx62 hashBytes(byte[] bArr, int i, int i2) {
        return newHasher().DxDJysLV5r(i, i2, bArr).BsUTWEAMAI();
    }
}
