package io.ktor.http;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O0O.C7710OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

public abstract class cWbN6pumKk {
    @NotNull
    private static final List<String> ROOT_PATH = C8368OooOo0o.Oooo0o0("");

    public static final void DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        List<String> list;
        int intValue;
        char c;
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        String str2 = str;
        C8255OooO0o0.OooOOO0(r7n8df4ovs2, "<this>");
        C8255OooO0o0.OooOOO0(str2, "urlString");
        int length = str.length();
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                i7 = -1;
                break;
            } else if (!C8253OooO0Oo.OooOo(str2.charAt(i7))) {
                break;
            } else {
                i7++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i8 = length2 - 1;
                if (!C8253OooO0Oo.OooOo(str2.charAt(length2))) {
                    break;
                } else if (i8 < 0) {
                    break;
                } else {
                    length2 = i8;
                }
            }
        }
        length2 = -1;
        int i9 = length2 + 1;
        char charAt = str2.charAt(i7);
        if (('a' > charAt || charAt >= '{') && ('A' > charAt || charAt >= '[')) {
            i2 = i7;
            i = i2;
        } else {
            i = -1;
            i2 = i7;
        }
        while (true) {
            if (i2 < i9) {
                char charAt2 = str2.charAt(i2);
                if (charAt2 != ':') {
                    if (charAt2 == '/' || charAt2 == '?' || charAt2 == '#') {
                        break;
                    }
                    if (i != -1 || ('a' <= charAt2 && charAt2 < '{')) {
                        c = '[';
                    } else {
                        c = '[';
                        if (('A' > charAt2 || charAt2 >= '[') && !(('0' <= charAt2 && charAt2 < ':') || charAt2 == '.' || charAt2 == '+' || charAt2 == '-')) {
                            i = i2;
                        }
                    }
                    i2++;
                    char c2 = c;
                } else if (i == -1) {
                    i3 = i2 - i7;
                } else {
                    throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Illegal character in scheme at position "));
                }
            } else {
                break;
            }
        }
        i3 = -1;
        if (i3 > 0) {
            String substring = str2.substring(i7, i7 + i3);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            int i10 = C7710OooOo0o.HISPj7KHQ7;
            String OooOo0O = eyd3OXAZgV.OooOo0O(substring);
            C7710OooOo0o oooOo0o = (C7710OooOo0o) C7710OooOo0o.byName.get(OooOo0O);
            if (oooOo0o == null) {
                oooOo0o = new C7710OooOo0o(OooOo0O, 0);
            }
            r7n8df4ovs2.OooOO0O(oooOo0o);
            i4 = 1;
            i7 += i3 + 1;
        } else {
            i4 = 1;
        }
        int i11 = 0;
        while (true) {
            i5 = i7 + i11;
            if (i5 < i9 && str2.charAt(i5) == '/') {
                i11 += i4;
            }
        }
        if (C8255OooO0o0.OooO0o(r7n8df4ovs.OooO0O0().R7N8DF4OVS(), "file")) {
            if (i11 == 2) {
                int o00000OO = OooOO0.o00000OO(str2, '/', i5, false, 4);
                if (o00000OO == -1 || o00000OO == i9) {
                    String substring2 = str2.substring(i5, i9);
                    C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    r7n8df4ovs2.OooO(substring2);
                    return;
                }
                String substring3 = str2.substring(i5, o00000OO);
                C8255OooO0o0.OooOO0o(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                r7n8df4ovs2.OooO(substring3);
                String substring4 = str2.substring(o00000OO, i9);
                C8255OooO0o0.OooOO0o(substring4, "this as java.lang.String…ing(startIndex, endIndex)");
                Wja3o2vx62.OyIbF7L6XB(r7n8df4ovs2, substring4);
            } else if (i11 == 3) {
                r7n8df4ovs2.OooO("");
                String substring5 = str2.substring(i5, i9);
                C8255OooO0o0.OooOO0o(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
                Wja3o2vx62.OyIbF7L6XB(r7n8df4ovs2, RemoteSettings.FORWARD_SLASH_STRING.concat(substring5));
            } else {
                throw new IllegalArgumentException("Invalid file url: ".concat(str2));
            }
        } else if (!C8255OooO0o0.OooO0o(r7n8df4ovs.OooO0O0().R7N8DF4OVS(), "mailto")) {
            if (i11 >= 2) {
                while (true) {
                    int o00000o0 = OooOO0.o00000o0(str2, C9591OooOO0o.Oooo0o("@/\\?#"), i5, false);
                    Integer valueOf = Integer.valueOf(o00000o0);
                    if (o00000o0 <= 0) {
                        valueOf = null;
                    }
                    intValue = valueOf != null ? valueOf.intValue() : i9;
                    if (intValue >= i9 || str2.charAt(intValue) != '@') {
                        int Wja3o2vx62 = Wja3o2vx62(i5, intValue, str2);
                        Integer valueOf2 = Integer.valueOf(Wja3o2vx62);
                    } else {
                        int Wja3o2vx622 = Wja3o2vx62(i5, intValue, str2);
                        if (Wja3o2vx622 != -1) {
                            String substring6 = str2.substring(i5, Wja3o2vx622);
                            C8255OooO0o0.OooOO0o(substring6, "this as java.lang.String…ing(startIndex, endIndex)");
                            r7n8df4ovs2.OooO0oo(substring6);
                            String substring7 = str2.substring(Wja3o2vx622 + 1, intValue);
                            C8255OooO0o0.OooOO0o(substring7, "this as java.lang.String…ing(startIndex, endIndex)");
                            r7n8df4ovs2.OooO0o(substring7);
                        } else {
                            String substring8 = str2.substring(i5, intValue);
                            C8255OooO0o0.OooOO0o(substring8, "this as java.lang.String…ing(startIndex, endIndex)");
                            r7n8df4ovs2.OooO0oo(substring8);
                        }
                        i5 = intValue + 1;
                    }
                }
                int Wja3o2vx623 = Wja3o2vx62(i5, intValue, str2);
                Integer valueOf22 = Integer.valueOf(Wja3o2vx623);
                if (Wja3o2vx623 <= 0) {
                    valueOf22 = null;
                }
                int intValue2 = valueOf22 != null ? valueOf22.intValue() : intValue;
                String substring9 = str2.substring(i5, intValue2);
                C8255OooO0o0.OooOO0o(substring9, "this as java.lang.String…ing(startIndex, endIndex)");
                r7n8df4ovs2.OooO(substring9);
                int i12 = intValue2 + 1;
                if (i12 < intValue) {
                    String substring10 = str2.substring(i12, intValue);
                    C8255OooO0o0.OooOO0o(substring10, "this as java.lang.String…ing(startIndex, endIndex)");
                    r7n8df4ovs2.OooOO0(Integer.parseInt(substring10));
                } else {
                    r7n8df4ovs2.OooOO0(0);
                }
                i5 = intValue;
            }
            if (i5 >= i9) {
                r7n8df4ovs2.OooO0oO(str2.charAt(length2) == '/' ? ROOT_PATH : EmptyList.INSTANCE);
                return;
            }
            r7n8df4ovs2.OooO0oO(i11 == 0 ? oOOO0O0O.oO0oO0.OooOO0.o00000Oo(r7n8df4ovs.R7N8DF4OVS()) : EmptyList.INSTANCE);
            int o00000o02 = OooOO0.o00000o0(str2, C9591OooOO0o.Oooo0o("?#"), i5, false);
            Integer valueOf3 = Integer.valueOf(o00000o02);
            if (o00000o02 <= 0) {
                valueOf3 = null;
            }
            int intValue3 = valueOf3 != null ? valueOf3.intValue() : i9;
            if (intValue3 > i5) {
                String substring11 = str2.substring(i5, intValue3);
                C8255OooO0o0.OooOO0o(substring11, "this as java.lang.String…ing(startIndex, endIndex)");
                Collection R7N8DF4OVS = (r7n8df4ovs.R7N8DF4OVS().size() == 1 && ((CharSequence) oOOO0O0O.oO0oO0.OooOO0.o00000oO(r7n8df4ovs.R7N8DF4OVS())).length() == 0) ? EmptyList.INSTANCE : r7n8df4ovs.R7N8DF4OVS();
                if (substring11.equals(RemoteSettings.FORWARD_SLASH_STRING)) {
                    list = ROOT_PATH;
                    i6 = 1;
                } else {
                    i6 = 1;
                    list = OooOO0.o0000OO0(substring11, new char[]{'/'});
                }
                r7n8df4ovs2.OooO0oO(oOOO0O0O.oO0oO0.OooOO0.o0000OOo(oOOO0O0O.oO0oO0.OooOO0.o0000OOo(list, i11 == i6 ? ROOT_PATH : EmptyList.INSTANCE), R7N8DF4OVS));
                i5 = intValue3;
            }
            if (i5 < i9 && str2.charAt(i5) == '?') {
                int i13 = i5 + 1;
                if (i13 == i9) {
                    r7n8df4ovs2.OooOO0o(true);
                    i5 = i9;
                } else {
                    int o00000OO2 = OooOO0.o00000OO(str2, '#', i13, false, 4);
                    Integer valueOf4 = o00000OO2 > 0 ? Integer.valueOf(o00000OO2) : null;
                    int intValue4 = valueOf4 != null ? valueOf4.intValue() : i9;
                    String substring12 = str2.substring(i13, intValue4);
                    C8255OooO0o0.OooOO0o(substring12, "this as java.lang.String…ing(startIndex, endIndex)");
                    C8253OooO0Oo.OooOoo(substring12).DxDJysLV5r(new URLParserKt$parseQuery$1(r7n8df4ovs2));
                    i5 = intValue4;
                }
            }
            if (i5 < i9 && str2.charAt(i5) == '#') {
                String substring13 = str2.substring(i5 + 1, i9);
                C8255OooO0o0.OooOO0o(substring13, "this as java.lang.String…ing(startIndex, endIndex)");
                r7n8df4ovs2.OooO0Oo(substring13);
            }
        } else if (i11 == 0) {
            int o00000Oo = OooOO0.o00000Oo(str2, "@", i5, false, 4);
            if (o00000Oo != -1) {
                String substring14 = str2.substring(i5, o00000Oo);
                C8255OooO0o0.OooOO0o(substring14, "this as java.lang.String…ing(startIndex, endIndex)");
                r7n8df4ovs2.OooOOO0(HISPj7KHQ7.cWbN6pumKk(substring14));
                String substring15 = str2.substring(o00000Oo + 1, i9);
                C8255OooO0o0.OooOO0o(substring15, "this as java.lang.String…ing(startIndex, endIndex)");
                r7n8df4ovs2.OooO(substring15);
                return;
            }
            throw new IllegalArgumentException(OooOOO0.OooO00o("Invalid mailto url: ", str2, ", it should contain '@'."));
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public static final List HISPj7KHQ7() {
        return ROOT_PATH;
    }

    public static final int Wja3o2vx62(int i, int i2, String str) {
        boolean z = false;
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt == '[') {
                z = true;
            } else if (charAt == ']') {
                z = false;
            } else if (charAt == ':' && !z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs, String str) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        C8255OooO0o0.OooOOO0(str, "urlString");
        if (!OooOO0.o0000Ooo(str)) {
            try {
                DxDJysLV5r(r7n8df4ovs, str);
            } catch (Throwable th) {
                throw new URLParserException(str, th);
            }
        }
    }
}
