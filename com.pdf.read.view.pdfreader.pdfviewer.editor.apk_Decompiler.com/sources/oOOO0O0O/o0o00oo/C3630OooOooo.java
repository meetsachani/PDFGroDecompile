package oOOO0O0O.o0O00OO;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O0OO0O.OooO0O0;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00OO.OooOooo  reason: case insensitive filesystem */
public final class C3630OooOooo implements C4724BsUTWEAMAI {
    private static final OooO0O0 RESOURCE_CLASS_BYTES = new OooO0O0(50);
    private final Wja3o2vx62 arrayPool;
    private final Class<?> decodedResourceClass;
    private final int height;
    private final C4731SJowARcXwM options;
    private final C4724BsUTWEAMAI signature;
    private final C4724BsUTWEAMAI sourceKey;
    private final C4728OooO0O0 transformation;
    private final int width;

    public C3630OooOooo(Wja3o2vx62 wja3o2vx62, C4724BsUTWEAMAI bsUTWEAMAI, C4724BsUTWEAMAI bsUTWEAMAI2, int i, int i2, C4728OooO0O0 oooO0O0, Class cls, C4731SJowARcXwM sJowARcXwM) {
        this.arrayPool = wja3o2vx62;
        this.sourceKey = bsUTWEAMAI;
        this.signature = bsUTWEAMAI2;
        this.width = i;
        this.height = i2;
        this.transformation = oooO0O0;
        this.decodedResourceClass = cls;
        this.options = sJowARcXwM;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) ((oOOO0O0O.o0O00OOO.OooO0O0) this.arrayPool).BsUTWEAMAI();
        ByteBuffer.wrap(bArr).putInt(this.width).putInt(this.height).array();
        this.signature.HISPj7KHQ7(messageDigest);
        this.sourceKey.HISPj7KHQ7(messageDigest);
        messageDigest.update(bArr);
        C4728OooO0O0 oooO0O0 = this.transformation;
        if (oooO0O0 != null) {
            oooO0O0.HISPj7KHQ7(messageDigest);
        }
        this.options.HISPj7KHQ7(messageDigest);
        OooO0O0 oooO0O02 = RESOURCE_CLASS_BYTES;
        byte[] bArr2 = (byte[]) oooO0O02.HISPj7KHQ7(this.decodedResourceClass);
        if (bArr2 == null) {
            bArr2 = this.decodedResourceClass.getName().getBytes(C4724BsUTWEAMAI.HISPj7KHQ7);
            oooO0O02.BsUTWEAMAI(this.decodedResourceClass, bArr2);
        }
        messageDigest.update(bArr2);
        ((oOOO0O0O.o0O00OOO.OooO0O0) this.arrayPool).SJowARcXwM(bArr);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3630OooOooo)) {
            return false;
        }
        C3630OooOooo oooOooo = (C3630OooOooo) obj;
        return this.height == oooOooo.height && this.width == oooOooo.width && OooO0o.Wja3o2vx62(this.transformation, oooOooo.transformation) && this.decodedResourceClass.equals(oooOooo.decodedResourceClass) && this.sourceKey.equals(oooOooo.sourceKey) && this.signature.equals(oooOooo.signature) && this.options.equals(oooOooo.options);
    }

    public final int hashCode() {
        int hashCode = ((((this.signature.hashCode() + (this.sourceKey.hashCode() * 31)) * 31) + this.width) * 31) + this.height;
        C4728OooO0O0 oooO0O0 = this.transformation;
        if (oooO0O0 != null) {
            hashCode = (hashCode * 31) + oooO0O0.hashCode();
        }
        int hashCode2 = this.decodedResourceClass.hashCode();
        return this.options.hashCode() + ((hashCode2 + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.sourceKey + ", signature=" + this.signature + ", width=" + this.width + ", height=" + this.height + ", decodedResourceClass=" + this.decodedResourceClass + ", transformation='" + this.transformation + "', options=" + this.options + '}';
    }
}
