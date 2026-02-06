package com.box.androidsdk.content.models;

import androidx.core.app.NotificationCompat;
import com.d.a.d;
import com.d.a.g;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0OoOoOO.C4744HISPj7KHQ7;
import oOOO0O0O.o0OoOoOO.C4746Wja3o2vx62;
import oOOO0O0O.o0OoOoOO.C4747eyd3OXAZgV;

public class BoxEntity extends BoxJsonObject {
    private static HashMap<String, C4746Wja3o2vx62> a = new HashMap<>();
    private static final long serialVersionUID = 1626798809346520004L;

    static {
        a("collection", new C4744HISPj7KHQ7(4));
        a("comment", new C4744HISPj7KHQ7(8));
        a("collaboration", new C4744HISPj7KHQ7(9));
        a("enterprise", new C4744HISPj7KHQ7(10));
        a("file_version", new C4744HISPj7KHQ7(11));
        a(NotificationCompat.CATEGORY_EVENT, new C4744HISPj7KHQ7(0));
        a("file", new C4744HISPj7KHQ7(1));
        a("folder", new C4744HISPj7KHQ7(2));
        a("web_link", new C4744HISPj7KHQ7(3));
        a("user", new C4744HISPj7KHQ7(5));
        a("group", new C4744HISPj7KHQ7(6));
        a("realtime_server", new C4744HISPj7KHQ7(7));
    }

    public BoxEntity() {
    }

    public static BoxEntity a(d dVar) {
        g c = dVar.c("type");
        if (!c.e()) {
            return null;
        }
        C4746Wja3o2vx62 wja3o2vx62 = a.get(c.h());
        BoxEntity boxEntity = wja3o2vx62 == null ? new BoxEntity() : wja3o2vx62.a();
        boxEntity.a_(dVar);
        return boxEntity;
    }

    public static C4747eyd3OXAZgV c() {
        return new C4456OooO0O0(11);
    }

    public String b() {
        String g = g("id");
        return g == null ? g(FirebaseAnalytics.Param.ITEM_ID) : g;
    }

    public BoxEntity(d dVar) {
        super(dVar);
    }

    public static void a(String str, C4746Wja3o2vx62 wja3o2vx62) {
        a.put(str, wja3o2vx62);
    }
}
