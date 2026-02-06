package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import android.widget.RemoteViews;
import com.squareup.picasso.a;
import com.squareup.picasso.v;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

public class Picasso {
    static final Handler HANDLER = new Handler(Looper.getMainLooper()) {
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 3) {
                int i2 = 0;
                if (i == 8) {
                    List list = (List) message.obj;
                    int size = list.size();
                    while (i2 < size) {
                        c cVar = (c) list.get(i2);
                        cVar.f6860b.complete(cVar);
                        i2++;
                    }
                } else if (i == 13) {
                    List list2 = (List) message.obj;
                    int size2 = list2.size();
                    while (i2 < size2) {
                        a aVar = (a) list2.get(i2);
                        aVar.a.resumeAction(aVar);
                        i2++;
                    }
                } else {
                    throw new AssertionError("Unknown handler message received: " + message.what);
                }
            } else {
                a aVar2 = (a) message.obj;
                if (aVar2.j().loggingEnabled) {
                    ag.a("Main", "canceled", aVar2.f6854b.a(), "target got garbage collected");
                }
                aVar2.a.cancelExistingRequest(aVar2.d());
            }
        }
    };
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    static final String TAG = "Picasso";
    static volatile Picasso singleton = null;
    final d cache;
    private final b cleanupThread;
    final Context context;
    final Bitmap.Config defaultBitmapConfig;
    final i dispatcher;
    boolean indicatorsEnabled;
    private final c listener;
    volatile boolean loggingEnabled;
    final ReferenceQueue<Object> referenceQueue;
    private final List<y> requestHandlers;
    private final f requestTransformer;
    boolean shutdown;
    final aa stats;
    final Map<Object, a> targetToAction;
    final Map<ImageView, h> targetToDeferredRequestCreator;

    public static class a {
        private final Context a;

        /* renamed from: b  reason: collision with root package name */
        private j f6849b;
        private ExecutorService c;
        private d d;
        private c e;
        private f f;
        private List<y> g;
        private Bitmap.Config h;
        private boolean i;
        private boolean j;

        public a(Context context) {
            if (context != null) {
                this.a = context.getApplicationContext();
                return;
            }
            throw new IllegalArgumentException("Context must not be null.");
        }

        public a a(Bitmap.Config config) {
            if (config != null) {
                this.h = config;
                return this;
            }
            throw new IllegalArgumentException("Bitmap config must not be null.");
        }

        public a a(j jVar) {
            if (jVar == null) {
                throw new IllegalArgumentException("Downloader must not be null.");
            } else if (this.f6849b == null) {
                this.f6849b = jVar;
                return this;
            } else {
                throw new IllegalStateException("Downloader already set.");
            }
        }

        public a a(ExecutorService executorService) {
            if (executorService == null) {
                throw new IllegalArgumentException("Executor service must not be null.");
            } else if (this.c == null) {
                this.c = executorService;
                return this;
            } else {
                throw new IllegalStateException("Executor service already set.");
            }
        }

        public Picasso a() {
            Context context = this.a;
            if (this.f6849b == null) {
                this.f6849b = ag.a(context);
            }
            if (this.d == null) {
                this.d = new m(context);
            }
            if (this.c == null) {
                this.c = new u();
            }
            if (this.f == null) {
                this.f = f.a;
            }
            aa aaVar = new aa(this.d);
            Context context2 = context;
            return new Picasso(context2, new i(context2, this.c, Picasso.HANDLER, this.f6849b, this.d, aaVar), this.d, this.e, this.f, this.g, aaVar, this.h, this.i, this.j);
        }
    }

    public static class b extends Thread {
        private final ReferenceQueue<Object> a;

        /* renamed from: b  reason: collision with root package name */
        private final Handler f6850b;

        public b(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.a = referenceQueue;
            this.f6850b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        public void a() {
            interrupt();
        }

        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a.C0288a aVar = (a.C0288a) this.a.remove(1000);
                    Message obtainMessage = this.f6850b.obtainMessage();
                    if (aVar != null) {
                        obtainMessage.what = 3;
                        obtainMessage.obj = aVar.a;
                        this.f6850b.sendMessage(obtainMessage);
                    } else {
                        obtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    this.f6850b.post(new Runnable() {
                        public void run() {
                            throw new RuntimeException(e);
                        }
                    });
                    return;
                }
            }
        }
    }

    public interface c {
        void a(Picasso picasso, Uri uri, Exception exc);
    }

    public enum d {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);
        
        final int d;

        private d(int i) {
            this.d = i;
        }
    }

    public enum e {
        LOW,
        NORMAL,
        HIGH
    }

    public interface f {
        public static final f a = new f() {
            public w a(w wVar) {
                return wVar;
            }
        };

        w a(w wVar);
    }

    public Picasso(Context context2, i iVar, d dVar, c cVar, f fVar, List<y> list, aa aaVar, Bitmap.Config config, boolean z, boolean z2) {
        this.context = context2;
        this.dispatcher = iVar;
        this.cache = dVar;
        this.listener = cVar;
        this.requestTransformer = fVar;
        this.defaultBitmapConfig = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new z(context2));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new f(context2));
        arrayList.add(new o(context2));
        arrayList.add(new g(context2));
        arrayList.add(new b(context2));
        arrayList.add(new k(context2));
        arrayList.add(new r(iVar.d, aaVar));
        this.requestHandlers = Collections.unmodifiableList(arrayList);
        this.stats = aaVar;
        this.targetToAction = new WeakHashMap();
        this.targetToDeferredRequestCreator = new WeakHashMap();
        this.indicatorsEnabled = z;
        this.loggingEnabled = z2;
        ReferenceQueue<Object> referenceQueue2 = new ReferenceQueue<>();
        this.referenceQueue = referenceQueue2;
        b bVar = new b(referenceQueue2, HANDLER);
        this.cleanupThread = bVar;
        bVar.start();
    }

    /* access modifiers changed from: private */
    public void cancelExistingRequest(Object obj) {
        h remove;
        ag.a();
        a remove2 = this.targetToAction.remove(obj);
        if (remove2 != null) {
            remove2.b();
            this.dispatcher.b(remove2);
        }
        if ((obj instanceof ImageView) && (remove = this.targetToDeferredRequestCreator.remove((ImageView) obj)) != null) {
            remove.a();
        }
    }

    private void deliverAction(Bitmap bitmap, d dVar, a aVar) {
        if (!aVar.f()) {
            if (!aVar.g()) {
                this.targetToAction.remove(aVar.d());
            }
            if (bitmap == null) {
                aVar.a();
                if (this.loggingEnabled) {
                    ag.a("Main", "errored", aVar.f6854b.a());
                }
            } else if (dVar != null) {
                aVar.a(bitmap, dVar);
                if (this.loggingEnabled) {
                    String a2 = aVar.f6854b.a();
                    ag.a("Main", "completed", a2, "from " + dVar);
                }
            } else {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
        }
    }

    public static void setSingletonInstance(Picasso picasso) {
        synchronized (Picasso.class) {
            try {
                if (singleton == null) {
                    singleton = picasso;
                } else {
                    throw new IllegalStateException("Singleton instance already exists.");
                }
            } catch (Throwable th) {
                Class<Picasso> cls = Picasso.class;
                throw th;
            }
        }
    }

    public static Picasso with(Context context2) {
        if (singleton == null) {
            synchronized (Picasso.class) {
                try {
                    if (singleton == null) {
                        singleton = new a(context2).a();
                    }
                } catch (Throwable th) {
                    Class<Picasso> cls = Picasso.class;
                    throw th;
                }
            }
        }
        return singleton;
    }

    public boolean areIndicatorsEnabled() {
        return this.indicatorsEnabled;
    }

    public void cancelRequest(ImageView imageView) {
        cancelExistingRequest(imageView);
    }

    public void cancelTag(Object obj) {
        ag.a();
        ArrayList arrayList = new ArrayList(this.targetToAction.values());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) arrayList.get(i);
            if (aVar.l().equals(obj)) {
                cancelExistingRequest(aVar.d());
            }
        }
    }

    public void complete(c cVar) {
        a i = cVar.i();
        List<a> k = cVar.k();
        boolean z = k != null && !k.isEmpty();
        if (i != null || z) {
            Uri uri = cVar.h().d;
            Exception l = cVar.l();
            Bitmap e2 = cVar.e();
            d m = cVar.m();
            if (i != null) {
                deliverAction(e2, m, i);
            }
            if (z) {
                int size = k.size();
                for (int i2 = 0; i2 < size; i2++) {
                    deliverAction(e2, m, k.get(i2));
                }
            }
            c cVar2 = this.listener;
            if (cVar2 != null && l != null) {
                cVar2.a(this, uri, l);
            }
        }
    }

    public void defer(ImageView imageView, h hVar) {
        this.targetToDeferredRequestCreator.put(imageView, hVar);
    }

    public void enqueueAndSubmit(a aVar) {
        Object d2 = aVar.d();
        if (!(d2 == null || this.targetToAction.get(d2) == aVar)) {
            cancelExistingRequest(d2);
            this.targetToAction.put(d2, aVar);
        }
        submit(aVar);
    }

    public List<y> getRequestHandlers() {
        return this.requestHandlers;
    }

    public ab getSnapshot() {
        return this.stats.f();
    }

    public void invalidate(Uri uri) {
        if (uri != null) {
            this.cache.b(uri.toString());
            return;
        }
        throw new IllegalArgumentException("uri == null");
    }

    @Deprecated
    public boolean isDebugging() {
        return areIndicatorsEnabled() && isLoggingEnabled();
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    public x load(int i) {
        if (i != 0) {
            return new x(this, (Uri) null, i);
        }
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }

    public void pauseTag(Object obj) {
        this.dispatcher.a(obj);
    }

    public Bitmap quickMemoryCacheCheck(String str) {
        Bitmap a2 = this.cache.a(str);
        aa aaVar = this.stats;
        if (a2 != null) {
            aaVar.a();
        } else {
            aaVar.b();
        }
        return a2;
    }

    public void resumeAction(a aVar) {
        Bitmap quickMemoryCacheCheck = p.a(aVar.e) ? quickMemoryCacheCheck(aVar.e()) : null;
        if (quickMemoryCacheCheck != null) {
            d dVar = d.MEMORY;
            deliverAction(quickMemoryCacheCheck, dVar, aVar);
            if (this.loggingEnabled) {
                String a2 = aVar.f6854b.a();
                ag.a("Main", "completed", a2, "from " + dVar);
                return;
            }
            return;
        }
        enqueueAndSubmit(aVar);
        if (this.loggingEnabled) {
            ag.a("Main", "resumed", aVar.f6854b.a());
        }
    }

    public void resumeTag(Object obj) {
        this.dispatcher.b(obj);
    }

    @Deprecated
    public void setDebugging(boolean z) {
        setIndicatorsEnabled(z);
    }

    public void setIndicatorsEnabled(boolean z) {
        this.indicatorsEnabled = z;
    }

    public void setLoggingEnabled(boolean z) {
        this.loggingEnabled = z;
    }

    public void shutdown() {
        if (this == singleton) {
            throw new UnsupportedOperationException("Default singleton instance cannot be shutdown.");
        } else if (!this.shutdown) {
            this.cache.c();
            this.cleanupThread.a();
            this.stats.c();
            this.dispatcher.a();
            for (h a2 : this.targetToDeferredRequestCreator.values()) {
                a2.a();
            }
            this.targetToDeferredRequestCreator.clear();
            this.shutdown = true;
        }
    }

    public void submit(a aVar) {
        this.dispatcher.a(aVar);
    }

    public w transformRequest(w wVar) {
        w a2 = this.requestTransformer.a(wVar);
        if (a2 != null) {
            return a2;
        }
        throw new IllegalStateException("Request transformer " + this.requestTransformer.getClass().getCanonicalName() + " returned null for " + wVar);
    }

    public void cancelRequest(RemoteViews remoteViews, int i) {
        cancelExistingRequest(new v.a(remoteViews, i));
    }

    public void invalidate(File file) {
        if (file != null) {
            invalidate(Uri.fromFile(file));
            return;
        }
        throw new IllegalArgumentException("file == null");
    }

    public x load(Uri uri) {
        return new x(this, uri, 0);
    }

    public void cancelRequest(ac acVar) {
        cancelExistingRequest(acVar);
    }

    public void invalidate(String str) {
        if (str != null) {
            invalidate(Uri.parse(str));
            return;
        }
        throw new IllegalArgumentException("path == null");
    }

    public x load(File file) {
        return file == null ? new x(this, (Uri) null, 0) : load(Uri.fromFile(file));
    }

    public x load(String str) {
        if (str == null) {
            return new x(this, (Uri) null, 0);
        }
        if (str.trim().length() != 0) {
            return load(Uri.parse(str));
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }
}
