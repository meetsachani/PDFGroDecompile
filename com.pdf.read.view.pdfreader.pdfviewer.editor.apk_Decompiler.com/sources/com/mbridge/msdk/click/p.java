package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.s0;
import java.util.concurrent.Semaphore;

public class p extends f implements a.C0179a {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public g f5446b;
    /* access modifiers changed from: private */
    public JumpLoaderResult c;
    /* access modifiers changed from: private */
    public boolean d = true;
    /* access modifiers changed from: private */
    public boolean e;
    private Context f;
    private com.mbridge.msdk.foundation.same.task.b g;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.click.entity.a h;
    private Handler i = new Handler(Looper.getMainLooper());

    public class a implements k {
        public a() {
        }

        public void a(JumpLoaderResult jumpLoaderResult) {
            JumpLoaderResult unused = p.this.c = jumpLoaderResult;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            if (p.this.f5446b == null) {
                return;
            }
            if (p.this.c.isSuccess()) {
                p.this.f5446b.a(p.this.c);
            } else {
                p.this.f5446b.a(p.this.c, p.this.c.getMsg());
            }
        }
    }

    public class c extends com.mbridge.msdk.foundation.same.task.a {
        private final Semaphore a = new Semaphore(0);

        /* renamed from: b  reason: collision with root package name */
        private final Context f5447b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;
        private boolean g;
        private boolean h;
        private int i;
        private o.f j = new a();

        public c(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z, boolean z2, int i2) {
            this.f5447b = context;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = z;
            this.h = z2;
            this.i = i2;
        }

        private boolean a(int i2) {
            return i2 == 200;
        }

        private boolean b(int i2) {
            return i2 == 301 || i2 == 302 || i2 == 307;
        }

        private boolean c(String str) {
            return str.startsWith(RemoteSettings.FORWARD_SLASH_STRING);
        }

        /* access modifiers changed from: private */
        public boolean d(String str) {
            return q.a(str, this.f, p.this.c);
        }

        public void cancelTask() {
        }

        public void pauseTask(boolean z) {
        }

        public void runTask() {
            if (p.this.f5446b != null) {
                p.this.f5446b.b((Object) null);
            }
            JumpLoaderResult unused = p.this.c = new JumpLoaderResult();
            p.this.c.setUrl(this.c);
            JumpLoaderResult unused2 = p.this.c = a(this.c, this.g, this.h, this.f, this.i);
            if (!TextUtils.isEmpty(p.this.c.getExceptionMsg())) {
                p.this.c.setSuccess(true);
            }
            if (p.this.d && p.this.c.isSuccess()) {
                if (p.this.h != null) {
                    p.this.c.setStatusCode(p.this.h.f);
                }
                q.a(this.f, p.this.c, p.this.h, this.d, this.e, this.f5447b, this.j, this.a);
            }
        }

        public class a implements o.f {
            public a() {
            }

            public boolean a(String str) {
                boolean a2 = c.this.d(str);
                if (a2) {
                    a();
                }
                return a2;
            }

            public boolean b(String str) {
                return false;
            }

            public boolean c(String str) {
                boolean a2 = c.this.d(str);
                if (a2) {
                    a();
                }
                return a2;
            }

            public void a(String str, boolean z, String str2) {
                boolean unused = c.this.d(str);
                p.this.c.setContent(str2);
                a();
            }

            public void a(int i, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    p.this.c.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    p.this.c.setContent(str3);
                }
                boolean unused = c.this.d(str);
                a();
            }

            private void a() {
                synchronized (p.this) {
                    p.this.c.setSuccess(true);
                    c.this.a();
                }
            }
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        /* access modifiers changed from: private */
        public void a() {
            this.a.release();
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x005d  */
        /* JADX WARNING: Removed duplicated region for block: B:80:0x01d1 A[EDGE_INSN: B:80:0x01d1->B:75:0x01d1 ?: BREAK  , SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private com.mbridge.msdk.click.entity.JumpLoaderResult a(java.lang.String r16, boolean r17, boolean r18, com.mbridge.msdk.foundation.entity.CampaignEx r19, int r20) {
            /*
                r15 = this;
                r1 = r15
                r0 = r16
                java.lang.String r2 = ""
                com.mbridge.msdk.click.p r3 = com.mbridge.msdk.click.p.this
                boolean r3 = r3.e
                if (r3 == 0) goto L_0x001d
                android.content.Context r3 = r1.f5447b
                java.lang.String r3 = com.mbridge.msdk.setting.b.a(r3, r0)
                boolean r4 = android.text.TextUtils.isEmpty(r3)
                if (r4 != 0) goto L_0x001d
                java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r0, r3)
            L_0x001d:
                boolean r3 = com.mbridge.msdk.util.b.a()
                if (r3 == 0) goto L_0x0029
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r1.f
                java.lang.String r0 = com.mbridge.msdk.click.q.a(r3, r0)
            L_0x0029:
                r3 = r0
                com.mbridge.msdk.click.entity.JumpLoaderResult r4 = new com.mbridge.msdk.click.entity.JumpLoaderResult
                r4.<init>()
                com.mbridge.msdk.click.i r5 = new com.mbridge.msdk.click.i
                r5.<init>()
                boolean r0 = r15.b((java.lang.String) r3)     // Catch:{ Exception -> 0x004b }
                if (r0 != 0) goto L_0x004e
                java.net.URI r0 = java.net.URI.create(r3)     // Catch:{ Exception -> 0x004b }
                java.lang.String r6 = r0.getScheme()     // Catch:{ Exception -> 0x004b }
                java.lang.String r2 = r0.getHost()     // Catch:{ Exception -> 0x0049 }
            L_0x0046:
                r0 = r2
                r2 = r6
                goto L_0x0054
            L_0x0049:
                r0 = move-exception
                goto L_0x0050
            L_0x004b:
                r0 = move-exception
                r6 = r2
                goto L_0x0050
            L_0x004e:
                r0 = r2
                goto L_0x0054
            L_0x0050:
                r0.printStackTrace()
                goto L_0x0046
            L_0x0054:
                r6 = 0
                r8 = r3
                r7 = r6
                r3 = r2
                r2 = r0
            L_0x0059:
                r0 = 10
                if (r7 >= r0) goto L_0x01d1
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                boolean r0 = r0.d
                r9 = 0
                if (r0 != 0) goto L_0x0067
                return r9
            L_0x0067:
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                r12 = r17
                r13 = r18
                r10 = r19
                com.mbridge.msdk.click.entity.a r11 = r5.a(r8, r12, r13, r10)
                com.mbridge.msdk.click.entity.a unused = r0.h = r11
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                if (r0 != 0) goto L_0x008b
                r4.setUrl(r8)
                r4.setSuccess(r6)
                java.lang.String r0 = "request url is invalided"
                r4.setMsg(r0)
                goto L_0x01d1
            L_0x008b:
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r0 = r0.h
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                r11 = 1
                if (r0 != 0) goto L_0x00d8
                r4.setUrl(r8)
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r0 = r0.h
                r4.setExceptionMsg(r0)
                r4.setType(r11)
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r0 = r0.a()
                r4.setHeader(r0)
                r4.setSuccess(r6)
                if (r7 != 0) goto L_0x01d1
                com.mbridge.msdk.click.retry.a r7 = com.mbridge.msdk.click.retry.a.b()
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r9 = r0.h
                java.lang.String r11 = r1.e
                r10 = r19
                r12 = r17
                r13 = r18
                r14 = r20
                r7.a(r8, r9, r10, r11, r12, r13, r14)
                goto L_0x01d1
            L_0x00d8:
                r4.setSuccess(r11)
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                int r0 = r0.f
                boolean r0 = r15.b((int) r0)
                if (r0 == 0) goto L_0x0182
                r4.setIs302Jump(r11)
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r0 = r0.a
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L_0x0102
                r4.setjumpDone(r11)
                r4.setUrl(r8)
                goto L_0x01d1
            L_0x0102:
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r8 = r0.a
                boolean r0 = r15.b((java.lang.String) r8)
                if (r0 == 0) goto L_0x0133
                boolean r0 = r15.c(r8)
                if (r0 == 0) goto L_0x012b
                boolean r0 = android.text.TextUtils.isEmpty(r3)
                if (r0 != 0) goto L_0x012b
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r0 != 0) goto L_0x012b
                java.lang.String r0 = "://"
                java.lang.String r8 = oOOO0O0O.o00oO0o.C3038OoooO.OooO0o(r3, r0, r2, r8)
                r2 = r9
                r3 = r2
                goto L_0x014b
            L_0x012b:
                r4.setjumpDone(r11)
                r4.setUrl(r8)
                goto L_0x01d1
            L_0x0133:
                boolean r0 = r15.b((java.lang.String) r8)
                if (r0 != 0) goto L_0x014b
                java.net.URI r0 = java.net.URI.create(r8)     // Catch:{ Exception -> 0x0147 }
                java.lang.String r3 = r0.getScheme()     // Catch:{ Exception -> 0x0147 }
                java.lang.String r0 = r0.getHost()     // Catch:{ Exception -> 0x0147 }
                r2 = r0
                goto L_0x014b
            L_0x0147:
                r0 = move-exception
                r0.printStackTrace()
            L_0x014b:
                boolean r0 = r15.a((java.lang.String) r8)
                if (r0 == 0) goto L_0x0159
                r4.setjumpDone(r11)
                r4.setUrl(r8)
                goto L_0x01d1
            L_0x0159:
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                boolean r0 = r0.e
                if (r0 == 0) goto L_0x0171
                android.content.Context r0 = r1.f5447b
                java.lang.String r0 = com.mbridge.msdk.setting.b.a(r0, r8)
                boolean r9 = android.text.TextUtils.isEmpty(r0)
                if (r9 != 0) goto L_0x0171
                java.lang.String r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r8, r0)
            L_0x0171:
                boolean r0 = com.mbridge.msdk.util.b.a()
                if (r0 == 0) goto L_0x017e
                com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f
                java.lang.String r0 = com.mbridge.msdk.click.q.a(r0, r8)
                r8 = r0
            L_0x017e:
                int r7 = r7 + 1
                goto L_0x0059
            L_0x0182:
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                int r0 = r0.f
                boolean r0 = r15.a((int) r0)
                if (r0 == 0) goto L_0x01a2
                r4.setjumpDone(r11)
                r4.setUrl(r8)
                com.mbridge.msdk.click.p r0 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r0 = r0.h
                java.lang.String r0 = r0.g
                r4.setContent(r0)
                goto L_0x01d1
            L_0x01a2:
                r4.setjumpDone(r6)
                r4.setUrl(r8)
                if (r7 != 0) goto L_0x01d1
                com.mbridge.msdk.click.retry.a r7 = com.mbridge.msdk.click.retry.a.b()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "error code:"
                r0.<init>(r2)
                com.mbridge.msdk.click.p r2 = com.mbridge.msdk.click.p.this
                com.mbridge.msdk.click.entity.a r2 = r2.h
                int r2 = r2.f
                r0.append(r2)
                java.lang.String r9 = r0.toString()
                java.lang.String r11 = r1.e
                r10 = r19
                r12 = r17
                r13 = r18
                r14 = r20
                r7.a(r8, r9, r10, r11, r12, r13, r14)
            L_0x01d1:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.p.c.a(java.lang.String, boolean, boolean, com.mbridge.msdk.foundation.entity.CampaignEx, int):com.mbridge.msdk.click.entity.JumpLoaderResult");
        }

        private boolean a(String str) {
            return s0.a.b(str);
        }
    }

    public p(Context context) {
        this.f = context;
        this.g = new com.mbridge.msdk.foundation.same.task.b(context, 2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.mbridge.msdk.click.p$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.mbridge.msdk.click.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.mbridge.msdk.click.p$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.mbridge.msdk.click.p$c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r13, com.mbridge.msdk.click.g r14, boolean r15, java.lang.String r16, java.lang.String r17, com.mbridge.msdk.foundation.entity.CampaignEx r18, boolean r19, boolean r20, int r21) {
        /*
            r12 = this;
            r10 = r12
            r3 = r13
            r0 = r15
            r1 = r14
            r10.f5446b = r1
            r10.e = r0
            com.mbridge.msdk.click.entity.b r1 = new com.mbridge.msdk.click.entity.b
            r1.<init>()
            android.content.Context r2 = r10.f
            r1.a((android.content.Context) r2)
            r1.c((java.lang.String) r13)
            r1.b((boolean) r15)
            r4 = r16
            r1.a((java.lang.String) r4)
            r5 = r17
            r1.b((java.lang.String) r5)
            r6 = r18
            r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r6)
            r7 = r19
            r1.a((boolean) r7)
            r8 = r20
            r1.c((boolean) r8)
            r9 = r21
            r1.a((int) r9)
            java.lang.String r0 = "tcp"
            boolean r0 = r13.startsWith(r0)
            if (r0 == 0) goto L_0x0051
            com.mbridge.msdk.click.l r0 = new com.mbridge.msdk.click.l
            r0.<init>(r1)
            com.mbridge.msdk.click.g r1 = r10.f5446b
            r0.a((com.mbridge.msdk.click.g) r1)
            com.mbridge.msdk.click.p$a r1 = new com.mbridge.msdk.click.p$a
            r1.<init>()
            r0.a((com.mbridge.msdk.click.k) r1)
            goto L_0x0067
        L_0x0051:
            com.mbridge.msdk.click.p$c r11 = new com.mbridge.msdk.click.p$c
            android.content.Context r2 = r10.f
            r0 = r11
            r1 = r12
            r3 = r13
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r0.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0067:
            com.mbridge.msdk.foundation.same.task.b r1 = r10.g
            r1.b(r0, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.p.a(java.lang.String, com.mbridge.msdk.click.g, boolean, java.lang.String, java.lang.String, com.mbridge.msdk.foundation.entity.CampaignEx, boolean, boolean, int):void");
    }

    public void a(a.b bVar) {
        if (bVar == a.b.FINISH && this.d) {
            this.i.post(new b());
        }
    }
}
