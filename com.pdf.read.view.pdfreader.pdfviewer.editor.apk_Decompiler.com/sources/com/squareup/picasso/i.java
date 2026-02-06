package com.squareup.picasso;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.ironsource.d9;
import com.squareup.picasso.r;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.OoooOoo.C0810OooO0o;

class i {
    final b a;

    /* renamed from: b  reason: collision with root package name */
    final Context f6864b;
    final ExecutorService c;
    final j d;
    final Map<String, c> e = new LinkedHashMap();
    final Map<Object, a> f = new WeakHashMap();
    final Map<Object, a> g = new WeakHashMap();
    final Set<Object> h = new HashSet();
    final Handler i;
    final Handler j;
    final d k;
    final aa l;
    final List<c> m;
    final c n;
    final boolean o;
    boolean p;

    public static class a extends Handler {
        private final i a;

        public a(Looper looper, i iVar) {
            super(looper);
            this.a = iVar;
        }

        public void handleMessage(final Message message) {
            boolean z = false;
            switch (message.what) {
                case 1:
                    this.a.c((a) message.obj);
                    return;
                case 2:
                    this.a.d((a) message.obj);
                    return;
                case 4:
                    this.a.e((c) message.obj);
                    return;
                case 5:
                    this.a.d((c) message.obj);
                    return;
                case 6:
                    this.a.a((c) message.obj, false);
                    return;
                case 7:
                    this.a.b();
                    return;
                case 9:
                    this.a.b((NetworkInfo) message.obj);
                    return;
                case 10:
                    i iVar = this.a;
                    if (message.arg1 == 1) {
                        z = true;
                    }
                    iVar.b(z);
                    return;
                case 11:
                    this.a.c(message.obj);
                    return;
                case 12:
                    this.a.d(message.obj);
                    return;
                default:
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            throw new AssertionError("Unknown handler message received: " + message.what);
                        }
                    });
                    return;
            }
        }
    }

    public static class b extends HandlerThread {
        public b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    public static class c extends BroadcastReceiver {
        private final i a;

        public c(i iVar) {
            this.a = iVar;
        }

        public void a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.a.o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.a.f6864b.registerReceiver(this, intentFilter);
        }

        public void b() {
            this.a.f6864b.unregisterReceiver(this);
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                    if (intent.hasExtra("state")) {
                        this.a.a(intent.getBooleanExtra("state", false));
                    }
                } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    this.a.a(((ConnectivityManager) ag.a(context, "connectivity")).getActiveNetworkInfo());
                }
            }
        }
    }

    public i(Context context, ExecutorService executorService, Handler handler, j jVar, d dVar, aa aaVar) {
        b bVar = new b();
        this.a = bVar;
        bVar.start();
        ag.a(bVar.getLooper());
        this.f6864b = context;
        this.c = executorService;
        this.i = new a(bVar.getLooper(), this);
        this.d = jVar;
        this.j = handler;
        this.k = dVar;
        this.l = aaVar;
        this.m = new ArrayList(4);
        this.p = ag.d(context);
        this.o = ag.b(context, "android.permission.ACCESS_NETWORK_STATE");
        c cVar = new c(this);
        this.n = cVar;
        cVar.a();
    }

    private void c() {
        if (!this.f.isEmpty()) {
            Iterator<a> it2 = this.f.values().iterator();
            while (it2.hasNext()) {
                a next = it2.next();
                it2.remove();
                if (next.j().loggingEnabled) {
                    ag.a("Dispatcher", "replaying", next.c().a());
                }
                a(next, false);
            }
        }
    }

    private void e(a aVar) {
        Object d2 = aVar.d();
        if (d2 != null) {
            aVar.k = true;
            this.f.put(d2, aVar);
        }
    }

    private void f(c cVar) {
        a i2 = cVar.i();
        if (i2 != null) {
            e(i2);
        }
        List<a> k2 = cVar.k();
        if (k2 != null) {
            int size = k2.size();
            for (int i3 = 0; i3 < size; i3++) {
                e(k2.get(i3));
            }
        }
    }

    private void g(c cVar) {
        if (!cVar.c()) {
            this.m.add(cVar);
            if (!this.i.hasMessages(7)) {
                this.i.sendEmptyMessageDelayed(7, 200);
            }
        }
    }

    public void a() {
        ExecutorService executorService = this.c;
        if (executorService instanceof u) {
            executorService.shutdown();
        }
        this.d.a();
        this.a.quit();
        Picasso.HANDLER.post(new Runnable() {
            public void run() {
                i.this.n.b();
            }
        });
    }

    public void b() {
        ArrayList arrayList = new ArrayList(this.m);
        this.m.clear();
        Handler handler = this.j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        a((List<c>) arrayList);
    }

    public void d(a aVar) {
        String e2 = aVar.e();
        c cVar = this.e.get(e2);
        if (cVar != null) {
            cVar.b(aVar);
            if (cVar.b()) {
                this.e.remove(e2);
                if (aVar.j().loggingEnabled) {
                    ag.a("Dispatcher", "canceled", aVar.c().a());
                }
            }
        }
        if (this.h.contains(aVar.l())) {
            this.g.remove(aVar.d());
            if (aVar.j().loggingEnabled) {
                ag.a("Dispatcher", "canceled", aVar.c().a(), "because paused request got canceled");
            }
        }
        a remove = this.f.remove(aVar.d());
        if (remove != null && remove.j().loggingEnabled) {
            ag.a("Dispatcher", "canceled", remove.c().a(), "from replaying");
        }
    }

    public void a(NetworkInfo networkInfo) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    public void b(NetworkInfo networkInfo) {
        ExecutorService executorService = this.c;
        if (executorService instanceof u) {
            ((u) executorService).a(networkInfo);
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            c();
        }
    }

    public void c(a aVar) {
        a(aVar, true);
    }

    public void d(c cVar) {
        if (!cVar.c()) {
            boolean z = false;
            if (this.c.isShutdown()) {
                a(cVar, false);
                return;
            }
            NetworkInfo activeNetworkInfo = this.o ? ((ConnectivityManager) ag.a(this.f6864b, "connectivity")).getActiveNetworkInfo() : null;
            boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
            boolean a2 = cVar.a(this.p, activeNetworkInfo);
            boolean d2 = cVar.d();
            if (!a2) {
                if (this.o && d2) {
                    z = true;
                }
                a(cVar, z);
                if (z) {
                    f(cVar);
                }
            } else if (!this.o || z2) {
                if (cVar.j().loggingEnabled) {
                    ag.a("Dispatcher", "retrying", ag.a(cVar));
                }
                if (cVar.l() instanceof r.a) {
                    cVar.i |= q.NO_CACHE.d;
                }
                cVar.n = this.c.submit(cVar);
            } else {
                a(cVar, d2);
                if (d2) {
                    f(cVar);
                }
            }
        }
    }

    public void e(c cVar) {
        if (p.b(cVar.g())) {
            this.k.a(cVar.f(), cVar.e());
        }
        this.e.remove(cVar.f());
        g(cVar);
        if (cVar.j().loggingEnabled) {
            ag.a("Dispatcher", "batched", ag.a(cVar), "for completion");
        }
    }

    public void a(a aVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    public void b(a aVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    public void c(c cVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    public void d(Object obj) {
        if (this.h.remove(obj)) {
            Iterator<a> it2 = this.g.values().iterator();
            ArrayList arrayList = null;
            while (it2.hasNext()) {
                a next = it2.next();
                if (next.l().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                    it2.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    public void a(a aVar, boolean z) {
        if (this.h.contains(aVar.l())) {
            this.g.put(aVar.d(), aVar);
            if (aVar.j().loggingEnabled) {
                ag.a("Dispatcher", d9.h.e0, aVar.f6854b.a(), C0810OooO0o.OooOO0(new StringBuilder("because tag '"), aVar.l(), "' is paused"));
                return;
            }
            return;
        }
        c cVar = this.e.get(aVar.e());
        if (cVar != null) {
            cVar.a(aVar);
        } else if (!this.c.isShutdown()) {
            c a2 = c.a(aVar.j(), this, this.k, this.l, aVar);
            a2.n = this.c.submit(a2);
            this.e.put(aVar.e(), a2);
            if (z) {
                this.f.remove(aVar.d());
            }
            if (aVar.j().loggingEnabled) {
                ag.a("Dispatcher", "enqueued", aVar.f6854b.a());
            }
        } else if (aVar.j().loggingEnabled) {
            ag.a("Dispatcher", "ignored", aVar.f6854b.a(), "because shut down");
        }
    }

    public void b(c cVar) {
        Handler handler = this.i;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500);
    }

    public void c(Object obj) {
        if (this.h.add(obj)) {
            Iterator<c> it2 = this.e.values().iterator();
            while (it2.hasNext()) {
                c next = it2.next();
                boolean z = next.j().loggingEnabled;
                a i2 = next.i();
                List<a> k2 = next.k();
                boolean z2 = k2 != null && !k2.isEmpty();
                if (i2 != null || z2) {
                    if (i2 != null && i2.l().equals(obj)) {
                        next.b(i2);
                        this.g.put(i2.d(), i2);
                        if (z) {
                            ag.a("Dispatcher", d9.h.e0, i2.f6854b.a(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z2) {
                        for (int size = k2.size() - 1; size >= 0; size--) {
                            a aVar = k2.get(size);
                            if (aVar.l().equals(obj)) {
                                next.b(aVar);
                                this.g.put(aVar.d(), aVar);
                                if (z) {
                                    ag.a("Dispatcher", d9.h.e0, aVar.f6854b.a(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (next.b()) {
                        it2.remove();
                        if (z) {
                            ag.a("Dispatcher", "canceled", ag.a(next), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    public void b(Object obj) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(12, obj));
    }

    public void b(boolean z) {
        this.p = z;
    }

    public void a(c cVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    public void a(c cVar, boolean z) {
        if (cVar.j().loggingEnabled) {
            ag.a("Dispatcher", "batched", ag.a(cVar), "for error".concat(z ? " (will replay)" : ""));
        }
        this.e.remove(cVar.f());
        g(cVar);
    }

    public void a(Object obj) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(11, obj));
    }

    private void a(List<c> list) {
        if (list != null && !list.isEmpty() && list.get(0).j().loggingEnabled) {
            StringBuilder sb = new StringBuilder();
            for (c next : list) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag.a(next));
            }
            ag.a("Dispatcher", "delivered", sb.toString());
        }
    }

    public void a(boolean z) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(10, z ? 1 : 0, 0));
    }
}
