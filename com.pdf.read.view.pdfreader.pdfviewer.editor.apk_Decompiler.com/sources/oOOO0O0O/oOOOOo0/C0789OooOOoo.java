package oOOO0O0O.OoooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.dc;
import java.util.Arrays;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooOOoo  reason: case insensitive filesystem */
public final class C0789OooOOoo implements Cloneable {
    public /* synthetic */ int[] o0000OO;
    public /* synthetic */ boolean o0000OO0;
    public /* synthetic */ Object[] o0000OOO;
    public /* synthetic */ int o0000OOo;

    public C0789OooOOoo() {
        this(0);
    }

    public final void BsUTWEAMAI(int i, Object obj) {
        int HISPj7KHQ7 = C0799HISPj7KHQ7.HISPj7KHQ7(this.o0000OOo, i, this.o0000OO);
        if (HISPj7KHQ7 >= 0) {
            this.o0000OOO[HISPj7KHQ7] = obj;
            return;
        }
        int i2 = ~HISPj7KHQ7;
        if (i2 >= this.o0000OOo || this.o0000OOO[i2] != C0791OooOo00.DELETED) {
            if (this.o0000OO0 && this.o0000OOo >= this.o0000OO.length) {
                C0791OooOo00.HISPj7KHQ7(this);
                i2 = ~C0799HISPj7KHQ7.HISPj7KHQ7(this.o0000OOo, i, this.o0000OO);
            }
            int i3 = this.o0000OOo;
            if (i3 >= this.o0000OO.length) {
                int i4 = (i3 + 1) * 4;
                int i5 = 4;
                while (true) {
                    if (i5 >= 32) {
                        break;
                    }
                    int i6 = (1 << i5) - 12;
                    if (i4 <= i6) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
                int i7 = i4 / 4;
                int[] copyOf = Arrays.copyOf(this.o0000OO, i7);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
                this.o0000OO = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.o0000OOO, i7);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
                this.o0000OOO = copyOf2;
            }
            int i8 = this.o0000OOo;
            if (i8 - i2 != 0) {
                int[] iArr = this.o0000OO;
                int i9 = i2 + 1;
                C8179OooO0oO.OooooO0(i9, i2, i8, iArr, iArr);
                Object[] objArr = this.o0000OOO;
                C8179OooO0oO.Oooooo0(objArr, i9, objArr, i2, this.o0000OOo);
            }
            this.o0000OO[i2] = i;
            this.o0000OOO[i2] = obj;
            this.o0000OOo++;
            return;
        }
        this.o0000OO[i2] = i;
        this.o0000OOO[i2] = obj;
    }

    public final int DxDJysLV5r(int i) {
        if (this.o0000OO0) {
            C0791OooOo00.HISPj7KHQ7(this);
        }
        return this.o0000OO[i];
    }

    public final void HISPj7KHQ7(int i, Object obj) {
        int i2 = this.o0000OOo;
        if (i2 == 0 || i > this.o0000OO[i2 - 1]) {
            if (this.o0000OO0 && i2 >= this.o0000OO.length) {
                C0791OooOo00.HISPj7KHQ7(this);
            }
            int i3 = this.o0000OOo;
            if (i3 >= this.o0000OO.length) {
                int i4 = (i3 + 1) * 4;
                int i5 = 4;
                while (true) {
                    if (i5 >= 32) {
                        break;
                    }
                    int i6 = (1 << i5) - 12;
                    if (i4 <= i6) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
                int i7 = i4 / 4;
                int[] copyOf = Arrays.copyOf(this.o0000OO, i7);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
                this.o0000OO = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.o0000OOO, i7);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
                this.o0000OOO = copyOf2;
            }
            this.o0000OO[i3] = i;
            this.o0000OOO[i3] = obj;
            this.o0000OOo = i3 + 1;
            return;
        }
        BsUTWEAMAI(i, obj);
    }

    public final void R7N8DF4OVS(int i) {
        if (this.o0000OOO[i] != C0791OooOo00.DELETED) {
            this.o0000OOO[i] = C0791OooOo00.DELETED;
            this.o0000OO0 = true;
        }
    }

    public final Object SJowARcXwM(int i) {
        if (this.o0000OO0) {
            C0791OooOo00.HISPj7KHQ7(this);
        }
        return this.o0000OOO[i];
    }

    public final void Wja3o2vx62() {
        int i = this.o0000OOo;
        Object[] objArr = this.o0000OOO;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.o0000OOo = 0;
        this.o0000OO0 = false;
    }

    public final int cWbN6pumKk() {
        if (this.o0000OO0) {
            C0791OooOo00.HISPj7KHQ7(this);
        }
        return this.o0000OOo;
    }

    /* renamed from: eyd3OXAZgV */
    public final C0789OooOOoo clone() {
        Object clone = super.clone();
        C8255OooO0o0.OooOO0O(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C0789OooOOoo oooOOoo = (C0789OooOOoo) clone;
        oooOOoo.o0000OO = (int[]) this.o0000OO.clone();
        oooOOoo.o0000OOO = (Object[]) this.o0000OOO.clone();
        return oooOOoo;
    }

    public final String toString() {
        if (cWbN6pumKk() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.o0000OOo * 28);
        sb.append('{');
        int i = this.o0000OOo;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(DxDJysLV5r(i2));
            sb.append(dc.T);
            Object SJowARcXwM = SJowARcXwM(i2);
            if (SJowARcXwM != this) {
                sb.append(SJowARcXwM);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "buffer.toString()");
        return sb2;
    }

    public C0789OooOOoo(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.o0000OO = new int[i5];
        this.o0000OOO = new Object[i5];
    }
}
