package com.bytedance.sdk.openadsdk.uQ;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import java.util.ArrayList;
import java.util.List;

public class Is {
    private static Context EM;
    /* access modifiers changed from: private */
    public static final long eV = System.currentTimeMillis();
    private Runnable Da = new Runnable() {
        public void run() {
            Is is = Is.this;
            Boolean unused = is.Eq = Boolean.valueOf(is.Is.isMonitorOpen());
            if (Is.this.Eq.booleanValue()) {
                Is is2 = Is.this;
                is2.Is((List<EM>) is2.bTR);
                Is.this.bTR.clear();
            }
        }
    };
    /* access modifiers changed from: private */
    public Boolean Eq;
    /* access modifiers changed from: private */
    public vDE Is;
    /* access modifiers changed from: private */
    public Runnable VH = new Runnable() {
        public void run() {
            String str;
            String str2;
            ArrayList arrayList;
            String str3 = "BusMonitorCenter";
            String str4 = "is_init";
            String str5 = "mediation";
            try {
                SQLiteDatabase vDE = com.bytedance.sdk.openadsdk.uQ.Is.Is.vDE();
                if (vDE != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"};
                    String[] strArr2 = {String.valueOf(Is.eV)};
                    try {
                        int max = Math.max(10, Is.this.Is.getOnceLogCount());
                        int i = max > 100 ? 10 : max;
                        Cursor query = vDE.query("monitor_table", strArr, "timestamp <= ?", strArr2, (String) null, (String) null, (String) null, String.valueOf(i));
                        if (query != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int i2 = i;
                            ArrayList arrayList3 = new ArrayList();
                            while (query.moveToNext()) {
                                String str6 = str3;
                                try {
                                    com.bytedance.sdk.openadsdk.uQ.vDE.Is is = new com.bytedance.sdk.openadsdk.uQ.vDE.Is();
                                    if (query.getColumnIndex("_id") >= 0) {
                                        arrayList = arrayList2;
                                        str2 = str4;
                                        str = str5;
                                        long j = query.getLong(query.getColumnIndex("_id"));
                                        is.Is(j);
                                        arrayList3.add(String.valueOf(j));
                                    } else {
                                        str2 = str4;
                                        str = str5;
                                        arrayList = arrayList2;
                                    }
                                    if (query.getColumnIndex("sdk_version") >= 0) {
                                        is.Is(query.getString(query.getColumnIndex("sdk_version")));
                                    }
                                    if (query.getColumnIndex("scene") >= 0) {
                                        is.vDE(query.getString(query.getColumnIndex("scene")));
                                    }
                                    if (query.getColumnIndex("start_count") >= 0) {
                                        is.Is(query.getInt(query.getColumnIndex("start_count")));
                                    }
                                    if (query.getColumnIndex("success_count") >= 0) {
                                        is.vDE(query.getInt(query.getColumnIndex("success_count")));
                                    }
                                    if (query.getColumnIndex("fail_count") >= 0) {
                                        is.Eq(query.getInt(query.getColumnIndex("fail_count")));
                                    }
                                    if (query.getColumnIndex("rit") >= 0) {
                                        is.Eq(query.getString(query.getColumnIndex("rit")));
                                    }
                                    if (query.getColumnIndex("tag") >= 0) {
                                        is.EM(query.getString(query.getColumnIndex("tag")));
                                    }
                                    if (query.getColumnIndex("label") >= 0) {
                                        is.eV(query.getString(query.getColumnIndex("label")));
                                    }
                                    String str7 = str;
                                    if (query.getColumnIndex(str7) >= 0) {
                                        is.rJU(query.getString(query.getColumnIndex(str7)));
                                    }
                                    String str8 = str2;
                                    if (query.getColumnIndex(str8) >= 0) {
                                        is.EM(query.getInt(query.getColumnIndex(str8)));
                                    }
                                    if (query.getColumnIndex("extra") >= 0) {
                                        is.bTR(query.getString(query.getColumnIndex("extra")));
                                    }
                                    arrayList2 = arrayList;
                                    arrayList2.add(is);
                                    str3 = str6;
                                    String str9 = str8;
                                    str5 = str7;
                                    str4 = str9;
                                } catch (Throwable th) {
                                    th = th;
                                    str3 = str6;
                                    Log.e(str3, th.getMessage());
                                }
                            }
                            String str10 = str3;
                            query.close();
                            str3 = str10;
                            Log.i(str3, "exec upload ...");
                            if (!arrayList2.isEmpty()) {
                                try {
                                    Is.this.Is.onMonitorUpload(arrayList2);
                                    SQLiteDatabase Is2 = com.bytedance.sdk.openadsdk.uQ.Is.Is.Is();
                                    if (Is2 != null && Is2.isOpen()) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("_id IN (");
                                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                            sb.append("?");
                                            if (i3 < arrayList3.size() - 1) {
                                                sb.append(",");
                                            }
                                        }
                                        sb.append(")");
                                        Is2.delete("monitor_table", sb.toString(), (String[]) arrayList3.toArray(new String[0]));
                                        if (Is.this.vDE != null) {
                                            Is.this.vDE.Is(Is.eV);
                                        }
                                    }
                                    if (arrayList2.size() >= i2 && Is.this.rJU <= 1000) {
                                        Is.this.Is(false);
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    Log.e(str3, th.getMessage());
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Log.e(str3, th.getMessage());
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                Log.e(str3, th.getMessage());
            }
        }
    };
    /* access modifiers changed from: private */
    public final ArrayList<EM> bTR = new ArrayList<>();
    /* access modifiers changed from: private */
    public int rJU = 0;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.uQ.Eq.Is vDE;

    private Is(vDE vde) {
        try {
            this.Is = new BusMonitorDependWrapper(vde);
            this.vDE = new com.bytedance.sdk.openadsdk.uQ.Eq.Is(vde.getContext());
            EM = vde.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static /* synthetic */ int EM(Is is) {
        int i = is.rJU;
        is.rJU = i + 1;
        return i;
    }

    private boolean Eq() {
        if (this.Eq == null) {
            vDE vde = this.Is;
            if (vde == null || vde.getContext() == null || this.Is.getHandler() == null) {
                return false;
            }
        } else {
            vDE vde2 = this.Is;
            if (vde2 == null || vde2.getContext() == null || !this.Is.isMonitorOpen() || this.Is.getHandler() == null) {
                return false;
            }
        }
        return true;
    }

    public static Is Is(vDE vde) {
        return new Is(vde);
    }

    public static Context Is() {
        Context context = EM;
        if (context != null) {
            return context;
        }
        return BusMonitorDependWrapper.getReflectContext();
    }

    public void Is(final EM em) {
        if (em != null && Eq()) {
            this.Is.getHandler().post(new Runnable() {
                public void run() {
                    Is is = Is.this;
                    Boolean unused = is.Eq = Boolean.valueOf(is.Is.isMonitorOpen());
                    if (Is.this.Eq.booleanValue()) {
                        Is.this.bTR.add(em);
                        if (Is.this.bTR.size() >= 10) {
                            Is is2 = Is.this;
                            is2.Is((List<EM>) is2.bTR);
                            Is.this.bTR.clear();
                        }
                    }
                }
            });
            this.Is.getHandler().removeCallbacks(this.Da);
            this.Is.getHandler().postDelayed(this.Da, 5000);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01b9 A[SYNTHETIC, Splitter:B:50:0x01b9] */
    /* JADX WARNING: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.util.List<com.bytedance.sdk.openadsdk.uQ.EM> r28) {
        /*
            r27 = this;
            r0 = r28
            java.lang.String r1 = "BusMonitorCenter"
            r2 = 0
            if (r0 == 0) goto L_0x01d9
            boolean r3 = r28.isEmpty()     // Catch:{ all -> 0x01af }
            if (r3 != 0) goto L_0x01d9
            android.database.sqlite.SQLiteDatabase r3 = com.bytedance.sdk.openadsdk.uQ.Is.Is.Is()     // Catch:{ all -> 0x01af }
            if (r3 == 0) goto L_0x01ad
            r3.beginTransaction()     // Catch:{ all -> 0x00a7 }
            r4 = 0
            r12 = r4
        L_0x0018:
            int r4 = r28.size()     // Catch:{ all -> 0x00a7 }
            if (r12 >= r4) goto L_0x0195
            java.lang.Object r4 = r0.get(r12)     // Catch:{ all -> 0x00a7 }
            com.bytedance.sdk.openadsdk.uQ.EM r4 = (com.bytedance.sdk.openadsdk.uQ.EM) r4     // Catch:{ all -> 0x00a7 }
            if (r4 == 0) goto L_0x0191
            com.bytedance.sdk.openadsdk.uQ.vDE.Is r13 = r4.generatorModel()     // Catch:{ all -> 0x00a7 }
            if (r13 == 0) goto L_0x0191
            java.lang.String r14 = "_id"
            java.lang.String r15 = "sdk_version"
            java.lang.String r16 = "scene"
            java.lang.String r17 = "start_count"
            java.lang.String r18 = "success_count"
            java.lang.String r19 = "fail_count"
            java.lang.String r20 = "rit"
            java.lang.String r21 = "tag"
            java.lang.String r22 = "label"
            java.lang.String r23 = "timestamp"
            java.lang.String r24 = "mediation"
            java.lang.String r25 = "is_init"
            java.lang.String r26 = "extra"
            java.lang.String[] r6 = new java.lang.String[]{r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26}     // Catch:{ all -> 0x00a7 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?"
            r4.<init>(r5)     // Catch:{ all -> 0x00a7 }
            java.lang.String r7 = r4.toString()     // Catch:{ all -> 0x00a7 }
            java.lang.String r14 = r13.vDE()     // Catch:{ all -> 0x00a7 }
            java.lang.String r15 = r13.Eq()     // Catch:{ all -> 0x00a7 }
            java.lang.String r16 = r13.bTR()     // Catch:{ all -> 0x00a7 }
            java.lang.String r17 = r13.Da()     // Catch:{ all -> 0x00a7 }
            java.lang.String r18 = r13.VH()     // Catch:{ all -> 0x00a7 }
            java.lang.String r19 = r13.PLq()     // Catch:{ all -> 0x00a7 }
            int r4 = r13.eAq()     // Catch:{ all -> 0x00a7 }
            java.lang.String r20 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x00a7 }
            java.lang.String r21 = r13.vZ()     // Catch:{ all -> 0x00a7 }
            java.lang.String[] r8 = new java.lang.String[]{r14, r15, r16, r17, r18, r19, r20, r21}     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "monitor_table"
            r10 = 0
            r11 = 0
            r9 = 0
            r4 = r3
            android.database.Cursor r4 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "timestamp"
            java.lang.String r6 = "fail_count"
            java.lang.String r7 = "success_count"
            java.lang.String r8 = "start_count"
            java.lang.String r9 = "_id"
            if (r4 == 0) goto L_0x00f9
            boolean r10 = r4.moveToNext()     // Catch:{ all -> 0x00a7 }
            if (r10 == 0) goto L_0x00f6
            int r10 = r4.getColumnIndex(r9)     // Catch:{ all -> 0x00a7 }
            if (r10 < 0) goto L_0x00ab
            long r10 = r4.getLong(r10)     // Catch:{ all -> 0x00a7 }
            r13.Is((long) r10)     // Catch:{ all -> 0x00a7 }
            goto L_0x00ab
        L_0x00a7:
            r0 = move-exception
            r2 = r3
            goto L_0x01b0
        L_0x00ab:
            int r10 = r4.getColumnIndex(r8)     // Catch:{ all -> 0x00a7 }
            if (r10 < 0) goto L_0x00bd
            int r10 = r4.getInt(r10)     // Catch:{ all -> 0x00a7 }
            int r11 = r13.EM()     // Catch:{ all -> 0x00a7 }
            int r10 = r10 + r11
            r13.Is((int) r10)     // Catch:{ all -> 0x00a7 }
        L_0x00bd:
            int r10 = r4.getColumnIndex(r7)     // Catch:{ all -> 0x00a7 }
            if (r10 < 0) goto L_0x00cf
            int r10 = r4.getInt(r10)     // Catch:{ all -> 0x00a7 }
            int r11 = r13.eV()     // Catch:{ all -> 0x00a7 }
            int r10 = r10 + r11
            r13.vDE((int) r10)     // Catch:{ all -> 0x00a7 }
        L_0x00cf:
            int r10 = r4.getColumnIndex(r6)     // Catch:{ all -> 0x00a7 }
            if (r10 < 0) goto L_0x00e1
            int r10 = r4.getInt(r10)     // Catch:{ all -> 0x00a7 }
            int r11 = r13.rJU()     // Catch:{ all -> 0x00a7 }
            int r10 = r10 + r11
            r13.Eq((int) r10)     // Catch:{ all -> 0x00a7 }
        L_0x00e1:
            int r10 = r4.getColumnIndex(r5)     // Catch:{ all -> 0x00a7 }
            if (r10 < 0) goto L_0x00f6
            long r10 = r4.getLong(r10)     // Catch:{ all -> 0x00a7 }
            long r14 = r13.nO()     // Catch:{ all -> 0x00a7 }
            long r10 = java.lang.Math.min(r10, r14)     // Catch:{ all -> 0x00a7 }
            r13.vDE((long) r10)     // Catch:{ all -> 0x00a7 }
        L_0x00f6:
            r4.close()     // Catch:{ all -> 0x00a7 }
        L_0x00f9:
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch:{ all -> 0x00a7 }
            r4.<init>()     // Catch:{ all -> 0x00a7 }
            long r10 = r13.Is()     // Catch:{ all -> 0x00a7 }
            r14 = 0
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 <= 0) goto L_0x0113
            long r10 = r13.Is()     // Catch:{ all -> 0x00a7 }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x00a7 }
            r4.put(r9, r10)     // Catch:{ all -> 0x00a7 }
        L_0x0113:
            java.lang.String r9 = "sdk_version"
            java.lang.String r10 = r13.vDE()     // Catch:{ all -> 0x00a7 }
            r4.put(r9, r10)     // Catch:{ all -> 0x00a7 }
            java.lang.String r9 = "scene"
            java.lang.String r10 = r13.Eq()     // Catch:{ all -> 0x00a7 }
            r4.put(r9, r10)     // Catch:{ all -> 0x00a7 }
            int r9 = r13.EM()     // Catch:{ all -> 0x00a7 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x00a7 }
            r4.put(r8, r9)     // Catch:{ all -> 0x00a7 }
            int r8 = r13.eV()     // Catch:{ all -> 0x00a7 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x00a7 }
            r4.put(r7, r8)     // Catch:{ all -> 0x00a7 }
            int r7 = r13.rJU()     // Catch:{ all -> 0x00a7 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x00a7 }
            r4.put(r6, r7)     // Catch:{ all -> 0x00a7 }
            java.lang.String r6 = "rit"
            java.lang.String r7 = r13.bTR()     // Catch:{ all -> 0x00a7 }
            r4.put(r6, r7)     // Catch:{ all -> 0x00a7 }
            java.lang.String r6 = "tag"
            java.lang.String r7 = r13.Da()     // Catch:{ all -> 0x00a7 }
            r4.put(r6, r7)     // Catch:{ all -> 0x00a7 }
            java.lang.String r6 = "label"
            java.lang.String r7 = r13.VH()     // Catch:{ all -> 0x00a7 }
            r4.put(r6, r7)     // Catch:{ all -> 0x00a7 }
            long r6 = r13.nO()     // Catch:{ all -> 0x00a7 }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x00a7 }
            r4.put(r5, r6)     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "mediation"
            java.lang.String r6 = r13.PLq()     // Catch:{ all -> 0x00a7 }
            r4.put(r5, r6)     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "is_init"
            int r6 = r13.eAq()     // Catch:{ all -> 0x00a7 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x00a7 }
            r4.put(r5, r6)     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "extra"
            java.lang.String r6 = r13.vZ()     // Catch:{ all -> 0x00a7 }
            r4.put(r5, r6)     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "monitor_table"
            r6 = 5
            r3.insertWithOnConflict(r5, r2, r4, r6)     // Catch:{ all -> 0x00a7 }
        L_0x0191:
            int r12 = r12 + 1
            goto L_0x0018
        L_0x0195:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a7 }
            java.lang.String r4 = "exec save size = "
            r2.<init>(r4)     // Catch:{ all -> 0x00a7 }
            int r0 = r28.size()     // Catch:{ all -> 0x00a7 }
            r2.append(r0)     // Catch:{ all -> 0x00a7 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x00a7 }
            android.util.Log.i(r1, r0)     // Catch:{ all -> 0x00a7 }
            r3.setTransactionSuccessful()     // Catch:{ all -> 0x00a7 }
        L_0x01ad:
            r2 = r3
            goto L_0x01d9
        L_0x01af:
            r0 = move-exception
        L_0x01b0:
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x01c7 }
            android.util.Log.e(r1, r0)     // Catch:{ all -> 0x01c7 }
            if (r2 == 0) goto L_0x01c6
            r2.endTransaction()     // Catch:{ all -> 0x01bd }
            goto L_0x01c6
        L_0x01bd:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = r2.getMessage()
            android.util.Log.e(r1, r0)
        L_0x01c6:
            return
        L_0x01c7:
            r0 = move-exception
            r3 = r0
            if (r2 == 0) goto L_0x01d8
            r2.endTransaction()     // Catch:{ all -> 0x01cf }
            goto L_0x01d8
        L_0x01cf:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = r2.getMessage()
            android.util.Log.e(r1, r0)
        L_0x01d8:
            throw r3
        L_0x01d9:
            if (r2 == 0) goto L_0x01de
            r2.endTransaction()     // Catch:{ all -> 0x01bd }
        L_0x01de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.uQ.Is.Is(java.util.List):void");
    }

    public void Is(final boolean z) {
        vDE vde = this.Is;
        if (vde != null && vde.getHandler() != null && this.Is.getContext() != null && this.vDE != null && this.Is.isMonitorOpen()) {
            this.Is.getHandler().postDelayed(new Runnable() {
                public void run() {
                    try {
                        Is.EM(Is.this);
                        if (z) {
                            long Is2 = Is.this.vDE.Is();
                            if (Is2 == 0) {
                                Is.this.vDE.Is(System.currentTimeMillis());
                                return;
                            } else if (Is.eV - Is2 < ((long) Is.this.Is.getUploadIntervalTime())) {
                                return;
                            }
                        }
                        if (Is.this.Is.getHandler() != null) {
                            Is.this.Is.getHandler().post(Is.this.VH);
                        }
                    } catch (Throwable th) {
                        Log.e("BusMonitorCenter", th.getMessage());
                    }
                }
            }, (long) Math.max(this.Is.getOnceLogInterval(), 10000));
        }
    }
}
