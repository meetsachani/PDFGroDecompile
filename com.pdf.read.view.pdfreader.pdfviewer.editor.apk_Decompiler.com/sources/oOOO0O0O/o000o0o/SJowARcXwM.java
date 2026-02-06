package oOOO0O0O.o000O0o;

import java.util.ArrayList;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM {
    /* access modifiers changed from: private */
    public static final SJowARcXwM LineThrough = new SJowARcXwM(2);
    /* access modifiers changed from: private */
    public static final SJowARcXwM None = new SJowARcXwM(0);
    /* access modifiers changed from: private */
    public static final SJowARcXwM Underline = new SJowARcXwM(1);
    private final int mask;

    public SJowARcXwM(int i) {
        this.mask = i;
    }

    public final int BsUTWEAMAI() {
        return this.mask;
    }

    public final boolean DxDJysLV5r(SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "other");
        int i = this.mask;
        return (sJowARcXwM.mask | i) == i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SJowARcXwM) && this.mask == ((SJowARcXwM) obj).mask;
    }

    public final int hashCode() {
        return this.mask;
    }

    public final String toString() {
        if (this.mask == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.mask & Underline.mask) != 0) {
            arrayList.add(C8024DxDJysLV5r.o000OOO);
        }
        if ((this.mask & LineThrough.mask) != 0) {
            arrayList.add(C8024DxDJysLV5r.o000OOoO);
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        StringBuilder sb = new StringBuilder("TextDecoration[");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append(", ");
            }
            if (obj == null ? true : obj instanceof CharSequence) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append(String.valueOf(obj));
            }
        }
        sb2.append("");
        String sb3 = sb2.toString();
        C8255OooO0o0.OooOO0o(sb3, "fastJoinTo(StringBuilder…form)\n        .toString()");
        sb.append(sb3);
        sb.append(']');
        return sb.toString();
    }
}
