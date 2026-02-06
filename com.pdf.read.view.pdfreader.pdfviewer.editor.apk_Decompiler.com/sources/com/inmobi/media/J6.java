package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class J6 {
    public static void a(Ca ca) {
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        Objects.toString(ca);
        if (ca != null) {
            try {
                Iterator it2 = K6.a.iterator();
                while (it2.hasNext()) {
                    WeakReference weakReference = (WeakReference) it2.next();
                    if (weakReference.get() != null) {
                        if (C8255OooO0o0.OooO0o(weakReference.get(), ca)) {
                        }
                    }
                    K6.a.remove(weakReference);
                }
            } catch (Exception e) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }
}
