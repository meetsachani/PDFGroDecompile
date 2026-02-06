package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: com.inmobi.media.i5  reason: case insensitive filesystem */
public final class C5855i5 {
    public static void a() {
        try {
            Iterator it2 = C5870j5.a.iterator();
            while (it2.hasNext()) {
                G6 g6 = (G6) ((WeakReference) it2.next()).get();
                if (g6 != null) {
                    g6.a();
                }
            }
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }
}
