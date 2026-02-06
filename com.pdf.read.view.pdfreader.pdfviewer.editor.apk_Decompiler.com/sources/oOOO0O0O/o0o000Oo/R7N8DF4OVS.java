package oOOO0O0O.o0O000Oo;

import android.content.Context;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.models.BoxEntity;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.d.a.d;
import com.d.a.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class R7N8DF4OVS {
    private static final String a;

    /* renamed from: b  reason: collision with root package name */
    private static final String f4092b;
    private static final String c;

    static {
        StringBuilder sb = new StringBuilder();
        Class<R7N8DF4OVS> cls = R7N8DF4OVS.class;
        sb.append(cls.getCanonicalName());
        sb.append("_SharedPref");
        a = sb.toString();
        f4092b = cls.getCanonicalName() + "_authInfoMap";
        c = cls.getCanonicalName() + "_lastAuthUserId";
    }

    public static ConcurrentHashMap DxDJysLV5r(Context context) {
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String string = context.getSharedPreferences(a, 0).getString(f4092b, "");
        if (string.length() > 0) {
            BoxEntity boxEntity = new BoxEntity();
            boxEntity.e(string);
            for (String next : boxEntity.k()) {
                g f = boxEntity.f(next);
                if (f.e()) {
                    boxAuthentication$BoxAuthenticationInfo = new BoxAuthentication$BoxAuthenticationInfo();
                    boxAuthentication$BoxAuthenticationInfo.e(f.h());
                } else if (f.f()) {
                    boxAuthentication$BoxAuthenticationInfo = new BoxAuthentication$BoxAuthenticationInfo();
                    boxAuthentication$BoxAuthenticationInfo.a_(f.g());
                } else {
                    boxAuthentication$BoxAuthenticationInfo = null;
                }
                concurrentHashMap.put(next, boxAuthentication$BoxAuthenticationInfo);
            }
        }
        return concurrentHashMap;
    }

    public static String HISPj7KHQ7(Context context) {
        return context.getSharedPreferences(a, 0).getString(c, (String) null);
    }

    public static void Wja3o2vx62(String str, Context context) {
        (HISPj7KHQ7.BsUTWEAMAI(str) ? context.getSharedPreferences(a, 0).edit().remove(c) : context.getSharedPreferences(a, 0).edit().putString(c, str)).commit();
    }

    public static void eyd3OXAZgV(Map map, Context context) {
        d dVar = new d();
        for (Map.Entry entry : map.entrySet()) {
            dVar.a((String) entry.getKey(), (g) ((BoxAuthentication$BoxAuthenticationInfo) entry.getValue()).i());
        }
        context.getSharedPreferences(a, 0).edit().putString(f4092b, new BoxEntity(dVar).j()).commit();
    }
}
