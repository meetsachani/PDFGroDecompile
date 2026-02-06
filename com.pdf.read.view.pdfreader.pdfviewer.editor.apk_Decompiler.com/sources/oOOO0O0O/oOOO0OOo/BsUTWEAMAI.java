package oOOO0O0O.oOOO0OOo;

import com.ironsource.d9;
import java.io.IOException;
import oOOO0O0O.oOOO0Oo.C9222HISPj7KHQ7;
import oOOO0O0O.oOOO0Oo.C9224eyd3OXAZgV;

public final class BsUTWEAMAI implements C9220Wja3o2vx62 {
    private final Appendable out = new StringBuilder();

    public static String DxDJysLV5r(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    public static String R7N8DF4OVS(DxDJysLV5r dxDJysLV5r) {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
        dxDJysLV5r.describeTo(bsUTWEAMAI);
        return bsUTWEAMAI.out.toString();
    }

    public final void BsUTWEAMAI(char c) {
        if (c == 9) {
            Wja3o2vx62("\\t");
        } else if (c == 10) {
            Wja3o2vx62("\\n");
        } else if (c == 13) {
            Wja3o2vx62("\\r");
        } else if (c != '\"') {
            HISPj7KHQ7(c);
        } else {
            Wja3o2vx62("\\\"");
        }
    }

    public final void HISPj7KHQ7(char c) {
        try {
            this.out.append(c);
        } catch (IOException e) {
            throw new RuntimeException("Could not write description", e);
        }
    }

    public final void Wja3o2vx62(String str) {
        try {
            this.out.append(str);
        } catch (IOException e) {
            throw new RuntimeException("Could not write description", e);
        }
    }

    public final BsUTWEAMAI eyd3OXAZgV(Object obj) {
        if (obj == null) {
            Wja3o2vx62("null");
        } else {
            int i = 0;
            if (obj instanceof String) {
                String str = (String) obj;
                HISPj7KHQ7('\"');
                while (i < str.length()) {
                    BsUTWEAMAI(str.charAt(i));
                    i++;
                }
                HISPj7KHQ7('\"');
            } else if (obj instanceof Character) {
                HISPj7KHQ7('\"');
                BsUTWEAMAI(((Character) obj).charValue());
                HISPj7KHQ7('\"');
            } else if (obj instanceof Short) {
                HISPj7KHQ7('<');
                Wja3o2vx62(DxDJysLV5r(obj));
                Wja3o2vx62("s>");
            } else if (obj instanceof Long) {
                HISPj7KHQ7('<');
                Wja3o2vx62(DxDJysLV5r(obj));
                Wja3o2vx62("L>");
            } else if (obj instanceof Float) {
                HISPj7KHQ7('<');
                Wja3o2vx62(DxDJysLV5r(obj));
                Wja3o2vx62("F>");
            } else if (obj.getClass().isArray()) {
                C9224eyd3OXAZgV eyd3oxazgv = new C9224eyd3OXAZgV(new C9222HISPj7KHQ7(obj));
                Wja3o2vx62(d9.i.d);
                while (eyd3oxazgv.hasNext()) {
                    if (i != 0) {
                        Wja3o2vx62(", ");
                    }
                    ((DxDJysLV5r) eyd3oxazgv.next()).describeTo(this);
                    i = 1;
                }
                Wja3o2vx62(d9.i.e);
            } else {
                HISPj7KHQ7('<');
                Wja3o2vx62(DxDJysLV5r(obj));
                HISPj7KHQ7('>');
            }
        }
        return this;
    }

    public final String toString() {
        return this.out.toString();
    }
}
