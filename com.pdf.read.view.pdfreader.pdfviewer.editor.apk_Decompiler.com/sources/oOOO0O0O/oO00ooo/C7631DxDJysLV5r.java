package oOOO0O0O.oO00ooo;

/* renamed from: oOOO0O0O.oO00ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7631DxDJysLV5r {
    private final String[] namesAndValues;

    public C7631DxDJysLV5r(C7642eyd3OXAZgV eyd3oxazgv) {
        this.namesAndValues = (String[]) eyd3oxazgv.namesAndValues.toArray(new String[eyd3oxazgv.namesAndValues.size()]);
    }

    public final String HISPj7KHQ7(int i) {
        int i2 = i * 2;
        if (i2 < 0) {
            return null;
        }
        String[] strArr = this.namesAndValues;
        if (i2 >= strArr.length) {
            return null;
        }
        return strArr[i2];
    }

    public final int Wja3o2vx62() {
        return this.namesAndValues.length / 2;
    }

    public final String eyd3OXAZgV(int i) {
        int i2 = (i * 2) + 1;
        if (i2 < 0) {
            return null;
        }
        String[] strArr = this.namesAndValues;
        if (i2 >= strArr.length) {
            return null;
        }
        return strArr[i2];
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int Wja3o2vx62 = Wja3o2vx62();
        for (int i = 0; i < Wja3o2vx62; i++) {
            sb.append(HISPj7KHQ7(i));
            sb.append(": ");
            sb.append(eyd3OXAZgV(i));
            sb.append("\n");
        }
        return sb.toString();
    }
}
