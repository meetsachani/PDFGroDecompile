package oOOO0O0O.o0O0oO0O;

import com.dropbox.core.e.e.f$b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO0O.OooO0O0  reason: case insensitive filesystem */
public final class C3921OooO0O0 {
    public static final C3921OooO0O0 HISPj7KHQ7;

    /* renamed from: b  reason: collision with root package name */
    private f$b f4126b;
    /* access modifiers changed from: private */
    public List<String> c;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO0O.OooO0O0] */
    static {
        f$b f_b = f$b.OTHER;
        ? obj = new Object();
        obj.f4126b = f_b;
        HISPj7KHQ7 = obj;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0oO0O.OooO0O0] */
    public static C3921OooO0O0 eyd3OXAZgV(List list) {
        if (list == null) {
            throw new IllegalArgumentException("Value is null");
        } else if (list.size() >= 1) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str == null) {
                    throw new IllegalArgumentException("An item in list is null");
                } else if (str.length() < 1) {
                    throw new IllegalArgumentException("Stringan item in list is shorter than 1");
                } else if (!Pattern.matches("(/|ptid:).*", str)) {
                    throw new IllegalArgumentException("Stringan item in list does not match pattern");
                }
            }
            f$b f_b = f$b.FILTER_SOME;
            ? obj = new Object();
            obj.f4126b = f_b;
            obj.c = list;
            return obj;
        } else {
            throw new IllegalArgumentException("List has fewer than 1 items");
        }
    }

    public final f$b HISPj7KHQ7() {
        return this.f4126b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3921OooO0O0)) {
            return false;
        }
        C3921OooO0O0 oooO0O0 = (C3921OooO0O0) obj;
        f$b f_b = this.f4126b;
        if (f_b != oooO0O0.f4126b) {
            return false;
        }
        int i = C3920OooO00o.HISPj7KHQ7[f_b.ordinal()];
        if (i != 1) {
            return i == 2;
        }
        List<String> list = this.c;
        List<String> list2 = oooO0O0.c;
        return list == list2 || list.equals(list2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4126b, this.c});
    }

    public final String toString() {
        return C3927eyd3OXAZgV.DxDJysLV5r.eyd3OXAZgV(this, false);
    }
}
