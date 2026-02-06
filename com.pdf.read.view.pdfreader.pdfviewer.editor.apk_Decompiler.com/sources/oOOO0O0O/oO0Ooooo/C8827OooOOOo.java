package oOOO0O0O.oO0oooOo;

import com.ironsource.d9;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9192HISPj7KHQ7;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.oO0oooOo.OooOOOo  reason: case insensitive filesystem */
public abstract class C8827OooOOOo extends C8825OooOOO0 implements Iterable {
    public static final C8876Wja3o2vx62 o0000OO = new C8876Wja3o2vx62(C8827OooOOOo.class, 17);
    public C8877cWbN6pumKk[] o0000OO0;

    public C8827OooOOOo() {
        this.o0000OO0 = C8875SJowARcXwM.HISPj7KHQ7;
    }

    public static C8827OooOOOo OooOOO(C8833OooOo00 oooOo00, boolean z) {
        return (C8827OooOOOo) o0000OO.OooO0oo(oooOo00, z);
    }

    public static C8827OooOOOo OooOOO0(Object obj) {
        if (obj == null || (obj instanceof C8827OooOOOo)) {
            return (C8827OooOOOo) obj;
        }
        if (obj instanceof C8877cWbN6pumKk) {
            C8825OooOOO0 BsUTWEAMAI = ((C8877cWbN6pumKk) obj).BsUTWEAMAI();
            if (BsUTWEAMAI instanceof C8827OooOOOo) {
                return (C8827OooOOOo) BsUTWEAMAI;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C8827OooOOOo) o0000OO.OooO0Oo((byte[]) obj);
            } catch (IOException e) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("failed to construct sequence from byte[]: ")));
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    public C8825OooOOO0 OooO() {
        return new C8862OoooOoO(this.o0000OO0, 0);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8827OooOOOo)) {
            return false;
        }
        C8827OooOOOo oooOOOo = (C8827OooOOOo) oooOOO0;
        int size = size();
        if (oooOOOo.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            C8825OooOOO0 BsUTWEAMAI = this.o0000OO0[i].BsUTWEAMAI();
            C8825OooOOO0 BsUTWEAMAI2 = oooOOOo.o0000OO0[i].BsUTWEAMAI();
            if (BsUTWEAMAI != BsUTWEAMAI2 && !BsUTWEAMAI.OooO00o(BsUTWEAMAI2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean OooO0OO() {
        return true;
    }

    public C8825OooOOO0 OooOO0() {
        return new o00O0O(this.o0000OO0);
    }

    public final C8878eyd3OXAZgV[] OooOO0O() {
        int size = size();
        C8878eyd3OXAZgV[] eyd3oxazgvArr = new C8878eyd3OXAZgV[size];
        for (int i = 0; i < size; i++) {
            eyd3oxazgvArr[i] = C8878eyd3OXAZgV.OooOOO0(this.o0000OO0[i]);
        }
        return eyd3oxazgvArr;
    }

    public final C8821OooOO0[] OooOO0o() {
        int size = size();
        C8821OooOO0[] oooOO0Arr = new C8821OooOO0[size];
        for (int i = 0; i < size; i++) {
            oooOO0Arr[i] = C8821OooOO0.OooOO0O(this.o0000OO0[i]);
        }
        return oooOO0Arr;
    }

    public C8877cWbN6pumKk OooOOOO(int i) {
        return this.o0000OO0[i];
    }

    public Enumeration OooOOOo() {
        return new C8826OooOOOO(this);
    }

    public abstract C8852Oooo0oO OooOOo();

    public abstract C8878eyd3OXAZgV OooOOo0();

    public abstract C8829OooOOo0 OooOo0();

    public abstract C8821OooOO0 OooOo00();

    public int hashCode() {
        int length = this.o0000OO0.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ this.o0000OO0[length].BsUTWEAMAI().hashCode();
        }
    }

    public Iterator iterator() {
        return new C9192HISPj7KHQ7(this.o0000OO0);
    }

    public int size() {
        return this.o0000OO0.length;
    }

    public final String toString() {
        int size = size();
        if (size == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer(d9.i.d);
        int i = 0;
        while (true) {
            stringBuffer.append(this.o0000OO0[i]);
            i++;
            if (i >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public C8827OooOOOo(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk != null) {
            this.o0000OO0 = new C8877cWbN6pumKk[]{cwbn6pumkk};
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public C8827OooOOOo(C8875SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM != null) {
            this.o0000OO0 = sJowARcXwM.BsUTWEAMAI();
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public C8827OooOOOo(C8877cWbN6pumKk[] cwbn6pumkkArr) {
        this.o0000OO0 = cwbn6pumkkArr;
    }
}
