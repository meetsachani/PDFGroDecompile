package io.ktor.http;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import io.ktor.util.date.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O0O.C7707OooOOoo;
import oOOO0O0O.oO0O0O.C7709OooOo0O;
import oOOO0O0O.oO0O0O.OooO0OO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;

public abstract class Wja3o2vx62 {
    public static final String BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        List R7N8DF4OVS = r7n8df4ovs.R7N8DF4OVS();
        return R7N8DF4OVS.isEmpty() ? "" : R7N8DF4OVS.size() == 1 ? ((CharSequence) OooOO0.o00000oO(R7N8DF4OVS)).length() == 0 ? RemoteSettings.FORWARD_SLASH_STRING : (String) OooOO0.o00000oO(R7N8DF4OVS) : OooOO0.o0000O0O(R7N8DF4OVS, RemoteSettings.FORWARD_SLASH_STRING, (String) null, (String) null, (Function1) null, 62);
    }

    public static final String DxDJysLV5r(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String cWbN6pumKk = r7n8df4ovs.cWbN6pumKk();
        String BsUTWEAMAI = r7n8df4ovs.BsUTWEAMAI();
        if (cWbN6pumKk != null) {
            sb2.append(cWbN6pumKk);
            if (BsUTWEAMAI != null) {
                sb2.append(':');
                sb2.append(BsUTWEAMAI);
            }
            sb2.append("@");
        }
        String sb3 = sb2.toString();
        C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
        sb.append(sb3);
        sb.append(r7n8df4ovs.SJowARcXwM());
        if (!(r7n8df4ovs.OooO00o() == 0 || r7n8df4ovs.OooO00o() == r7n8df4ovs.OooO0O0().BsUTWEAMAI())) {
            sb.append(":");
            sb.append(String.valueOf(r7n8df4ovs.OooO00o()));
        }
        String sb4 = sb.toString();
        C8255OooO0o0.OooOO0o(sb4, "StringBuilder().apply(builderAction).toString()");
        return sb4;
    }

    public static final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, StringBuilder sb) {
        List list;
        sb.append(r7n8df4ovs.OooO0O0().R7N8DF4OVS());
        String R7N8DF4OVS = r7n8df4ovs.OooO0O0().R7N8DF4OVS();
        if (C8255OooO0o0.OooO0o(R7N8DF4OVS, "file")) {
            String SJowARcXwM = r7n8df4ovs.SJowARcXwM();
            String BsUTWEAMAI = BsUTWEAMAI(r7n8df4ovs);
            sb.append("://");
            sb.append(SJowARcXwM);
            if (!oOOO0O0O.oO0oOo00.OooOO0.o0000OOO(BsUTWEAMAI, '/')) {
                sb.append('/');
            }
            sb.append(BsUTWEAMAI);
        } else if (C8255OooO0o0.OooO0o(R7N8DF4OVS, "mailto")) {
            StringBuilder sb2 = new StringBuilder();
            String cWbN6pumKk = r7n8df4ovs.cWbN6pumKk();
            String BsUTWEAMAI2 = r7n8df4ovs.BsUTWEAMAI();
            if (cWbN6pumKk != null) {
                sb2.append(cWbN6pumKk);
                if (BsUTWEAMAI2 != null) {
                    sb2.append(':');
                    sb2.append(BsUTWEAMAI2);
                }
                sb2.append("@");
            }
            String sb3 = sb2.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            String SJowARcXwM2 = r7n8df4ovs.SJowARcXwM();
            sb.append(":");
            sb.append(sb3);
            sb.append(SJowARcXwM2);
        } else {
            sb.append("://");
            sb.append(DxDJysLV5r(r7n8df4ovs));
            String BsUTWEAMAI3 = BsUTWEAMAI(r7n8df4ovs);
            C7707OooOOoo DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
            boolean OooO0OO = r7n8df4ovs.OooO0OO();
            C8255OooO0o0.OooOOO0(BsUTWEAMAI3, "encodedPath");
            C8255OooO0o0.OooOOO0(DxDJysLV5r, "encodedQueryParameters");
            if ((!oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(BsUTWEAMAI3)) && !C8337OooOOo0.o0ooOOo(BsUTWEAMAI3, RemoteSettings.FORWARD_SLASH_STRING, false)) {
                sb.append('/');
            }
            sb.append(BsUTWEAMAI3);
            if (!DxDJysLV5r.isEmpty() || OooO0OO) {
                sb.append("?");
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : DxDJysLV5r.entries()) {
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                if (list2.isEmpty()) {
                    list = C8368OooOo0o.Oooo0o0(new Pair(str, null));
                } else {
                    Iterable<String> iterable = list2;
                    ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                    for (String pair : iterable) {
                        arrayList2.add(new Pair(str, pair));
                    }
                    list = arrayList2;
                }
                C8182OooOOOo.o0OOO0o(list, arrayList);
            }
            OooOO0.o0000O0(arrayList, sb, d9.i.c, URLUtilsKt$appendUrlFullPath$2.INSTANCE, 60);
            if (r7n8df4ovs.eyd3OXAZgV().length() > 0) {
                sb.append('#');
                sb.append(r7n8df4ovs.eyd3OXAZgV());
            }
        }
    }

    public static final String OooO00o(int i, int i2, String str) {
        String substring = str.substring(i, i2);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(substring).toString();
    }

    public static final void OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs, String str) {
        List list;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        C8255OooO0o0.OooOOO0(str, "value");
        if (oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(str)) {
            list = EmptyList.INSTANCE;
        } else if (str.equals(RemoteSettings.FORWARD_SLASH_STRING)) {
            list = cWbN6pumKk.HISPj7KHQ7();
        } else {
            list = OooOO0.o0000ooO(oOOO0O0O.oO0oOo00.OooOO0.o0000OO0(str, new char[]{'/'}));
        }
        r7n8df4ovs.OooO0oO(list);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0O0O.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v9, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r2v16, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    public static C9927Wja3o2vx62 R7N8DF4OVS(String str) {
        boolean z;
        C8255OooO0o0.OooOOO0(str, "source");
        C7709OooOo0O oooOo0O = new C7709OooOo0O(str);
        ? obj = new Object();
        oooOo0O.Wja3o2vx62(CookieDateParser$parse$1.INSTANCE);
        while (true) {
            z = true;
            if (!oooOo0O.eyd3OXAZgV()) {
                break;
            } else if (oooOo0O.R7N8DF4OVS(CookieDateParser$parse$2.INSTANCE)) {
                int DxDJysLV5r = oooOo0O.DxDJysLV5r();
                oooOo0O.Wja3o2vx62(CookieDateParser$parse$token$1$1.INSTANCE);
                String substring = oooOo0O.BsUTWEAMAI().substring(DxDJysLV5r, oooOo0O.DxDJysLV5r());
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                if (obj.eyd3OXAZgV() == null || obj.DxDJysLV5r() == null || obj.R7N8DF4OVS() == null) {
                    C7709OooOo0O oooOo0O2 = new C7709OooOo0O(substring);
                    int DxDJysLV5r2 = oooOo0O2.DxDJysLV5r();
                    if (oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$hour$1$1.INSTANCE)) {
                        oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$hour$1$3.INSTANCE);
                        String substring2 = oooOo0O2.BsUTWEAMAI().substring(DxDJysLV5r2, oooOo0O2.DxDJysLV5r());
                        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        int parseInt = Integer.parseInt(substring2);
                        if (oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$1.INSTANCE)) {
                            int DxDJysLV5r3 = oooOo0O2.DxDJysLV5r();
                            if (oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$minute$1$1.INSTANCE)) {
                                oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$minute$1$3.INSTANCE);
                                String substring3 = oooOo0O2.BsUTWEAMAI().substring(DxDJysLV5r3, oooOo0O2.DxDJysLV5r());
                                C8255OooO0o0.OooOO0o(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                int parseInt2 = Integer.parseInt(substring3);
                                if (oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$3.INSTANCE)) {
                                    int DxDJysLV5r4 = oooOo0O2.DxDJysLV5r();
                                    if (oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$second$1$1.INSTANCE)) {
                                        oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$second$1$3.INSTANCE);
                                        String substring4 = oooOo0O2.BsUTWEAMAI().substring(DxDJysLV5r4, oooOo0O2.DxDJysLV5r());
                                        C8255OooO0o0.OooOO0o(substring4, "this as java.lang.String…ing(startIndex, endIndex)");
                                        int parseInt3 = Integer.parseInt(substring4);
                                        if (oooOo0O2.HISPj7KHQ7(CookieUtilsKt$tryParseTime$5.INSTANCE)) {
                                            oooOo0O2.Wja3o2vx62(CookieUtilsKt$tryParseTime$6.INSTANCE);
                                        }
                                        obj.OyIbF7L6XB(Integer.valueOf(parseInt));
                                        obj.OooO00o(Integer.valueOf(parseInt2));
                                        obj.OooO0OO(Integer.valueOf(parseInt3));
                                        oooOo0O.Wja3o2vx62(CookieDateParser$parse$3.INSTANCE);
                                    }
                                }
                            }
                        }
                    }
                }
                if (obj.Wja3o2vx62() == null) {
                    C7709OooOo0O oooOo0O3 = new C7709OooOo0O(substring);
                    int DxDJysLV5r5 = oooOo0O3.DxDJysLV5r();
                    if (oooOo0O3.HISPj7KHQ7(CookieUtilsKt$tryParseDayOfMonth$day$1$1.INSTANCE)) {
                        oooOo0O3.HISPj7KHQ7(CookieUtilsKt$tryParseDayOfMonth$day$1$3.INSTANCE);
                        String substring5 = oooOo0O3.BsUTWEAMAI().substring(DxDJysLV5r5, oooOo0O3.DxDJysLV5r());
                        C8255OooO0o0.OooOO0o(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
                        int parseInt4 = Integer.parseInt(substring5);
                        if (oooOo0O3.HISPj7KHQ7(CookieUtilsKt$tryParseDayOfMonth$1.INSTANCE)) {
                            oooOo0O3.Wja3o2vx62(CookieUtilsKt$tryParseDayOfMonth$2.INSTANCE);
                        }
                        obj.SJowARcXwM(Integer.valueOf(parseInt4));
                        oooOo0O.Wja3o2vx62(CookieDateParser$parse$3.INSTANCE);
                    }
                }
                if (obj.BsUTWEAMAI() == null && substring.length() >= 3) {
                    Month[] values = Month.values();
                    int length = values.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Month month = values[i];
                        if (C8337OooOOo0.o0ooOOo(substring, month.getValue(), true)) {
                            obj.OooO0O0(month);
                            break;
                        }
                        i++;
                    }
                }
                if (obj.cWbN6pumKk() == null) {
                    C7709OooOo0O oooOo0O4 = new C7709OooOo0O(substring);
                    int DxDJysLV5r6 = oooOo0O4.DxDJysLV5r();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 2) {
                            for (int i3 = 0; i3 < 2; i3++) {
                                oooOo0O4.HISPj7KHQ7(CookieUtilsKt$tryParseYear$year$1$2$1.INSTANCE);
                            }
                            String substring6 = oooOo0O4.BsUTWEAMAI().substring(DxDJysLV5r6, oooOo0O4.DxDJysLV5r());
                            C8255OooO0o0.OooOO0o(substring6, "this as java.lang.String…ing(startIndex, endIndex)");
                            int parseInt5 = Integer.parseInt(substring6);
                            if (oooOo0O4.HISPj7KHQ7(CookieUtilsKt$tryParseYear$1.INSTANCE)) {
                                oooOo0O4.Wja3o2vx62(CookieUtilsKt$tryParseYear$2.INSTANCE);
                            }
                            obj.OooO0Oo(Integer.valueOf(parseInt5));
                        } else if (!oooOo0O4.HISPj7KHQ7(CookieUtilsKt$tryParseYear$year$1$1$1.INSTANCE)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                oooOo0O.Wja3o2vx62(CookieDateParser$parse$3.INSTANCE);
            }
        }
        Integer cWbN6pumKk = obj.cWbN6pumKk();
        ? r7n8df4ovs = new C8301R7N8DF4OVS(70, 99, 1);
        if (cWbN6pumKk == null || !r7n8df4ovs.SJowARcXwM(cWbN6pumKk.intValue())) {
            ? r7n8df4ovs2 = new C8301R7N8DF4OVS(0, 69, 1);
            if (cWbN6pumKk != null && r7n8df4ovs2.SJowARcXwM(cWbN6pumKk.intValue())) {
                Integer cWbN6pumKk2 = obj.cWbN6pumKk();
                C8255OooO0o0.OooOO0(cWbN6pumKk2);
                obj.OooO0Oo(Integer.valueOf(cWbN6pumKk2.intValue() + 2000));
            }
        } else {
            Integer cWbN6pumKk3 = obj.cWbN6pumKk();
            C8255OooO0o0.OooOO0(cWbN6pumKk3);
            obj.OooO0Oo(Integer.valueOf(cWbN6pumKk3.intValue() + 1900));
        }
        Wja3o2vx62(str, "day-of-month", obj.Wja3o2vx62());
        Wja3o2vx62(str, "month", obj.BsUTWEAMAI());
        Wja3o2vx62(str, "year", obj.cWbN6pumKk());
        Wja3o2vx62(str, "time", obj.eyd3OXAZgV());
        Wja3o2vx62(str, "time", obj.DxDJysLV5r());
        Wja3o2vx62(str, "time", obj.R7N8DF4OVS());
        ? r7n8df4ovs3 = new C8301R7N8DF4OVS(1, 31, 1);
        Integer Wja3o2vx62 = obj.Wja3o2vx62();
        eyd3OXAZgV(str, Wja3o2vx62 != null && r7n8df4ovs3.SJowARcXwM(Wja3o2vx62.intValue()), CookieDateParser$parse$4.INSTANCE);
        Integer cWbN6pumKk4 = obj.cWbN6pumKk();
        C8255OooO0o0.OooOO0(cWbN6pumKk4);
        eyd3OXAZgV(str, cWbN6pumKk4.intValue() >= 1601, CookieDateParser$parse$5.INSTANCE);
        Integer eyd3OXAZgV = obj.eyd3OXAZgV();
        C8255OooO0o0.OooOO0(eyd3OXAZgV);
        eyd3OXAZgV(str, eyd3OXAZgV.intValue() <= 23, CookieDateParser$parse$6.INSTANCE);
        Integer DxDJysLV5r7 = obj.DxDJysLV5r();
        C8255OooO0o0.OooOO0(DxDJysLV5r7);
        eyd3OXAZgV(str, DxDJysLV5r7.intValue() <= 59, CookieDateParser$parse$7.INSTANCE);
        Integer R7N8DF4OVS = obj.R7N8DF4OVS();
        C8255OooO0o0.OooOO0(R7N8DF4OVS);
        if (R7N8DF4OVS.intValue() > 59) {
            z = false;
        }
        eyd3OXAZgV(str, z, CookieDateParser$parse$8.INSTANCE);
        return obj.HISPj7KHQ7();
    }

    public static final void SJowARcXwM(C8218SJowARcXwM sJowARcXwM, String str, int i, int i2, String str2) {
        String OooO00o = OooO00o(i, i2, str);
        if (OooO00o.length() != 0) {
            ((ArrayList) sJowARcXwM.getValue()).add(new OooO0OO(OooO00o, str2));
        }
    }

    public static void Wja3o2vx62(String str, String str2, Object obj) {
        if (obj == null) {
            throw new InvalidCookieDateException(str, "Could not find ".concat(str2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:72:0x015e, code lost:
        SJowARcXwM(r3, r0, r5, r6, "");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List cWbN6pumKk(java.lang.String r16) {
        /*
            r0 = r16
            if (r0 != 0) goto L_0x0008
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE
            goto L_0x01aa
        L_0x0008:
            kotlin.LazyThreadSafetyMode r1 = kotlin.LazyThreadSafetyMode.NONE
            io.ktor.http.HttpHeaderValueParserKt$parseHeaderValue$items$1 r2 = io.ktor.http.HttpHeaderValueParserKt$parseHeaderValue$items$1.INSTANCE
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r1, r2)
            r2 = 0
        L_0x0011:
            int r3 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r16)
            if (r2 > r3) goto L_0x019b
            kotlin.LazyThreadSafetyMode r3 = kotlin.LazyThreadSafetyMode.NONE
            io.ktor.http.HttpHeaderValueParserKt$parseHeaderValueItem$parameters$1 r4 = io.ktor.http.HttpHeaderValueParserKt$parseHeaderValueItem$parameters$1.INSTANCE
            oOOO0O0O.oO0oO00o.SJowARcXwM r3 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r3, r4)
            r4 = 0
            r5 = r2
        L_0x0021:
            int r6 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r16)
            if (r5 > r6) goto L_0x0170
            char r6 = r0.charAt(r5)
            r7 = 44
            if (r6 != r7) goto L_0x005c
            java.lang.Object r6 = r1.getValue()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            oOOO0O0O.oO0O0O.OooO0O0 r7 = new oOOO0O0O.oO0O0O.OooO0O0
            if (r4 == 0) goto L_0x003e
            int r4 = r4.intValue()
            goto L_0x003f
        L_0x003e:
            r4 = r5
        L_0x003f:
            java.lang.String r2 = OooO00o(r2, r4, r0)
            boolean r4 = r3.isInitialized()
            if (r4 == 0) goto L_0x0050
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            goto L_0x0052
        L_0x0050:
            kotlin.collections.EmptyList r3 = kotlin.collections.EmptyList.INSTANCE
        L_0x0052:
            r7.<init>(r2, r3)
            r6.add(r7)
            int r5 = r5 + 1
        L_0x005a:
            r2 = r5
            goto L_0x0011
        L_0x005c:
            r8 = 59
            if (r6 != r8) goto L_0x016c
            if (r4 != 0) goto L_0x0066
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
        L_0x0066:
            int r5 = r5 + 1
            r6 = r5
        L_0x0069:
            int r9 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r16)
            java.lang.String r10 = ""
            if (r6 > r9) goto L_0x0168
            char r9 = r0.charAt(r6)
            r11 = 61
            if (r9 != r11) goto L_0x0159
            int r9 = r6 + 1
            int r11 = r16.length()
            if (r11 != r9) goto L_0x008c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r10)
            goto L_0x0143
        L_0x008c:
            char r10 = r0.charAt(r9)
            r11 = 34
            if (r10 != r11) goto L_0x0113
            int r7 = r6 + 2
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
        L_0x009b:
            int r10 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r16)
            java.lang.String r12 = "builder.toString()"
            if (r7 > r10) goto L_0x00fc
            char r10 = r0.charAt(r7)
            if (r10 != r11) goto L_0x00dc
            int r13 = r7 + 1
            r14 = r13
        L_0x00ac:
            int r15 = r16.length()
            if (r14 >= r15) goto L_0x00bf
            char r15 = r0.charAt(r14)
            r11 = 32
            if (r15 != r11) goto L_0x00bf
            int r14 = r14 + 1
            r11 = 34
            goto L_0x00ac
        L_0x00bf:
            int r11 = r16.length()
            if (r14 == r11) goto L_0x00cb
            char r11 = r0.charAt(r14)
            if (r11 != r8) goto L_0x00dc
        L_0x00cb:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            java.lang.String r8 = r9.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r12)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r7, r8)
            goto L_0x0130
        L_0x00dc:
            r11 = 92
            if (r10 != r11) goto L_0x00f6
            int r11 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r16)
            int r11 = r11 + -2
            if (r7 >= r11) goto L_0x00f6
            int r10 = r7 + 1
            char r10 = r0.charAt(r10)
            r9.append(r10)
            int r7 = r7 + 2
        L_0x00f3:
            r11 = 34
            goto L_0x009b
        L_0x00f6:
            r9.append(r10)
            int r7 = r7 + 1
            goto L_0x00f3
        L_0x00fc:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = r9.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r12)
            java.lang.String r9 = "\""
            java.lang.String r8 = r9.concat(r8)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r7, r8)
            goto L_0x0130
        L_0x0113:
            r10 = r9
        L_0x0114:
            int r11 = oOOO0O0O.oO0oOo00.OooOO0.o00000(r16)
            if (r10 > r11) goto L_0x0135
            char r11 = r0.charAt(r10)
            if (r11 != r8) goto L_0x0121
            goto L_0x0123
        L_0x0121:
            if (r11 != r7) goto L_0x0132
        L_0x0123:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.lang.String r8 = OooO00o(r9, r10, r0)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r7, r8)
        L_0x0130:
            r8 = r9
            goto L_0x0143
        L_0x0132:
            int r10 = r10 + 1
            goto L_0x0114
        L_0x0135:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.lang.String r8 = OooO00o(r9, r10, r0)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r7, r8)
            goto L_0x0130
        L_0x0143:
            java.lang.Object r7 = r8.component1()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r8 = r8.component2()
            java.lang.String r8 = (java.lang.String) r8
            SJowARcXwM(r3, r0, r5, r6, r8)
            r5 = r7
            goto L_0x0021
        L_0x0159:
            if (r9 != r8) goto L_0x015c
            goto L_0x015e
        L_0x015c:
            if (r9 != r7) goto L_0x0164
        L_0x015e:
            SJowARcXwM(r3, r0, r5, r6, r10)
        L_0x0161:
            r5 = r6
            goto L_0x0021
        L_0x0164:
            int r6 = r6 + 1
            goto L_0x0069
        L_0x0168:
            SJowARcXwM(r3, r0, r5, r6, r10)
            goto L_0x0161
        L_0x016c:
            int r5 = r5 + 1
            goto L_0x0021
        L_0x0170:
            java.lang.Object r6 = r1.getValue()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            oOOO0O0O.oO0O0O.OooO0O0 r7 = new oOOO0O0O.oO0O0O.OooO0O0
            if (r4 == 0) goto L_0x017f
            int r4 = r4.intValue()
            goto L_0x0180
        L_0x017f:
            r4 = r5
        L_0x0180:
            java.lang.String r2 = OooO00o(r2, r4, r0)
            boolean r4 = r3.isInitialized()
            if (r4 == 0) goto L_0x0191
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            goto L_0x0193
        L_0x0191:
            kotlin.collections.EmptyList r3 = kotlin.collections.EmptyList.INSTANCE
        L_0x0193:
            r7.<init>(r2, r3)
            r6.add(r7)
            goto L_0x005a
        L_0x019b:
            boolean r0 = r1.isInitialized()
            if (r0 == 0) goto L_0x01a8
            java.lang.Object r0 = r1.getValue()
            java.util.List r0 = (java.util.List) r0
            goto L_0x01aa
        L_0x01a8:
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE
        L_0x01aa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.Wja3o2vx62.cWbN6pumKk(java.lang.String):java.util.List");
    }

    public static void eyd3OXAZgV(String str, boolean z, Function0 function0) {
        if (!z) {
            throw new InvalidCookieDateException(str, (String) function0.invoke());
        }
    }
}
