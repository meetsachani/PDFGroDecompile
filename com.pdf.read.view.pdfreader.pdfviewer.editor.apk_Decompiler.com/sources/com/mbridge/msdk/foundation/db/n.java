package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.text.TextUtils;
import com.ironsource.dc;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y0;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.net.URLEncoder;

public class n extends a<m> {
    private static final String a = "com.mbridge.msdk.foundation.db.n";

    /* renamed from: b  reason: collision with root package name */
    private static n f5542b;

    private n(f fVar) {
        super(fVar);
    }

    public static n a(f fVar) {
        if (f5542b == null) {
            synchronized (n.class) {
                try {
                    if (f5542b == null) {
                        f5542b = new n(fVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5542b;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.String[], android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r1 != 0) goto L_0x0026;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        if (r1 == 0) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0033 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized int a() {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r1 = 0
            java.lang.String r2 = "select count(*) from reward_report"
            android.database.sqlite.SQLiteDatabase r3 = r4.getReadableDatabase()     // Catch:{ Exception -> 0x001c }
            android.database.Cursor r1 = r3.rawQuery(r2, r1)     // Catch:{ Exception -> 0x001c }
            if (r1 == 0) goto L_0x001e
            boolean r2 = r1.moveToFirst()     // Catch:{ Exception -> 0x001c }
            if (r2 == 0) goto L_0x001e
            int r0 = r1.getInt(r0)     // Catch:{ Exception -> 0x001c }
            goto L_0x001e
        L_0x001a:
            r0 = move-exception
            goto L_0x002e
        L_0x001c:
            r2 = move-exception
            goto L_0x0021
        L_0x001e:
            if (r1 == 0) goto L_0x002c
            goto L_0x0026
        L_0x0021:
            r2.printStackTrace()     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x002c
        L_0x0026:
            r1.close()     // Catch:{ Exception -> 0x002c }
            goto L_0x002c
        L_0x002a:
            r0 = move-exception
            goto L_0x0034
        L_0x002c:
            monitor-exit(r4)
            return r0
        L_0x002e:
            if (r1 == 0) goto L_0x0033
            r1.close()     // Catch:{ Exception -> 0x0033 }
        L_0x0033:
            throw r0     // Catch:{ all -> 0x002a }
        L_0x0034:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.n.a():int");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:19|20|(2:140|141)|142|143) */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x035b, code lost:
        if (r11 == null) goto L_0x0367;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:142:0x0366 */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0363 A[SYNTHETIC, Splitter:B:140:0x0363] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.util.List<com.mbridge.msdk.foundation.entity.m> a(java.lang.String r25) {
        /*
            r24 = this;
            r0 = r25
            monitor-enter(r24)
            boolean r1 = android.text.TextUtils.isEmpty(r25)     // Catch:{ all -> 0x0341 }
            if (r1 != 0) goto L_0x0367
            android.database.sqlite.SQLiteDatabase r2 = r24.getReadableDatabase()     // Catch:{ Exception -> 0x034d, all -> 0x034a }
            java.lang.String r3 = "reward_report"
            java.lang.String r5 = "key=?"
            java.lang.String[] r6 = new java.lang.String[]{r25}     // Catch:{ Exception -> 0x034d, all -> 0x034a }
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x034d, all -> 0x034a }
            if (r11 == 0) goto L_0x0345
            int r1 = r11.getCount()     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            if (r1 <= 0) goto L_0x0345
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r12.<init>()     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
        L_0x002a:
            boolean r1 = r11.moveToNext()     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            if (r1 == 0) goto L_0x033b
            java.lang.String r1 = "key"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r3 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "networkType"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            int r4 = r11.getInt(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "network_str"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r7 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "isCompleteView"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r11.getInt(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "watchedMillis"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r11.getInt(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "videoLength"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            int r16 = r11.getInt(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "offerUrl"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r5 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "reason"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r8 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "result"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            int r6 = r11.getInt(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "duration"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r19 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "videoSize"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            int r20 = r11.getInt(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "campaignId"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r9 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = "video_url"
            int r1 = r11.getColumnIndex(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r1 = r11.getString(r1)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r2 = "unitId"
            int r2 = r11.getColumnIndex(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r15 = r11.getString(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r2 = "rid"
            int r2 = r11.getColumnIndex(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r14 = r11.getString(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r2 = "rid_n"
            int r2 = r11.getColumnIndex(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r13 = r11.getString(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r2 = "ad_type"
            int r2 = r11.getColumnIndex(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r2 = r11.getString(r2)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r10 = "resource_type"
            int r10 = r11.getColumnIndex(r10)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r10 = r11.getString(r10)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r22 = r12
            java.lang.String r12 = "device_id"
            int r12 = r11.getColumnIndex(r12)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r12 = r11.getString(r12)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r17 = r12
            java.lang.String r12 = "creative"
            int r12 = r11.getColumnIndex(r12)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            java.lang.String r12 = r11.getString(r12)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r18 = r12
            java.lang.String r12 = "adspace_t"
            int r12 = r11.getColumnIndex(r12)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            int r12 = r11.getInt(r12)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            r21 = r10
            java.lang.String r10 = "2000021"
            boolean r10 = r0.equals(r10)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            if (r10 == 0) goto L_0x0131
            com.mbridge.msdk.foundation.entity.m r10 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x012e }
            r2 = r10
            r6 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x012e }
            r10.b((java.lang.String) r9)     // Catch:{ Exception -> 0x012e }
            r10.v(r1)     // Catch:{ Exception -> 0x012e }
            r10.n(r14)     // Catch:{ Exception -> 0x012e }
            r10.o(r13)     // Catch:{ Exception -> 0x012e }
            r10.u(r15)     // Catch:{ Exception -> 0x012e }
            r7 = r0
            r5 = r11
            goto L_0x02f3
        L_0x012a:
            r0 = move-exception
            r10 = r11
            goto L_0x0361
        L_0x012e:
            r0 = move-exception
            goto L_0x034f
        L_0x0131:
            java.lang.String r10 = "2000022"
            boolean r10 = r0.equals(r10)     // Catch:{ Exception -> 0x0338, all -> 0x0334 }
            if (r10 == 0) goto L_0x0179
            com.mbridge.msdk.foundation.entity.m r10 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x0174, all -> 0x0170 }
            r12 = r13
            r13 = r10
            r23 = r11
            r11 = r14
            r14 = r3
            r3 = r15
            r15 = r4
            r17 = r5
            r18 = r6
            r21 = r7
            r13.<init>((java.lang.String) r14, (int) r15, (int) r16, (java.lang.String) r17, (int) r18, (java.lang.String) r19, (int) r20, (java.lang.String) r21)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.b((java.lang.String) r9)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.v(r1)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.n(r11)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.u(r3)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.m(r8)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.o(r12)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r10.a((java.lang.String) r2)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
        L_0x0161:
            r7 = r0
        L_0x0162:
            r5 = r23
            goto L_0x02f3
        L_0x0166:
            r0 = move-exception
        L_0x0167:
            r10 = r23
            goto L_0x0361
        L_0x016b:
            r0 = move-exception
        L_0x016c:
            r11 = r23
            goto L_0x034f
        L_0x0170:
            r0 = move-exception
            r23 = r11
            goto L_0x0167
        L_0x0174:
            r0 = move-exception
            r23 = r11
            goto L_0x034f
        L_0x0179:
            r23 = r11
            r11 = r14
            r10 = r15
            java.lang.String r1 = "2000025"
            boolean r1 = r0.equals(r1)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            if (r1 == 0) goto L_0x0194
            com.mbridge.msdk.foundation.entity.m r10 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r13 = r10
            r14 = r3
            r15 = r4
            r17 = r5
            r18 = r6
            r21 = r7
            r13.<init>((java.lang.String) r14, (int) r15, (int) r16, (java.lang.String) r17, (int) r18, (java.lang.String) r19, (int) r20, (java.lang.String) r21)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            goto L_0x0161
        L_0x0194:
            java.lang.String r1 = "2000024"
            boolean r1 = r0.equals(r1)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            if (r1 == 0) goto L_0x01a4
            com.mbridge.msdk.foundation.entity.m r10 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r2 = r10
            r6 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            goto L_0x0161
        L_0x01a4:
            java.lang.String r1 = "2000039"
            boolean r1 = r1.equals(r0)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            if (r1 == 0) goto L_0x01d1
            java.lang.String r1 = "h5_click_data"
            r14 = r23
            int r1 = r14.getColumnIndex(r1)     // Catch:{ Exception -> 0x01c5, all -> 0x01c1 }
            java.lang.String r1 = r14.getString(r1)     // Catch:{ Exception -> 0x01c5, all -> 0x01c1 }
            com.mbridge.msdk.foundation.entity.m r10 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x01c5, all -> 0x01c1 }
            r10.<init>(r1)     // Catch:{ Exception -> 0x01c5, all -> 0x01c1 }
            r7 = r0
            r5 = r14
            goto L_0x02f3
        L_0x01c1:
            r0 = move-exception
        L_0x01c2:
            r10 = r14
            goto L_0x0361
        L_0x01c5:
            r0 = move-exception
        L_0x01c6:
            r11 = r14
            goto L_0x034f
        L_0x01c9:
            r0 = move-exception
            r14 = r23
            goto L_0x01c2
        L_0x01cd:
            r0 = move-exception
            r14 = r23
            goto L_0x01c6
        L_0x01d1:
            r14 = r23
            java.lang.String r1 = "2000043"
            boolean r1 = r1.equals(r0)     // Catch:{ Exception -> 0x0330, all -> 0x032c }
            if (r1 == 0) goto L_0x0237
            java.lang.String r1 = "type"
            int r1 = r14.getColumnIndex(r1)     // Catch:{ Exception -> 0x0232, all -> 0x022d }
            java.lang.String r15 = r14.getString(r1)     // Catch:{ Exception -> 0x0232, all -> 0x022d }
            java.lang.String r1 = "endcard_url"
            int r1 = r14.getColumnIndex(r1)     // Catch:{ Exception -> 0x0232, all -> 0x022d }
            java.lang.String r5 = r14.getString(r1)     // Catch:{ Exception -> 0x0232, all -> 0x022d }
            com.mbridge.msdk.foundation.entity.m r7 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x0232, all -> 0x022d }
            r1 = r7
            r4 = r2
            r2 = r25
            r3 = r6
            r6 = r4
            r4 = r19
            r23 = r14
            r14 = r6
            r6 = r9
            r0 = r7
            r7 = r10
            r10 = r9
            r9 = r15
            r1.<init>((java.lang.String) r2, (int) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r0.n(r11)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r0.o(r13)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            boolean r1 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            if (r1 != 0) goto L_0x0213
            r0.b((java.lang.String) r10)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
        L_0x0213:
            r0.a((int) r12)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r0.a((java.lang.String) r14)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r1 = r21
            r0.p(r1)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r2 = r17
            r0.d((java.lang.String) r2)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r3 = r18
            r0.c((java.lang.String) r3)     // Catch:{ Exception -> 0x016b, all -> 0x0166 }
            r7 = r25
            r10 = r0
            goto L_0x0162
        L_0x022d:
            r0 = move-exception
            r23 = r14
            goto L_0x0167
        L_0x0232:
            r0 = move-exception
            r23 = r14
            goto L_0x016c
        L_0x0237:
            r0 = r9
            r23 = r14
            r3 = r18
            r1 = r21
            r14 = r2
            r2 = r17
            java.lang.String r5 = "2000045"
            r7 = r25
            boolean r5 = r5.equals(r7)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            if (r5 == 0) goto L_0x028a
            com.mbridge.msdk.foundation.entity.m r1 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            r1.<init>()     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            r1.j(r7)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            r1.c((int) r4)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            r1.d((int) r6)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            r1.b((java.lang.String) r0)     // Catch:{ Exception -> 0x0286, all -> 0x0282 }
            java.lang.String r0 = "template_url"
            r5 = r23
            int r0 = r5.getColumnIndex(r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.t(r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.m(r8)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.n(r11)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.o(r13)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.u(r10)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
        L_0x0277:
            r10 = r1
            goto L_0x02f3
        L_0x027a:
            r0 = move-exception
        L_0x027b:
            r10 = r5
            goto L_0x0361
        L_0x027e:
            r0 = move-exception
        L_0x027f:
            r11 = r5
            goto L_0x034f
        L_0x0282:
            r0 = move-exception
            r5 = r23
            goto L_0x027b
        L_0x0286:
            r0 = move-exception
            r5 = r23
            goto L_0x027f
        L_0x028a:
            r5 = r23
            java.lang.String r9 = "2000044"
            boolean r9 = r9.equals(r7)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            if (r9 == 0) goto L_0x02bc
            com.mbridge.msdk.foundation.entity.m r1 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.<init>()     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.j(r7)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.c((int) r4)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.b((java.lang.String) r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String r0 = "image_url"
            int r0 = r5.getColumnIndex(r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String r0 = r5.getString(r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.i(r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.m(r8)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.n(r11)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.o(r13)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r1.u(r10)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            goto L_0x0277
        L_0x02bc:
            java.lang.String r9 = "2000054"
            boolean r9 = r9.equals(r7)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            if (r9 == 0) goto L_0x02f2
            com.mbridge.msdk.foundation.entity.m r9 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.<init>()     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.j(r7)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.p(r1)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.u(r10)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.d((java.lang.String) r2)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.a((java.lang.String) r14)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.b((java.lang.String) r0)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.n(r11)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.o(r13)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.d((int) r6)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.m(r8)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.c((int) r4)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.c((java.lang.String) r3)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r9.a((int) r12)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r10 = r9
            goto L_0x02f3
        L_0x02f2:
            r10 = 0
        L_0x02f3:
            if (r10 == 0) goto L_0x02fb
            r0 = r22
            r0.add(r10)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            goto L_0x02fd
        L_0x02fb:
            r0 = r22
        L_0x02fd:
            java.lang.String r1 = "id"
            int r1 = r5.getColumnIndex(r1)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            int r1 = r5.getInt(r1)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            android.database.sqlite.SQLiteDatabase r2 = r24.getWritableDatabase()     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String r3 = "reward_report"
            java.lang.String r4 = "id = ?"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r6.<init>()     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r6.append(r1)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String r1 = ""
            r6.append(r1)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String r1 = r6.toString()     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r2.delete(r3, r4, r1)     // Catch:{ Exception -> 0x027e, all -> 0x027a }
            r12 = r0
            r11 = r5
            r0 = r7
            goto L_0x002a
        L_0x032c:
            r0 = move-exception
            r5 = r14
            goto L_0x027b
        L_0x0330:
            r0 = move-exception
            r5 = r14
            goto L_0x027f
        L_0x0334:
            r0 = move-exception
            r5 = r11
            goto L_0x027b
        L_0x0338:
            r0 = move-exception
            r5 = r11
            goto L_0x034f
        L_0x033b:
            r5 = r11
            r0 = r12
            r5.close()     // Catch:{ Exception -> 0x0343 }
            goto L_0x0343
        L_0x0341:
            r0 = move-exception
            goto L_0x036a
        L_0x0343:
            monitor-exit(r24)
            return r0
        L_0x0345:
            r5 = r11
            if (r5 == 0) goto L_0x0367
            r11 = r5
            goto L_0x035d
        L_0x034a:
            r0 = move-exception
            r10 = 0
            goto L_0x0361
        L_0x034d:
            r0 = move-exception
            r11 = 0
        L_0x034f:
            r0.printStackTrace()     // Catch:{ all -> 0x012a }
            java.lang.String r1 = a     // Catch:{ all -> 0x012a }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x012a }
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)     // Catch:{ all -> 0x012a }
            if (r11 == 0) goto L_0x0367
        L_0x035d:
            r11.close()     // Catch:{ Exception -> 0x0367 }
            goto L_0x0367
        L_0x0361:
            if (r10 == 0) goto L_0x0366
            r10.close()     // Catch:{ Exception -> 0x0366 }
        L_0x0366:
            throw r0     // Catch:{ all -> 0x0341 }
        L_0x0367:
            monitor-exit(r24)
            r1 = 0
            return r1
        L_0x036a:
            monitor-exit(r24)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.n.a(java.lang.String):java.util.List");
    }

    public synchronized long a(m mVar) {
        if (mVar != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", mVar.n());
                contentValues.put("networkType", Integer.valueOf(mVar.q()));
                contentValues.put("network_str", mVar.r());
                contentValues.put("isCompleteView", Integer.valueOf(mVar.m()));
                contentValues.put("watchedMillis", Integer.valueOf(mVar.F()));
                contentValues.put(MRAIDPresenter.VIDEO_LENGTH, Integer.valueOf(mVar.C()));
                if (!TextUtils.isEmpty(mVar.s())) {
                    contentValues.put("offerUrl", mVar.s());
                }
                if (!TextUtils.isEmpty(mVar.t())) {
                    contentValues.put("reason", URLEncoder.encode(mVar.t(), dc.N));
                }
                contentValues.put("result", Integer.valueOf(mVar.x()));
                contentValues.put(IronSourceConstants.EVENTS_DURATION, mVar.g());
                contentValues.put("videoSize", Long.valueOf(mVar.D()));
                contentValues.put("type", mVar.h());
                String i = mVar.i();
                if (!TextUtils.isEmpty(i)) {
                    contentValues.put(CampaignEx.ENDCARD_URL, i);
                }
                String E = mVar.E();
                if (!TextUtils.isEmpty(E)) {
                    contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, E);
                }
                String u = mVar.u();
                if (!TextUtils.isEmpty(u)) {
                    contentValues.put("rid", u);
                }
                String v = mVar.v();
                if (!TextUtils.isEmpty(v)) {
                    contentValues.put("rid_n", v);
                }
                String z = mVar.z();
                if (!TextUtils.isEmpty(z)) {
                    contentValues.put("template_url", z);
                }
                String l = mVar.l();
                if (!TextUtils.isEmpty(l)) {
                    contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, l);
                }
                String a2 = mVar.a();
                if (!TextUtils.isEmpty(a2)) {
                    contentValues.put("ad_type", URLEncoder.encode(a2, dc.N));
                }
                contentValues.put("unitId", mVar.B());
                contentValues.put("campaignId", mVar.d());
                if ("2000039".equals(mVar.n())) {
                    String b2 = o.b(mVar);
                    if (y0.b(b2)) {
                        contentValues.put("h5_click_data", b2);
                    }
                }
                String w = mVar.w();
                if (!TextUtils.isEmpty(w)) {
                    contentValues.put("resource_type", URLEncoder.encode(w, dc.N));
                }
                String f = mVar.f();
                if (!TextUtils.isEmpty(f)) {
                    contentValues.put("device_id", URLEncoder.encode(f, dc.N));
                }
                String e = mVar.e();
                if (!TextUtils.isEmpty(e)) {
                    contentValues.put("creative", URLEncoder.encode(e, dc.N));
                }
                contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(mVar.b()));
                return getWritableDatabase().insert("reward_report", (String) null, contentValues);
            } catch (Exception e2) {
                o0.b(a, e2.getMessage());
            } catch (Throwable th) {
                throw th;
            }
        }
        return -1;
    }
}
