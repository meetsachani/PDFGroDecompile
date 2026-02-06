package com.mbridge.msdk.foundation.same.task;

import android.content.Context;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.q0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class b {
    ThreadPoolExecutor a;

    /* renamed from: b  reason: collision with root package name */
    HashMap<Long, a> f5611b;
    WeakReference<Context> c;

    public class a implements a.C0179a {
        final /* synthetic */ a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.C0179a f5612b;

        public a(a aVar, a.C0179a aVar2) {
            this.a = aVar;
            this.f5612b = aVar2;
        }

        public void a(a.b bVar) {
            if (bVar == a.b.CANCEL) {
                b.this.f5611b.remove(Long.valueOf(this.a.getId()));
            } else if (bVar == a.b.FINISH) {
                b.this.f5611b.remove(Long.valueOf(this.a.getId()));
            } else if (bVar == a.b.RUNNING && b.this.c.get() == null) {
                b.this.a();
            }
            a.C0179a aVar = this.f5612b;
            if (aVar != null) {
                aVar.a(bVar);
            }
        }
    }

    public b(Context context, int i) {
        if (q0.a().a("c_t_l_t_p", true)) {
            this.a = c.b();
        } else {
            if (i == 0) {
                this.a = new ThreadPoolExecutor(1, 5, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            } else {
                this.a = new ThreadPoolExecutor(i, (i * 2) + 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            }
            this.a.allowCoreThreadTimeOut(true);
        }
        this.f5611b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }

    public void a(a aVar) {
        a(aVar, (a.C0179a) null);
        this.a.execute(aVar);
    }

    public void b(a aVar, a.C0179a aVar2) {
        a(aVar, aVar2);
        this.a.execute(aVar);
    }

    private synchronized void a(a aVar, a.C0179a aVar2) {
        this.f5611b.put(Long.valueOf(aVar.getId()), aVar);
        aVar.setOnStateChangeListener(new a(aVar, aVar2));
    }

    public synchronized void a() {
        try {
            for (Map.Entry<Long, a> value : this.f5611b.entrySet()) {
                ((a) value.getValue()).cancel();
            }
            this.f5611b.clear();
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public b(Context context) {
        if (q0.a().a("c_t_l_t_p", true)) {
            this.a = c.b();
        } else {
            if (q0.a().a("c_t_p_t_l", true)) {
                int availableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
                this.a = new ThreadPoolExecutor(availableProcessors, availableProcessors, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            } else {
                this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            }
            this.a.allowCoreThreadTimeOut(true);
        }
        this.f5611b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }
}
