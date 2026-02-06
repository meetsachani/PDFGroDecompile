package oOOO0O0O.o0ooo0oo;

import com.itextpdf.text.xml.xmp.LangAlt;

/* renamed from: oOOO0O0O.o0ooo0oo.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C6845SJowARcXwM {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static boolean[] xmlNameChars = new boolean[256];
    private static boolean[] xmlNameStartChars = new boolean[256];

    static {
        char c = 0;
        while (true) {
            boolean[] zArr = xmlNameChars;
            if (c < zArr.length) {
                boolean[] zArr2 = xmlNameStartChars;
                boolean z = true;
                boolean z2 = c == ':' || ('A' <= c && c <= 'Z') || c == '_' || (('a' <= c && c <= 'z') || ((192 <= c && c <= 214) || ((216 <= c && c <= 246) || (248 <= c && c <= 255))));
                zArr2[c] = z2;
                if (!z2 && c != '-' && c != '.' && (('0' > c || c > '9') && c != 183)) {
                    z = false;
                }
                zArr[c] = z;
                c = (char) (c + 1);
            } else {
                return;
            }
        }
    }

    public static String BsUTWEAMAI(String str) {
        if (LangAlt.DEFAULT.equals(str)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = 1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != ' ') {
                if (charAt == '-' || charAt == '_') {
                    stringBuffer.append('-');
                    i++;
                } else if (i != 2) {
                    stringBuffer.append(Character.toLowerCase(str.charAt(i2)));
                } else {
                    stringBuffer.append(Character.toUpperCase(str.charAt(i2)));
                }
            }
        }
        return stringBuffer.toString();
    }

    public static boolean DxDJysLV5r(String str) {
        if (str.length() > 0 && (!eyd3OXAZgV(str.charAt(0)) || str.charAt(0) == ':')) {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            if (!Wja3o2vx62(str.charAt(i)) || str.charAt(i) == ':') {
                return false;
            }
        }
        return true;
    }

    public static boolean HISPj7KHQ7(char c) {
        return ((c > 31 && c != 127) || c == 9 || c == 10 || c == 13) ? false : true;
    }

    public static String[] R7N8DF4OVS(String str) {
        int indexOf = str.indexOf(61);
        int i = 1;
        if (str.charAt(1) == '?') {
            i = 2;
        }
        String substring = str.substring(i, indexOf);
        char charAt = str.charAt(indexOf + 1);
        int i2 = indexOf + 2;
        int length = str.length() - 2;
        StringBuffer stringBuffer = new StringBuffer(length - indexOf);
        while (i2 < length) {
            stringBuffer.append(str.charAt(i2));
            int i3 = i2 + 1;
            i2 = str.charAt(i3) == charAt ? i2 + 2 : i3;
        }
        return new String[]{substring, stringBuffer.toString()};
    }

    public static boolean Wja3o2vx62(char c) {
        return (c <= 255 && xmlNameChars[c]) || eyd3OXAZgV(c) || (c >= 768 && c <= 879) || (c >= 8255 && c <= 8256);
    }

    public static boolean eyd3OXAZgV(char c) {
        return (c <= 255 && xmlNameStartChars[c]) || (c >= 256 && c <= 767) || ((c >= 880 && c <= 893) || ((c >= 895 && c <= 8191) || ((c >= 8204 && c <= 8205) || ((c >= 8304 && c <= 8591) || ((c >= 11264 && c <= 12271) || ((c >= 12289 && c <= 55295) || ((c >= 63744 && c <= 64975) || ((c >= 65008 && c <= 65533) || (c >= 0 && c <= 65535)))))))));
    }
}
