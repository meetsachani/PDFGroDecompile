package com.inmobi.media;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.appevents.HISPj7KHQ7;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.mbridge.msdk.foundation.entity.b;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r1  reason: case insensitive filesystem */
public final class C5984r1 implements J2 {
    public static final C5984r1 a;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f4562b = new Object();
    public static AdConfig.AssetCacheConfig c;
    public static AdConfig.VastVideoConfig d;
    public static final ExecutorService e;
    public static final ThreadPoolExecutor f;
    public static C5926n1 g;
    public static HandlerThread h;
    public static final AtomicBoolean i = new AtomicBoolean(false);
    public static final AtomicBoolean j = new AtomicBoolean(false);
    public static final ConcurrentHashMap k = new ConcurrentHashMap(2, 0.9f, 2);
    public static final ArrayList l = new ArrayList();
    public static final AtomicBoolean m = new AtomicBoolean(true);
    public static final C5956p1 n = C5956p1.a;
    public static final C5971q1 o = new C5971q1();

    static {
        C5984r1 r1Var = new C5984r1();
        a = r1Var;
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a(b.JSON_KEY_ADS, Kb.b(), r1Var);
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        AdConfig adConfig = (AdConfig) a2;
        c = adConfig.getAssetCacheConfig();
        d = adConfig.getVastVideo();
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(new C5960p5("r1".concat("-AP")));
        C8255OooO0o0.OooOO0o(newCachedThreadPool, "newCachedThreadPool(...)");
        e = newCachedThreadPool;
        int i2 = C5914m4.a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5, TimeUnit.SECONDS, new LinkedBlockingDeque(), new C5960p5("r1".concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f = threadPoolExecutor;
        HandlerThread handlerThread = new HandlerThread("assetFetcher");
        h = handlerThread;
        C5974q4.a(handlerThread, "assetFetcher");
        HandlerThread handlerThread2 = h;
        C8255OooO0o0.OooOO0(handlerThread2);
        Looper looper = handlerThread2.getLooper();
        C8255OooO0o0.OooOO0o(looper, "getLooper(...)");
        g = new C5926n1(looper, r1Var);
    }

    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        if (config instanceof AdConfig) {
            AdConfig adConfig = (AdConfig) config;
            c = adConfig.getAssetCacheConfig();
            d = adConfig.getVastVideo();
            return;
        }
        c = null;
        d = null;
    }

    public final void b(C5864j jVar) {
        C5864j jVar2 = jVar;
        String str = jVar2.c;
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (str == null || str.length() == 0 || assetCacheConfig == null) {
            return;
        }
        File file = new File(str);
        long min = Math.min((jVar2.g - jVar2.e) + System.currentTimeMillis(), (assetCacheConfig.getTimeToLive() * ((long) 1000)) + System.currentTimeMillis());
        long currentTimeMillis = System.currentTimeMillis();
        long currentTimeMillis2 = System.currentTimeMillis();
        String str2 = jVar2.f4515b;
        int maxRetries = assetCacheConfig.getMaxRetries();
        long j2 = jVar2.h;
        C8255OooO0o0.OooOOO0(str2, "url");
        C5864j jVar3 = new C5864j(new Random().nextInt() & Integer.MAX_VALUE, str2, str, maxRetries, currentTimeMillis, currentTimeMillis2, min, j2);
        jVar3.e = System.currentTimeMillis();
        Db.a().a(jVar3);
        long j3 = jVar2.e;
        jVar3.j = C5894l.a(jVar, file, j3, j3);
        jVar3.i = true;
        a(jVar3, (byte) -1);
    }

    public final synchronized void c(String str) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            C5879k kVar = (C5879k) l.get(i2);
            Iterator it2 = kVar.h.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (C8255OooO0o0.OooO0o(((C6105za) it2.next()).f4600b, str)) {
                        kVar.f4521b++;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
    }

    public final synchronized void d(String str) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            C5879k kVar = (C5879k) l.get(i2);
            Set set = kVar.h;
            HashSet hashSet = kVar.e;
            Iterator it2 = set.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (C8255OooO0o0.OooO0o(((C6105za) it2.next()).f4600b, str)) {
                    if (!hashSet.contains(str)) {
                        kVar.e.add(str);
                        kVar.a++;
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x000f A[Catch:{ Exception -> 0x0031, all -> 0x002f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void e() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x002f }
            r0.<init>()     // Catch:{ all -> 0x002f }
            java.util.ArrayList r1 = l     // Catch:{ all -> 0x002f }
            int r1 = r1.size()     // Catch:{ all -> 0x002f }
            r2 = 0
        L_0x000d:
            if (r2 >= r1) goto L_0x0047
            java.util.ArrayList r3 = l     // Catch:{ all -> 0x002f }
            java.lang.Object r3 = r3.get(r2)     // Catch:{ all -> 0x002f }
            com.inmobi.media.k r3 = (com.inmobi.media.C5879k) r3     // Catch:{ all -> 0x002f }
            int r4 = r3.a     // Catch:{ all -> 0x002f }
            java.util.Set r5 = r3.h     // Catch:{ all -> 0x002f }
            int r5 = r5.size()     // Catch:{ all -> 0x002f }
            if (r4 != r5) goto L_0x0044
            java.lang.ref.WeakReference r4 = r3.d     // Catch:{ Exception -> 0x0031 }
            java.lang.Object r4 = r4.get()     // Catch:{ Exception -> 0x0031 }
            com.inmobi.media.s1 r4 = (com.inmobi.media.C5998s1) r4     // Catch:{ Exception -> 0x0031 }
            if (r4 == 0) goto L_0x0033
            r4.a(r3)     // Catch:{ Exception -> 0x0031 }
            goto L_0x0033
        L_0x002f:
            r0 = move-exception
            goto L_0x004c
        L_0x0031:
            r3 = move-exception
            goto L_0x0037
        L_0x0033:
            r0.add(r3)     // Catch:{ Exception -> 0x0031 }
            goto L_0x0044
        L_0x0037:
            com.inmobi.media.w5 r4 = com.inmobi.media.C6058w5.a     // Catch:{ all -> 0x002f }
            java.lang.String r4 = "event"
            com.inmobi.media.d2 r3 = com.inmobi.media.C5765c5.a(r3, r4)     // Catch:{ all -> 0x002f }
            com.inmobi.media.g6 r4 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x002f }
            r4.a((com.inmobi.media.C5777d2) r3)     // Catch:{ all -> 0x002f }
        L_0x0044:
            int r2 = r2 + 1
            goto L_0x000d
        L_0x0047:
            r6.b((java.util.ArrayList) r0)     // Catch:{ all -> 0x002f }
            monitor-exit(r6)
            return
        L_0x004c:
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5984r1.e():void");
    }

    public final synchronized void a(C5864j jVar) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            C5879k kVar = (C5879k) l.get(i2);
            Iterator it2 = kVar.h.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (C8255OooO0o0.OooO0o(((C6105za) it2.next()).f4600b, jVar.f4515b)) {
                    if (!kVar.g.contains(jVar)) {
                        kVar.g.add(jVar);
                    }
                }
            }
        }
    }

    public final void c() {
        if (m.get()) {
            j.set(false);
            if (C5964p9.a(false) != null) {
                C5842h7 f2 = Kb.f();
                C5956p1 p1Var = n;
                f2.a((Function1) p1Var);
                Kb.f().a(new int[]{10, 2, 1}, (Function1) p1Var);
                return;
            }
            synchronized (f4562b) {
                try {
                    if (i.compareAndSet(false, true)) {
                        if (h == null) {
                            HandlerThread handlerThread = new HandlerThread("assetFetcher");
                            h = handlerThread;
                            C5974q4.a(handlerThread, "assetFetcher");
                        }
                        if (g == null) {
                            HandlerThread handlerThread2 = h;
                            C8255OooO0o0.OooOO0(handlerThread2);
                            Looper looper = handlerThread2.getLooper();
                            C8255OooO0o0.OooOO0o(looper, "getLooper(...)");
                            g = new C5926n1(looper, this);
                        }
                        if (Db.a().b().isEmpty()) {
                            d();
                        } else {
                            C5842h7 f3 = Kb.f();
                            C5956p1 p1Var2 = n;
                            f3.a((Function1) p1Var2);
                            Kb.f().a(new int[]{10, 2, 1}, (Function1) p1Var2);
                            C5926n1 n1Var = g;
                            C8255OooO0o0.OooOO0(n1Var);
                            n1Var.sendEmptyMessage(1);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void d() {
        if (m.get()) {
            synchronized (f4562b) {
                try {
                    i.set(false);
                    k.clear();
                    HandlerThread handlerThread = h;
                    if (handlerThread != null) {
                        handlerThread.getLooper().quit();
                        handlerThread.interrupt();
                        h = null;
                        g = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x019d, code lost:
        r1 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01a1, code lost:
        r11 = r2;
        r8 = r9;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01a5, code lost:
        r11 = r2;
        r8 = r9;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01a9, code lost:
        r11 = r2;
        r8 = r9;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01ad, code lost:
        r11 = r2;
        r8 = r9;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01b1, code lost:
        r11 = r2;
        r8 = r9;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x01b5, code lost:
        r11 = r2;
        r8 = r9;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        r0.l = 4;
        r0.d = 0;
        com.inmobi.media.C5909m.a(r6, r3, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0125, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r8.a.a(r0);
        r9 = r1;
        r11 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0130, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0131, code lost:
        r9 = r1;
        r11 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0135, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x013b, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0141, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0147, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x014d, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0153, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0162, code lost:
        r8 = r9;
        r1.flush();
        r3.disconnect();
        r14 = android.os.SystemClock.elapsedRealtime();
        r7 = new com.inmobi.media.C5919m9();
        r7.e = r3.getHeaderFields();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0178, code lost:
        r9 = r1;
        r11 = r2;
        r16 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
        r0.j = com.inmobi.media.C5894l.a(r19, r6, r12, r14);
        r0.k = r14 - r12;
        r1 = r8.a;
        r2 = r16.getAbsolutePath();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, "getAbsolutePath(...)");
        r1.a(r7, r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x019c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0130 A[Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:55:0x0103] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(com.inmobi.media.C5864j r19, com.inmobi.media.C5896l1 r20) {
        /*
            r0 = r19
            r1 = r20
            r7 = 1
            java.util.concurrent.ConcurrentHashMap r2 = k
            java.lang.String r3 = r0.f4515b
            java.lang.Object r2 = r2.putIfAbsent(r3, r0)
            com.inmobi.media.j r2 = (com.inmobi.media.C5864j) r2
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r3 = d
            r8 = 0
            if (r2 != 0) goto L_0x0258
            if (r3 == 0) goto L_0x0258
            com.inmobi.media.m r9 = new com.inmobi.media.m
            r9.<init>(r1)
            long r4 = r3.getVastMaxAssetSize()
            java.util.List r2 = r3.getAllowedContentType()
            java.lang.String r3 = "allowedContentType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            com.inmobi.media.c4 r3 = com.inmobi.media.C5964p9.a((boolean) r8)
            r10 = 5
            if (r3 == 0) goto L_0x0037
            r0.l = r10
            r1.a(r0)
        L_0x0034:
            r2 = r7
            goto L_0x0257
        L_0x0037:
            java.lang.String r3 = r0.f4515b
            java.lang.String r6 = ""
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r6)
            if (r3 != 0) goto L_0x0049
            java.lang.String r3 = r0.f4515b
            boolean r3 = android.webkit.URLUtil.isValidUrl(r3)
            if (r3 != 0) goto L_0x004c
        L_0x0049:
            r2 = r7
            goto L_0x0251
        L_0x004c:
            java.lang.String[] r1 = new java.lang.String[r8]
            java.lang.Object[] r1 = r2.toArray(r1)
            java.lang.String[] r1 = (java.lang.String[]) r1
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.net.URL r3 = new java.net.URL     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.lang.String r6 = r0.f4515b     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r3.<init>(r6)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.net.URLConnection r3 = r3.openConnection()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.lang.String r6 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r6)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.lang.String r6 = "GET"
            r3.setRequestMethod(r6)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r6 = 60000(0xea60, float:8.4078E-41)
            r3.setConnectTimeout(r6)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r3.setReadTimeout(r6)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            int r6 = r3.getResponseCode()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r14 = 400(0x190, float:5.6E-43)
            if (r6 >= r14) goto L_0x00c2
            java.lang.String r6 = r3.getContentType()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            kotlin.jvm.internal.Ref$BooleanRef r14 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r14.<init>()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            int r15 = r1.length     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r2 = r8
        L_0x008b:
            if (r2 >= r15) goto L_0x00b3
            r11 = r1[r2]     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            if (r6 == 0) goto L_0x00b1
            boolean r11 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r11, r6, r7)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            if (r11 == 0) goto L_0x00b1
            r14.element = r7     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            goto L_0x00b3
        L_0x009a:
            r0 = move-exception
            r1 = 0
            r2 = 0
            goto L_0x024a
        L_0x009f:
            r8 = r9
            goto L_0x01f2
        L_0x00a2:
            r8 = r9
            goto L_0x0203
        L_0x00a5:
            r8 = r9
            goto L_0x020f
        L_0x00a8:
            r8 = r9
            goto L_0x021b
        L_0x00ab:
            r8 = r9
            goto L_0x0228
        L_0x00ae:
            r8 = r9
            goto L_0x0235
        L_0x00b1:
            int r2 = r2 + r7
            goto L_0x008b
        L_0x00b3:
            boolean r1 = r14.element     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            if (r1 != 0) goto L_0x00c2
            r1 = 3
            r0.l = r1     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r0.d = r8     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            com.inmobi.media.l1 r1 = r9.a     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r1.a(r0)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            goto L_0x00db
        L_0x00c2:
            int r1 = r3.getContentLength()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            long r1 = (long) r1     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r14 = 0
            int r6 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            r11 = 4
            if (r6 < 0) goto L_0x00df
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L_0x00df
            r0.l = r11     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r0.d = r8     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            com.inmobi.media.l1 r1 = r9.a     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            r1.a(r0)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
        L_0x00db:
            boolean r0 = com.inmobi.media.C5964p9.a
            goto L_0x0034
        L_0x00df:
            r3.connect()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            com.inmobi.media.Kb r1 = com.inmobi.media.Kb.a     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.lang.String r2 = r0.f4515b     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.io.File r6 = r1.a((java.lang.String) r2)     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            boolean r1 = r6.exists()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            if (r1 == 0) goto L_0x00f3
            r6.delete()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
        L_0x00f3:
            java.io.InputStream r2 = r3.getInputStream()     // Catch:{ SocketTimeoutException -> 0x00ae, FileNotFoundException -> 0x00ab, MalformedURLException -> 0x00a8, ProtocolException -> 0x00a5, IOException -> 0x00a2, Exception -> 0x009f, all -> 0x009a }
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch:{ SocketTimeoutException -> 0x01e3, FileNotFoundException -> 0x01e0, MalformedURLException -> 0x01dd, ProtocolException -> 0x01da, IOException -> 0x01d7, Exception -> 0x01d4, all -> 0x01cf }
            java.io.FileOutputStream r14 = new java.io.FileOutputStream     // Catch:{ SocketTimeoutException -> 0x01e3, FileNotFoundException -> 0x01e0, MalformedURLException -> 0x01dd, ProtocolException -> 0x01da, IOException -> 0x01d7, Exception -> 0x01d4, all -> 0x01cf }
            r14.<init>(r6)     // Catch:{ SocketTimeoutException -> 0x01e3, FileNotFoundException -> 0x01e0, MalformedURLException -> 0x01dd, ProtocolException -> 0x01da, IOException -> 0x01d7, Exception -> 0x01d4, all -> 0x01cf }
            r1.<init>(r14)     // Catch:{ SocketTimeoutException -> 0x01e3, FileNotFoundException -> 0x01e0, MalformedURLException -> 0x01dd, ProtocolException -> 0x01da, IOException -> 0x01d7, Exception -> 0x01d4, all -> 0x01cf }
            r14 = 1024(0x400, float:1.435E-42)
            byte[] r14 = new byte[r14]     // Catch:{ SocketTimeoutException -> 0x01b5, FileNotFoundException -> 0x01b1, MalformedURLException -> 0x01ad, ProtocolException -> 0x01a9, IOException -> 0x01a5, Exception -> 0x01a1, all -> 0x0130 }
            kotlin.jvm.internal.Ref$IntRef r15 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ SocketTimeoutException -> 0x01b5, FileNotFoundException -> 0x01b1, MalformedURLException -> 0x01ad, ProtocolException -> 0x01a9, IOException -> 0x01a5, Exception -> 0x01a1, all -> 0x0130 }
            r15.<init>()     // Catch:{ SocketTimeoutException -> 0x01b5, FileNotFoundException -> 0x01b1, MalformedURLException -> 0x01ad, ProtocolException -> 0x01a9, IOException -> 0x01a5, Exception -> 0x01a1, all -> 0x0130 }
            r16 = 0
        L_0x010c:
            int r7 = r2.read(r14)     // Catch:{ SocketTimeoutException -> 0x01b5, FileNotFoundException -> 0x01b1, MalformedURLException -> 0x01ad, ProtocolException -> 0x01a9, IOException -> 0x01a5, Exception -> 0x01a1, all -> 0x0130 }
            r15.element = r7     // Catch:{ SocketTimeoutException -> 0x01b5, FileNotFoundException -> 0x01b1, MalformedURLException -> 0x01ad, ProtocolException -> 0x01a9, IOException -> 0x01a5, Exception -> 0x01a1, all -> 0x0130 }
            if (r7 <= 0) goto L_0x0162
            r18 = r9
            long r8 = (long) r7
            long r16 = r16 + r8
            int r8 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x0159
            r0.l = r11     // Catch:{ SocketTimeoutException -> 0x0153, FileNotFoundException -> 0x014d, MalformedURLException -> 0x0147, ProtocolException -> 0x0141, IOException -> 0x013b, Exception -> 0x0135, all -> 0x0130 }
            r4 = 0
            r0.d = r4     // Catch:{ SocketTimeoutException -> 0x0153, FileNotFoundException -> 0x014d, MalformedURLException -> 0x0147, ProtocolException -> 0x0141, IOException -> 0x013b, Exception -> 0x0135, all -> 0x0130 }
            com.inmobi.media.C5909m.a(r6, r3, r1)     // Catch:{ SocketTimeoutException -> 0x0153, FileNotFoundException -> 0x014d, MalformedURLException -> 0x0147, ProtocolException -> 0x0141, IOException -> 0x013b, Exception -> 0x0135, all -> 0x0130 }
            r8 = r18
            com.inmobi.media.l1 r3 = r8.a     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r3.a(r0)     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r9 = r1
            r11 = r2
            goto L_0x0198
        L_0x0130:
            r0 = move-exception
            r9 = r1
            r11 = r2
            goto L_0x019d
        L_0x0135:
            r8 = r18
        L_0x0137:
            r9 = r1
            r11 = r2
            goto L_0x01b9
        L_0x013b:
            r8 = r18
        L_0x013d:
            r9 = r1
            r11 = r2
            goto L_0x01bd
        L_0x0141:
            r8 = r18
        L_0x0143:
            r9 = r1
            r11 = r2
            goto L_0x01c0
        L_0x0147:
            r8 = r18
        L_0x0149:
            r9 = r1
            r11 = r2
            goto L_0x01c3
        L_0x014d:
            r8 = r18
        L_0x014f:
            r9 = r1
            r11 = r2
            goto L_0x01c7
        L_0x0153:
            r8 = r18
        L_0x0155:
            r9 = r1
            r11 = r2
            goto L_0x01cb
        L_0x0159:
            r8 = r18
            r9 = 0
            r1.write(r14, r9, r7)     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r9 = r8
            r8 = 0
            goto L_0x010c
        L_0x0162:
            r8 = r9
            r1.flush()     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r3.disconnect()     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            com.inmobi.media.m9 r7 = new com.inmobi.media.m9     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r7.<init>()     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            java.util.Map r3 = r3.getHeaderFields()     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r7.e = r3     // Catch:{ SocketTimeoutException -> 0x0155, FileNotFoundException -> 0x014f, MalformedURLException -> 0x0149, ProtocolException -> 0x0143, IOException -> 0x013d, Exception -> 0x0137, all -> 0x0130 }
            r9 = r1
            r1 = r19
            r11 = r2
            r2 = r6
            r3 = r12
            r16 = r6
            r5 = r14
            java.lang.String r1 = com.inmobi.media.C5894l.a(r1, r2, r3, r5)     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
            r0.j = r1     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
            long r14 = r14 - r12
            r0.k = r14     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
            java.lang.String r2 = r16.getAbsolutePath()     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
            java.lang.String r3 = "getAbsolutePath(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
            r1.a(r7, r2, r0)     // Catch:{ SocketTimeoutException -> 0x01cb, FileNotFoundException -> 0x01c7, MalformedURLException -> 0x01c3, ProtocolException -> 0x01c0, IOException -> 0x01bd, Exception -> 0x01b9, all -> 0x019c }
        L_0x0198:
            r1 = r9
        L_0x0199:
            r2 = r11
            goto L_0x0242
        L_0x019c:
            r0 = move-exception
        L_0x019d:
            r1 = r9
        L_0x019e:
            r2 = r11
            goto L_0x024a
        L_0x01a1:
            r11 = r2
            r8 = r9
            r9 = r1
            goto L_0x01b9
        L_0x01a5:
            r11 = r2
            r8 = r9
            r9 = r1
            goto L_0x01bd
        L_0x01a9:
            r11 = r2
            r8 = r9
            r9 = r1
            goto L_0x01c0
        L_0x01ad:
            r11 = r2
            r8 = r9
            r9 = r1
            goto L_0x01c3
        L_0x01b1:
            r11 = r2
            r8 = r9
            r9 = r1
            goto L_0x01c7
        L_0x01b5:
            r11 = r2
            r8 = r9
            r9 = r1
            goto L_0x01cb
        L_0x01b9:
            r2 = r9
            r1 = 0
            goto L_0x01f6
        L_0x01bd:
            r2 = r9
            goto L_0x0206
        L_0x01c0:
            r2 = r9
            goto L_0x0212
        L_0x01c3:
            r2 = r9
            r1 = 1
            goto L_0x021f
        L_0x01c7:
            r2 = r9
            r1 = 2
            goto L_0x022c
        L_0x01cb:
            r2 = r9
            r1 = 2
            goto L_0x0239
        L_0x01cf:
            r0 = move-exception
            r11 = r2
            r1 = 0
            goto L_0x024a
        L_0x01d4:
            r11 = r2
            r8 = r9
            goto L_0x01e6
        L_0x01d7:
            r11 = r2
            r8 = r9
            goto L_0x01e8
        L_0x01da:
            r11 = r2
            r8 = r9
            goto L_0x01ea
        L_0x01dd:
            r11 = r2
            r8 = r9
            goto L_0x01ec
        L_0x01e0:
            r11 = r2
            r8 = r9
            goto L_0x01ee
        L_0x01e3:
            r11 = r2
            r8 = r9
            goto L_0x01f0
        L_0x01e6:
            r2 = r11
            goto L_0x01f3
        L_0x01e8:
            r2 = r11
            goto L_0x0204
        L_0x01ea:
            r2 = r11
            goto L_0x0210
        L_0x01ec:
            r2 = r11
            goto L_0x021c
        L_0x01ee:
            r2 = r11
            goto L_0x0229
        L_0x01f0:
            r2 = r11
            goto L_0x0236
        L_0x01f2:
            r2 = 0
        L_0x01f3:
            r11 = r2
            r1 = 0
            r2 = 0
        L_0x01f6:
            r0.a(r1)     // Catch:{ all -> 0x0200 }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ all -> 0x0200 }
            r1.a(r0)     // Catch:{ all -> 0x0200 }
        L_0x01fe:
            r1 = r2
            goto L_0x0199
        L_0x0200:
            r0 = move-exception
            r1 = r2
            goto L_0x019e
        L_0x0203:
            r2 = 0
        L_0x0204:
            r11 = r2
            r2 = 0
        L_0x0206:
            r0.a(r10)     // Catch:{ all -> 0x0200 }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ all -> 0x0200 }
            r1.a(r0)     // Catch:{ all -> 0x0200 }
            goto L_0x01fe
        L_0x020f:
            r2 = 0
        L_0x0210:
            r11 = r2
            r2 = 0
        L_0x0212:
            r0.a(r10)     // Catch:{ all -> 0x0200 }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ all -> 0x0200 }
            r1.a(r0)     // Catch:{ all -> 0x0200 }
            goto L_0x01fe
        L_0x021b:
            r2 = 0
        L_0x021c:
            r11 = r2
            r1 = 1
            r2 = 0
        L_0x021f:
            r0.a(r1)     // Catch:{ all -> 0x0200 }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ all -> 0x0200 }
            r1.a(r0)     // Catch:{ all -> 0x0200 }
            goto L_0x01fe
        L_0x0228:
            r2 = 0
        L_0x0229:
            r11 = r2
            r1 = 2
            r2 = 0
        L_0x022c:
            r0.a(r1)     // Catch:{ all -> 0x0200 }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ all -> 0x0200 }
            r1.a(r0)     // Catch:{ all -> 0x0200 }
            goto L_0x01fe
        L_0x0235:
            r2 = 0
        L_0x0236:
            r11 = r2
            r1 = 2
            r2 = 0
        L_0x0239:
            r0.a(r1)     // Catch:{ all -> 0x0200 }
            com.inmobi.media.l1 r1 = r8.a     // Catch:{ all -> 0x0200 }
            r1.a(r0)     // Catch:{ all -> 0x0200 }
            goto L_0x01fe
        L_0x0242:
            com.inmobi.media.C5964p9.a((java.io.Closeable) r2)
            com.inmobi.media.C5964p9.a((java.io.Closeable) r1)
            r2 = 1
            goto L_0x0257
        L_0x024a:
            com.inmobi.media.C5964p9.a((java.io.Closeable) r2)
            com.inmobi.media.C5964p9.a((java.io.Closeable) r1)
            throw r0
        L_0x0251:
            r0.a(r2)
            r1.a(r0)
        L_0x0257:
            return r2
        L_0x0258:
            r0 = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5984r1.a(com.inmobi.media.j, com.inmobi.media.l1):boolean");
    }

    public final synchronized void b(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            l.remove(arrayList.get(i2));
        }
    }

    public static void b() {
        ArrayList a2 = Db.a().a();
        long j2 = 0;
        if (!a2.isEmpty()) {
            Iterator it2 = a2.iterator();
            while (it2.hasNext()) {
                String str = ((C5864j) it2.next()).c;
                if (str != null) {
                    j2 += new File(str).length();
                }
            }
        }
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (assetCacheConfig != null) {
            assetCacheConfig.getMaxCacheSize();
            if (j2 > assetCacheConfig.getMaxCacheSize()) {
                C5881k1 a3 = Db.a();
                a3.getClass();
                ArrayList a4 = R1.a(a3, (String) null, (String[]) null, (String) null, (String) null, "ts ASC ", 1, 15);
                C5864j jVar = a4.isEmpty() ? null : (C5864j) a4.get(0);
                if (jVar != null) {
                    if (m.get()) {
                        C5881k1 a5 = Db.a();
                        a5.getClass();
                        a5.a("id = ?", new String[]{String.valueOf(jVar.a)});
                        String str2 = jVar.c;
                        if (str2 != null) {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                    b();
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void b(C5879k kVar) {
        C8255OooO0o0.OooOOO0(kVar, "$assetBatch");
        synchronized (a) {
            ArrayList arrayList = l;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
        }
        kVar.h.size();
        for (C6105za zaVar : kVar.h) {
            String str = zaVar.f4600b;
            C5984r1 r1Var = a;
            C5864j a2 = Db.a().a(str);
            if (a2 == null || !a2.a()) {
                a(str);
            } else {
                r1Var.b(a2);
            }
        }
    }

    public static final void b(C5879k kVar, String str) {
        C8255OooO0o0.OooOOO0(kVar, "$assetBatch");
        C8255OooO0o0.OooOOO0(str, "$adType");
        synchronized (a) {
            ArrayList arrayList = l;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
        }
        kVar.h.size();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (C6105za zaVar : kVar.h) {
            String str2 = zaVar.f4600b;
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (str2.subSequence(i2, length + 1).toString().length() <= 0 || zaVar.a != 2) {
                arrayList3.add(zaVar.f4600b);
            } else {
                arrayList2.add(zaVar.f4600b);
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Context d2 = Kb.d();
                if (d2 != null) {
                    R9 r9 = R9.a;
                    RequestCreator load = r9.a(d2).load(str3);
                    Object a2 = r9.a((InvocationHandler) new C5941o1(countDownLatch, str3, elapsedRealtime, str));
                    load.fetch(a2 instanceof Callback ? (Callback) a2 : null);
                }
            } catch (Exception unused) {
                countDownLatch.countDown();
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException unused2) {
        }
        C5984r1 r1Var = a;
        r1Var.e();
        r1Var.a((byte) 0);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            String str4 = (String) it3.next();
            C5984r1 r1Var2 = a;
            C5864j a3 = Db.a().a(str4);
            if (a3 == null || !a3.a()) {
                a(str4);
            } else {
                r1Var2.b(a3);
            }
        }
    }

    public final synchronized void a(C5864j jVar, byte b2) {
        a(jVar);
        k.remove(jVar.f4515b);
        if (b2 == -1) {
            d(jVar.f4515b);
            e();
            return;
        }
        c(jVar.f4515b);
        a(b2);
    }

    public static final void b(String str) {
        C8255OooO0o0.OooOOO0(str, "$remoteUrl");
        C5864j a2 = Db.a().a(str);
        if (a2 == null) {
            return;
        }
        if (a2.a()) {
            a.b(a2);
        } else {
            a(a2, (C5896l1) o);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x000f A[Catch:{ Exception -> 0x002b, all -> 0x0029 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a(byte r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0029 }
            r0.<init>()     // Catch:{ all -> 0x0029 }
            java.util.ArrayList r1 = l     // Catch:{ all -> 0x0029 }
            int r1 = r1.size()     // Catch:{ all -> 0x0029 }
            r2 = 0
        L_0x000d:
            if (r2 >= r1) goto L_0x0041
            java.util.ArrayList r3 = l     // Catch:{ all -> 0x0029 }
            java.lang.Object r3 = r3.get(r2)     // Catch:{ all -> 0x0029 }
            com.inmobi.media.k r3 = (com.inmobi.media.C5879k) r3     // Catch:{ all -> 0x0029 }
            int r4 = r3.f4521b     // Catch:{ all -> 0x0029 }
            if (r4 <= 0) goto L_0x003e
            java.lang.ref.WeakReference r4 = r3.d     // Catch:{ Exception -> 0x002b }
            java.lang.Object r4 = r4.get()     // Catch:{ Exception -> 0x002b }
            com.inmobi.media.s1 r4 = (com.inmobi.media.C5998s1) r4     // Catch:{ Exception -> 0x002b }
            if (r4 == 0) goto L_0x002d
            r4.a(r3, r6)     // Catch:{ Exception -> 0x002b }
            goto L_0x002d
        L_0x0029:
            r6 = move-exception
            goto L_0x0046
        L_0x002b:
            r3 = move-exception
            goto L_0x0031
        L_0x002d:
            r0.add(r3)     // Catch:{ Exception -> 0x002b }
            goto L_0x003e
        L_0x0031:
            com.inmobi.media.w5 r4 = com.inmobi.media.C6058w5.a     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = "event"
            com.inmobi.media.d2 r3 = com.inmobi.media.C5765c5.a(r3, r4)     // Catch:{ all -> 0x0029 }
            com.inmobi.media.g6 r4 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x0029 }
            r4.a((com.inmobi.media.C5777d2) r3)     // Catch:{ all -> 0x0029 }
        L_0x003e:
            int r2 = r2 + 1
            goto L_0x000d
        L_0x0041:
            r5.b((java.util.ArrayList) r0)     // Catch:{ all -> 0x0029 }
            monitor-exit(r5)
            return
        L_0x0046:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5984r1.a(byte):void");
    }

    public static void a() {
        if (m.get()) {
            synchronized (f4562b) {
                try {
                    ArrayList a2 = Db.a().a();
                    if (!a2.isEmpty()) {
                        Iterator it2 = a2.iterator();
                        while (it2.hasNext()) {
                            C5864j jVar = (C5864j) it2.next();
                            jVar.getClass();
                            if (System.currentTimeMillis() > jVar.g) {
                                if (m.get()) {
                                    C5881k1 a3 = Db.a();
                                    a3.getClass();
                                    a3.a("id = ?", new String[]{String.valueOf(jVar.a)});
                                    String str = jVar.c;
                                    if (str != null) {
                                        File file = new File(str);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    }
                                }
                            }
                        }
                        b();
                        a(a2);
                        Unit unit = Unit.INSTANCE;
                    }
                } finally {
                }
            }
        }
    }

    public static void a(ArrayList arrayList) {
        File[] listFiles;
        File b2 = Kb.a.b(Kb.d());
        if (b2.exists() && (listFiles = b2.listFiles()) != null) {
            for (File file : listFiles) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C8255OooO0o0.OooO0o(file.getAbsolutePath(), ((C5864j) it2.next()).c)) {
                            break;
                        }
                    } else {
                        file.getAbsolutePath();
                        file.delete();
                        break;
                    }
                }
            }
        }
    }

    public static void a(C5879k kVar) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        if (m.get()) {
            e.execute(new C6573cWbN6pumKk(kVar, 12));
        }
    }

    public static void a(C5879k kVar, String str) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        C8255OooO0o0.OooOOO0(str, "adType");
        if (m.get()) {
            e.execute(new C6530OooOO0o(17, (Object) kVar, (Object) str));
        }
    }

    public static void a(String str) {
        C5864j jVar;
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (assetCacheConfig != null) {
            long currentTimeMillis = System.currentTimeMillis();
            long currentTimeMillis2 = System.currentTimeMillis();
            int maxRetries = assetCacheConfig.getMaxRetries();
            long timeToLive = assetCacheConfig.getTimeToLive();
            C8255OooO0o0.OooOOO0(str, "url");
            jVar = new C5864j(new Random().nextInt() & Integer.MAX_VALUE, str, (String) null, maxRetries, currentTimeMillis, currentTimeMillis2, System.currentTimeMillis() + timeToLive, 0);
        } else {
            jVar = null;
        }
        if (Db.a().a(str) == null && jVar != null) {
            C5881k1 a2 = Db.a();
            synchronized (a2) {
                a2.a(jVar, "url = ?", new String[]{jVar.f4515b});
            }
        }
        f.execute(new HISPj7KHQ7(str, 2));
    }
}
