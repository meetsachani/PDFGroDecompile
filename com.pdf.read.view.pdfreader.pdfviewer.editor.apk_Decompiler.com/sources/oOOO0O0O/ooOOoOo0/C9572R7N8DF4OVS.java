package oOOO0O0O.oOOoOOO0;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOoOOO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9572R7N8DF4OVS extends C9561OooO0OO {
    private BigDecimal value;
    private String valueAsString;

    public C9572R7N8DF4OVS(float f) {
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f));
        this.value = bigDecimal;
        this.valueAsString = Oooo0o0(bigDecimal.toPlainString());
    }

    public static String Oooo0o0(String str) {
        if (str.indexOf(46) > -1 && !str.endsWith(".0")) {
            while (str.endsWith("0") && !str.endsWith(".0")) {
                str = C0810OooO0o.SJowARcXwM(1, 0, str);
            }
        }
        return str;
    }

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).OooOo0o(this);
        return null;
    }

    public final float OooOOOo() {
        return this.value.floatValue();
    }

    public final int OooOoOO() {
        return this.value.intValue();
    }

    public final long Oooo000() {
        return this.value.longValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        if (java.lang.Math.abs(r1) < 1.1754943508222875E-38d) goto L_0x004b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo00O() {
        /*
            r8 = this;
            java.math.BigDecimal r0 = r8.value
            float r0 = r0.floatValue()
            java.math.BigDecimal r1 = r8.value
            double r1 = r1.doubleValue()
            r3 = -8388608(0xffffffffff800000, float:-Infinity)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r4 = 2139095040(0x7f800000, float:Infinity)
            r5 = 1
            if (r3 == 0) goto L_0x0030
            int r3 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x001a
            goto L_0x0030
        L_0x001a:
            r3 = 0
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x004a
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x004a
            double r1 = java.lang.Math.abs(r1)
            r3 = 4039728865751334912(0x3810000000000000, double:1.1754943508222875E-38)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x004a
            goto L_0x004b
        L_0x0030:
            double r1 = java.lang.Math.abs(r1)
            r6 = 5183643170566569984(0x47efffffe0000000, double:3.4028234663852886E38)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 <= 0) goto L_0x004a
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0043
            r0 = r5
            goto L_0x0044
        L_0x0043:
            r0 = -1
        L_0x0044:
            float r0 = (float) r0
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r0 = r0 * r1
            goto L_0x004b
        L_0x004a:
            r5 = 0
        L_0x004b:
            if (r5 == 0) goto L_0x005e
            double r0 = (double) r0
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            r8.value = r0
            java.lang.String r0 = r0.toPlainString()
            java.lang.String r0 = Oooo0o0(r0)
            r8.valueAsString = r0
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS.Oooo00O():void");
    }

    public final void OoooO00(OutputStream outputStream) {
        outputStream.write(this.valueAsString.getBytes("ISO-8859-1"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9572R7N8DF4OVS) && Float.floatToIntBits(((C9572R7N8DF4OVS) obj).value.floatValue()) == Float.floatToIntBits(this.value.floatValue());
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("COSFloat{"), this.valueAsString, "}");
    }

    public C9572R7N8DF4OVS(String str) {
        try {
            this.valueAsString = str;
            this.value = new BigDecimal(this.valueAsString);
            Oooo00O();
        } catch (NumberFormatException e) {
            if (str.startsWith("--")) {
                this.valueAsString = str.substring(1);
            } else if (str.matches("^0\\.0*\\-\\d+")) {
                this.valueAsString = "-" + this.valueAsString.replaceFirst("\\-", "");
            } else {
                throw new IOException(OooOOO0.OooO00o("Error expected floating point number actual='", str, "'"), e);
            }
            try {
                this.value = new BigDecimal(this.valueAsString);
                Oooo00O();
            } catch (NumberFormatException e2) {
                throw new IOException(OooOOO0.OooO00o("Error expected floating point number actual='", str, "'"), e2);
            }
        }
    }
}
