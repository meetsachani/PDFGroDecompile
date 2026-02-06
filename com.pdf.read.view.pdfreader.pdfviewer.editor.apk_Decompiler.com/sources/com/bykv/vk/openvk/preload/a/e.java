package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.b.c;
import com.bykv.vk.openvk.preload.falconx.a.a;
import java.lang.reflect.Type;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class e {
    private c a = c.a;

    /* renamed from: b  reason: collision with root package name */
    private q f4020b = q.a;
    private c c = b.a;
    private final Map<Type, f<?>> d = new HashMap();
    private final List<s> e = new ArrayList();
    private final List<s> f = new ArrayList();
    private String g;
    private int h = 2;
    private int i = 2;
    private boolean j = true;

    public final e a(Type type, Object obj) {
        a.a(true);
        this.e.add(m.a(com.bykv.vk.openvk.preload.a.c.a.a(type), (r) obj));
        return this;
    }

    public final d a() {
        a aVar;
        a aVar2;
        a aVar3;
        ArrayList arrayList = new ArrayList(this.f.size() + this.e.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        String str = this.g;
        int i2 = this.h;
        int i3 = this.i;
        Class<Date> cls = Date.class;
        Class<Timestamp> cls2 = Timestamp.class;
        Class<java.util.Date> cls3 = java.util.Date.class;
        if (str == null || "".equals(str.trim())) {
            if (!(i2 == 2 || i3 == 2)) {
                a aVar4 = new a(cls3, i2, i3);
                a aVar5 = new a(cls2, i2, i3);
                a aVar6 = new a(cls, i2, i3);
                aVar3 = aVar4;
                aVar2 = aVar5;
                aVar = aVar6;
            }
            return new d(this.a, this.c, this.d, this.j, this.f4020b, arrayList);
        }
        aVar3 = new a(cls3, str);
        aVar2 = new a(cls2, str);
        aVar = new a(cls, str);
        arrayList.add(m.a(cls3, aVar3));
        arrayList.add(m.a(cls2, aVar2));
        arrayList.add(m.a(cls, aVar));
        return new d(this.a, this.c, this.d, this.j, this.f4020b, arrayList);
    }
}
