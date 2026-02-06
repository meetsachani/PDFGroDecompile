package okio.internal;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oooOO.C8776OooO0oo;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOOOOoo.C9448o00Ooo;
import oOOO0O0O.oOo00oo0.C9912cWbN6pumKk;
import okhttp3.internal.ws.WebSocketProtocol;

public abstract class eyd3OXAZgV {
    private static final int BIT_FLAG_ENCRYPTED = 1;
    private static final int BIT_FLAG_UNSUPPORTED_MASK = 1;
    private static final int CENTRAL_FILE_HEADER_SIGNATURE = 33639248;
    private static final int END_OF_CENTRAL_DIRECTORY_SIGNATURE = 101010256;
    private static final int HEADER_ID_EXTENDED_TIMESTAMP = 21589;
    private static final int HEADER_ID_ZIP64_EXTENDED_INFO = 1;
    private static final int LOCAL_FILE_HEADER_SIGNATURE = 67324752;
    private static final long MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE = 4294967295L;
    private static final int ZIP64_EOCD_RECORD_SIGNATURE = 101075792;
    private static final int ZIP64_LOCATOR_SIGNATURE = 117853008;

    public static final C8776OooO0oo BsUTWEAMAI(C8794OooOoOO oooOoOO, C8776OooO0oo oooO0oo) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = oooO0oo != null ? oooO0oo.Wja3o2vx62() : null;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        int oo0o0Oo = oooOoOO.oo0o0Oo();
        if (oo0o0Oo == LOCAL_FILE_HEADER_SIGNATURE) {
            oooOoOO.skip(2);
            short eyd3OXAZgV = oooOoOO.eyd3OXAZgV();
            short s = eyd3OXAZgV & 65535;
            if ((eyd3OXAZgV & 1) == 0) {
                oooOoOO.skip(18);
                long eyd3OXAZgV2 = ((long) oooOoOO.eyd3OXAZgV()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                short eyd3OXAZgV3 = oooOoOO.eyd3OXAZgV() & 65535;
                oooOoOO.skip(eyd3OXAZgV2);
                if (oooO0oo == null) {
                    oooOoOO.skip((long) eyd3OXAZgV3);
                    return null;
                }
                DxDJysLV5r(oooOoOO, eyd3OXAZgV3, new ZipFilesKt$readOrSkipLocalHeader$1(oooOoOO, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3));
                return new C8776OooO0oo(oooO0oo.R7N8DF4OVS(), oooO0oo.BsUTWEAMAI(), (C8787OooOo) null, oooO0oo.eyd3OXAZgV(), (Long) ref$ObjectRef3.element, (Long) ref$ObjectRef.element, (Long) ref$ObjectRef2.element);
            }
            throw new IOException("unsupported zip: general purpose bit flag=" + Wja3o2vx62(s));
        }
        throw new IOException("bad zip: expected " + Wja3o2vx62(LOCAL_FILE_HEADER_SIGNATURE) + " but was " + Wja3o2vx62(oo0o0Oo));
    }

    public static final void DxDJysLV5r(C8794OooOoOO oooOoOO, int i, Function2 function2) {
        long j = (long) i;
        while (j != 0) {
            if (j >= 4) {
                short eyd3OXAZgV = oooOoOO.eyd3OXAZgV() & 65535;
                long eyd3OXAZgV2 = ((long) oooOoOO.eyd3OXAZgV()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                long j2 = j - ((long) 4);
                if (j2 >= eyd3OXAZgV2) {
                    oooOoOO.OoooO0(eyd3OXAZgV2);
                    C8803OyIbF7L6XB oyIbF7L6XB = oooOoOO.o0000OO;
                    long o000oOoO = oyIbF7L6XB.o000oOoO();
                    function2.invoke(Integer.valueOf(eyd3OXAZgV), Long.valueOf(eyd3OXAZgV2));
                    long o000oOoO2 = (oyIbF7L6XB.o000oOoO() + eyd3OXAZgV2) - o000oOoO;
                    int i2 = (o000oOoO2 > 0 ? 1 : (o000oOoO2 == 0 ? 0 : -1));
                    if (i2 >= 0) {
                        if (i2 > 0) {
                            oyIbF7L6XB.skip(o000oOoO2);
                        }
                        j = j2 - eyd3OXAZgV2;
                    } else {
                        throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(eyd3OXAZgV, "unsupported zip: too many bytes processed for "));
                    }
                } else {
                    throw new IOException("bad zip: truncated value in extra field");
                }
            } else {
                throw new IOException("bad zip: truncated header in extra field");
            }
        }
    }

    public static final LinkedHashMap HISPj7KHQ7(ArrayList arrayList) {
        String str = C8787OooOo.o0000OO0;
        C8787OooOo eyd3OXAZgV = C7678HISPj7KHQ7.eyd3OXAZgV(RemoteSettings.FORWARD_SLASH_STRING, false);
        LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair(eyd3OXAZgV, new C9912cWbN6pumKk(eyd3OXAZgV)));
        for (C9912cWbN6pumKk cwbn6pumkk : OooOO0.o0000o0o(arrayList, new C9448o00Ooo(2))) {
            if (((C9912cWbN6pumKk) OyIbF7L6XB.put(cwbn6pumkk.HISPj7KHQ7(), cwbn6pumkk)) == null) {
                while (true) {
                    C8787OooOo BsUTWEAMAI = cwbn6pumkk.HISPj7KHQ7().BsUTWEAMAI();
                    if (BsUTWEAMAI == null) {
                        break;
                    }
                    C9912cWbN6pumKk cwbn6pumkk2 = (C9912cWbN6pumKk) OyIbF7L6XB.get(BsUTWEAMAI);
                    if (cwbn6pumkk2 != null) {
                        cwbn6pumkk2.Wja3o2vx62().add(cwbn6pumkk.HISPj7KHQ7());
                        break;
                    }
                    C9912cWbN6pumKk cwbn6pumkk3 = new C9912cWbN6pumKk(BsUTWEAMAI);
                    OyIbF7L6XB.put(BsUTWEAMAI, cwbn6pumkk3);
                    cwbn6pumkk3.Wja3o2vx62().add(cwbn6pumkk.HISPj7KHQ7());
                    cwbn6pumkk = cwbn6pumkk3;
                }
            }
        }
        return OyIbF7L6XB;
    }

    public static final String Wja3o2vx62(int i) {
        C8253OooO0Oo.OooOO0o(16);
        String num = Integer.toString(i, 16);
        C8255OooO0o0.OooOO0o(num, "toString(this, checkRadix(radix))");
        return "0x".concat(num);
    }

    public static final C9912cWbN6pumKk eyd3OXAZgV(C8794OooOoOO oooOoOO) {
        Long valueOf;
        long j;
        Ref$LongRef ref$LongRef;
        C8794OooOoOO oooOoOO2 = oooOoOO;
        int oo0o0Oo = oooOoOO.oo0o0Oo();
        if (oo0o0Oo == CENTRAL_FILE_HEADER_SIGNATURE) {
            oooOoOO2.skip(4);
            short eyd3OXAZgV = oooOoOO.eyd3OXAZgV();
            short s = eyd3OXAZgV & 65535;
            if ((eyd3OXAZgV & 1) == 0) {
                short eyd3OXAZgV2 = oooOoOO.eyd3OXAZgV() & 65535;
                short eyd3OXAZgV3 = oooOoOO.eyd3OXAZgV();
                short s2 = eyd3OXAZgV3 & 65535;
                short eyd3OXAZgV4 = oooOoOO.eyd3OXAZgV();
                short s3 = eyd3OXAZgV4 & 65535;
                if (s2 == -1) {
                    valueOf = null;
                } else {
                    GregorianCalendar gregorianCalendar = new GregorianCalendar();
                    gregorianCalendar.set(14, 0);
                    GregorianCalendar gregorianCalendar2 = gregorianCalendar;
                    gregorianCalendar2.set(((s3 >> 9) & 127) + 1980, ((s3 >> 5) & 15) - 1, eyd3OXAZgV4 & 31, (s2 >> 11) & 31, (s2 >> 5) & 63, (eyd3OXAZgV3 & 31) << 1);
                    valueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
                }
                Long l = valueOf;
                long oo0o0Oo2 = ((long) oooOoOO.oo0o0Oo()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
                Ref$LongRef ref$LongRef2 = new Ref$LongRef();
                ref$LongRef2.element = ((long) oooOoOO.oo0o0Oo()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
                Ref$LongRef ref$LongRef3 = new Ref$LongRef();
                ref$LongRef3.element = ((long) oooOoOO.oo0o0Oo()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
                short eyd3OXAZgV5 = oooOoOO.eyd3OXAZgV() & 65535;
                short eyd3OXAZgV6 = oooOoOO.eyd3OXAZgV() & 65535;
                oooOoOO2.skip(8);
                Ref$LongRef ref$LongRef4 = new Ref$LongRef();
                long j2 = oo0o0Oo2;
                ref$LongRef4.element = ((long) oooOoOO.oo0o0Oo()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
                String DxDJysLV5r = oooOoOO2.DxDJysLV5r((long) (oooOoOO.eyd3OXAZgV() & 65535));
                if (!oOOO0O0O.oO0oOo00.OooOO0.o0OO00O(DxDJysLV5r, 0)) {
                    if (ref$LongRef3.element == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
                        j = (long) 8;
                        ref$LongRef = ref$LongRef4;
                    } else {
                        ref$LongRef = ref$LongRef4;
                        j = 0;
                    }
                    if (ref$LongRef2.element == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
                        j += (long) 8;
                    }
                    if (ref$LongRef.element == MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) {
                        j += (long) 8;
                    }
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    Ref$LongRef ref$LongRef5 = ref$LongRef;
                    Long l2 = l;
                    ZipFilesKt$readEntry$1 zipFilesKt$readEntry$1 = r0;
                    short s4 = eyd3OXAZgV2;
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    Ref$LongRef ref$LongRef6 = ref$LongRef3;
                    short s5 = eyd3OXAZgV6;
                    Ref$LongRef ref$LongRef7 = ref$LongRef2;
                    Ref$LongRef ref$LongRef8 = ref$LongRef2;
                    ZipFilesKt$readEntry$1 zipFilesKt$readEntry$12 = new ZipFilesKt$readEntry$1(ref$BooleanRef, j, ref$LongRef3, oooOoOO, ref$LongRef7, ref$LongRef5);
                    DxDJysLV5r(oooOoOO2, eyd3OXAZgV5, zipFilesKt$readEntry$1);
                    if (j <= 0 || ref$BooleanRef2.element) {
                        String DxDJysLV5r2 = oooOoOO2.DxDJysLV5r((long) s5);
                        String str = C8787OooOo.o0000OO0;
                        return new C9912cWbN6pumKk(C7678HISPj7KHQ7.eyd3OXAZgV(RemoteSettings.FORWARD_SLASH_STRING, false).cWbN6pumKk(DxDJysLV5r), C8337OooOOo0.o00O0O(DxDJysLV5r, RemoteSettings.FORWARD_SLASH_STRING, false), DxDJysLV5r2, j2, ref$LongRef8.element, ref$LongRef6.element, s4, l2, ref$LongRef5.element);
                    }
                    throw new IOException("bad zip: zip64 extra required but absent");
                }
                throw new IOException("bad zip: filename contains 0x00");
            }
            throw new IOException("unsupported zip: general purpose bit flag=" + Wja3o2vx62(s));
        }
        throw new IOException("bad zip: expected " + Wja3o2vx62(CENTRAL_FILE_HEADER_SIGNATURE) + " but was " + Wja3o2vx62(oo0o0Oo));
    }
}
