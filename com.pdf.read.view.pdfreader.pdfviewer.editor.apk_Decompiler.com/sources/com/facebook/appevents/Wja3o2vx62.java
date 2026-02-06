package com.facebook.appevents;

public final /* synthetic */ class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(int i) {
        this.o0000OO0 = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00e9, code lost:
        if ((java.lang.System.currentTimeMillis() - r8) >= 259200000) goto L_0x00f0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            java.lang.Class<com.facebook.appevents.ml.ModelManager> r2 = com.facebook.appevents.ml.ModelManager.class
            int r3 = r11.o0000OO0
            switch(r3) {
                case 0: goto L_0x01b4;
                case 1: goto L_0x01b0;
                case 2: goto L_0x01ac;
                case 3: goto L_0x0176;
                case 4: goto L_0x0172;
                case 5: goto L_0x016e;
                case 6: goto L_0x016a;
                case 7: goto L_0x0166;
                case 8: goto L_0x0162;
                case 9: goto L_0x015e;
                case 10: goto L_0x015a;
                case 11: goto L_0x013a;
                case 12: goto L_0x011d;
                case 13: goto L_0x0087;
                case 14: goto L_0x0075;
                case 15: goto L_0x0063;
                case 16: goto L_0x005d;
                case 17: goto L_0x0059;
                case 18: goto L_0x0055;
                case 19: goto L_0x0030;
                case 20: goto L_0x002d;
                case 21: goto L_0x0029;
                case 22: goto L_0x0025;
                case 23: goto L_0x0021;
                case 24: goto L_0x001d;
                case 25: goto L_0x0019;
                case 26: goto L_0x0015;
                case 27: goto L_0x0011;
                case 28: goto L_0x000d;
                default: goto L_0x0009;
            }
        L_0x0009:
            com.inmobi.media.Jc.f()
            return
        L_0x000d:
            com.inmobi.media.Fc.b()
            return
        L_0x0011:
            com.inmobi.media.Ea.a()
            return
        L_0x0015:
            com.inmobi.media.Ea.c()
            return
        L_0x0019:
            com.inmobi.media.E3.P()
            return
        L_0x001d:
            com.inmobi.media.E3.R()
            return
        L_0x0021:
            com.inmobi.media.E3.N()
            return
        L_0x0025:
            com.inmobi.media.E3.L()
            return
        L_0x0029:
            com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.lambda$await$6()
            return
        L_0x002d:
            int r0 = com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver.HISPj7KHQ7
            return
        L_0x0030:
            com.facebook.internal.instrument.anrreport.ANRDetector r0 = com.facebook.internal.instrument.anrreport.ANRDetector.INSTANCE
            java.lang.Class<com.facebook.internal.instrument.anrreport.ANRDetector> r0 = com.facebook.internal.instrument.anrreport.ANRDetector.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            if (r1 == 0) goto L_0x003b
            goto L_0x0054
        L_0x003b:
            android.content.Context r1 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            java.lang.String r2 = "activity"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            java.lang.String r2 = "null cannot be cast to non-null type android.app.ActivityManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            com.facebook.internal.instrument.anrreport.ANRDetector.checkProcessError(r1)     // Catch:{ Exception -> 0x0054, all -> 0x0050 }
            goto L_0x0054
        L_0x0050:
            r1 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r1, r0)
        L_0x0054:
            return
        L_0x0055:
            com.facebook.appevents.suggestedevents.SuggestedEventsManager.HISPj7KHQ7()
            return
        L_0x0059:
            com.facebook.appevents.internal.ActivityLifecycleTracker.HISPj7KHQ7()
            return
        L_0x005d:
            com.facebook.appevents.internal.ActivityLifecycleTracker r0 = com.facebook.appevents.internal.ActivityLifecycleTracker.INSTANCE
            com.facebook.appevents.iap.InAppPurchaseManager.startTracking()
            return
        L_0x0063:
            com.facebook.appevents.ml.ModelManager r0 = com.facebook.appevents.ml.ModelManager.INSTANCE
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r0 == 0) goto L_0x006c
            goto L_0x0074
        L_0x006c:
            com.facebook.appevents.integrity.IntegrityManager.enable()     // Catch:{ all -> 0x0070 }
            goto L_0x0074
        L_0x0070:
            r0 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r2)
        L_0x0074:
            return
        L_0x0075:
            com.facebook.appevents.ml.ModelManager r0 = com.facebook.appevents.ml.ModelManager.INSTANCE
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r0 == 0) goto L_0x007e
            goto L_0x0086
        L_0x007e:
            com.facebook.appevents.suggestedevents.SuggestedEventsManager.enable()     // Catch:{ all -> 0x0082 }
            goto L_0x0086
        L_0x0082:
            r0 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r2)
        L_0x0086:
            return
        L_0x0087:
            com.facebook.appevents.ml.ModelManager r0 = com.facebook.appevents.ml.ModelManager.INSTANCE
            java.lang.String r0 = "model_request_timestamp"
            java.lang.String r3 = "models"
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r4 == 0) goto L_0x0095
            goto L_0x011c
        L_0x0095:
            android.content.Context r4 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            java.lang.String r5 = "com.facebook.internal.MODEL_STORE"
            android.content.SharedPreferences r1 = r4.getSharedPreferences(r5, r1)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r4 = 0
            java.lang.String r4 = r1.getString(r3, r4)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            if (r4 == 0) goto L_0x00b5
            int r5 = r4.length()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            if (r5 != 0) goto L_0x00ad
            goto L_0x00b5
        L_0x00ad:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r5.<init>(r4)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            goto L_0x00ba
        L_0x00b3:
            r0 = move-exception
            goto L_0x0119
        L_0x00b5:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r5.<init>()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
        L_0x00ba:
            r6 = 0
            long r8 = r1.getLong(r0, r6)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.ModelRequest     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            boolean r4 = com.facebook.internal.FeatureManager.isEnabled(r4)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            if (r4 == 0) goto L_0x00f0
            int r4 = r5.length()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            if (r4 == 0) goto L_0x00f0
            com.facebook.appevents.ml.ModelManager r4 = com.facebook.appevents.ml.ModelManager.INSTANCE     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r4.getClass()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            boolean r10 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r4)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            if (r10 == 0) goto L_0x00da
            goto L_0x00f0
        L_0x00da:
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 != 0) goto L_0x00df
            goto L_0x00f0
        L_0x00df:
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00ec }
            long r6 = r6 - r8
            r8 = 259200000(0xf731400, double:1.280618154E-315)
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 >= 0) goto L_0x00f0
            goto L_0x0110
        L_0x00ec:
            r5 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r5, r4)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
        L_0x00f0:
            com.facebook.appevents.ml.ModelManager r4 = com.facebook.appevents.ml.ModelManager.INSTANCE     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            org.json.JSONObject r5 = r4.eyd3OXAZgV()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            if (r5 != 0) goto L_0x00f9
            goto L_0x011c
        L_0x00f9:
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            java.lang.String r4 = r5.toString()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            android.content.SharedPreferences$Editor r1 = r1.putString(r3, r4)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            android.content.SharedPreferences$Editor r0 = r1.putLong(r0, r3)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r0.apply()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
        L_0x0110:
            com.facebook.appevents.ml.ModelManager r0 = com.facebook.appevents.ml.ModelManager.INSTANCE     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r0.HISPj7KHQ7(r5)     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            r0.Wja3o2vx62()     // Catch:{ Exception -> 0x011c, all -> 0x00b3 }
            goto L_0x011c
        L_0x0119:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r2)
        L_0x011c:
            return
        L_0x011d:
            android.content.Context r2 = com.facebook.FacebookSdk.getApplicationContext()
            java.lang.Object r3 = com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.inAppBillingObj
            java.util.ArrayList r3 = com.facebook.appevents.iap.InAppPurchaseEventManager.getPurchasesInapp(r2, r3)
            com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker r4 = com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.INSTANCE
            com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.access$logPurchase(r4, r2, r3, r1)
            java.lang.Object r1 = com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.inAppBillingObj
            java.util.ArrayList r1 = com.facebook.appevents.iap.InAppPurchaseEventManager.getPurchasesSubs(r2, r1)
            com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.access$logPurchase(r4, r2, r1, r0)
            return
        L_0x013a:
            android.content.Context r0 = com.facebook.FacebookSdk.getApplicationContext()
            java.lang.Object r2 = com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.inAppBillingObj
            java.util.ArrayList r2 = com.facebook.appevents.iap.InAppPurchaseEventManager.getPurchasesInapp(r0, r2)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x0154
            java.lang.Object r2 = com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.inAppBillingObj
            java.util.ArrayList r2 = com.facebook.appevents.iap.InAppPurchaseEventManager.getPurchaseHistoryInapp(r0, r2)
        L_0x0154:
            com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker r3 = com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.INSTANCE
            com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker.access$logPurchase(r3, r0, r2, r1)
            return
        L_0x015a:
            com.facebook.appevents.aam.MetadataIndexer.HISPj7KHQ7()
            return
        L_0x015e:
            com.artifex.sonui.editor.NUIDocView.lambda$a$0()
            return
        L_0x0162:
            com.artifex.sonui.editor.NUIDocView.lambda$doSave$12()
            return
        L_0x0166:
            com.artifex.sonui.editor.NUIActivity.lambda$onNewIntent$0()
            return
        L_0x016a:
            com.applovin.impl.a7.c()
            return
        L_0x016e:
            com.facebook.internal.NativeProtocol.HISPj7KHQ7()
            return
        L_0x0172:
            com.facebook.appevents.UserDataStore.eyd3OXAZgV()
            return
        L_0x0176:
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Set r2 = com.facebook.appevents.AppEventQueue.getKeySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0183:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0197
            java.lang.Object r3 = r2.next()
            com.facebook.appevents.AccessTokenAppIdPair r3 = (com.facebook.appevents.AccessTokenAppIdPair) r3
            java.lang.String r3 = r3.getApplicationId()
            r1.add(r3)
            goto L_0x0183
        L_0x0197:
            java.util.Iterator r1 = r1.iterator()
        L_0x019b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x01ab
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            com.facebook.internal.FetchedAppSettingsManager.queryAppSettings(r2, r0)
            goto L_0x019b
        L_0x01ab:
            return
        L_0x01ac:
            com.facebook.appevents.AppEventQueue.HISPj7KHQ7()
            return
        L_0x01b0:
            com.facebook.appevents.AppEventQueue.eyd3OXAZgV()
            return
        L_0x01b4:
            com.facebook.appevents.AnalyticsUserIDStore r0 = com.facebook.appevents.AnalyticsUserIDStore.INSTANCE
            r0.getClass()
            com.facebook.appevents.AnalyticsUserIDStore.Wja3o2vx62()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.Wja3o2vx62.run():void");
    }
}
