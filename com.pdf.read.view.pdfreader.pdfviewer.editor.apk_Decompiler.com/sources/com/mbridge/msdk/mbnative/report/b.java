package com.mbridge.msdk.mbnative.report;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbnative.controller.NativeController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

public class b {

    public class a implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5731b;

        public a(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5731b = campaignEx;
        }

        public void run() {
            try {
                j.a((f) g.a(this.a)).b(this.f5731b.getId());
            } catch (Exception unused) {
                o0.b("NativeReportUtils", "campain can't insert db");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void a(com.mbridge.msdk.foundation.entity.CampaignEx r4, android.content.Context r5, java.lang.String r6, com.mbridge.msdk.mbnative.listener.a r7) {
        /*
            java.lang.Class<com.mbridge.msdk.mbnative.report.b> r0 = com.mbridge.msdk.mbnative.report.b.class
            monitor-enter(r0)
            if (r4 != 0) goto L_0x0007
            monitor-exit(r0)
            return
        L_0x0007:
            com.mbridge.msdk.setting.h r1 = com.mbridge.msdk.setting.h.b()     // Catch:{ all -> 0x0024 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0024 }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x0024 }
            com.mbridge.msdk.setting.g r1 = r1.b(r2)     // Catch:{ all -> 0x0024 }
            r2 = 1
            if (r1 == 0) goto L_0x0020
            int r1 = r1.n()     // Catch:{ all -> 0x0024 }
            if (r1 != r2) goto L_0x0022
        L_0x0020:
            r1 = r2
            goto L_0x0026
        L_0x0022:
            r1 = 0
            goto L_0x0026
        L_0x0024:
            r4 = move-exception
            goto L_0x0060
        L_0x0026:
            boolean r3 = r4.isReport()     // Catch:{ all -> 0x0024 }
            if (r3 != 0) goto L_0x003f
            r4.setReport(r2)     // Catch:{ all -> 0x0024 }
            a(r4, r5, r6)     // Catch:{ all -> 0x0024 }
            a(r4, r5, r6, r7, r1)     // Catch:{ all -> 0x0024 }
            java.util.List r3 = a(r4)     // Catch:{ all -> 0x0024 }
            a((java.util.List<java.lang.String>) r3, (com.mbridge.msdk.foundation.entity.CampaignEx) r4, (android.content.Context) r5, (java.lang.String) r6)     // Catch:{ all -> 0x0024 }
            b(r4, r5, r6)     // Catch:{ all -> 0x0024 }
        L_0x003f:
            if (r7 == 0) goto L_0x005e
            boolean r5 = r4.isCallBackImpression()     // Catch:{ all -> 0x0024 }
            if (r5 != 0) goto L_0x005e
            if (r1 != 0) goto L_0x005b
            int r5 = r4.getType()     // Catch:{ Exception -> 0x0051 }
            r7.onLoggingImpression(r5)     // Catch:{ Exception -> 0x0051 }
            goto L_0x005b
        L_0x0051:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x0024 }
            java.lang.String r6 = "NativeReportUtils"
            android.util.Log.e(r6, r5)     // Catch:{ all -> 0x0024 }
        L_0x005b:
            r4.setCallBackImpression(r2)     // Catch:{ all -> 0x0024 }
        L_0x005e:
            monitor-exit(r0)
            return
        L_0x0060:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.report.b.a(com.mbridge.msdk.foundation.entity.CampaignEx, android.content.Context, java.lang.String, com.mbridge.msdk.mbnative.listener.a):void");
    }

    private static synchronized void b(CampaignEx campaignEx, Context context, String str) {
        synchronized (b.class) {
            if (campaignEx != null) {
                try {
                    List<String> pv_urls = campaignEx.getPv_urls();
                    if (pv_urls != null && pv_urls.size() > 0) {
                        for (String a2 : pv_urls) {
                            com.mbridge.msdk.click.a.a(context, campaignEx, str, a2, false, true);
                        }
                    }
                } catch (Throwable th) {
                    o0.a("NativeReportUtils", th.getMessage());
                }
            }
        }
        return;
    }

    private static synchronized void a(CampaignEx campaignEx, Context context, String str) {
        synchronized (b.class) {
            try {
                c.m().a(context);
                if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
                    com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(context, campaignEx));
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.m);
                }
                if (!(TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().k() == null)) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().k(), false, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static synchronized void a(CampaignEx campaignEx, Context context, String str, com.mbridge.msdk.mbnative.listener.a aVar, boolean z) {
        Map<String, Long> map;
        synchronized (b.class) {
            if (!TextUtils.isEmpty(campaignEx.getOnlyImpressionURL()) && (map = NativeController.d0) != null && !map.containsKey(campaignEx.getOnlyImpressionURL())) {
                if (z && aVar != null) {
                    try {
                        aVar.onLoggingImpression(campaignEx.getAdType());
                    } catch (Exception e) {
                        Log.e("NativeReportUtils", e.getMessage());
                    }
                }
                NativeController.d0.put(campaignEx.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.n);
            }
        }
    }

    private static void a(List<String> list, CampaignEx campaignEx, Context context, String str) {
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                String str2 = list.get(i);
                if (!TextUtils.isEmpty(str2)) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, str2, false, false);
                }
            }
        }
    }

    public static List<String> a(CampaignEx campaignEx) {
        ArrayList arrayList = new ArrayList();
        if (campaignEx == null) {
            return arrayList;
        }
        String ad_url_list = campaignEx.getAd_url_list();
        if (TextUtils.isEmpty(ad_url_list)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(ad_url_list);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add((String) jSONArray.get(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }
}
