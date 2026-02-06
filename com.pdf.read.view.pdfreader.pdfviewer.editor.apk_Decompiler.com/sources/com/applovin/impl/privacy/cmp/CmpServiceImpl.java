package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.a7;
import com.applovin.impl.g0;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinSdkUtils;

public class CmpServiceImpl implements AppLovinCmpService, a.C0015a {
    private final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final a f3432b;
    private final Object c = new Object();
    private d d = d.NONE;
    private AppLovinCmpError e;
    private e f;
    private f g;

    public class a implements e {
        final /* synthetic */ AppLovinCmpService.OnCompletedListener a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f3433b;

        /* renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a$a  reason: collision with other inner class name */
        public class C0014a implements f {
            public C0014a() {
            }

            public void a(AppLovinCmpError appLovinCmpError) {
                a.this.a.onCompleted(appLovinCmpError);
            }
        }

        public a(AppLovinCmpService.OnCompletedListener onCompletedListener, Activity activity) {
            this.a = onCompletedListener;
            this.f3433b = activity;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                this.a.onCompleted(appLovinCmpError);
            } else {
                CmpServiceImpl.this.showCmp(this.f3433b, new C0014a());
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Activity a;

        public b(Activity activity) {
            this.a = activity;
        }

        public void run() {
            CmpServiceImpl.this.f3432b.b(this.a, CmpServiceImpl.this.a(), (a.C0015a) CmpServiceImpl.this);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Activity a;

        public c(Activity activity) {
            this.a = activity;
        }

        public void run() {
            CmpServiceImpl.this.f3432b.a(this.a, CmpServiceImpl.this.a(), (a.C0015a) CmpServiceImpl.this);
        }
    }

    public enum d {
        NONE,
        LOADING,
        COMPLETED
    }

    public interface e {
        void a(AppLovinCmpError appLovinCmpError);
    }

    public interface f {
        void a(AppLovinCmpError appLovinCmpError);
    }

    public CmpServiceImpl(k kVar) {
        this.a = kVar;
        this.f3432b = c();
    }

    private a c() {
        if (a7.a("com.google.android.ump.ConsentForm")) {
            return new a(this.a);
        }
        if (!this.a.y().j()) {
            return null;
        }
        o.h("AppLovinSdk", "Could not load Google UMP. Please add the Google User Messaging Platform SDK into your application. Instructions can be found here: https://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow#enabling-google-ump");
        return null;
    }

    private void d() {
        if (hasSupportedCmp()) {
            this.f3432b.c();
        }
    }

    public boolean hasSupportedCmp() {
        return this.f3432b != null;
    }

    public void loadCmp(Activity activity, e eVar) {
        a(activity, eVar);
    }

    public void onFlowHidden(Bundle bundle) {
        b((AppLovinCmpError) null);
        b();
    }

    public void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl) {
        b();
        synchronized (this.c) {
            try {
                if (this.f == null) {
                    this.d = d.COMPLETED;
                    this.e = cmpErrorImpl;
                    return;
                }
                this.d = d.NONE;
                a((AppLovinCmpError) cmpErrorImpl);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void onFlowLoaded(Bundle bundle) {
        synchronized (this.c) {
            try {
                if (this.f == null) {
                    this.d = d.COMPLETED;
                    return;
                }
                this.d = d.NONE;
                a((AppLovinCmpError) null);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void onFlowShowFailed(CmpErrorImpl cmpErrorImpl) {
        b((AppLovinCmpError) cmpErrorImpl);
        b();
    }

    public void preloadCmp(Activity activity) {
        a(activity, (e) null);
    }

    public void showCmp(Activity activity, f fVar) {
        b bVar = new b(activity);
        this.g = fVar;
        if (this.f3432b.e()) {
            AppLovinSdkUtils.runOnUiThread(bVar);
        } else {
            bVar.run();
        }
    }

    public void showCmpForExistingUser(Activity activity, AppLovinCmpService.OnCompletedListener onCompletedListener) {
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("AppLovinCmpService", "showCmpForExistingUser(activity=" + activity + ", completedListener=" + onCompletedListener + ")");
        }
        if (!hasSupportedCmp()) {
            onCompletedListener.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
            return;
        }
        d();
        loadCmp(activity, new a(onCompletedListener, activity));
    }

    public String toString() {
        return "[CmpService]";
    }

    private void a(AppLovinCmpError appLovinCmpError) {
        e eVar = this.f;
        if (eVar != null) {
            eVar.a(appLovinCmpError);
            this.f = null;
            this.e = null;
        }
    }

    private void b(AppLovinCmpError appLovinCmpError) {
        f fVar = this.g;
        if (fVar != null) {
            fVar.a(appLovinCmpError);
            this.g = null;
        }
    }

    private void b() {
        a aVar = this.f3432b;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0035, code lost:
        if (r5 == false) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
        a(r3.e);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003d, code lost:
        r5 = new com.applovin.impl.privacy.cmp.CmpServiceImpl.c(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.f3432b.d() == false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004a, code lost:
        com.applovin.sdk.AppLovinSdkUtils.runOnUiThread(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004e, code lost:
        r5.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.app.Activity r4, com.applovin.impl.privacy.cmp.CmpServiceImpl.e r5) {
        /*
            r3 = this;
            boolean r0 = r3.hasSupportedCmp()
            if (r0 != 0) goto L_0x0015
            if (r5 == 0) goto L_0x0014
            com.applovin.impl.privacy.cmp.CmpErrorImpl r4 = new com.applovin.impl.privacy.cmp.CmpErrorImpl
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.INTEGRATION_ERROR
            java.lang.String r1 = "A supported CMP is not integrated"
            r4.<init>(r0, r1)
            r5.a(r4)
        L_0x0014:
            return
        L_0x0015:
            java.lang.Object r0 = r3.c
            monitor-enter(r0)
            if (r5 == 0) goto L_0x001f
            r3.f = r5     // Catch:{ all -> 0x001d }
            goto L_0x001f
        L_0x001d:
            r4 = move-exception
            goto L_0x0052
        L_0x001f:
            com.applovin.impl.privacy.cmp.CmpServiceImpl$d r5 = r3.d     // Catch:{ all -> 0x001d }
            com.applovin.impl.privacy.cmp.CmpServiceImpl$d r1 = com.applovin.impl.privacy.cmp.CmpServiceImpl.d.NONE     // Catch:{ all -> 0x001d }
            if (r5 != r1) goto L_0x002b
            com.applovin.impl.privacy.cmp.CmpServiceImpl$d r5 = com.applovin.impl.privacy.cmp.CmpServiceImpl.d.LOADING     // Catch:{ all -> 0x001d }
            r3.d = r5     // Catch:{ all -> 0x001d }
            r5 = 0
            goto L_0x0034
        L_0x002b:
            com.applovin.impl.privacy.cmp.CmpServiceImpl$d r2 = com.applovin.impl.privacy.cmp.CmpServiceImpl.d.LOADING     // Catch:{ all -> 0x001d }
            if (r5 != r2) goto L_0x0031
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x0031:
            r3.d = r1     // Catch:{ all -> 0x001d }
            r5 = 1
        L_0x0034:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            if (r5 == 0) goto L_0x003d
            com.applovin.sdk.AppLovinCmpError r4 = r3.e
            r3.a((com.applovin.sdk.AppLovinCmpError) r4)
            return
        L_0x003d:
            com.applovin.impl.privacy.cmp.CmpServiceImpl$c r5 = new com.applovin.impl.privacy.cmp.CmpServiceImpl$c
            r5.<init>(r4)
            com.applovin.impl.privacy.cmp.a r4 = r3.f3432b
            boolean r4 = r4.d()
            if (r4 == 0) goto L_0x004e
            com.applovin.sdk.AppLovinSdkUtils.runOnUiThread(r5)
            goto L_0x0051
        L_0x004e:
            r5.run()
        L_0x0051:
            return
        L_0x0052:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.privacy.cmp.CmpServiceImpl.a(android.app.Activity, com.applovin.impl.privacy.cmp.CmpServiceImpl$e):void");
    }

    /* access modifiers changed from: private */
    public g0 a() {
        return new g0(this.a.y().d());
    }
}
