package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

abstract class l<IN, OUT> extends d<IN, OUT> {
    private Map<String, a> d;

    public static final class a {
        List<h> a = new ArrayList();

        public final a a(h hVar) {
            this.a.add(hVar);
            return this;
        }

        public final a a(List<h> list) {
            this.a.addAll(list);
            return this;
        }
    }

    public final Map<String, a> a() {
        return this.d;
    }

    public static boolean a(List<h> list) {
        return !list.isEmpty() && ((h) C3038OoooO.OooO00o(1, list)).a == f.class;
    }

    public static final class b {
        private Map<String, a> a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private com.bykv.vk.openvk.preload.b.b.a f4027b;

        public final a a(String str) {
            if (!this.a.containsKey(str)) {
                a aVar = new a();
                this.a.put(str, aVar);
                return aVar;
            }
            throw new IllegalArgumentException("duplicated branch name");
        }

        public final h a(Class<? extends l> cls) {
            return h.a.a().a((Class<? extends d>) cls).a(this.a).a(this.f4027b).b();
        }
    }

    public final void a(Object... objArr) {
        Map<String, a> map;
        super.a(objArr);
        if (objArr == null || objArr.length != 1 || (map = objArr[0]) == null) {
            throw new IllegalStateException("args error");
        }
        try {
            this.d = map;
        } catch (ClassCastException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
