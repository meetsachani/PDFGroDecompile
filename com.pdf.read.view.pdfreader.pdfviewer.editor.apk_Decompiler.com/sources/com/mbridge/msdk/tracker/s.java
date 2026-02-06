package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

class s {
    /* access modifiers changed from: private */
    public final c a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6037b;
    /* access modifiers changed from: private */
    public final int c;
    private final int d;
    /* access modifiers changed from: private */
    public final k e;
    /* access modifiers changed from: private */
    public final AtomicInteger f = new AtomicInteger(0);
    /* access modifiers changed from: private */
    public final AtomicInteger g = new AtomicInteger(0);
    private final Object h = new Object();
    private Handler i;
    private boolean j = true;
    /* access modifiers changed from: private */
    public long k = 0;
    private volatile boolean l = false;
    private volatile boolean m = false;

    public s(k kVar) {
        this.a = kVar.d();
        this.f6037b = kVar.i();
        this.c = kVar.l();
        this.d = kVar.j();
        this.e = kVar;
    }

    private void l() {
        this.a.c();
    }

    public void k() {
        synchronized (this.h) {
            try {
                if (!this.l) {
                    this.l = true;
                    l();
                }
                if (!this.m) {
                    this.m = true;
                    this.g.addAndGet(this.a.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List<i> c() {
        return this.a.a(this.f6037b);
    }

    /* access modifiers changed from: private */
    public int d() {
        return this.f.getAndIncrement();
    }

    /* access modifiers changed from: private */
    public void h() {
        List<i> c2 = c();
        if (!y.b((List<?>) c2)) {
            a(c2);
            int size = c2.size();
            this.g.addAndGet(-size);
            boolean z = false;
            if (a.a) {
                Log.d("TrackManager", this.e.v() + " report: 上报的数量 = " + size + " 当前剩余事件数 = " + this.g.addAndGet(0) + " 数据库中剩余事件数 = " + this.a.b());
            }
            try {
                z = this.e.a();
            } catch (IllegalStateException e2) {
                if (a.a) {
                    Log.e("TrackManager", this.e.v() + " report environment check failed ", e2);
                }
            }
            if (z) {
                o m2 = this.e.m();
                m2.a(new a(this.i, this));
                Map<String, String> hashMap = new HashMap<>();
                try {
                    hashMap = this.e.f().a(this.e.u(), c2, this.e.o());
                } catch (Exception e3) {
                    if (a.a) {
                        Log.e("TrackManager", this.e.v() + " report decorate request params failed ", e3);
                    }
                }
                m2.b(new t(c2), hashMap, y.a(c2));
            } else if (a.a) {
                Log.e("TrackManager", this.e.v() + " report 失败，请检查 TrackConfig 配置是否正确");
            }
        } else if (a.a) {
            Log.d("TrackManager", this.e.v() + " report: 没有可以上报的数据");
        }
    }

    /* access modifiers changed from: private */
    public void i() {
        this.f.set(0);
    }

    public void b() {
        this.i.removeMessages(1);
        Handler handler = this.i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public void e() {
        this.g.incrementAndGet();
    }

    public boolean f() {
        return this.g.addAndGet(0) >= this.f6037b;
    }

    public boolean g() {
        return this.j;
    }

    public void j() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), 5000);
        Handler handler = this.i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), (long) this.c);
        this.j = false;
    }

    /* access modifiers changed from: private */
    public void b(List<i> list) {
        if (!y.b((List<?>) list)) {
            this.a.c(list);
        }
    }

    public void a(e eVar) {
        if (!this.i.hasMessages(6)) {
            long a2 = y.a(this.f.get(), this.k, (long) this.c);
            if (a2 > ((long) this.c)) {
                Handler handler = this.i;
                handler.sendMessageDelayed(Message.obtain(handler, 6, eVar), (long) (((float) a2) * 0.1f));
                return;
            }
            Handler handler2 = this.i;
            handler2.sendMessage(Message.obtain(handler2, 6, eVar));
        }
    }

    public static final class b extends Handler {
        private final s a;

        public b(Looper looper, s sVar) {
            super(looper);
            this.a = sVar;
        }

        private void a(String str) {
            StringBuilder sb = new StringBuilder();
            C0810OooO0o.OooOOoo(sb, this.a.e.v(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, str);
            sb.append(this.a.g.addAndGet(0));
            sb.append(" 数据库记录数：");
            sb.append(this.a.a.b());
            Log.d("TrackManager", sb.toString());
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", this.a.e.v() + " removeMessages failed ", e);
                }
            }
            if (!this.a.g()) {
                try {
                    sendMessageDelayed(Message.obtain(this, 1), y.a(this.a.f.get(), this.a.k, (long) this.a.c));
                } catch (Exception e2) {
                    if (a.a) {
                        Log.e("TrackManager", this.a.e.v() + " sendMessageDelayed failed ", e2);
                    }
                }
            }
        }

        public void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i = message.what;
            if (i == 2 || i == 3) {
                b();
                if (a.a) {
                    a("触发上报（report result）当前 Event 数量：");
                }
                a();
            } else if (i == 5) {
                if (a.a) {
                    a("触发删除 当前 Event 数量：");
                }
                this.a.a();
                sendMessageDelayed(Message.obtain(this, 5), 120000);
            } else if (i == 6) {
                Object obj = message.obj;
                e eVar = obj instanceof e ? (e) obj : null;
                if (a.a && !y.b((Object) eVar)) {
                    a(OooOOO0.OooO00o("收到 Event( ", eVar.b(), " )，当前 Event 数量："));
                }
                if (y.a(eVar) || this.a.f()) {
                    b();
                    if (a.a) {
                        a("触发上报（notice check）当前 Event 数量：");
                    }
                    a();
                }
            } else if (i != 7) {
                b();
                if (a.a) {
                    a("触发上报（timer）当前 Event 数量：");
                }
                a();
            } else {
                this.a.k();
                b();
                if (a.a) {
                    a("触发上报（flush）当前 Event 数量：");
                }
                a();
            }
        }

        private synchronized void a() {
            try {
                this.a.h();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", this.a.e.v() + " report failed ", e);
                }
            }
        }
    }

    public static final class a implements r {
        private final Handler a;

        /* renamed from: b  reason: collision with root package name */
        private final s f6038b;

        public a(Handler handler, s sVar) {
            this.a = handler;
            this.f6038b = sVar;
        }

        public void a(t tVar) {
            this.f6038b.b(tVar.a());
            this.f6038b.i();
            long unused = this.f6038b.k = 0;
            if (this.f6038b.f()) {
                Handler handler = this.a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (a.a) {
                Log.d("TrackManager", this.f6038b.e.v() + " report success " + tVar.a().size() + " 剩余事件数：" + this.f6038b.g.addAndGet(0) + " 个，数据库记录数：" + this.f6038b.a.b() + " 个");
            }
        }

        public void a(t tVar, int i, String str) {
            this.f6038b.a(tVar.a(), str);
            long unused = this.f6038b.k = System.currentTimeMillis();
            int c = this.f6038b.d();
            if (c <= 10) {
                this.a.removeMessages(3);
                Handler handler = this.a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) c) * 1000);
            }
            if (a.a) {
                Log.d("TrackManager", this.f6038b.e.v() + " report failed " + tVar.a().size() + " 剩余事件数：" + this.f6038b.g.addAndGet(0) + " 个，数据库记录数：" + this.f6038b.a.b() + " 个 连续失败次数： " + c);
            }
        }
    }

    private void a(List<i> list) {
        this.a.b(list);
    }

    /* access modifiers changed from: private */
    public void a() {
        if (!a.a) {
            int a2 = this.a.a();
            if (a.a) {
                Log.d("TrackManager", this.e.v() + " 删除无效数据的数量 = " + a2 + " 当前剩余事件数 = " + this.g.addAndGet(0) + " 数据库中剩余事件数 = " + this.a.b());
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(List<i> list, String str) {
        if (!y.b((List<?>) list)) {
            int i2 = 0;
            for (i next : list) {
                if (!y.b((Object) next)) {
                    boolean z = !next.g() && next.c() >= this.d;
                    boolean z2 = !next.h() && next.b() < System.currentTimeMillis();
                    if (z || z2) {
                        next.b(-1);
                    } else {
                        next.a(next.c() + 1);
                        next.b(3);
                        next.a(str);
                        i2++;
                    }
                }
            }
            this.a.a(list);
            this.g.addAndGet(i2);
        }
    }
}
