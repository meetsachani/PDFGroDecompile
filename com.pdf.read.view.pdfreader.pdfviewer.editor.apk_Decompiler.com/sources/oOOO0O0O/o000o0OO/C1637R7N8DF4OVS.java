package oOOO0O0O.o000o0oO;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000oOoo.C1692OooOo;
import oOOO0O0O.o000oOoo.C1698OooOoO0;
import oOOO0O0O.o000oOoo.C1702OooOooO;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000oOoo.C1707Oooo00O;
import oOOO0O0O.o000oOoo.C1724OoooOoo;
import oOOO0O0O.o000oOoo.C1725Ooooo00;
import oOOO0O0O.o000oOoo.C1727OooooO0;
import oOOO0O0O.o000oOoo.C1728OooooOO;
import oOOO0O0O.o000oOoo.C1739eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000o0oO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1637R7N8DF4OVS extends C0353OooO0Oo {
    private static final C1637R7N8DF4OVS DEFAULT_INSTANCE;
    private static volatile C1724OoooOoo PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C1702OooOooO strings_ = C1727OooooO0.Wja3o2vx62();

    static {
        C1637R7N8DF4OVS r7n8df4ovs = new C1637R7N8DF4OVS();
        DEFAULT_INSTANCE = r7n8df4ovs;
        C0353OooO0Oo.OooO0OO(C1637R7N8DF4OVS.class, r7n8df4ovs);
    }

    public static C1633BsUTWEAMAI OooO() {
        C1637R7N8DF4OVS r7n8df4ovs = DEFAULT_INSTANCE;
        r7n8df4ovs.getClass();
        return (C1633BsUTWEAMAI) ((C1692OooOo) r7n8df4ovs.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public static void OooO0o(C1637R7N8DF4OVS r7n8df4ovs, Iterable iterable) {
        C1739eyd3OXAZgV eyd3oxazgv = (C1739eyd3OXAZgV) r7n8df4ovs.strings_;
        if (!eyd3oxazgv.isModifiable()) {
            int size = eyd3oxazgv.size();
            r7n8df4ovs.strings_ = eyd3oxazgv.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        }
        C1702OooOooO oooOooO = r7n8df4ovs.strings_;
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        iterable.getClass();
        if (iterable instanceof C1707Oooo00O) {
            List underlyingElements = ((C1707Oooo00O) iterable).getUnderlyingElements();
            C2371HISPj7KHQ7.OooOo00(oooOooO);
            oooOooO.size();
            Iterator it2 = underlyingElements.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                next.getClass();
                if (next instanceof ByteString) {
                    ByteString byteString = (ByteString) next;
                    throw null;
                } else if (next instanceof byte[]) {
                    ByteString.copyFrom((byte[]) next);
                    throw null;
                } else {
                    String str = (String) next;
                    throw null;
                }
            }
        } else if (iterable instanceof C1725Ooooo00) {
            oooOooO.addAll((Collection) iterable);
        } else {
            if ((oooOooO instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) oooOooO).ensureCapacity(((Collection) iterable).size() + oooOooO.size());
            }
            int size2 = oooOooO.size();
            for (Object next2 : iterable) {
                if (next2 == null) {
                    String str2 = "Element at index " + (oooOooO.size() - size2) + " is null.";
                    for (int size3 = oooOooO.size() - 1; size3 >= size2; size3--) {
                        oooOooO.remove(size3);
                    }
                    throw new NullPointerException(str2);
                }
                oooOooO.add(next2);
            }
        }
    }

    public static C1637R7N8DF4OVS OooO0oO() {
        return DEFAULT_INSTANCE;
    }

    public final Object DxDJysLV5r(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (C1635HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C1637R7N8DF4OVS();
            case 2:
                return new C1692OooOo(DEFAULT_INSTANCE);
            case 3:
                return new C1728OooooOO(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                C1724OoooOoo ooooOoo = PARSER;
                if (ooooOoo == null) {
                    synchronized (C1637R7N8DF4OVS.class) {
                        try {
                            ooooOoo = PARSER;
                            if (ooooOoo == null) {
                                ooooOoo = new C1698OooOoO0(DEFAULT_INSTANCE);
                                PARSER = ooooOoo;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return ooooOoo;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final C1702OooOooO OooO0oo() {
        return this.strings_;
    }
}
