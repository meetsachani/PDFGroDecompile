package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1670BsUTWEAMAI;
import oOOO0O0O.o000oOoo.C1683OooOO0O;
import oOOO0O0O.o000oOoo.C1688OooOOOo;
import oOOO0O0O.o000oOoo.C1689OooOOo;
import oOOO0O0O.o000oOoo.C1690OooOOo0;
import oOOO0O0O.o000oOoo.C1692OooOo;
import oOOO0O0O.o000oOoo.C1729OooooOo;
import oOOO0O0O.o000oOoo.C1731Oooooo0;
import oOOO0O0O.o000oOoo.C1740o000oOoO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: androidx.datastore.preferences.protobuf.OooO0oO  reason: case insensitive filesystem */
public final class C0355OooO0oO implements C1731Oooooo0 {
    private final C1740o000oOoO defaultInstance;
    private final C1690OooOOo0 extensionSchema;
    private final boolean hasExtensions = false;
    private final OooOOO0 unknownFieldSchema;

    public C0355OooO0oO(OooOOO0 oooOOO0, C1690OooOOo0 oooOOo0, C1740o000oOoO o000oooo) {
        this.unknownFieldSchema = oooOOO0;
        oooOOo0.getClass();
        this.extensionSchema = oooOOo0;
        this.defaultInstance = o000oooo;
    }

    public final void HISPj7KHQ7(Object obj, C1683OooOO0O oooOO0O) {
        ((C1689OooOOo) this.extensionSchema).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final void Wja3o2vx62(Object obj, C1729OooooOo oooooOo, C1688OooOOOo oooOOOo) {
        OooOOO0 oooOOO0 = this.unknownFieldSchema;
        C1690OooOOo0 oooOOo0 = this.extensionSchema;
        oooOOO0.HISPj7KHQ7(obj);
        ((C1689OooOOo) oooOOo0).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final boolean equals(Object obj, Object obj2) {
        ((OooOOOO) this.unknownFieldSchema).getClass();
        OooOOO oooOOO = ((C0353OooO0Oo) obj).unknownFields;
        ((OooOOOO) this.unknownFieldSchema).getClass();
        if (!oooOOO.equals(((C0353OooO0Oo) obj2).unknownFields)) {
            return false;
        }
        if (!this.hasExtensions) {
            return true;
        }
        ((C1689OooOOo) this.extensionSchema).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final void eyd3OXAZgV(Object obj, byte[] bArr, int i, int i2, C1670BsUTWEAMAI bsUTWEAMAI) {
        C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) obj;
        if (oooO0Oo.unknownFields == OooOOO.Wja3o2vx62()) {
            oooO0Oo.unknownFields = OooOOO.SJowARcXwM();
        }
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final int getSerializedSize(Object obj) {
        ((OooOOOO) this.unknownFieldSchema).getClass();
        int DxDJysLV5r = ((C0353OooO0Oo) obj).unknownFields.DxDJysLV5r();
        if (!this.hasExtensions) {
            return DxDJysLV5r;
        }
        ((C1689OooOOo) this.extensionSchema).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final int hashCode(Object obj) {
        ((OooOOOO) this.unknownFieldSchema).getClass();
        int hashCode = ((C0353OooO0Oo) obj).unknownFields.hashCode();
        if (!this.hasExtensions) {
            return hashCode;
        }
        ((C1689OooOOo) this.extensionSchema).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final boolean isInitialized(Object obj) {
        ((C1689OooOOo) this.extensionSchema).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final void makeImmutable(Object obj) {
        this.unknownFieldSchema.Wja3o2vx62(obj);
        ((C1689OooOOo) this.extensionSchema).getClass();
        C2371HISPj7KHQ7.OooOo00(obj);
        throw null;
    }

    public final void mergeFrom(Object obj, Object obj2) {
        C0357OooOO0o.OooOOo(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            ((C1689OooOOo) this.extensionSchema).getClass();
            C2371HISPj7KHQ7.OooOo00(obj2);
            throw null;
        }
    }

    public final C0353OooO0Oo newInstance() {
        C1740o000oOoO o000oooo = this.defaultInstance;
        if (o000oooo instanceof C0353OooO0Oo) {
            return ((C0353OooO0Oo) o000oooo).OooO0O0();
        }
        C0353OooO0Oo oooO0Oo = (C0353OooO0Oo) o000oooo;
        oooO0Oo.getClass();
        return ((C1692OooOo) oooO0Oo.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER)).Wja3o2vx62();
    }
}
