package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import java.io.IOException;

/* renamed from: oOOO0O0O.o000oOoo.OooOo  reason: case insensitive filesystem */
public abstract class C1692OooOo implements Cloneable {
    private final C0353OooO0Oo defaultInstance;
    public C0353OooO0Oo o0000OO0;

    public C1692OooOo(C0353OooO0Oo oooO0Oo) {
        this.defaultInstance = oooO0Oo;
        if (!oooO0Oo.OyIbF7L6XB()) {
            this.o0000OO0 = oooO0Oo.OooO0O0();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final C1692OooOo DxDJysLV5r(byte[] bArr) {
        int length = bArr.length;
        C1688OooOOOo Wja3o2vx62 = C1688OooOOOo.Wja3o2vx62();
        eyd3OXAZgV();
        try {
            C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
            C0353OooO0Oo oooO0Oo = this.o0000OO0;
            HISPj7KHQ7.getClass();
            HISPj7KHQ7.Wja3o2vx62(oooO0Oo.getClass()).eyd3OXAZgV(this.o0000OO0, bArr, 0, length, new C1670BsUTWEAMAI(Wja3o2vx62));
            return this;
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        }
    }

    public final C0353OooO0Oo HISPj7KHQ7() {
        C0353OooO0Oo Wja3o2vx62 = Wja3o2vx62();
        Wja3o2vx62.getClass();
        if (C0353OooO0Oo.SJowARcXwM(Wja3o2vx62, true)) {
            return Wja3o2vx62;
        }
        throw new UninitializedMessageException((C1740o000oOoO) Wja3o2vx62);
    }

    public final C0353OooO0Oo Wja3o2vx62() {
        if (!this.o0000OO0.OyIbF7L6XB()) {
            return this.o0000OO0;
        }
        C0353OooO0Oo oooO0Oo = this.o0000OO0;
        oooO0Oo.getClass();
        C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
        HISPj7KHQ7.getClass();
        HISPj7KHQ7.Wja3o2vx62(oooO0Oo.getClass()).makeImmutable(oooO0Oo);
        oooO0Oo.OooO00o();
        return this.o0000OO0;
    }

    public final Object clone() {
        C0353OooO0Oo oooO0Oo = this.defaultInstance;
        oooO0Oo.getClass();
        C1692OooOo oooOo = (C1692OooOo) oooO0Oo.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
        oooOo.o0000OO0 = Wja3o2vx62();
        return oooOo;
    }

    public final void eyd3OXAZgV() {
        if (!this.o0000OO0.OyIbF7L6XB()) {
            C0353OooO0Oo OooO0O0 = this.defaultInstance.OooO0O0();
            C0353OooO0Oo oooO0Oo = this.o0000OO0;
            C1726Ooooo0o HISPj7KHQ7 = C1726Ooooo0o.HISPj7KHQ7();
            HISPj7KHQ7.getClass();
            HISPj7KHQ7.Wja3o2vx62(OooO0O0.getClass()).mergeFrom(OooO0O0, oooO0Oo);
            this.o0000OO0 = OooO0O0;
        }
    }
}
