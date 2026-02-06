package oOOO0O0O.o0ooOoO;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.HISPj7KHQ7;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.Wja3o2vx62;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0ooOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3477DxDJysLV5r extends HISPj7KHQ7 {
    private final Object[] root;
    private final int rootShift;
    private final int size;
    private final Object[] tail;

    public C3477DxDJysLV5r(Object[] objArr, int i, Object[] objArr2, int i2) {
        this.root = objArr;
        this.tail = objArr2;
        this.size = i;
        this.rootShift = i2;
        if (size() > 32) {
            size();
            size();
            int length = objArr2.length;
            return;
        }
        SJowARcXwM.Oooo00O("Trie-based persistent vector should have at least 33 elements, got " + size());
        throw null;
    }

    public static Object[] BsUTWEAMAI(Object[] objArr, int i, int i2, Object obj, C3482eyd3OXAZgV eyd3oxazgv) {
        Object[] objArr2;
        int OooOOOO = DxDJysLV5r.OooOOOO(i2, i);
        if (i == 0) {
            if (OooOOOO == 0) {
                objArr2 = new Object[32];
            } else {
                objArr2 = Arrays.copyOf(objArr, 32);
                C8255OooO0o0.OooOO0o(objArr2, "copyOf(this, newSize)");
            }
            C8179OooO0oO.Oooooo0(objArr, OooOOOO + 1, objArr2, OooOOOO, 31);
            eyd3oxazgv.Wja3o2vx62(objArr[31]);
            objArr2[OooOOOO] = obj;
            return objArr2;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        int i3 = i - 5;
        Object[] objArr3 = objArr[OooOOOO];
        C8255OooO0o0.OooOO0O(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf[OooOOOO] = BsUTWEAMAI(objArr3, i3, i2, obj, eyd3oxazgv);
        while (true) {
            OooOOOO++;
            if (OooOOOO >= 32 || copyOf[OooOOOO] == null) {
                return copyOf;
            }
            Object[] objArr4 = objArr[OooOOOO];
            C8255OooO0o0.OooOO0O(objArr4, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf[OooOOOO] = BsUTWEAMAI(objArr4, i3, 0, eyd3oxazgv.HISPj7KHQ7(), eyd3oxazgv);
        }
        return copyOf;
    }

    public static Object[] OooO0o0(int i, int i2, Object obj, Object[] objArr) {
        int OooOOOO = DxDJysLV5r.OooOOOO(i2, i);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        if (i == 0) {
            copyOf[OooOOOO] = obj;
        } else {
            Object obj2 = copyOf[OooOOOO];
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf[OooOOOO] = OooO0o0(i - 5, i2, obj, (Object[]) obj2);
        }
        return copyOf;
    }

    public static Object[] cWbN6pumKk(Object[] objArr, int i, int i2, C3482eyd3OXAZgV eyd3oxazgv) {
        Object[] objArr2;
        int OooOOOO = DxDJysLV5r.OooOOOO(i2, i);
        if (i == 5) {
            eyd3oxazgv.Wja3o2vx62(objArr[OooOOOO]);
            objArr2 = null;
        } else {
            Object[] objArr3 = objArr[OooOOOO];
            C8255OooO0o0.OooOO0O(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr2 = cWbN6pumKk(objArr3, i - 5, i2, eyd3oxazgv);
        }
        if (objArr2 == null && OooOOOO == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        copyOf[OooOOOO] = objArr2;
        return copyOf;
    }

    /* renamed from: DxDJysLV5r */
    public final Wja3o2vx62 eyd3OXAZgV() {
        return new Wja3o2vx62(this, this.root, this.tail, this.rootShift);
    }

    public final Object[] OooO00o(Object[] objArr, Object[] objArr2, int i) {
        Object[] objArr3;
        int OooOOOO = DxDJysLV5r.OooOOOO(size() - 1, i);
        if (objArr != null) {
            objArr3 = Arrays.copyOf(objArr, 32);
            C8255OooO0o0.OooOO0o(objArr3, "copyOf(this, newSize)");
        } else {
            objArr3 = new Object[32];
        }
        if (i == 5) {
            objArr3[OooOOOO] = objArr2;
        } else {
            objArr3[OooOOOO] = OooO00o((Object[]) objArr3[OooOOOO], objArr2, i - 5);
        }
        return objArr3;
    }

    public final Object[] OooO0O0(Object[] objArr, int i, int i2, C3482eyd3OXAZgV eyd3oxazgv) {
        Object[] objArr2;
        int OooOOOO = DxDJysLV5r.OooOOOO(i2, i);
        int i3 = 31;
        if (i == 0) {
            if (OooOOOO == 0) {
                objArr2 = new Object[32];
            } else {
                objArr2 = Arrays.copyOf(objArr, 32);
                C8255OooO0o0.OooOO0o(objArr2, "copyOf(this, newSize)");
            }
            C8179OooO0oO.Oooooo0(objArr, OooOOOO, objArr2, OooOOOO + 1, 32);
            objArr2[31] = eyd3oxazgv.HISPj7KHQ7();
            eyd3oxazgv.Wja3o2vx62(objArr[OooOOOO]);
            return objArr2;
        }
        if (objArr[31] == null) {
            i3 = DxDJysLV5r.OooOOOO(OooO0Oo() - 1, i);
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        int i4 = i - 5;
        int i5 = OooOOOO + 1;
        if (i5 <= i3) {
            while (true) {
                Object obj = copyOf[i3];
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                copyOf[i3] = OooO0O0((Object[]) obj, i4, 0, eyd3oxazgv);
                if (i3 == i5) {
                    break;
                }
                i3--;
            }
        }
        Object obj2 = copyOf[OooOOOO];
        C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf[OooOOOO] = OooO0O0((Object[]) obj2, i4, i2, eyd3oxazgv);
        return copyOf;
    }

    public final HISPj7KHQ7 OooO0OO(Object[] objArr, int i, int i2, int i3) {
        C3477DxDJysLV5r dxDJysLV5r;
        int size2 = size() - i;
        if (size2 != 1) {
            Object[] copyOf = Arrays.copyOf(this.tail, 32);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            int i4 = size2 - 1;
            if (i3 < i4) {
                C8179OooO0oO.Oooooo0(this.tail, i3, copyOf, i3 + 1, size2);
            }
            copyOf[i4] = null;
            return new C3477DxDJysLV5r(objArr, (i + size2) - 1, copyOf, i2);
        } else if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                C8255OooO0o0.OooOO0o(objArr, "copyOf(this, newSize)");
            }
            return new SJowARcXwM(objArr);
        } else {
            C3482eyd3OXAZgV eyd3oxazgv = new C3482eyd3OXAZgV((Object) null);
            Object[] cWbN6pumKk = cWbN6pumKk(objArr, i2, i - 1, eyd3oxazgv);
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            Object HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
            C8255OooO0o0.OooOO0O(HISPj7KHQ7, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            Object[] objArr2 = (Object[]) HISPj7KHQ7;
            if (cWbN6pumKk[1] == null) {
                Object obj = cWbN6pumKk[0];
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                dxDJysLV5r = new C3477DxDJysLV5r((Object[]) obj, i, objArr2, i2 - 5);
            } else {
                dxDJysLV5r = new C3477DxDJysLV5r(cWbN6pumKk, i, objArr2, i2);
            }
            return dxDJysLV5r;
        }
    }

    public final int OooO0Oo() {
        return (size() - 1) & -32;
    }

    public final oOOO0O0O.o0ooOOo.DxDJysLV5r Oooo0o(Function1 function1) {
        Wja3o2vx62 DxDJysLV5r = eyd3OXAZgV();
        DxDJysLV5r.OooOo0(function1);
        return DxDJysLV5r.HISPj7KHQ7();
    }

    public final oOOO0O0O.o0ooOOo.DxDJysLV5r OyIbF7L6XB(int i) {
        C8255OooO0o0.OooO0oo(i, size());
        int OooO0Oo = OooO0Oo();
        return i >= OooO0Oo ? OooO0OO(this.root, OooO0Oo, this.rootShift, i - OooO0Oo) : OooO0OO(OooO0O0(this.root, this.rootShift, i, new C3482eyd3OXAZgV(this.tail[0])), OooO0Oo, this.rootShift, 0);
    }

    public final C3477DxDJysLV5r R7N8DF4OVS(Object obj, Object[] objArr, int i) {
        int size2 = size() - OooO0Oo();
        Object[] copyOf = Arrays.copyOf(this.tail, 32);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        if (size2 < 32) {
            C8179OooO0oO.Oooooo0(this.tail, i + 1, copyOf, i, size2);
            copyOf[i] = obj;
            return new C3477DxDJysLV5r(objArr, size() + 1, copyOf, this.rootShift);
        }
        Object[] objArr2 = this.tail;
        Object obj2 = objArr2[31];
        C8179OooO0oO.Oooooo0(objArr2, i + 1, copyOf, i, size2 - 1);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return SJowARcXwM(objArr, copyOf, objArr3);
    }

    public final C3477DxDJysLV5r SJowARcXwM(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size2 = size() >> 5;
        int i = this.rootShift;
        if (size2 <= (1 << i)) {
            return new C3477DxDJysLV5r(OooO00o(objArr, objArr2, i), size() + 1, objArr3, this.rootShift);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i2 = i + 5;
        return new C3477DxDJysLV5r(OooO00o(objArr4, objArr2, i2), size() + 1, objArr3, i2);
    }

    public final oOOO0O0O.o0ooOOo.DxDJysLV5r add(Object obj) {
        int size2 = size() - OooO0Oo();
        if (size2 < 32) {
            Object[] copyOf = Arrays.copyOf(this.tail, 32);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            copyOf[size2] = obj;
            return new C3477DxDJysLV5r(this.root, size() + 1, copyOf, this.rootShift);
        }
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        return SJowARcXwM(this.root, this.tail, objArr);
    }

    public final Object get(int i) {
        Object[] objArr;
        C8255OooO0o0.OooO0oo(i, size());
        if (OooO0Oo() <= i) {
            objArr = this.tail;
        } else {
            objArr = this.root;
            for (int i2 = this.rootShift; i2 > 0; i2 -= 5) {
                Object obj = objArr[DxDJysLV5r.OooOOOO(i, i2)];
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i & 31];
    }

    public final int getSize() {
        return this.size;
    }

    public final ListIterator listIterator(int i) {
        C8255OooO0o0.OooOOOO(i, size());
        return new C3476BsUTWEAMAI(this.root, i, this.tail, size(), (this.rootShift / 5) + 1);
    }

    public final oOOO0O0O.o0ooOOo.DxDJysLV5r set(int i, Object obj) {
        C8255OooO0o0.OooO0oo(i, size());
        if (OooO0Oo() <= i) {
            Object[] copyOf = Arrays.copyOf(this.tail, 32);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            copyOf[i & 31] = obj;
            return new C3477DxDJysLV5r(this.root, size(), copyOf, this.rootShift);
        }
        return new C3477DxDJysLV5r(OooO0o0(this.rootShift, i, obj, this.root), size(), this.tail, this.rootShift);
    }

    public final oOOO0O0O.o0ooOOo.DxDJysLV5r add(int i, Object obj) {
        C8255OooO0o0.OooOOOO(i, size());
        if (i == size()) {
            return add(obj);
        }
        int OooO0Oo = OooO0Oo();
        if (i >= OooO0Oo) {
            return R7N8DF4OVS(obj, this.root, i - OooO0Oo);
        }
        C3482eyd3OXAZgV eyd3oxazgv = new C3482eyd3OXAZgV((Object) null);
        return R7N8DF4OVS(eyd3oxazgv.HISPj7KHQ7(), BsUTWEAMAI(this.root, this.rootShift, i, obj, eyd3oxazgv), 0);
    }
}
