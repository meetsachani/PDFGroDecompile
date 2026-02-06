package com.facebook.appevents.codeless;

import java.util.TimerTask;

public final class ViewIndexer$schedule$indexingTask$1 extends TimerTask {
    public final /* synthetic */ ViewIndexer o0000OO0;

    public ViewIndexer$schedule$indexingTask$1(ViewIndexer viewIndexer) {
        this.o0000OO0 = viewIndexer;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:15|(3:16|17|18)|22|23|24|25|26|27|28|33) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x007b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r8 = this;
            com.facebook.appevents.codeless.ViewIndexer r0 = r8.o0000OO0
            java.lang.ref.WeakReference r1 = com.facebook.appevents.codeless.ViewIndexer.access$getActivityReference$p(r0)     // Catch:{ Exception -> 0x002f }
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x002f }
            android.app.Activity r1 = (android.app.Activity) r1     // Catch:{ Exception -> 0x002f }
            android.view.View r2 = com.facebook.appevents.internal.AppEventUtility.getRootView(r1)     // Catch:{ Exception -> 0x002f }
            if (r1 == 0) goto L_0x0091
            if (r2 != 0) goto L_0x0016
            goto L_0x0091
        L_0x0016:
            java.lang.Class r1 = r1.getClass()     // Catch:{ Exception -> 0x002f }
            java.lang.String r1 = r1.getSimpleName()     // Catch:{ Exception -> 0x002f }
            boolean r3 = com.facebook.appevents.codeless.CodelessManager.getIsAppIndexingEnabled$facebook_core_release()     // Catch:{ Exception -> 0x002f }
            if (r3 != 0) goto L_0x0025
            return
        L_0x0025:
            boolean r3 = com.facebook.internal.InternalSettings.isUnityApp()     // Catch:{ Exception -> 0x002f }
            if (r3 == 0) goto L_0x0031
            com.facebook.appevents.codeless.internal.UnityReflection.captureViewHierarchy()     // Catch:{ Exception -> 0x002f }
            return
        L_0x002f:
            r0 = move-exception
            goto L_0x0092
        L_0x0031:
            java.util.concurrent.FutureTask r3 = new java.util.concurrent.FutureTask     // Catch:{ Exception -> 0x002f }
            oOOO0O0O.o0O0oo0.HISPj7KHQ7 r4 = new oOOO0O0O.o0O0oo0.HISPj7KHQ7     // Catch:{ Exception -> 0x002f }
            r4.<init>(r2)     // Catch:{ Exception -> 0x002f }
            r3.<init>(r4)     // Catch:{ Exception -> 0x002f }
            android.os.Handler r4 = com.facebook.appevents.codeless.ViewIndexer.access$getUiThreadHandler$p(r0)     // Catch:{ Exception -> 0x002f }
            r4.post(r3)     // Catch:{ Exception -> 0x002f }
            java.lang.String r4 = ""
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ Exception -> 0x0050 }
            r6 = 1
            java.lang.Object r3 = r3.get(r6, r5)     // Catch:{ Exception -> 0x0050 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0050 }
            r4 = r3
            goto L_0x005a
        L_0x0050:
            r3 = move-exception
            java.lang.String r5 = com.facebook.appevents.codeless.ViewIndexer.access$getTAG$cp()     // Catch:{ Exception -> 0x002f }
            java.lang.String r6 = "Failed to take screenshot."
            android.util.Log.e(r5, r6, r3)     // Catch:{ Exception -> 0x002f }
        L_0x005a:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x002f }
            r3.<init>()     // Catch:{ Exception -> 0x002f }
            java.lang.String r5 = "screenname"
            r3.put(r5, r1)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = "screenshot"
            r3.put(r1, r4)     // Catch:{ JSONException -> 0x007b }
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ JSONException -> 0x007b }
            r1.<init>()     // Catch:{ JSONException -> 0x007b }
            org.json.JSONObject r2 = com.facebook.appevents.codeless.internal.ViewHierarchy.getDictionaryOfView(r2)     // Catch:{ JSONException -> 0x007b }
            r1.put(r2)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r2 = "view"
            r3.put(r2, r1)     // Catch:{ JSONException -> 0x007b }
            goto L_0x0084
        L_0x007b:
            java.lang.String r1 = com.facebook.appevents.codeless.ViewIndexer.access$getTAG$cp()     // Catch:{ Exception -> 0x002f }
            java.lang.String r2 = "Failed to create JSONObject"
            android.util.Log.e(r1, r2)     // Catch:{ Exception -> 0x002f }
        L_0x0084:
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x002f }
            java.lang.String r2 = "viewTree.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x002f }
            com.facebook.appevents.codeless.ViewIndexer.access$sendToServer(r0, r1)     // Catch:{ Exception -> 0x002f }
            goto L_0x009b
        L_0x0091:
            return
        L_0x0092:
            java.lang.String r1 = com.facebook.appevents.codeless.ViewIndexer.access$getTAG$cp()
            java.lang.String r2 = "UI Component tree indexing failure!"
            android.util.Log.e(r1, r2, r0)
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.codeless.ViewIndexer$schedule$indexingTask$1.run():void");
    }
}
