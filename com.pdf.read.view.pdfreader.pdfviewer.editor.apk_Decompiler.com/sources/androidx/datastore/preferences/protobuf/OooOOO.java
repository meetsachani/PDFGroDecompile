package androidx.datastore.preferences.protobuf;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o000oOoo.C1683OooOO0O;

public final class OooOOO {
    private static final OooOOO DEFAULT_INSTANCE = new OooOOO(0, new int[0], new Object[0], false);
    private static final int MIN_CAPACITY = 8;
    private int count;
    private boolean isMutable;
    private int memoizedSerializedSize = -1;
    private Object[] objects;
    private int[] tags;

    public OooOOO(int i, int[] iArr, Object[] objArr, boolean z) {
        this.count = i;
        this.tags = iArr;
        this.objects = objArr;
        this.isMutable = z;
    }

    public static OooOOO SJowARcXwM() {
        return new OooOOO(0, new int[8], new Object[8], true);
    }

    public static OooOOO Wja3o2vx62() {
        return DEFAULT_INSTANCE;
    }

    public static OooOOO cWbN6pumKk(OooOOO oooOOO, OooOOO oooOOO2) {
        int i = oooOOO.count + oooOOO2.count;
        int[] copyOf = Arrays.copyOf(oooOOO.tags, i);
        System.arraycopy(oooOOO2.tags, 0, copyOf, oooOOO.count, oooOOO2.count);
        Object[] copyOf2 = Arrays.copyOf(oooOOO.objects, i);
        System.arraycopy(oooOOO2.objects, 0, copyOf2, oooOOO.count, oooOOO2.count);
        return new OooOOO(i, copyOf, copyOf2, true);
    }

    public final void BsUTWEAMAI() {
        if (this.isMutable) {
            this.isMutable = false;
        }
    }

    public final int DxDJysLV5r() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            i2 += OooO0O0.BsUTWEAMAI(3, (ByteString) this.objects[i3]) + OooO0O0.OooOOOO(2, this.tags[i3] >>> 3) + (OooO0O0.OooOOO(1) * 2);
        }
        this.memoizedSerializedSize = i2;
        return i2;
    }

    public final void HISPj7KHQ7(int i) {
        int[] iArr = this.tags;
        if (i > iArr.length) {
            int i2 = this.count;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.tags = Arrays.copyOf(iArr, i);
            this.objects = Arrays.copyOf(this.objects, i);
        }
    }

    public final void OooO00o(int i, Object obj) {
        if (this.isMutable) {
            HISPj7KHQ7(this.count + 1);
            int[] iArr = this.tags;
            int i2 = this.count;
            iArr[i2] = i;
            this.objects[i2] = obj;
            this.count = i2 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void OooO0O0(C1683OooOO0O oooOO0O) {
        if (this.count != 0) {
            oooOO0O.getClass();
            Writer$FieldOrder writer$FieldOrder = Writer$FieldOrder.ASCENDING;
            for (int i = 0; i < this.count; i++) {
                int i2 = this.tags[i];
                Object obj = this.objects[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    oooOO0O.OooOO0(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    oooOO0O.OooO0OO(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    oooOO0O.eyd3OXAZgV(i3, (ByteString) obj);
                } else if (i4 == 3) {
                    Writer$FieldOrder writer$FieldOrder2 = Writer$FieldOrder.ASCENDING;
                    oooOO0O.OooOo0O(i3);
                    ((OooOOO) obj).OooO0O0(oooOO0O);
                    oooOO0O.cWbN6pumKk(i3);
                } else if (i4 == 5) {
                    oooOO0O.OooO00o(i3, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
                }
            }
        }
    }

    public final void OyIbF7L6XB(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.count; i2++) {
            C0354OooO0o0.Wja3o2vx62(sb, i, String.valueOf(this.tags[i2] >>> 3), this.objects[i2]);
        }
    }

    public final void R7N8DF4OVS(OooOOO oooOOO) {
        if (!oooOOO.equals(DEFAULT_INSTANCE)) {
            if (this.isMutable) {
                int i = this.count + oooOOO.count;
                HISPj7KHQ7(i);
                System.arraycopy(oooOOO.tags, 0, this.tags, this.count, oooOOO.count);
                System.arraycopy(oooOOO.objects, 0, this.objects, this.count, oooOOO.count);
                this.count = i;
                return;
            }
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof OooOOO)) {
            return false;
        }
        OooOOO oooOOO = (OooOOO) obj;
        int i = this.count;
        if (i == oooOOO.count) {
            int[] iArr = this.tags;
            int[] iArr2 = oooOOO.tags;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.objects;
                    Object[] objArr2 = oooOOO.objects;
                    int i3 = this.count;
                    int i4 = 0;
                    while (i4 < i3) {
                        if (objArr[i4].equals(objArr2[i4])) {
                            i4++;
                        }
                    }
                    return true;
                } else if (iArr[i2] != iArr2[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        int OooOOo0;
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            int i4 = this.tags[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                OooOOo0 = OooO0O0.OooOOo0(i5, ((Long) this.objects[i3]).longValue());
            } else if (i6 == 1) {
                ((Long) this.objects[i3]).getClass();
                OooOOo0 = OooO0O0.OooO00o(i5);
            } else if (i6 == 2) {
                OooOOo0 = OooO0O0.BsUTWEAMAI(i5, (ByteString) this.objects[i3]);
            } else if (i6 == 3) {
                i2 = ((OooOOO) this.objects[i3]).eyd3OXAZgV() + (OooO0O0.OooOOO(i5) * 2) + i2;
            } else if (i6 == 5) {
                ((Integer) this.objects[i3]).getClass();
                OooOOo0 = OooO0O0.OyIbF7L6XB(i5);
            } else {
                throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
            }
            i2 = OooOOo0 + i2;
        }
        this.memoizedSerializedSize = i2;
        return i2;
    }

    public final int hashCode() {
        int i = this.count;
        int i2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i) * 31;
        int[] iArr = this.tags;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.objects;
        int i7 = this.count;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
