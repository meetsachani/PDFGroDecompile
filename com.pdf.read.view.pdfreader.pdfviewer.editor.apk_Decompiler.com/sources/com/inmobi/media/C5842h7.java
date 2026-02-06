package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.h7  reason: case insensitive filesystem */
public final class C5842h7 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f4507b = Executors.newSingleThreadExecutor(new C5960p5("MultiEventBus"));

    public static final void a(C5747b2 b2Var, C5842h7 h7Var) {
        C8255OooO0o0.OooOOO0(b2Var, "$event");
        C8255OooO0o0.OooOOO0(h7Var, "this$0");
        h7Var.a(b2Var);
    }

    public final void b(C5747b2 b2Var) {
        C8255OooO0o0.OooOOO0(b2Var, NotificationCompat.CATEGORY_EVENT);
        try {
            this.f4507b.execute(new C6530OooOO0o(13, (Object) b2Var, (Object) this));
        } catch (InternalError unused) {
            a(b2Var);
        }
    }

    public final void a(int[] iArr, Function1 function1) {
        C8255OooO0o0.OooOOO0(iArr, "eventIds");
        C8255OooO0o0.OooOOO0(function1, "subscriber");
        this.a.put(new C5827g7(iArr), new WeakReference(function1));
    }

    public final void a(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "subscriber");
        Iterator it2 = this.a.entrySet().iterator();
        while (it2.hasNext()) {
            if (C8255OooO0o0.OooO0o(((WeakReference) ((Map.Entry) it2.next()).getValue()).get(), function1)) {
                it2.remove();
            }
        }
    }

    public final void a(C5747b2 b2Var) {
        Function1 function1;
        Set<Map.Entry> entrySet = this.a.entrySet();
        C8255OooO0o0.OooOO0o(entrySet, "<get-entries>(...)");
        for (Map.Entry entry : entrySet) {
            if (((WeakReference) entry.getValue()).get() == null) {
                this.a.remove(entry.getKey());
            }
        }
        Set<Map.Entry> entrySet2 = this.a.entrySet();
        C8255OooO0o0.OooOO0o(entrySet2, "<get-entries>(...)");
        for (Map.Entry entry2 : entrySet2) {
            C8255OooO0o0.OooOO0(entry2);
            Function1 function12 = (Function1) entry2.getKey();
            WeakReference weakReference = (WeakReference) entry2.getValue();
            try {
                if (((Boolean) function12.invoke(b2Var)).booleanValue() && (function1 = (Function1) weakReference.get()) != null) {
                    function1.invoke(b2Var);
                }
            } catch (Exception e) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }
}
