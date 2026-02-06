package oOOO0O0O.o0O000Oo;

import android.content.Context;
import android.content.Intent;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.auth.OAuthActivity;
import com.box.androidsdk.content.auth.eyd3OXAZgV;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0O000O.OyIbF7L6XB;
import oOOO0O0O.o0O000o.C3585OooO0oO;
import oOOO0O0O.o0O000o.OooOOO0;

public final class SJowARcXwM {
    public static final OooOOO0 HISPj7KHQ7 = new OooOOO0(1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new Object());

    /* renamed from: b  reason: collision with root package name */
    private static SJowARcXwM f4093b;
    private static String g = SJowARcXwM.class.getName();
    /* access modifiers changed from: private */
    public ConcurrentLinkedQueue<WeakReference<BsUTWEAMAI>> c;
    /* access modifiers changed from: private */
    public ConcurrentHashMap<String, BoxAuthentication$BoxAuthenticationInfo> d;
    /* access modifiers changed from: private */
    public ConcurrentHashMap<String, FutureTask> e;
    private cWbN6pumKk f;
    private int h;
    private R7N8DF4OVS i;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0O000Oo.SJowARcXwM, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.o0O000Oo.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r7v0, types: [java.lang.Object, oOOO0O0O.o0O000o.OooOO0O] */
    static {
        ? obj = new Object();
        obj.c = new ConcurrentLinkedQueue<>();
        obj.e = new ConcurrentHashMap<>();
        obj.h = 1000;
        obj.i = new Object();
        f4093b = obj;
    }

    public static SJowARcXwM DxDJysLV5r() {
        return f4093b;
    }

    public static BoxException.RefreshFailure HISPj7KHQ7(SJowARcXwM sJowARcXwM, BoxSession boxSession, BoxException boxException, BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, String str) {
        sJowARcXwM.getClass();
        BoxException.RefreshFailure refreshFailure = new BoxException.RefreshFailure(boxException);
        if (refreshFailure.e() || refreshFailure.d() == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
            if (str != null) {
                R7N8DF4OVS r7n8df4ovs = sJowARcXwM.i;
                Context b2 = boxSession.b();
                r7n8df4ovs.getClass();
                if (str.equals(R7N8DF4OVS.HISPj7KHQ7(b2))) {
                    R7N8DF4OVS r7n8df4ovs2 = sJowARcXwM.i;
                    Context b3 = boxSession.b();
                    r7n8df4ovs2.getClass();
                    R7N8DF4OVS.Wja3o2vx62((String) null, b3);
                }
            }
            sJowARcXwM.OooO0o0(boxSession.b()).remove(str);
            R7N8DF4OVS r7n8df4ovs3 = sJowARcXwM.i;
            ConcurrentHashMap<String, BoxAuthentication$BoxAuthenticationInfo> concurrentHashMap = sJowARcXwM.d;
            Context b4 = boxSession.b();
            r7n8df4ovs3.getClass();
            R7N8DF4OVS.eyd3OXAZgV(concurrentHashMap, b4);
        }
        f4093b.R7N8DF4OVS(boxAuthentication$BoxAuthenticationInfo, refreshFailure);
        return refreshFailure;
    }

    /* JADX WARNING: type inference failed for: r0v9, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
    public final void BsUTWEAMAI(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Context context) {
        if (HISPj7KHQ7.cWbN6pumKk(boxAuthentication$BoxAuthenticationInfo.b()) || (boxAuthentication$BoxAuthenticationInfo.g() != null && !HISPj7KHQ7.cWbN6pumKk(boxAuthentication$BoxAuthenticationInfo.g().b()))) {
            OooO0o0(context).put(boxAuthentication$BoxAuthenticationInfo.g().b(), boxAuthentication$BoxAuthenticationInfo.clone());
            R7N8DF4OVS r7n8df4ovs = this.i;
            String b2 = boxAuthentication$BoxAuthenticationInfo.g().b();
            r7n8df4ovs.getClass();
            R7N8DF4OVS.Wja3o2vx62(b2, context);
            R7N8DF4OVS r7n8df4ovs2 = this.i;
            ConcurrentHashMap<String, BoxAuthentication$BoxAuthenticationInfo> concurrentHashMap = this.d;
            r7n8df4ovs2.getClass();
            R7N8DF4OVS.eyd3OXAZgV(concurrentHashMap, context);
            for (BsUTWEAMAI b3 : OooO0Oo()) {
                b3.b(boxAuthentication$BoxAuthenticationInfo);
            }
            return;
        }
        OyIbF7L6XB b4 = new oOOO0O0O.o0O000O.HISPj7KHQ7(new BoxSession(context, boxAuthentication$BoxAuthenticationInfo.b(), null)).DxDJysLV5r().b();
        b4.Wja3o2vx62(new DxDJysLV5r(boxAuthentication$BoxAuthenticationInfo, context));
        HISPj7KHQ7.execute(b4);
    }

    public final void OooO00o(BoxSession boxSession) {
        synchronized (this) {
            BoxUser d2 = boxSession.d();
            if (d2 != null) {
                boxSession.r();
                Context b2 = boxSession.b();
                String b3 = d2.b();
                OooO0o0(boxSession.b());
                BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = this.d.get(b3);
                try {
                    new com.box.androidsdk.content.auth.HISPj7KHQ7(boxSession).eyd3OXAZgV(boxAuthentication$BoxAuthenticationInfo.c(), boxSession.t(), boxSession.u()).f();
                    e = null;
                } catch (Exception e2) {
                    e = e2;
                    C3585OooO0oO.Wja3o2vx62();
                }
                this.d.remove(b3);
                this.i.getClass();
                if (R7N8DF4OVS.HISPj7KHQ7(b2) != null && b3.equals(b3)) {
                    this.i.getClass();
                    R7N8DF4OVS.Wja3o2vx62((String) null, b2);
                }
                R7N8DF4OVS r7n8df4ovs = this.i;
                ConcurrentHashMap<String, BoxAuthentication$BoxAuthenticationInfo> concurrentHashMap = this.d;
                r7n8df4ovs.getClass();
                R7N8DF4OVS.eyd3OXAZgV(concurrentHashMap, b2);
                for (BsUTWEAMAI b4 : OooO0Oo()) {
                    b4.b(boxAuthentication$BoxAuthenticationInfo, e);
                }
            }
        }
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:29:0x0094=Splitter:B:29:0x0094, B:33:0x009a=Splitter:B:33:0x009a} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.concurrent.FutureTask OooO0OO(com.box.androidsdk.content.models.BoxSession r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            com.box.androidsdk.content.models.BoxUser r0 = r7.d()     // Catch:{ all -> 0x0011 }
            if (r0 != 0) goto L_0x0014
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r0 = r7.f()     // Catch:{ all -> 0x0011 }
            java.util.concurrent.FutureTask r7 = r6.eyd3OXAZgV(r7, r0)     // Catch:{ all -> 0x0011 }
            monitor-exit(r6)
            return r7
        L_0x0011:
            r7 = move-exception
            goto L_0x00b3
        L_0x0014:
            android.content.Context r1 = r7.b()     // Catch:{ all -> 0x0011 }
            r6.OooO0o0(r1)     // Catch:{ all -> 0x0011 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo> r1 = r6.d     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = r0.b()     // Catch:{ all -> 0x0011 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x0011 }
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r1 = (com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo) r1     // Catch:{ all -> 0x0011 }
            if (r1 != 0) goto L_0x0042
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo> r1 = r6.d     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = r0.b()     // Catch:{ all -> 0x0011 }
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r3 = r7.f()     // Catch:{ all -> 0x0011 }
            r1.put(r2, r3)     // Catch:{ all -> 0x0011 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo> r1 = r6.d     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = r0.b()     // Catch:{ all -> 0x0011 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x0011 }
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r1 = (com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo) r1     // Catch:{ all -> 0x0011 }
        L_0x0042:
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r2 = r7.f()     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x0011 }
            if (r2 == 0) goto L_0x009a
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r2 = r7.f()     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = r1.b()     // Catch:{ all -> 0x0011 }
            boolean r2 = r2.equals(r3)     // Catch:{ all -> 0x0011 }
            if (r2 != 0) goto L_0x0078
            java.lang.Long r2 = r1.e()     // Catch:{ all -> 0x0011 }
            if (r2 == 0) goto L_0x0078
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = r1.e()     // Catch:{ all -> 0x0011 }
            long r4 = r4.longValue()     // Catch:{ all -> 0x0011 }
            long r2 = r2 - r4
            r4 = 15000(0x3a98, double:7.411E-320)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x0078
            goto L_0x009a
        L_0x0078:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.FutureTask> r2 = r6.e     // Catch:{ all -> 0x0011 }
            java.lang.String r0 = r0.b()     // Catch:{ all -> 0x0011 }
            java.lang.Object r0 = r2.get(r0)     // Catch:{ all -> 0x0011 }
            java.util.concurrent.FutureTask r0 = (java.util.concurrent.FutureTask) r0     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0094
            boolean r2 = r0.isCancelled()     // Catch:{ all -> 0x0011 }
            if (r2 != 0) goto L_0x0094
            boolean r2 = r0.isDone()     // Catch:{ all -> 0x0011 }
            if (r2 != 0) goto L_0x0094
            monitor-exit(r6)
            return r0
        L_0x0094:
            java.util.concurrent.FutureTask r7 = r6.eyd3OXAZgV(r7, r1)     // Catch:{ all -> 0x0011 }
            monitor-exit(r6)
            return r7
        L_0x009a:
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r7 = r7.f()     // Catch:{ all -> 0x0011 }
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo.a(r7, r1)     // Catch:{ all -> 0x0011 }
            java.util.concurrent.FutureTask r7 = new java.util.concurrent.FutureTask     // Catch:{ all -> 0x0011 }
            com.moloco.sdk.acm.db.R7N8DF4OVS r0 = new com.moloco.sdk.acm.db.R7N8DF4OVS     // Catch:{ all -> 0x0011 }
            r2 = 5
            r0.<init>(r1, r2)     // Catch:{ all -> 0x0011 }
            r7.<init>(r0)     // Catch:{ all -> 0x0011 }
            oOOO0O0O.o0O000o.OooOOO0 r0 = HISPj7KHQ7     // Catch:{ all -> 0x0011 }
            r0.execute(r7)     // Catch:{ all -> 0x0011 }
            monitor-exit(r6)
            return r7
        L_0x00b3:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000Oo.SJowARcXwM.OooO0OO(com.box.androidsdk.content.models.BoxSession):java.util.concurrent.FutureTask");
    }

    public final LinkedHashSet OooO0Oo() {
        LinkedHashSet<BsUTWEAMAI> linkedHashSet = new LinkedHashSet<>();
        Iterator<WeakReference<BsUTWEAMAI>> it2 = this.c.iterator();
        while (it2.hasNext()) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) it2.next().get();
            if (bsUTWEAMAI != null) {
                linkedHashSet.add(bsUTWEAMAI);
            }
        }
        if (this.c.size() > linkedHashSet.size()) {
            this.c = new ConcurrentLinkedQueue<>();
            for (BsUTWEAMAI weakReference : linkedHashSet) {
                this.c.add(new WeakReference(weakReference));
            }
        }
        return linkedHashSet;
    }

    public final ConcurrentHashMap OooO0o0(Context context) {
        if (this.d == null) {
            this.i.getClass();
            ConcurrentHashMap<String, BoxAuthentication$BoxAuthenticationInfo> DxDJysLV5r = R7N8DF4OVS.DxDJysLV5r(context);
            this.d = DxDJysLV5r;
            DxDJysLV5r.size();
            Objects.toString(this.i);
            C3585OooO0oO.BsUTWEAMAI();
        }
        return this.d;
    }

    public final void OooO0oO(BoxSession boxSession) {
        synchronized (this) {
            try {
                Context b2 = boxSession.b();
                Intent HISPj7KHQ72 = OAuthActivity.HISPj7KHQ7(b2, boxSession, b2.getPackageManager().queryIntentActivities(new Intent("com.box.android.action.AUTHENTICATE_VIA_BOX_APP"), 65600).size() > 0 && boxSession.a());
                HISPj7KHQ72.addFlags(268435456);
                b2.startActivity(HISPj7KHQ72);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final R7N8DF4OVS OyIbF7L6XB() {
        return this.i;
    }

    public final void R7N8DF4OVS(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
        if (this.i != null) {
            new StringBuilder("failure:auth storage :").append(this.i.toString());
        }
        if (boxAuthentication$BoxAuthenticationInfo != null) {
            (boxAuthentication$BoxAuthenticationInfo.g() == null ? "null user" : boxAuthentication$BoxAuthenticationInfo.g().b() == null ? "null user id" : Integer.valueOf(boxAuthentication$BoxAuthenticationInfo.g().b().length())).toString();
        }
        C3585OooO0oO.R7N8DF4OVS();
        for (BsUTWEAMAI a : OooO0Oo()) {
            a.a(boxAuthentication$BoxAuthenticationInfo, exc);
        }
    }

    public final String SJowARcXwM(Context context) {
        this.i.getClass();
        return R7N8DF4OVS.HISPj7KHQ7(context);
    }

    public final void cWbN6pumKk(BsUTWEAMAI bsUTWEAMAI) {
        synchronized (this) {
            if (!OooO0Oo().contains(bsUTWEAMAI)) {
                this.c.add(new WeakReference(bsUTWEAMAI));
            }
        }
    }

    public final FutureTask eyd3OXAZgV(BoxSession boxSession, BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
        boolean z = boxAuthentication$BoxAuthenticationInfo.g() == null && boxSession.d() == null;
        String e2 = (!HISPj7KHQ7.cWbN6pumKk(boxSession.e()) || !z) ? boxSession.e() : boxAuthentication$BoxAuthenticationInfo.b();
        FutureTask futureTask = new FutureTask(new eyd3OXAZgV(this, boxSession, boxAuthentication$BoxAuthenticationInfo, e2, boxAuthentication$BoxAuthenticationInfo.g() != null ? boxAuthentication$BoxAuthenticationInfo.g().b() : boxSession.e(), z));
        this.e.put(e2, futureTask);
        HISPj7KHQ7.execute(futureTask);
        return futureTask;
    }
}
