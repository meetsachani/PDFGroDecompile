package oOOO0O0O.oOo0000O;

import com.ironsource.d9;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7606OooooOo;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.o000Oooo  reason: case insensitive filesystem */
public final class C9687o000Oooo extends C7606OooooOo {
    private final C7611OyIbF7L6XB callOptions;
    private final o0OO00O headers;
    private final o000OOo method;

    public C9687o000Oooo(o000OOo o000ooo, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB) {
        C5505OooOOO0.OoooO0O(o000ooo, "method");
        this.method = o000ooo;
        C5505OooOOO0.OoooO0O(o0oo00o, "headers");
        this.headers = o0oo00o;
        C5505OooOOO0.OoooO0O(oyIbF7L6XB, "callOptions");
        this.callOptions = oyIbF7L6XB;
    }

    public final C7611OyIbF7L6XB HISPj7KHQ7() {
        return this.callOptions;
    }

    public final o0OO00O Wja3o2vx62() {
        return this.headers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9687o000Oooo.class != obj.getClass()) {
            return false;
        }
        C9687o000Oooo o000oooo = (C9687o000Oooo) obj;
        return C4651Wja3o2vx62.OooOo00(this.callOptions, o000oooo.callOptions) && C4651Wja3o2vx62.OooOo00(this.headers, o000oooo.headers) && C4651Wja3o2vx62.OooOo00(this.method, o000oooo.method);
    }

    public final o000OOo eyd3OXAZgV() {
        return this.method;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.callOptions, this.headers, this.method});
    }

    public final String toString() {
        return "[method=" + this.method + " headers=" + this.headers + " callOptions=" + this.callOptions + d9.i.e;
    }
}
