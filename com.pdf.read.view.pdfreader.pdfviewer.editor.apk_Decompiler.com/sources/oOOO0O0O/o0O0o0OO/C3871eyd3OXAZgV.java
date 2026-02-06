package oOOO0O0O.o0O0o0oo;

import com.dropbox.core.e.a.a$b;
import com.dropbox.core.e.a.c;
import com.dropbox.core.e.a.d;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0o0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3871eyd3OXAZgV {
    public static final C3871eyd3OXAZgV HISPj7KHQ7;

    /* renamed from: b  reason: collision with root package name */
    private a$b f4121b;
    /* access modifiers changed from: private */
    public c c;
    /* access modifiers changed from: private */
    public d d;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0o0oo.eyd3OXAZgV] */
    static {
        a$b a_b = a$b.OTHER;
        ? obj = new Object();
        obj.f4121b = a_b;
        HISPj7KHQ7 = obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0o0oo.eyd3OXAZgV] */
    public static C3871eyd3OXAZgV DxDJysLV5r(d dVar) {
        if (dVar != null) {
            a$b a_b = a$b.PAPER_ACCESS_DENIED;
            ? obj = new Object();
            obj.f4121b = a_b;
            obj.d = dVar;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0o0oo.eyd3OXAZgV] */
    public static C3871eyd3OXAZgV eyd3OXAZgV(c cVar) {
        if (cVar != null) {
            a$b a_b = a$b.INVALID_ACCOUNT_TYPE;
            ? obj = new Object();
            obj.f4121b = a_b;
            obj.c = cVar;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final a$b HISPj7KHQ7() {
        return this.f4121b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3871eyd3OXAZgV)) {
            return false;
        }
        C3871eyd3OXAZgV eyd3oxazgv = (C3871eyd3OXAZgV) obj;
        a$b a_b = this.f4121b;
        if (a_b != eyd3oxazgv.f4121b) {
            return false;
        }
        int i = C3867HISPj7KHQ7.HISPj7KHQ7[a_b.ordinal()];
        if (i == 1) {
            c cVar = this.c;
            c cVar2 = eyd3oxazgv.c;
            return cVar == cVar2 || cVar.equals(cVar2);
        } else if (i != 2) {
            return i == 3;
        } else {
            d dVar = this.d;
            d dVar2 = eyd3oxazgv.d;
            return dVar == dVar2 || dVar.equals(dVar2);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4121b, this.c, this.d});
    }

    public final String toString() {
        return C3869Wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(this, false);
    }
}
