package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.entity.b;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import java.util.concurrent.Semaphore;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class l extends com.mbridge.msdk.foundation.same.task.a {
    private final Semaphore a = new Semaphore(0);

    /* renamed from: b  reason: collision with root package name */
    private final Context f5441b;
    private final String c;
    private final String d;
    private final String e;
    private final CampaignEx f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final boolean j;
    private com.mbridge.msdk.click.entity.a k;
    /* access modifiers changed from: private */
    public JumpLoaderResult l;
    private g m;
    /* access modifiers changed from: private */
    public k n;
    private final o.f o = new a();

    public l(b bVar) {
        this.f5441b = bVar.c();
        this.c = bVar.e();
        this.d = bVar.b();
        this.e = bVar.d();
        this.f = bVar.a();
        this.g = bVar.g();
        this.h = bVar.i();
        this.i = bVar.f();
        this.j = bVar.h();
    }

    public void cancelTask() {
    }

    public void pauseTask(boolean z) {
    }

    public void runTask() {
        JumpLoaderResult jumpLoaderResult;
        g gVar = this.m;
        if (gVar != null) {
            gVar.b((Object) null);
        }
        JumpLoaderResult jumpLoaderResult2 = new JumpLoaderResult();
        this.l = jumpLoaderResult2;
        jumpLoaderResult2.setUrl(this.c);
        JumpLoaderResult c2 = c(this.c);
        this.l = c2;
        if (c2 != null && !TextUtils.isEmpty(c2.getExceptionMsg())) {
            this.l.setSuccess(true);
        }
        if (this.mState != a.b.RUNNING) {
            k kVar = this.n;
            if (kVar != null) {
                kVar.a(this.l);
                return;
            }
            return;
        }
        JumpLoaderResult jumpLoaderResult3 = this.l;
        if (jumpLoaderResult3 == null || jumpLoaderResult3.isSuccess()) {
            com.mbridge.msdk.click.entity.a aVar = this.k;
            if (!(aVar == null || (jumpLoaderResult = this.l) == null)) {
                jumpLoaderResult.setStatusCode(aVar.f);
            }
            m.a(this.f, this.l, this.k, this.d, this.e, this.f5441b, this.o, this.n, this.a);
            return;
        }
        k kVar2 = this.n;
        if (kVar2 != null) {
            kVar2.a(this.l);
        }
    }

    public class a implements o.f {
        public a() {
        }

        public boolean a(String str) {
            boolean a2 = l.this.b(str);
            if (a2) {
                a();
            }
            return a2;
        }

        public boolean b(String str) {
            return false;
        }

        public boolean c(String str) {
            boolean a2 = l.this.b(str);
            if (a2) {
                a();
            }
            return a2;
        }

        public void a(String str, boolean z, String str2) {
            boolean unused = l.this.b(str);
            l.this.l.setContent(str2);
            a();
        }

        private void a() {
            synchronized (this) {
                try {
                    l.this.l.setSuccess(true);
                    if (l.this.n != null) {
                        l.this.n.a(l.this.l);
                    }
                    l.this.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void a(int i, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                l.this.l.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                l.this.l.setContent(str3);
            }
            boolean unused = l.this.b(str);
            a();
        }
    }

    /* access modifiers changed from: private */
    public boolean b(String str) {
        return m.a(str, this.f, this.l);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0159 A[EDGE_INSN: B:65:0x0159->B:63:0x0159 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.click.entity.JumpLoaderResult c(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r15 = r14.a((java.lang.String) r15)
            com.mbridge.msdk.click.entity.JumpLoaderResult r0 = new com.mbridge.msdk.click.entity.JumpLoaderResult
            r0.<init>()
            com.mbridge.msdk.click.n r1 = new com.mbridge.msdk.click.n
            r1.<init>()
            com.mbridge.msdk.click.i r2 = new com.mbridge.msdk.click.i
            r2.<init>()
            java.lang.String r3 = ""
            boolean r4 = android.webkit.URLUtil.isNetworkUrl(r15)     // Catch:{ Exception -> 0x002c }
            if (r4 == 0) goto L_0x002f
            java.net.URI r4 = java.net.URI.create(r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r5 = r4.getScheme()     // Catch:{ Exception -> 0x002c }
            java.lang.String r3 = r4.getHost()     // Catch:{ Exception -> 0x002a }
        L_0x0027:
            r4 = r3
            r3 = r5
            goto L_0x003b
        L_0x002a:
            r4 = move-exception
            goto L_0x0031
        L_0x002c:
            r4 = move-exception
            r5 = r3
            goto L_0x0031
        L_0x002f:
            r4 = r3
            goto L_0x003b
        L_0x0031:
            java.lang.String r4 = r4.getMessage()
            java.lang.String r6 = "SocketRequestTask"
            com.mbridge.msdk.foundation.tools.o0.b(r6, r4)
            goto L_0x0027
        L_0x003b:
            r5 = 0
            r7 = r15
            r15 = r5
        L_0x003e:
            r6 = 10
            if (r15 >= r6) goto L_0x0159
            com.mbridge.msdk.foundation.same.task.a$b r6 = r14.mState
            com.mbridge.msdk.foundation.same.task.a$b r8 = com.mbridge.msdk.foundation.same.task.a.b.RUNNING
            r9 = 0
            if (r6 == r8) goto L_0x004a
            return r9
        L_0x004a:
            java.lang.String r6 = "tcp"
            boolean r6 = r7.startsWith(r6)
            r8 = 1
            if (r6 == 0) goto L_0x0061
            com.mbridge.msdk.foundation.entity.CampaignEx r6 = r14.f
            boolean r10 = r14.g
            boolean r11 = r14.h
            com.mbridge.msdk.click.entity.a r6 = r1.a(r7, r6, r10, r11)
            r14.k = r6
            r6 = 3
            goto L_0x006e
        L_0x0061:
            boolean r6 = r14.g
            boolean r10 = r14.h
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = r14.f
            com.mbridge.msdk.click.entity.a r6 = r2.a(r7, r6, r10, r11)
            r14.k = r6
            r6 = r8
        L_0x006e:
            com.mbridge.msdk.click.entity.a r10 = r14.k
            if (r10 != 0) goto L_0x007a
            r0.setUrl(r7)
            r0.setSuccess(r5)
            goto L_0x0159
        L_0x007a:
            java.lang.String r10 = r10.h
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x00b4
            r0.setUrl(r7)
            com.mbridge.msdk.click.entity.a r1 = r14.k
            java.lang.String r1 = r1.h
            r0.setExceptionMsg(r1)
            r0.setType(r6)
            com.mbridge.msdk.click.entity.a r1 = r14.k
            java.lang.String r1 = r1.a()
            r0.setHeader(r1)
            r0.setSuccess(r5)
            if (r15 != 0) goto L_0x0159
            com.mbridge.msdk.click.retry.a r6 = com.mbridge.msdk.click.retry.a.b()
            com.mbridge.msdk.click.entity.a r15 = r14.k
            java.lang.String r8 = r15.h
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r14.f
            java.lang.String r10 = r14.e
            boolean r11 = r14.g
            boolean r12 = r14.h
            int r13 = r14.i
            r6.a(r7, r8, r9, r10, r11, r12, r13)
            goto L_0x0159
        L_0x00b4:
            com.mbridge.msdk.click.entity.a r6 = r14.k
            int r6 = r6.f
            r10 = 200(0xc8, float:2.8E-43)
            if (r6 != r10) goto L_0x00d2
            r0.setjumpDone(r8)
            r0.setUrl(r7)
            r0.setSuccess(r8)
            com.mbridge.msdk.click.entity.a r15 = r14.k
            java.lang.String r15 = r15.g
            if (r15 != 0) goto L_0x00cc
            goto L_0x00cd
        L_0x00cc:
            r9 = r15
        L_0x00cd:
            r0.setContent(r9)
            goto L_0x0159
        L_0x00d2:
            r10 = 301(0x12d, float:4.22E-43)
            if (r6 == r10) goto L_0x00fd
            r10 = 302(0x12e, float:4.23E-43)
            if (r6 == r10) goto L_0x00fd
            r10 = 307(0x133, float:4.3E-43)
            if (r6 != r10) goto L_0x00df
            goto L_0x00fd
        L_0x00df:
            r0.setjumpDone(r5)
            r0.setUrl(r7)
            if (r15 != 0) goto L_0x0159
            com.mbridge.msdk.click.retry.a r6 = com.mbridge.msdk.click.retry.a.b()
            com.mbridge.msdk.click.entity.a r15 = r14.k
            java.lang.String r8 = r15.h
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r14.f
            java.lang.String r10 = r14.e
            boolean r11 = r14.g
            boolean r12 = r14.h
            int r13 = r14.i
            r6.a(r7, r8, r9, r10, r11, r12, r13)
            goto L_0x0159
        L_0x00fd:
            r0.setSuccess(r8)
            r0.setIs302Jump(r8)
            com.mbridge.msdk.click.entity.a r6 = r14.k
            java.lang.String r6 = r6.a
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x0114
            r0.setjumpDone(r8)
            r0.setUrl(r7)
            goto L_0x0159
        L_0x0114:
            com.mbridge.msdk.click.entity.a r6 = r14.k
            java.lang.String r6 = r6.a
            java.lang.String r7 = "http"
            boolean r7 = r6.startsWith(r7)
            if (r7 != 0) goto L_0x0144
            java.lang.String r7 = "/"
            boolean r7 = r6.startsWith(r7)
            if (r7 == 0) goto L_0x013d
            boolean r7 = android.text.TextUtils.isEmpty(r3)
            if (r7 != 0) goto L_0x013d
            boolean r7 = android.text.TextUtils.isEmpty(r4)
            if (r7 != 0) goto L_0x013d
            java.lang.String r7 = "://"
            java.lang.String r6 = oOOO0O0O.o00oO0o.C3038OoooO.OooO0o(r3, r7, r4, r6)
            r3 = r9
            r4 = r3
            goto L_0x0144
        L_0x013d:
            r0.setjumpDone(r8)
            r0.setUrl(r6)
            goto L_0x0159
        L_0x0144:
            boolean r7 = com.mbridge.msdk.foundation.tools.s0.a.b((java.lang.String) r6)
            if (r7 == 0) goto L_0x0151
            r0.setjumpDone(r8)
            r0.setUrl(r6)
            goto L_0x0159
        L_0x0151:
            java.lang.String r7 = r14.a((java.lang.String) r6)
            int r15 = r15 + 1
            goto L_0x003e
        L_0x0159:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.l.c(java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    public void a(g gVar) {
        this.m = gVar;
    }

    public void a(k kVar) {
        this.n = kVar;
    }

    /* access modifiers changed from: private */
    public void a() {
        this.a.release();
    }

    private String a(String str) {
        if (this.j) {
            String a2 = com.mbridge.msdk.setting.b.a(this.f5441b, str);
            if (!TextUtils.isEmpty(a2)) {
                str = C2371HISPj7KHQ7.OyIbF7L6XB(str, a2);
            }
        }
        return com.mbridge.msdk.util.b.a() ? m.a(this.f, str) : str;
    }
}
