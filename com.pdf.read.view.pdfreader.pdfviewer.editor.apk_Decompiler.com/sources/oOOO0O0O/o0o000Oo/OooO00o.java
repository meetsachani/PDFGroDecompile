package oOOO0O0O.o0O000Oo;

import com.box.androidsdk.content.auth.OAuthActivity;

public final class OooO00o extends Thread {
    public final /* synthetic */ OAuthActivity o0000OO;
    public final /* synthetic */ String o0000OO0;

    public OooO00o(OAuthActivity oAuthActivity, String str) {
        this.o0000OO = oAuthActivity;
        this.o0000OO0 = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0068, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007f, code lost:
        r0.printStackTrace();
        r1 = r8.o0000OO;
        r3 = r1.getString(2131624003);
        r4 = r0 instanceof java.util.concurrent.ExecutionException;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008f, code lost:
        if (r4 != false) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0091, code lost:
        r0 = ((java.util.concurrent.ExecutionException) r0).getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009b, code lost:
        if ((r0 instanceof com.box.androidsdk.content.BoxException) == false) goto L_0x00f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009d, code lost:
        r4 = (com.box.androidsdk.content.BoxException) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ac, code lost:
        if (r4.a() == 403) goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c3, code lost:
        r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r3, ":");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c8, code lost:
        r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r3, ":");
        r0.append(r1.getResources().getText(2131624004));
        r0.append("\n");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00df, code lost:
        r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r0.toString());
        r0.append(r6.c());
        r3 = new oOOO0O0O.o00OoO.C2446o00000Oo(3, r0.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f9, code lost:
        r3 = new oOOO0O0O.o00OoO.C2446o00000Oo(-1, r3 + ":" + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0111, code lost:
        r1.runOnUiThread(new oOOO0O0O.OooOO0o.R7N8DF4OVS(r1, 19, r3, false));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            java.lang.String r0 = "Unexpected user logged in. Expected "
            oOOO0O0O.o0O000Oo.SJowARcXwM r1 = oOOO0O0O.o0O000Oo.SJowARcXwM.DxDJysLV5r()     // Catch:{ Exception -> 0x0068 }
            com.box.androidsdk.content.auth.OAuthActivity r2 = r8.o0000OO     // Catch:{ Exception -> 0x0068 }
            com.box.androidsdk.content.models.BoxSession r2 = r2.l     // Catch:{ Exception -> 0x0068 }
            java.lang.String r3 = r8.o0000OO0     // Catch:{ Exception -> 0x0068 }
            monitor-enter(r1)     // Catch:{ Exception -> 0x0068 }
            java.util.concurrent.FutureTask r4 = new java.util.concurrent.FutureTask     // Catch:{ all -> 0x007c }
            com.box.androidsdk.content.auth.Wja3o2vx62 r5 = new com.box.androidsdk.content.auth.Wja3o2vx62     // Catch:{ all -> 0x007c }
            r5.<init>(r3, r2)     // Catch:{ all -> 0x007c }
            r4.<init>(r5)     // Catch:{ all -> 0x007c }
            oOOO0O0O.o0O000o.OooOOO0 r2 = oOOO0O0O.o0O000Oo.SJowARcXwM.HISPj7KHQ7     // Catch:{ all -> 0x007c }
            r2.submit(r4)     // Catch:{ all -> 0x007c }
            monitor-exit(r1)     // Catch:{ Exception -> 0x0068 }
            java.lang.Object r1 = r4.get()     // Catch:{ Exception -> 0x0068 }
            com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo r1 = (com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo) r1     // Catch:{ Exception -> 0x0068 }
            com.box.androidsdk.content.auth.OAuthActivity r2 = r8.o0000OO     // Catch:{ Exception -> 0x0068 }
            android.content.Intent r2 = r2.getIntent()     // Catch:{ Exception -> 0x0068 }
            java.lang.String r3 = "restrictToUserId"
            java.lang.String r2 = r2.getStringExtra(r3)     // Catch:{ Exception -> 0x0068 }
            boolean r3 = com.box.androidsdk.content.utils.HISPj7KHQ7.BsUTWEAMAI(r2)     // Catch:{ Exception -> 0x0068 }
            if (r3 != 0) goto L_0x006a
            com.box.androidsdk.content.models.BoxUser r3 = r1.g()     // Catch:{ Exception -> 0x0068 }
            java.lang.String r3 = r3.b()     // Catch:{ Exception -> 0x0068 }
            boolean r3 = r3.equals(r2)     // Catch:{ Exception -> 0x0068 }
            if (r3 == 0) goto L_0x0046
            goto L_0x006a
        L_0x0046:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ Exception -> 0x0068 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0068 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0068 }
            r4.append(r2)     // Catch:{ Exception -> 0x0068 }
            java.lang.String r0 = " received "
            r4.append(r0)     // Catch:{ Exception -> 0x0068 }
            com.box.androidsdk.content.models.BoxUser r0 = r1.g()     // Catch:{ Exception -> 0x0068 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0068 }
            r4.append(r0)     // Catch:{ Exception -> 0x0068 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0068 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0068 }
            throw r3     // Catch:{ Exception -> 0x0068 }
        L_0x0068:
            r0 = move-exception
            goto L_0x007f
        L_0x006a:
            com.box.androidsdk.content.auth.OAuthActivity r0 = r8.o0000OO     // Catch:{ Exception -> 0x0068 }
            r0.getClass()     // Catch:{ Exception -> 0x0068 }
            oOOO0O0O.OooOO0o.R7N8DF4OVS r2 = new oOOO0O0O.OooOO0o.R7N8DF4OVS     // Catch:{ Exception -> 0x0068 }
            r3 = 18
            r4 = 0
            r2.<init>(r0, r3, r1, r4)     // Catch:{ Exception -> 0x0068 }
            r0.runOnUiThread(r2)     // Catch:{ Exception -> 0x0068 }
            goto L_0x011a
        L_0x007c:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ Exception -> 0x0068 }
            throw r0     // Catch:{ Exception -> 0x0068 }
        L_0x007f:
            r0.printStackTrace()
            com.box.androidsdk.content.auth.OAuthActivity r1 = r8.o0000OO
            oOOO0O0O.OooOO0o.R7N8DF4OVS r2 = new oOOO0O0O.OooOO0o.R7N8DF4OVS
            r3 = 2131624003(0x7f0e0043, float:1.8875173E38)
            java.lang.String r3 = r1.getString(r3)
            boolean r4 = r0 instanceof java.util.concurrent.ExecutionException
            if (r4 == 0) goto L_0x0097
            java.util.concurrent.ExecutionException r0 = (java.util.concurrent.ExecutionException) r0
            java.lang.Throwable r0 = r0.getCause()
        L_0x0097:
            boolean r4 = r0 instanceof com.box.androidsdk.content.BoxException
            java.lang.String r5 = ":"
            if (r4 == 0) goto L_0x00f9
            r4 = r0
            com.box.androidsdk.content.BoxException r4 = (com.box.androidsdk.content.BoxException) r4
            com.box.androidsdk.content.models.BoxError r6 = r4.c()
            if (r6 == 0) goto L_0x00f9
            int r0 = r4.a()
            r7 = 403(0x193, float:5.65E-43)
            if (r0 == r7) goto L_0x00c8
            int r0 = r4.a()
            r4 = 401(0x191, float:5.62E-43)
            if (r0 == r4) goto L_0x00c8
            java.lang.String r0 = r6.b()
            java.lang.String r4 = "unauthorized_device"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x00c3
            goto L_0x00c8
        L_0x00c3:
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r3, r5)
            goto L_0x00df
        L_0x00c8:
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r3, r5)
            android.content.res.Resources r3 = r1.getResources()
            r4 = 2131624004(0x7f0e0044, float:1.8875175E38)
            java.lang.CharSequence r3 = r3.getText(r4)
            r0.append(r3)
            java.lang.String r3 = "\n"
            r0.append(r3)
        L_0x00df:
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r0)
            java.lang.String r3 = r6.c()
            r0.append(r3)
            oOOO0O0O.o00OoO.o00000Oo r3 = new oOOO0O0O.o00OoO.o00000Oo
            r4 = 3
            java.lang.String r0 = r0.toString()
            r3.<init>((int) r4, (java.lang.String) r0)
            goto L_0x0111
        L_0x00f9:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            oOOO0O0O.o00OoO.o00000Oo r3 = new oOOO0O0O.o00OoO.o00000Oo
            r4 = -1
            r3.<init>((int) r4, (java.lang.String) r0)
        L_0x0111:
            r0 = 19
            r4 = 0
            r2.<init>(r1, r0, r3, r4)
            r1.runOnUiThread(r2)
        L_0x011a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000Oo.OooO00o.run():void");
    }
}
