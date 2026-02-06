package oOOO0O0O.o0000oOo;

import com.grow.pdfpro.photopick.internal.entity.Album;

/* renamed from: oOOO0O0O.o0000oOo.OooO0oO  reason: case insensitive filesystem */
public final class C1344OooO0oO {
    /* access modifiers changed from: private */
    public static final int All = 1;
    /* access modifiers changed from: private */
    public static final int None = 0;
    /* access modifiers changed from: private */
    public static final int Style = 3;
    /* access modifiers changed from: private */
    public static final int Weight = 2;
    private final int value;

    public /* synthetic */ C1344OooO0oO(int i) {
        this.value = i;
    }

    public static final boolean BsUTWEAMAI(int i, int i2) {
        return i == i2;
    }

    public static String R7N8DF4OVS(int i) {
        return BsUTWEAMAI(i, None) ? "None" : BsUTWEAMAI(i, All) ? Album.ALBUM_NAME_ALL : BsUTWEAMAI(i, Weight) ? "Weight" : BsUTWEAMAI(i, Style) ? "Style" : "Invalid";
    }

    public final /* synthetic */ int cWbN6pumKk() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1344OooO0oO) && this.value == ((C1344OooO0oO) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return R7N8DF4OVS(this.value);
    }
}
