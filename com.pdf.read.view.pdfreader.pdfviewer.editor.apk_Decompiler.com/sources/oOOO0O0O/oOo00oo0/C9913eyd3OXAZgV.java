package oOOO0O0O.oOo00oo0;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C9913eyd3OXAZgV {
    @NotNull
    private static final ByteString ANY_SLASH = C8771OooO0OO.eyd3OXAZgV("/\\");
    /* access modifiers changed from: private */
    @NotNull
    public static final ByteString BACKSLASH = C8771OooO0OO.eyd3OXAZgV("\\");
    /* access modifiers changed from: private */
    @NotNull
    public static final ByteString DOT = C8771OooO0OO.eyd3OXAZgV(".");
    /* access modifiers changed from: private */
    @NotNull
    public static final ByteString DOT_DOT = C8771OooO0OO.eyd3OXAZgV("..");
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final ByteString SLASH = C8771OooO0OO.eyd3OXAZgV(RemoteSettings.FORWARD_SLASH_STRING);

    static {
        ByteString.Companion.getClass();
    }

    public static final int DxDJysLV5r(C8787OooOo oooOo) {
        int lastIndexOf$default = ByteString.lastIndexOf$default(oooOo.HISPj7KHQ7(), SLASH, 0, 2, (Object) null);
        return lastIndexOf$default != -1 ? lastIndexOf$default : ByteString.lastIndexOf$default(oooOo.HISPj7KHQ7(), BACKSLASH, 0, 2, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static final C8787OooOo OooO00o(C8803OyIbF7L6XB oyIbF7L6XB, boolean z) {
        ByteString byteString;
        ByteString byteString2;
        char OooO0O0;
        C8803OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        ? obj = new Object();
        ByteString byteString3 = null;
        int i = 0;
        while (true) {
            if (!oyIbF7L6XB2.OooOoo0(0, SLASH)) {
                byteString = BACKSLASH;
                if (!oyIbF7L6XB2.OooOoo0(0, byteString)) {
                    break;
                }
            }
            byte readByte = oyIbF7L6XB.readByte();
            if (byteString3 == null) {
                byteString3 = OooO0O0(readByte);
            }
            i++;
        }
        boolean z2 = i >= 2 && C8255OooO0o0.OooO0o(byteString3, byteString);
        if (z2) {
            C8255OooO0o0.OooOO0(byteString3);
            obj.o0Oo0oo(byteString3);
            obj.o0Oo0oo(byteString3);
        } else if (i > 0) {
            C8255OooO0o0.OooOO0(byteString3);
            obj.o0Oo0oo(byteString3);
        } else {
            long OooOOo0 = oyIbF7L6XB2.OooOOo0(ANY_SLASH);
            if (byteString3 == null) {
                byteString3 = OooOOo0 == -1 ? OooO0OO(C8787OooOo.o0000OO0) : OooO0O0(oyIbF7L6XB2.OooO0O0(OooOOo0));
            }
            if (C8255OooO0o0.OooO0o(byteString3, byteString) && oyIbF7L6XB.o000oOoO() >= 2 && oyIbF7L6XB2.OooO0O0(1) == 58 && (('a' <= (OooO0O0 = (char) oyIbF7L6XB2.OooO0O0(0)) && OooO0O0 < '{') || ('A' <= OooO0O0 && OooO0O0 < '['))) {
                if (OooOOo0 == 2) {
                    obj.write(oyIbF7L6XB2, 3);
                } else {
                    obj.write(oyIbF7L6XB2, 2);
                }
            }
        }
        boolean z3 = obj.o000oOoO() > 0;
        ArrayList arrayList = new ArrayList();
        while (!oyIbF7L6XB.Oooooo0()) {
            long OooOOo02 = oyIbF7L6XB2.OooOOo0(ANY_SLASH);
            if (OooOOo02 == -1) {
                byteString2 = oyIbF7L6XB.o0ooOOo();
            } else {
                byteString2 = oyIbF7L6XB2.OoooOOO(OooOOo02);
                oyIbF7L6XB.readByte();
            }
            ByteString byteString4 = DOT_DOT;
            if (C8255OooO0o0.OooO0o(byteString2, byteString4)) {
                if (!z3 || !arrayList.isEmpty()) {
                    if (!z || (!z3 && (arrayList.isEmpty() || C8255OooO0o0.OooO0o(OooOO0.o000OO(arrayList), byteString4)))) {
                        arrayList.add(byteString2);
                    } else if ((!z2 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(OooOO0O.o00Oo0(arrayList));
                    }
                }
            } else if (!C8255OooO0o0.OooO0o(byteString2, DOT) && !C8255OooO0o0.OooO0o(byteString2, ByteString.EMPTY)) {
                arrayList.add(byteString2);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                obj.o0Oo0oo(byteString3);
            }
            obj.o0Oo0oo((ByteString) arrayList.get(i2));
        }
        if (obj.o000oOoO() == 0) {
            obj.o0Oo0oo(DOT);
        }
        return new C8787OooOo(obj.o0ooOOo());
    }

    public static final ByteString OooO0O0(byte b2) {
        if (b2 == 47) {
            return SLASH;
        }
        if (b2 == 92) {
            return BACKSLASH;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(b2, "not a directory separator: "));
    }

    public static final ByteString OooO0OO(String str) {
        if (C8255OooO0o0.OooO0o(str, RemoteSettings.FORWARD_SLASH_STRING)) {
            return SLASH;
        }
        if (C8255OooO0o0.OooO0o(str, "\\")) {
            return BACKSLASH;
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("not a directory separator: ", str));
    }

    public static final ByteString OyIbF7L6XB(C8787OooOo oooOo) {
        ByteString HISPj7KHQ72 = oooOo.HISPj7KHQ7();
        ByteString byteString = SLASH;
        if (ByteString.indexOf$default(HISPj7KHQ72, byteString, 0, 2, (Object) null) != -1) {
            return byteString;
        }
        ByteString HISPj7KHQ73 = oooOo.HISPj7KHQ7();
        ByteString byteString2 = BACKSLASH;
        if (ByteString.indexOf$default(HISPj7KHQ73, byteString2, 0, 2, (Object) null) != -1) {
            return byteString2;
        }
        return null;
    }

    public static final boolean R7N8DF4OVS(C8787OooOo oooOo) {
        if (oooOo.HISPj7KHQ7().endsWith(DOT_DOT)) {
            return oooOo.HISPj7KHQ7().size() == 2 || oooOo.HISPj7KHQ7().rangeEquals(oooOo.HISPj7KHQ7().size() + -3, SLASH, 0, 1) || oooOo.HISPj7KHQ7().rangeEquals(oooOo.HISPj7KHQ7().size() + -3, BACKSLASH, 0, 1);
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static final C8787OooOo SJowARcXwM(C8787OooOo oooOo, C8787OooOo oooOo2, boolean z) {
        C8255OooO0o0.OooOOO0(oooOo, "<this>");
        C8255OooO0o0.OooOOO0(oooOo2, "child");
        if (cWbN6pumKk(oooOo2) != -1 || oooOo2.OooO00o() != null) {
            return oooOo2;
        }
        ByteString OyIbF7L6XB = OyIbF7L6XB(oooOo);
        if (OyIbF7L6XB == null && (OyIbF7L6XB = OyIbF7L6XB(oooOo2)) == null) {
            OyIbF7L6XB = OooO0OO(C8787OooOo.o0000OO0);
        }
        ? obj = new Object();
        obj.o0Oo0oo(oooOo.HISPj7KHQ7());
        if (obj.o000oOoO() > 0) {
            obj.o0Oo0oo(OyIbF7L6XB);
        }
        obj.o0Oo0oo(oooOo2.HISPj7KHQ7());
        return OooO00o(obj, z);
    }

    public static final int cWbN6pumKk(C8787OooOo oooOo) {
        if (oooOo.HISPj7KHQ7().size() == 0) {
            return -1;
        }
        if (oooOo.HISPj7KHQ7().getByte(0) != 47) {
            if (oooOo.HISPj7KHQ7().getByte(0) == 92) {
                if (oooOo.HISPj7KHQ7().size() > 2 && oooOo.HISPj7KHQ7().getByte(1) == 92) {
                    int indexOf = oooOo.HISPj7KHQ7().indexOf(BACKSLASH, 2);
                    return indexOf == -1 ? oooOo.HISPj7KHQ7().size() : indexOf;
                }
            } else if (oooOo.HISPj7KHQ7().size() <= 2 || oooOo.HISPj7KHQ7().getByte(1) != 58 || oooOo.HISPj7KHQ7().getByte(2) != 92) {
                return -1;
            } else {
                char c = (char) oooOo.HISPj7KHQ7().getByte(0);
                return (('a' > c || c >= '{') && ('A' > c || c >= '[')) ? -1 : 3;
            }
        }
        return 1;
    }
}
