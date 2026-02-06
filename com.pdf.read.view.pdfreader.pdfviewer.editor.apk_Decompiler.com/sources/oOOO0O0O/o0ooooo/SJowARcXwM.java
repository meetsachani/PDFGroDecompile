package oOOO0O0O.o0ooOoO;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.HISPj7KHQ7;
import java.util.Arrays;
import java.util.Collection;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0ooOOo.DxDJysLV5r;
import oOOO0O0O.o0ooOOo.Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM extends HISPj7KHQ7 implements Wja3o2vx62 {
    /* access modifiers changed from: private */
    public static final SJowARcXwM EMPTY = new SJowARcXwM(new Object[0]);
    private final Object[] buffer;

    public SJowARcXwM(Object[] objArr) {
        this.buffer = objArr;
    }

    public final DxDJysLV5r Oooo0o(Function1 function1) {
        Object[] objArr = this.buffer;
        int size = size();
        int size2 = size();
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Object obj = this.buffer[i];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z) {
                    Object[] objArr2 = this.buffer;
                    objArr = Arrays.copyOf(objArr2, objArr2.length);
                    C8255OooO0o0.OooOO0o(objArr, "copyOf(this, size)");
                    z = true;
                    size = i;
                }
            } else if (z) {
                objArr[size] = obj;
                size++;
            }
        }
        return size == size() ? this : size == 0 ? EMPTY : new SJowARcXwM(C8179OooO0oO.ooOO(objArr, 0, size));
    }

    public final DxDJysLV5r OyIbF7L6XB(int i) {
        C8255OooO0o0.OooO0oo(i, size());
        if (size() == 1) {
            return EMPTY;
        }
        Object[] copyOf = Arrays.copyOf(this.buffer, size() - 1);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
        C8179OooO0oO.Oooooo0(this.buffer, i, copyOf, i + 1, size());
        return new SJowARcXwM(copyOf);
    }

    public final DxDJysLV5r add(Object obj) {
        if (size() < 32) {
            Object[] copyOf = Arrays.copyOf(this.buffer, size() + 1);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            copyOf[size()] = obj;
            return new SJowARcXwM(copyOf);
        }
        Object[] objArr = new Object[32];
        objArr[0] = obj;
        return new C3477DxDJysLV5r(this.buffer, size() + 1, objArr, 0);
    }

    public final DxDJysLV5r addAll(Collection collection) {
        if (collection.size() + size() <= 32) {
            Object[] copyOf = Arrays.copyOf(this.buffer, collection.size() + size());
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            int size = size();
            for (Object obj : collection) {
                copyOf[size] = obj;
                size++;
            }
            return new SJowARcXwM(copyOf);
        }
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.Wja3o2vx62 eyd3OXAZgV = eyd3OXAZgV();
        eyd3OXAZgV.addAll(collection);
        return eyd3OXAZgV.HISPj7KHQ7();
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.Wja3o2vx62 eyd3OXAZgV() {
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.Wja3o2vx62(this, (Object[]) null, this.buffer, 0);
    }

    public final Object get(int i) {
        C8255OooO0o0.OooO0oo(i, size());
        return this.buffer[i];
    }

    public final int getSize() {
        return this.buffer.length;
    }

    public final int indexOf(Object obj) {
        return C8179OooO0oO.o0ooOO0(this.buffer, obj);
    }

    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.buffer;
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i2 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i2 < 0) {
                    return -1;
                }
                length2 = i2;
            }
        }
    }

    public final ListIterator listIterator(int i) {
        C8255OooO0o0.OooOOOO(i, size());
        return new C3480Wja3o2vx62(this.buffer, i, size());
    }

    public final DxDJysLV5r set(int i, Object obj) {
        C8255OooO0o0.OooO0oo(i, size());
        Object[] objArr = this.buffer;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
        copyOf[i] = obj;
        return new SJowARcXwM(copyOf);
    }

    public final DxDJysLV5r add(int i, Object obj) {
        C8255OooO0o0.OooOOOO(i, size());
        if (i == size()) {
            return add(obj);
        }
        if (size() < 32) {
            Object[] objArr = new Object[(size() + 1)];
            C8179OooO0oO.OoooooO(this.buffer, 0, objArr, i, 6);
            C8179OooO0oO.Oooooo0(this.buffer, i + 1, objArr, i, size());
            objArr[i] = obj;
            return new SJowARcXwM(objArr);
        }
        Object[] objArr2 = this.buffer;
        Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
        C8179OooO0oO.Oooooo0(this.buffer, i + 1, copyOf, i, size() - 1);
        copyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = this.buffer[31];
        return new C3477DxDJysLV5r(copyOf, size() + 1, objArr3, 0);
    }
}
