package oOOO0O0O.OoooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.dc;
import java.util.Arrays;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C0795SJowARcXwM implements Cloneable {
    public /* synthetic */ long[] o0000OO;
    public /* synthetic */ boolean o0000OO0;
    public /* synthetic */ Object[] o0000OOO;
    public /* synthetic */ int o0000OOo;

    public C0795SJowARcXwM(int i) {
        if (i == 0) {
            this.o0000OO = C0799HISPj7KHQ7.Wja3o2vx62;
            this.o0000OOO = C0799HISPj7KHQ7.eyd3OXAZgV;
            return;
        }
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.o0000OO = new long[i5];
        this.o0000OOO = new Object[i5];
    }

    public final int BsUTWEAMAI(long j) {
        if (this.o0000OO0) {
            int i = this.o0000OOo;
            long[] jArr = this.o0000OO;
            Object[] objArr = this.o0000OOO;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C0793OyIbF7L6XB.DELETED) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.o0000OO0 = false;
            this.o0000OOo = i2;
        }
        return C0799HISPj7KHQ7.Wja3o2vx62(this.o0000OO, this.o0000OOo, j);
    }

    public final Object DxDJysLV5r(long j) {
        int Wja3o2vx62 = C0799HISPj7KHQ7.Wja3o2vx62(this.o0000OO, this.o0000OOo, j);
        if (Wja3o2vx62 < 0 || this.o0000OOO[Wja3o2vx62] == C0793OyIbF7L6XB.DELETED) {
            return null;
        }
        return this.o0000OOO[Wja3o2vx62];
    }

    public final void HISPj7KHQ7() {
        int i = this.o0000OOo;
        Object[] objArr = this.o0000OOO;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.o0000OOo = 0;
        this.o0000OO0 = false;
    }

    public final Object OooO00o(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.o0000OOo)) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.o0000OO0) {
            long[] jArr = this.o0000OO;
            Object[] objArr = this.o0000OOO;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C0793OyIbF7L6XB.DELETED) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.o0000OO0 = false;
            this.o0000OOo = i3;
        }
        return this.o0000OOO[i];
    }

    public final int OyIbF7L6XB() {
        if (this.o0000OO0) {
            int i = this.o0000OOo;
            long[] jArr = this.o0000OO;
            Object[] objArr = this.o0000OOO;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != C0793OyIbF7L6XB.DELETED) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.o0000OO0 = false;
            this.o0000OOo = i2;
        }
        return this.o0000OOo;
    }

    public final long R7N8DF4OVS(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.o0000OOo)) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.o0000OO0) {
            long[] jArr = this.o0000OO;
            Object[] objArr = this.o0000OOO;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != C0793OyIbF7L6XB.DELETED) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.o0000OO0 = false;
            this.o0000OOo = i3;
        }
        return this.o0000OO[i];
    }

    public final void SJowARcXwM(long j) {
        int Wja3o2vx62 = C0799HISPj7KHQ7.Wja3o2vx62(this.o0000OO, this.o0000OOo, j);
        if (Wja3o2vx62 >= 0 && this.o0000OOO[Wja3o2vx62] != C0793OyIbF7L6XB.DELETED) {
            this.o0000OOO[Wja3o2vx62] = C0793OyIbF7L6XB.DELETED;
            this.o0000OO0 = true;
        }
    }

    /* renamed from: Wja3o2vx62 */
    public final C0795SJowARcXwM clone() {
        Object clone = super.clone();
        C8255OooO0o0.OooOO0O(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C0795SJowARcXwM sJowARcXwM = (C0795SJowARcXwM) clone;
        sJowARcXwM.o0000OO = (long[]) this.o0000OO.clone();
        sJowARcXwM.o0000OOO = (Object[]) this.o0000OOO.clone();
        return sJowARcXwM;
    }

    public final void cWbN6pumKk(long j, Object obj) {
        int Wja3o2vx62 = C0799HISPj7KHQ7.Wja3o2vx62(this.o0000OO, this.o0000OOo, j);
        if (Wja3o2vx62 >= 0) {
            this.o0000OOO[Wja3o2vx62] = obj;
            return;
        }
        int i = ~Wja3o2vx62;
        if (i >= this.o0000OOo || this.o0000OOO[i] != C0793OyIbF7L6XB.DELETED) {
            if (this.o0000OO0) {
                int i2 = this.o0000OOo;
                long[] jArr = this.o0000OO;
                if (i2 >= jArr.length) {
                    Object[] objArr = this.o0000OOO;
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        Object obj2 = objArr[i4];
                        if (obj2 != C0793OyIbF7L6XB.DELETED) {
                            if (i4 != i3) {
                                jArr[i3] = jArr[i4];
                                objArr[i3] = obj2;
                                objArr[i4] = null;
                            }
                            i3++;
                        }
                    }
                    this.o0000OO0 = false;
                    this.o0000OOo = i3;
                    i = ~C0799HISPj7KHQ7.Wja3o2vx62(this.o0000OO, i3, j);
                }
            }
            int i5 = this.o0000OOo;
            if (i5 >= this.o0000OO.length) {
                int i6 = (i5 + 1) * 8;
                int i7 = 4;
                while (true) {
                    if (i7 >= 32) {
                        break;
                    }
                    int i8 = (1 << i7) - 12;
                    if (i6 <= i8) {
                        i6 = i8;
                        break;
                    }
                    i7++;
                }
                int i9 = i6 / 8;
                long[] copyOf = Arrays.copyOf(this.o0000OO, i9);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
                this.o0000OO = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.o0000OOO, i9);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
                this.o0000OOO = copyOf2;
            }
            int i10 = this.o0000OOo - i;
            if (i10 != 0) {
                long[] jArr2 = this.o0000OO;
                int i11 = i + 1;
                C8255OooO0o0.OooOOO0(jArr2, "<this>");
                System.arraycopy(jArr2, i, jArr2, i11, i10);
                Object[] objArr2 = this.o0000OOO;
                C8179OooO0oO.Oooooo0(objArr2, i11, objArr2, i, this.o0000OOo);
            }
            this.o0000OO[i] = j;
            this.o0000OOO[i] = obj;
            this.o0000OOo++;
            return;
        }
        this.o0000OO[i] = j;
        this.o0000OOO[i] = obj;
    }

    public final void eyd3OXAZgV(long j) {
        int Wja3o2vx62 = C0799HISPj7KHQ7.Wja3o2vx62(this.o0000OO, this.o0000OOo, j);
        if (Wja3o2vx62 >= 0 && this.o0000OOO[Wja3o2vx62] != C0793OyIbF7L6XB.DELETED) {
            this.o0000OOO[Wja3o2vx62] = C0793OyIbF7L6XB.DELETED;
            this.o0000OO0 = true;
        }
    }

    public final String toString() {
        if (OyIbF7L6XB() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.o0000OOo * 28);
        sb.append('{');
        int i = this.o0000OOo;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(R7N8DF4OVS(i2));
            sb.append(dc.T);
            Object OooO00o = OooO00o(i2);
            if (OooO00o != sb) {
                sb.append(OooO00o);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public C0795SJowARcXwM() {
        this(10);
    }
}
