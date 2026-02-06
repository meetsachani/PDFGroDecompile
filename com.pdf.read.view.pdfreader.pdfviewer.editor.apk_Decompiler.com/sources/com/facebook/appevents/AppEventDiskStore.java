package com.facebook.appevents;

import android.content.Context;
import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.internal.Utility;
import java.io.BufferedOutputStream;
import java.io.ObjectOutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppEventDiskStore {
    @NotNull
    public static final AppEventDiskStore INSTANCE = new Object();
    @NotNull
    private static final String PERSISTED_EVENTS_FILENAME = "AppEventsLogger.persistedevents";
    private static final String TAG = "com.facebook.appevents.AppEventDiskStore";

    /* JADX WARNING: Removed duplicated region for block: B:55:0x009c A[Catch:{ Exception -> 0x003b }] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized com.facebook.appevents.PersistedEvents readAndClearStore() {
        /*
            java.lang.Class<com.facebook.appevents.AppEventDiskStore> r0 = com.facebook.appevents.AppEventDiskStore.class
            monitor-enter(r0)
            com.facebook.appevents.internal.AppEventUtility.assertIsNotMainThread()     // Catch:{ all -> 0x0038 }
            android.content.Context r1 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ all -> 0x0038 }
            r2 = 0
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.FileInputStream r3 = r1.openFileInput(r3)     // Catch:{ FileNotFoundException -> 0x004e, Exception -> 0x0052, all -> 0x0050 }
            java.lang.String r4 = "context.openFileInput(PERSISTED_EVENTS_FILENAME)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)     // Catch:{ FileNotFoundException -> 0x004e, Exception -> 0x0052, all -> 0x0050 }
            com.facebook.appevents.eyd3OXAZgV r4 = new com.facebook.appevents.eyd3OXAZgV     // Catch:{ FileNotFoundException -> 0x004e, Exception -> 0x0052, all -> 0x0050 }
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream     // Catch:{ FileNotFoundException -> 0x004e, Exception -> 0x0052, all -> 0x0050 }
            r5.<init>(r3)     // Catch:{ FileNotFoundException -> 0x004e, Exception -> 0x0052, all -> 0x0050 }
            r4.<init>(r5)     // Catch:{ FileNotFoundException -> 0x004e, Exception -> 0x0052, all -> 0x0050 }
            java.lang.Object r3 = r4.readObject()     // Catch:{ FileNotFoundException -> 0x0087, Exception -> 0x0047 }
            java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r5)     // Catch:{ FileNotFoundException -> 0x0087, Exception -> 0x0047 }
            com.facebook.appevents.PersistedEvents r3 = (com.facebook.appevents.PersistedEvents) r3     // Catch:{ FileNotFoundException -> 0x0087, Exception -> 0x0047 }
            com.facebook.internal.Utility.closeQuietly(r4)     // Catch:{ all -> 0x0038 }
            java.lang.String r2 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch:{ Exception -> 0x003b }
            r1.delete()     // Catch:{ Exception -> 0x003b }
            goto L_0x0043
        L_0x0038:
            r1 = move-exception
            goto L_0x00a3
        L_0x003b:
            r1 = move-exception
            java.lang.String r2 = TAG     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r2, r4, r1)     // Catch:{ all -> 0x0038 }
        L_0x0043:
            r2 = r3
            goto L_0x009a
        L_0x0045:
            r2 = move-exception
            goto L_0x0071
        L_0x0047:
            r3 = move-exception
            goto L_0x0054
        L_0x0049:
            r4 = r2
            r2 = r3
            goto L_0x0071
        L_0x004c:
            r4 = r2
            goto L_0x0054
        L_0x004e:
            r4 = r2
            goto L_0x0087
        L_0x0050:
            r3 = move-exception
            goto L_0x0049
        L_0x0052:
            r3 = move-exception
            goto L_0x004c
        L_0x0054:
            java.lang.String r5 = TAG     // Catch:{ all -> 0x0045 }
            java.lang.String r6 = "Got unexpected exception while reading events: "
            android.util.Log.w(r5, r6, r3)     // Catch:{ all -> 0x0045 }
            com.facebook.internal.Utility.closeQuietly(r4)     // Catch:{ all -> 0x0038 }
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch:{ Exception -> 0x0068 }
            r1.delete()     // Catch:{ Exception -> 0x0068 }
            goto L_0x009a
        L_0x0068:
            r1 = move-exception
            java.lang.String r3 = TAG     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = "Got unexpected exception when removing events file: "
        L_0x006d:
            android.util.Log.w(r3, r4, r1)     // Catch:{ all -> 0x0038 }
            goto L_0x009a
        L_0x0071:
            com.facebook.internal.Utility.closeQuietly(r4)     // Catch:{ all -> 0x0038 }
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch:{ Exception -> 0x007e }
            r1.delete()     // Catch:{ Exception -> 0x007e }
            goto L_0x0086
        L_0x007e:
            r1 = move-exception
            java.lang.String r3 = TAG     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r3, r4, r1)     // Catch:{ all -> 0x0038 }
        L_0x0086:
            throw r2     // Catch:{ all -> 0x0038 }
        L_0x0087:
            com.facebook.internal.Utility.closeQuietly(r4)     // Catch:{ all -> 0x0038 }
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch:{ Exception -> 0x0094 }
            r1.delete()     // Catch:{ Exception -> 0x0094 }
            goto L_0x009a
        L_0x0094:
            r1 = move-exception
            java.lang.String r3 = TAG     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            goto L_0x006d
        L_0x009a:
            if (r2 != 0) goto L_0x00a1
            com.facebook.appevents.PersistedEvents r2 = new com.facebook.appevents.PersistedEvents     // Catch:{ all -> 0x0038 }
            r2.<init>()     // Catch:{ all -> 0x0038 }
        L_0x00a1:
            monitor-exit(r0)
            return r2
        L_0x00a3:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.AppEventDiskStore.readAndClearStore():com.facebook.appevents.PersistedEvents");
    }

    public static final void saveEventsToDisk$facebook_core_release(@Nullable PersistedEvents persistedEvents) {
        Context applicationContext = FacebookSdk.getApplicationContext();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(applicationContext.openFileOutput(PERSISTED_EVENTS_FILENAME, 0)));
            try {
                objectOutputStream2.writeObject(persistedEvents);
                Utility.closeQuietly(objectOutputStream2);
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
                try {
                    Log.w(TAG, "Got unexpected exception while persisting events: ", th);
                    try {
                        applicationContext.getFileStreamPath(PERSISTED_EVENTS_FILENAME).delete();
                    } catch (Exception unused) {
                    }
                } finally {
                    Utility.closeQuietly(objectOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            Log.w(TAG, "Got unexpected exception while persisting events: ", th);
            applicationContext.getFileStreamPath(PERSISTED_EVENTS_FILENAME).delete();
        }
    }
}
