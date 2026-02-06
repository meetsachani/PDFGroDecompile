package com.mbridge.msdk.tracker.network.toolbox;

import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.x4;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.tracker.network.b;
import com.mbridge.msdk.tracker.network.c0;
import com.mbridge.msdk.tracker.network.g;
import com.mbridge.msdk.tracker.network.q;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;

public class f {
    public static b.a a(q qVar) {
        long j;
        long j2;
        boolean z;
        long j3;
        long j4;
        q qVar2 = qVar;
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = qVar2.c;
        if (map == null) {
            return null;
        }
        String str = map.get("Date");
        long b2 = str != null ? b(str) : 0;
        String str2 = map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] split = str2.split(",", 0);
            z = false;
            j2 = 0;
            j = 0;
            while (i < split.length) {
                String trim = split[i].trim();
                if (trim.equals("no-cache") || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j2 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    z = true;
                }
                i++;
            }
            i = 1;
        } else {
            z = false;
            j2 = 0;
            j = 0;
        }
        String str3 = map.get("Expires");
        long b3 = str3 != null ? b(str3) : 0;
        String str4 = map.get("Last-Modified");
        long b4 = str4 != null ? b(str4) : 0;
        String str5 = map.get(Command.HTTP_HEADER_ETAG);
        if (i != 0) {
            j4 = currentTimeMillis + (j2 * 1000);
            if (!z) {
                j3 = j4;
                j4 = (j * 1000) + j4;
                b.a aVar = new b.a();
                aVar.a = qVar2.f6021b;
                aVar.f6011b = str5;
                aVar.f = j3;
                aVar.e = j4;
                aVar.c = b2;
                aVar.d = b4;
                aVar.g = map;
                aVar.h = qVar2.d;
                return aVar;
            }
        } else {
            j3 = 0;
            if (b2 <= 0 || b3 < b2) {
                j4 = 0;
                b.a aVar2 = new b.a();
                aVar2.a = qVar2.f6021b;
                aVar2.f6011b = str5;
                aVar2.f = j3;
                aVar2.e = j4;
                aVar2.c = b2;
                aVar2.d = b4;
                aVar2.g = map;
                aVar2.h = qVar2.d;
                return aVar2;
            }
            j4 = currentTimeMillis + (b3 - b2);
        }
        j3 = j4;
        b.a aVar22 = new b.a();
        aVar22.a = qVar2.f6021b;
        aVar22.f6011b = str5;
        aVar22.f = j3;
        aVar22.e = j4;
        aVar22.c = b2;
        aVar22.d = b4;
        aVar22.g = map;
        aVar22.h = qVar2.d;
        return aVar22;
    }

    public static long b(String str) {
        try {
            Date parse = a("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str);
            if (parse != null) {
                return parse.getTime();
            }
            return 0;
        } catch (ParseException e) {
            if ("0".equals(str) || x4.f.equals(str)) {
                c0.d("Unable to parse dateStr: %s, falling back to 0", str);
            } else {
                c0.a(e, "Unable to parse dateStr: %s, falling back to 0", str);
            }
            return 0;
        }
    }

    public static String a(long j) {
        return a("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j));
    }

    private static SimpleDateFormat a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    public static String a(Map<String, String> map, String str) {
        String str2;
        if (!(map == null || (str2 = map.get(dc.K)) == null)) {
            String[] split = str2.split(";", 0);
            for (int i = 1; i < split.length; i++) {
                String[] split2 = split[i].trim().split(d9.i.f4696b, 0);
                if (split2.length == 2 && split2[0].equals(dc.M)) {
                    return split2[1];
                }
            }
        }
        return str;
    }

    public static String a(Map<String, String> map) {
        return a(map, "ISO-8859-1");
    }

    public static List<g> a(List<g> list, b.a aVar) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            for (g a : list) {
                treeSet.add(a.a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<g> list2 = aVar.h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (g next : aVar.h) {
                    if (!treeSet.contains(next.a())) {
                        arrayList.add(next);
                    }
                }
            }
        } else if (!aVar.g.isEmpty()) {
            for (Map.Entry next2 : aVar.g.entrySet()) {
                if (!treeSet.contains(next2.getKey())) {
                    arrayList.add(new g((String) next2.getKey(), (String) next2.getValue()));
                }
            }
        }
        return arrayList;
    }

    public static Map<String, String> a(b.a aVar) {
        if (aVar == null) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        String str = aVar.f6011b;
        if (str != null) {
            hashMap.put("If-None-Match", str);
        }
        long j = aVar.d;
        if (j > 0) {
            hashMap.put("If-Modified-Since", a(j));
        }
        return hashMap;
    }
}
