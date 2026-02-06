package com.mbridge.msdk.timer;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.i;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import java.util.LinkedList;
import java.util.List;

public class a {
    /* access modifiers changed from: private */
    public long a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f6002b;
    private LinkedList<i> c;
    private LinkedList<i> d;
    private int e;
    private int f;
    private e g;
    private com.mbridge.msdk.videocommon.setting.a h;
    private l i;
    private g j;
    /* access modifiers changed from: private */
    public Handler k;

    /* renamed from: com.mbridge.msdk.timer.a$a  reason: collision with other inner class name */
    public class C0239a extends Handler {
        public C0239a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0035, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void handleMessage(android.os.Message r5) {
            /*
                r4 = this;
                com.mbridge.msdk.timer.a r0 = com.mbridge.msdk.timer.a.this
                monitor-enter(r0)
                int r5 = r5.what     // Catch:{ all -> 0x0012 }
                r1 = 1
                if (r5 == r1) goto L_0x0014
                r1 = 2
                if (r5 == r1) goto L_0x000c
                goto L_0x0034
            L_0x000c:
                com.mbridge.msdk.timer.a r5 = com.mbridge.msdk.timer.a.this     // Catch:{ all -> 0x0012 }
                r5.c()     // Catch:{ all -> 0x0012 }
                goto L_0x0034
            L_0x0012:
                r5 = move-exception
                goto L_0x0036
            L_0x0014:
                com.mbridge.msdk.timer.a r5 = com.mbridge.msdk.timer.a.this     // Catch:{ all -> 0x0012 }
                boolean r5 = r5.f6002b     // Catch:{ all -> 0x0012 }
                if (r5 == 0) goto L_0x001e
                monitor-exit(r0)     // Catch:{ all -> 0x0012 }
                return
            L_0x001e:
                com.mbridge.msdk.timer.a r5 = com.mbridge.msdk.timer.a.this     // Catch:{ all -> 0x0012 }
                long r2 = r5.a     // Catch:{ all -> 0x0012 }
                r5.a((long) r2)     // Catch:{ all -> 0x0012 }
                android.os.Message r5 = r4.obtainMessage(r1)     // Catch:{ all -> 0x0012 }
                com.mbridge.msdk.timer.a r1 = com.mbridge.msdk.timer.a.this     // Catch:{ all -> 0x0012 }
                long r1 = r1.a     // Catch:{ all -> 0x0012 }
                r4.sendMessageDelayed(r5, r1)     // Catch:{ all -> 0x0012 }
            L_0x0034:
                monitor-exit(r0)     // Catch:{ all -> 0x0012 }
                return
            L_0x0036:
                monitor-exit(r0)     // Catch:{ all -> 0x0012 }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.timer.a.C0239a.handleMessage(android.os.Message):void");
        }
    }

    public class b implements com.mbridge.msdk.reward.adapter.a {
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c a;

        public b(com.mbridge.msdk.reward.adapter.c cVar) {
            this.a = cVar;
        }

        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        }

        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.k.sendMessage(a.this.k.obtainMessage(2));
            this.a.a((com.mbridge.msdk.reward.adapter.a) null);
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.k.sendMessage(a.this.k.obtainMessage(2));
            this.a.a((com.mbridge.msdk.reward.adapter.a) null);
        }
    }

    public static class c {
        static a a = new a((C0239a) null);
    }

    public /* synthetic */ a(C0239a aVar) {
        this();
    }

    private a() {
        this.f6002b = false;
        this.c = new LinkedList<>();
        this.d = new LinkedList<>();
        this.e = 0;
        this.f = 0;
        this.k = new C0239a();
    }

    private void b() {
        if (this.j == null) {
            this.j = g.a(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        if (this.i == null) {
            this.i = l.a((f) this.j);
        }
        List<i> a2 = this.i.a((int) MBSupportMuteAdType.INTERSTITIAL_VIDEO);
        if (a2 != null) {
            this.d.addAll(a2);
            for (i next : a2) {
                a(next.a(), next.b());
            }
        }
        List<i> a3 = this.i.a(94);
        if (a3 != null) {
            this.c.addAll(a3);
            for (i next2 : a3) {
                b(next2.a(), next2.b());
            }
        }
        if (this.g == null) {
            this.g = e.a((f) this.j);
        }
        if (this.h == null) {
            this.h = com.mbridge.msdk.videocommon.setting.b.b().c();
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        try {
            LinkedList<i> linkedList = this.c;
            if (linkedList == null || linkedList.size() <= 0 || this.e >= this.c.size()) {
                LinkedList<i> linkedList2 = this.d;
                if (linkedList2 != null && linkedList2.size() > 0 && this.f < this.d.size()) {
                    i iVar = this.d.get(this.f);
                    this.f++;
                    if (a(iVar)) {
                        c(iVar.a(), iVar.b());
                        return;
                    }
                    return;
                }
                return;
            }
            i iVar2 = this.c.get(this.e);
            this.e++;
            if (a(iVar2)) {
                a(iVar2.a(), iVar2.b(), false);
            }
        } catch (Throwable th) {
            o0.b("LoopTimer", th.getMessage(), th);
        }
    }

    public static a a() {
        return c.a;
    }

    /* access modifiers changed from: private */
    public void a(long j2) {
        LinkedList<i> linkedList = this.c;
        if (linkedList == null || linkedList.size() <= 0 || this.e == 0 || this.c.size() <= this.e) {
            LinkedList<i> linkedList2 = this.d;
            if (linkedList2 == null || linkedList2.size() <= 0 || this.f == 0 || this.d.size() == this.f) {
                this.f = 0;
                this.e = 0;
                Handler handler = this.k;
                handler.sendMessage(handler.obtainMessage(2));
            }
        }
    }

    private boolean a(i iVar) {
        boolean z = false;
        if (iVar == null || TextUtils.isEmpty(iVar.b())) {
            return false;
        }
        String b2 = iVar.b();
        try {
            if (this.g != null) {
                com.mbridge.msdk.videocommon.setting.a aVar = this.h;
                int a2 = this.g.a(b2, aVar != null ? aVar.e() : 0);
                if (a2 == -1) {
                    a(b2);
                } else if (a2 != 1) {
                }
                try {
                    Handler handler = this.k;
                    handler.sendMessage(handler.obtainMessage(2));
                    return false;
                } catch (Throwable th) {
                    th = th;
                }
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            z = true;
            o0.b("LoopTimer", th.getMessage(), th);
            return z;
        }
    }

    private void c(String str, String str2) {
        a(str, str2, true);
    }

    private void a(String str, String str2, boolean z) {
        try {
            Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
            if (d2 != null) {
                com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(d2, str, str2);
                cVar.d(z);
                cVar.a((com.mbridge.msdk.reward.adapter.a) new b(cVar));
                com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar2.h(SameMD5.getMD5(t0.d()));
                cVar2.m(str2);
                if (z) {
                    cVar2.a((int) MBSupportMuteAdType.INTERSTITIAL_VIDEO);
                } else {
                    cVar2.a(94);
                }
                cVar2.g("0");
                cVar2.e("1");
                cVar.a(1, 8000, false, cVar2);
            }
        } catch (Exception e2) {
            o0.b("LoopTimer", e2.getMessage(), e2);
        }
    }

    public void b(long j2) {
        b();
        this.a = j2;
        this.f6002b = false;
        Handler handler = this.k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.a);
    }

    public void b(String str, String str2) {
        if (!this.c.contains(str2)) {
            this.c.add(new i(str, str2, 94));
            l lVar = this.i;
            if (lVar != null) {
                lVar.a(str, str2, 94);
            }
        }
    }

    private void b(String str) {
        l lVar = this.i;
        if (lVar != null) {
            lVar.a(str);
        }
    }

    public void a(String str, String str2) {
        if (!this.d.contains(str2)) {
            this.d.add(new i(str, str2, MBSupportMuteAdType.INTERSTITIAL_VIDEO));
            l lVar = this.i;
            if (lVar != null) {
                lVar.a(str, str2, MBSupportMuteAdType.INTERSTITIAL_VIDEO);
            }
        }
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            LinkedList<i> linkedList = this.c;
            if (linkedList == null || !linkedList.contains(str)) {
                LinkedList<i> linkedList2 = this.d;
                if (linkedList2 != null && linkedList2.contains(str)) {
                    this.d.remove(str);
                }
            } else {
                this.c.remove(str);
            }
            b(str);
        }
    }
}
