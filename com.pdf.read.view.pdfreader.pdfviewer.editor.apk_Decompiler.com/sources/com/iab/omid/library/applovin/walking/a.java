package com.iab.omid.library.applovin.walking;

import android.view.View;
import android.view.ViewParent;
import com.iab.omid.library.applovin.internal.c;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

public class a {
    private final HashMap<View, String> a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<View, C0103a> f4179b = new HashMap<>();
    private final HashMap<String, View> c = new HashMap<>();
    private final HashSet<View> d = new HashSet<>();
    private final HashSet<String> e = new HashSet<>();
    private final HashSet<String> f = new HashSet<>();
    private final HashMap<String, String> g = new HashMap<>();
    private final HashSet<String> h = new HashSet<>();
    private final Map<View, Boolean> i = new WeakHashMap();
    private boolean j;

    /* renamed from: com.iab.omid.library.applovin.walking.a$a  reason: collision with other inner class name */
    public static class C0103a {
        private final e a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<String> f4180b = new ArrayList<>();

        public C0103a(e eVar, String str) {
            this.a = eVar;
            a(str);
        }

        public e a() {
            return this.a;
        }

        public ArrayList<String> b() {
            return this.f4180b;
        }

        public void a(String str) {
            this.f4180b.add(str);
        }
    }

    public View a(String str) {
        return this.c.get(str);
    }

    public C0103a b(View view) {
        C0103a aVar = this.f4179b.get(view);
        if (aVar != null) {
            this.f4179b.remove(view);
        }
        return aVar;
    }

    public String c(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String str = this.a.get(view);
        if (str != null) {
            this.a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        if (this.d.contains(view)) {
            return c.PARENT_VIEW;
        }
        return this.j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        c c2 = c.c();
        if (c2 != null) {
            for (com.iab.omid.library.applovin.adsession.a next : c2.a()) {
                View e2 = next.e();
                if (next.h()) {
                    String c3 = next.c();
                    if (e2 != null) {
                        boolean e3 = h.e(e2);
                        if (e3) {
                            this.h.add(c3);
                        }
                        String a2 = a(e2, e3);
                        if (a2 == null) {
                            this.e.add(c3);
                            this.a.put(e2, c3);
                            a(next);
                        } else if (a2 != "noWindowFocus") {
                            this.f.add(c3);
                            this.c.put(c3, e2);
                            this.g.put(c3, a2);
                        }
                    } else {
                        this.f.add(c3);
                        this.g.put(c3, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.i.remove(view);
            return Boolean.FALSE;
        } else if (this.i.containsKey(view)) {
            return this.i.get(view);
        } else {
            Map<View, Boolean> map = this.i;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public String b(String str) {
        return this.g.get(str);
    }

    public HashSet<String> c() {
        return this.e;
    }

    public void d() {
        this.j = true;
    }

    public boolean e(View view) {
        if (!this.i.containsKey(view)) {
            return true;
        }
        this.i.put(view, Boolean.TRUE);
        return false;
    }

    private String a(View view, boolean z) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (a(view).booleanValue() && !z) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String a2 = h.a(view);
            if (a2 != null) {
                return a2;
            }
            hashSet.add(view);
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f;
    }

    public boolean c(String str) {
        return this.h.contains(str);
    }

    public void a() {
        this.a.clear();
        this.f4179b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.j = false;
        this.h.clear();
    }

    private void a(com.iab.omid.library.applovin.adsession.a aVar) {
        for (e a2 : aVar.f()) {
            a(a2, aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.applovin.adsession.a aVar) {
        View view = (View) eVar.c().get();
        if (view != null) {
            C0103a aVar2 = this.f4179b.get(view);
            if (aVar2 != null) {
                aVar2.a(aVar.c());
            } else {
                this.f4179b.put(view, new C0103a(eVar, aVar.c()));
            }
        }
    }
}
