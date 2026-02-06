package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

public abstract class n7 {
    private static final DateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);

    /* renamed from: b  reason: collision with root package name */
    private static final Random f3413b = new Random(System.currentTimeMillis());

    public static void a(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, g7 g7Var, int i, k kVar) {
        if (kVar != null) {
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(i);
            }
            Set a2 = a(f7Var, kVar);
            if (!CollectionUtils.isEmpty(a2)) {
                a(a2, g7Var, kVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
    }

    public static boolean b(b7 b7Var) {
        o7 x1;
        List g;
        if (b7Var == null || (x1 = b7Var.x1()) == null || (g = x1.g()) == null || g.isEmpty()) {
            return false;
        }
        return true;
    }

    public static g7 c(b7 b7Var) {
        if (b(b7Var) || a(b7Var)) {
            return null;
        }
        return g7.GENERAL_WRAPPER_ERROR;
    }

    private static String b() {
        DateFormat dateFormat = a;
        dateFormat.setTimeZone(TimeZone.getDefault());
        return dateFormat.format(new Date());
    }

    public static boolean a(b7 b7Var) {
        e7 o1;
        j7 e;
        if (b7Var == null || (o1 = b7Var.o1()) == null || (e = o1.e()) == null) {
            return false;
        }
        if (e.c() != null || StringUtils.isValidString(e.b())) {
            return true;
        }
        return false;
    }

    public static boolean b(c8 c8Var) {
        if (c8Var != null) {
            return c8Var.b("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    public static Uri a(String str, long j, Uri uri, g7 g7Var, k kVar) {
        if (URLUtil.isValidUrl(str)) {
            try {
                String num = Integer.toString(g7Var.b());
                String replace = str.replace("[ERRORCODE]", num).replace("[REASON]", num);
                if (j >= 0) {
                    replace = replace.replace("[CONTENTPLAYHEAD]", a(j));
                }
                if (uri != null) {
                    replace = replace.replace("[ASSETURI]", uri.toString());
                }
                return Uri.parse(replace.replace("[CACHEBUSTING]", a()).replace("[TIMESTAMP]", b()));
            } catch (Throwable th) {
                kVar.O();
                if (o.a()) {
                    o O = kVar.O();
                    O.a("VastUtils", "Unable to replace macros in URL string " + str, th);
                }
                kVar.E().a("VastUtils", th);
                return null;
            }
        } else {
            kVar.O();
            if (o.a()) {
                kVar.O().b("VastUtils", "Unable to replace macros in invalid URL string.");
            }
            return null;
        }
    }

    private static String a(long j) {
        if (j <= 0) {
            return "00:00:00.000";
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(j);
        long minutes = timeUnit.toMinutes(j);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        return String.format(Locale.US, "%02d:%02d:%02d.000", new Object[]{Long.valueOf(hours), Long.valueOf(minutes % timeUnit2.toSeconds(1)), Long.valueOf(j % timeUnit2.toSeconds(1))});
    }

    private static String a() {
        return Integer.toString(f3413b.nextInt(89999999) + 10000000);
    }

    public static void a(Set set, k kVar) {
        a(set, -1, (Uri) null, g7.UNSPECIFIED, kVar);
    }

    public static void a(Set set, g7 g7Var, k kVar) {
        a(set, -1, (Uri) null, g7Var, kVar);
    }

    public static void a(Set set, long j, Uri uri, g7 g7Var, k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        } else if (set != null && !set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                l7 l7Var = (l7) it2.next();
                Uri a2 = a(l7Var.c(), j, uri, g7Var, kVar);
                if (a2 != null) {
                    kVar.e0().a(d.b().d(a2.toString()).a(false).b(l7Var.d()).a(), false);
                }
            }
        }
    }

    public static void a(c8 c8Var, Map map, f7 f7Var, k kVar) {
        List<c8> a2;
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        } else if (c8Var == null) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("VastUtils", "Unable to render event trackers; null node provided");
            }
        } else if (map == null) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("VastUtils", "Unable to render event trackers; null event trackers provided");
            }
        } else {
            c8 c = c8Var.c("TrackingEvents");
            if (c != null && (a2 = c.a("Tracking")) != null) {
                for (c8 c8Var2 : a2) {
                    String str = (String) c8Var2.a().get(NotificationCompat.CATEGORY_EVENT);
                    if (StringUtils.isValidString(str)) {
                        l7 a3 = l7.a(c8Var2, f7Var, kVar);
                        if (a3 != null) {
                            Set set = (Set) map.get(str);
                            if (set != null) {
                                set.add(a3);
                            } else {
                                HashSet hashSet = new HashSet();
                                hashSet.add(a3);
                                map.put(str, hashSet);
                            }
                        }
                    } else {
                        kVar.O();
                        if (o.a()) {
                            o O = kVar.O();
                            O.b("VastUtils", "Could not find event for tracking node = " + c8Var2);
                        }
                    }
                }
            }
        }
    }

    public static void a(List list, Set set, f7 f7Var, k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        } else if (list == null) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("VastUtils", "Unable to render trackers; null nodes provided");
            }
        } else if (set == null) {
            kVar.O();
            if (o.a()) {
                kVar.O().b("VastUtils", "Unable to render trackers; null trackers provided");
            }
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                l7 a2 = l7.a((c8) it2.next(), f7Var, kVar);
                if (a2 != null) {
                    set.add(a2);
                }
            }
        }
    }

    public static boolean a(c8 c8Var) {
        if (c8Var != null) {
            return c8Var.b("InLine") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    public static String a(f7 f7Var) {
        c8 b2;
        if (f7Var != null) {
            List a2 = f7Var.a();
            int size = f7Var.a().size();
            if (size <= 0 || (b2 = ((c8) a2.get(size - 1)).b("VASTAdTagURI")) == null) {
                return null;
            }
            return b2.d();
        }
        throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
    }

    public static String a(c8 c8Var, String str, String str2) {
        c8 c = c8Var.c(str);
        if (c != null) {
            String d = c.d();
            if (StringUtils.isValidString(d)) {
                return d;
            }
        }
        return str2;
    }

    private static Set a(f7 f7Var, k kVar) {
        List list;
        if (f7Var == null) {
            return null;
        }
        List<c8> a2 = f7Var.a();
        HashSet hashSet = new HashSet(a2.size());
        for (c8 c8Var : a2) {
            c8 b2 = c8Var.b("Wrapper");
            if (b2 == null) {
                b2 = c8Var.b("InLine");
            }
            if (b2 != null) {
                list = b2.a("Error");
            } else {
                list = c8Var.a("Error");
            }
            hashSet = a(hashSet, list, f7Var, kVar);
        }
        kVar.O();
        if (o.a()) {
            o O = kVar.O();
            O.a("VastUtils", "Retrieved " + hashSet.size() + " top level error trackers: " + hashSet);
        }
        return hashSet;
    }

    private static HashSet a(HashSet hashSet, List list, f7 f7Var, k kVar) {
        if (list == null) {
            return hashSet;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            l7 a2 = l7.a((c8) it2.next(), f7Var, kVar);
            if (a2 != null) {
                hashSet.add(a2);
            }
        }
        return hashSet;
    }
}
