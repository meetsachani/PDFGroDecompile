package com.squareup.picasso;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.ag;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class u extends ThreadPoolExecutor {

    public static final class a extends FutureTask<c> implements Comparable<a> {
        private final c a;

        public a(c cVar) {
            super(cVar, (Object) null);
            this.a = cVar;
        }

        /* renamed from: a */
        public int compareTo(a aVar) {
            Picasso.e n = this.a.n();
            Picasso.e n2 = aVar.a.n();
            return n == n2 ? this.a.a - aVar.a.a : n2.ordinal() - n.ordinal();
        }
    }

    public u() {
        super(3, 3, 0, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ag.e());
    }

    private void a(int i) {
        setCorePoolSize(i);
        setMaximumPoolSize(i);
    }

    public Future<?> submit(Runnable runnable) {
        a aVar = new a((c) runnable);
        execute(aVar);
        return aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        if (r1 != 1) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0024, code lost:
        if (r4 != 12) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002a, code lost:
        r2 = 2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.net.NetworkInfo r4) {
        /*
            r3 = this;
            r0 = 3
            if (r4 == 0) goto L_0x0031
            boolean r1 = r4.isConnectedOrConnecting()
            if (r1 != 0) goto L_0x000a
            goto L_0x0031
        L_0x000a:
            int r1 = r4.getType()
            r2 = 6
            if (r1 == r2) goto L_0x002c
            r2 = 9
            if (r1 == r2) goto L_0x002c
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 == r2) goto L_0x002c
            goto L_0x0026
        L_0x001b:
            int r4 = r4.getSubtype()
            switch(r4) {
                case 1: goto L_0x002d;
                case 2: goto L_0x002d;
                case 3: goto L_0x002a;
                case 4: goto L_0x002a;
                case 5: goto L_0x002a;
                case 6: goto L_0x002a;
                default: goto L_0x0022;
            }
        L_0x0022:
            r1 = 12
            if (r4 == r1) goto L_0x002a
        L_0x0026:
            r3.a((int) r0)
            goto L_0x0030
        L_0x002a:
            r2 = 2
            goto L_0x002d
        L_0x002c:
            r2 = 4
        L_0x002d:
            r3.a((int) r2)
        L_0x0030:
            return
        L_0x0031:
            r3.a((int) r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.u.a(android.net.NetworkInfo):void");
    }
}
