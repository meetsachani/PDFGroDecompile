package oOOO0O0O.oOooo0o;

import android.net.Uri;
import android.os.Bundle;
import com.itextpdf.text.pdf.PdfBoolean;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOooo0o.OooOOOo  reason: case insensitive filesystem */
public final class C3501OooOOOo extends C3507OooOo0O {
    public final /* synthetic */ int OooO0oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3501OooOOOo(boolean z, int i) {
        super(z);
        this.OooO0oo = i;
    }

    public final Object BsUTWEAMAI(String str) {
        boolean z;
        int i;
        String str2;
        long j;
        int i2;
        switch (this.OooO0oo) {
            case 0:
                C8255OooO0o0.OooOOO0(str, "value");
                if (str.equals("true")) {
                    z = true;
                } else if (str.equals(PdfBoolean.FALSE)) {
                    z = false;
                } else {
                    throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                }
                return Boolean.valueOf(z);
            case 1:
                C8255OooO0o0.OooOOO0(str, "value");
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                C8255OooO0o0.OooOOO0(str, "value");
                if (C8337OooOOo0.o0ooOOo(str, "0x", false)) {
                    String substring = str.substring(2);
                    C8255OooO0o0.OooOO0o(substring, "substring(...)");
                    C8253OooO0Oo.OooOO0o(16);
                    i = Integer.parseInt(substring, 16);
                } else {
                    i = Integer.parseInt(str);
                }
                return Integer.valueOf(i);
            case 3:
                C8255OooO0o0.OooOOO0(str, "value");
                if (C8337OooOOo0.o00O0O(str, C8026OyIbF7L6XB.OooOO0o, false)) {
                    str2 = str.substring(0, str.length() - 1);
                    C8255OooO0o0.OooOO0o(str2, "substring(...)");
                } else {
                    str2 = str;
                }
                if (C8337OooOOo0.o0ooOOo(str, "0x", false)) {
                    String substring2 = str2.substring(2);
                    C8255OooO0o0.OooOO0o(substring2, "substring(...)");
                    C8253OooO0Oo.OooOO0o(16);
                    j = Long.parseLong(substring2, 16);
                } else {
                    j = Long.parseLong(str2);
                }
                return Long.valueOf(j);
            case 4:
                C8255OooO0o0.OooOOO0(str, "value");
                if (C8337OooOOo0.o0ooOOo(str, "0x", false)) {
                    String substring3 = str.substring(2);
                    C8255OooO0o0.OooOO0o(substring3, "substring(...)");
                    C8253OooO0Oo.OooOO0o(16);
                    i2 = Integer.parseInt(substring3, 16);
                } else {
                    i2 = Integer.parseInt(str);
                }
                return Integer.valueOf(i2);
            default:
                C8255OooO0o0.OooOOO0(str, "value");
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    public final Object HISPj7KHQ7(Bundle bundle, String str) {
        switch (this.OooO0oo) {
            case 0:
                return (Boolean) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
            case 1:
                Object Wja3o2vx62 = C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                C8255OooO0o0.OooOO0O(Wja3o2vx62, "null cannot be cast to non-null type kotlin.Float");
                return (Float) Wja3o2vx62;
            case 2:
                Object Wja3o2vx622 = C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                C8255OooO0o0.OooOO0O(Wja3o2vx622, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) Wja3o2vx622;
            case 3:
                Object Wja3o2vx623 = C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                C8255OooO0o0.OooOO0O(Wja3o2vx623, "null cannot be cast to non-null type kotlin.Long");
                return (Long) Wja3o2vx623;
            case 4:
                Object Wja3o2vx624 = C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
                C8255OooO0o0.OooOO0O(Wja3o2vx624, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) Wja3o2vx624;
            default:
                return (String) C8900eyd3OXAZgV.Wja3o2vx62(bundle, "bundle", str, "key", str);
        }
    }

    public final void R7N8DF4OVS(Bundle bundle, String str, Object obj) {
        switch (this.OooO0oo) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putBoolean(str, booleanValue);
                return;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putFloat(str, floatValue);
                return;
            case 2:
                int intValue = ((Number) obj).intValue();
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putInt(str, intValue);
                return;
            case 3:
                long longValue = ((Number) obj).longValue();
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putLong(str, longValue);
                return;
            case 4:
                int intValue2 = ((Number) obj).intValue();
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putInt(str, intValue2);
                return;
            default:
                C8255OooO0o0.OooOOO0(str, "key");
                bundle.putString(str, (String) obj);
                return;
        }
    }

    public final String Wja3o2vx62() {
        switch (this.OooO0oo) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            case 4:
                return "reference";
            default:
                return "string";
        }
    }

    public String cWbN6pumKk(Object obj) {
        switch (this.OooO0oo) {
            case 5:
                String str = (String) obj;
                String encode = str != null ? Uri.encode(str) : null;
                return encode == null ? "null" : encode;
            default:
                return super.cWbN6pumKk(obj);
        }
    }
}
