package oOOO0O0O.o0ooO0oo;

import com.itextpdf.text.pdf.hyphenation.Hyphen;
import java.io.PrintStream;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooo0.C6816DxDJysLV5r;

/* renamed from: oOOO0O0O.o0ooO0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6797eyd3OXAZgV implements C6816DxDJysLV5r, C6796Wja3o2vx62 {
    public C6796Wja3o2vx62 o0000OO;
    public int o0000OO0;
    public StringBuffer o0000OOO;
    public ArrayList o0000OOo;
    public char o0000Oo0;

    public static String HISPj7KHQ7(ArrayList arrayList) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof String) {
                stringBuffer.append((String) obj);
            } else {
                String str = ((Hyphen) obj).noBreak;
                if (str != null) {
                    stringBuffer.append(str);
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String Wja3o2vx62(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        String concat = str.concat("a");
        int length = concat.length();
        int i = 0;
        while (i < length) {
            char charAt = concat.charAt(i);
            if (Character.isDigit(charAt)) {
                stringBuffer.append(charAt);
                i++;
            } else {
                stringBuffer.append('0');
            }
            i++;
        }
        return stringBuffer.toString();
    }

    public static String eyd3OXAZgV(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(str.charAt(i))) {
                stringBuffer.append(str.charAt(i));
            }
        }
        return stringBuffer.toString();
    }

    public final ArrayList DxDJysLV5r(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof String) {
                String str = (String) obj;
                StringBuffer stringBuffer = new StringBuffer();
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char charAt = str.charAt(i2);
                    if (charAt != this.o0000Oo0) {
                        stringBuffer.append(charAt);
                    } else {
                        arrayList2.add(stringBuffer.toString());
                        stringBuffer.setLength(0);
                        arrayList2.add(new Hyphen(new String(new char[]{this.o0000Oo0}), (String) null, (String) null));
                    }
                }
                if (stringBuffer.length() > 0) {
                    arrayList2.add(stringBuffer.toString());
                }
            } else {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final void addClass(String str) {
        PrintStream printStream = System.out;
        printStream.println("class: " + str);
    }

    public final void addException(String str, ArrayList arrayList) {
        PrintStream printStream = System.out;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("exception: ", str, " : ");
        OooOOO0.append(arrayList.toString());
        printStream.println(OooOOO0.toString());
    }

    public final void addPattern(String str, String str2) {
        PrintStream printStream = System.out;
        printStream.println("pattern: " + str + " : " + str2);
    }
}
