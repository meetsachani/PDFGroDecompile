package oOOO0O0O.o0000o0O;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000o0O.OooO0Oo  reason: case insensitive filesystem */
public final class C1299OooO0Oo {
    /* access modifiers changed from: private */
    public static final C1299OooO0Oo Default = new C1299OooO0Oo(true);
    private final boolean includeFontPadding;

    public C1299OooO0Oo(boolean z) {
        this.includeFontPadding = z;
    }

    public final boolean Wja3o2vx62() {
        return this.includeFontPadding;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1299OooO0Oo) && this.includeFontPadding == ((C1299OooO0Oo) obj).includeFontPadding;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.includeFontPadding);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("PlatformParagraphStyle(includeFontPadding="), this.includeFontPadding, ')');
    }
}
