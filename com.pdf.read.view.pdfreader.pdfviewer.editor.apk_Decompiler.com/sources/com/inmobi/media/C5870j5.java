package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.j5  reason: case insensitive filesystem */
public abstract class C5870j5 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicBoolean f4517b = new AtomicBoolean(false);
    public static final C5855i5 c = new C5855i5();

    public static void a(G6 g6) {
        C8255OooO0o0.OooOOO0(g6, "finishListener");
        if (!f4517b.getAndSet(true)) {
            b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = a;
        copyOnWriteArrayList.add(new WeakReference(g6));
        try {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                WeakReference weakReference = (WeakReference) it2.next();
                if (weakReference.get() == null) {
                    a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public static void b() {
        Xc.a.execute(new C6520OooO00o(1));
    }

    public static final void c() {
        A6 d = Db.d();
        C5855i5 i5Var = c;
        d.getClass();
        C8255OooO0o0.OooOOO0(i5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        d.f4330b = i5Var;
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        ArrayList arrayList2 = new ArrayList();
        try {
            Iterator it2 = K6.a.iterator();
            while (it2.hasNext()) {
                Ca ca = (Ca) ((WeakReference) it2.next()).get();
                if (ca != null) {
                    arrayList2.add(ca);
                }
            }
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = K6.a;
        arrayList2.toString();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList.add(new C6050vb((Ca) it3.next()));
        }
        return arrayList;
    }
}
