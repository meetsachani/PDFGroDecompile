package com.bytedance.sdk.openadsdk.multipro.Is;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.eV;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.Is;
import com.google.firebase.sessions.settings.RemoteSettings;

public class vDE implements Is {
    private static final Object vDE = new Object();
    private Context Is;

    private boolean vDE(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @NonNull
    public String Is() {
        return "t_db";
    }

    private Context vDE() {
        Context context = this.Is;
        return context == null ? uQ.Is() : context;
    }

    public Cursor Is(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        synchronized (vDE) {
            try {
                if (vDE(uri)) {
                    return null;
                }
                String[] split = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING);
                if (split != null) {
                    if (split.length >= 4) {
                        String str3 = split[2];
                        String str4 = split[3];
                        if (!"ttopensdk.db".equals(str3)) {
                            return null;
                        }
                        Cursor Is2 = eV.Is(vDE()).Is().Is(str4, strArr, str, strArr2, (String) null, (String) null, str2);
                        return Is2;
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009f, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a1, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String Is(@androidx.annotation.NonNull android.net.Uri r6) {
        /*
            r5 = this;
            java.lang.Object r0 = vDE
            monitor-enter(r0)
            boolean r1 = r5.vDE(r6)     // Catch:{ all -> 0x000c }
            r2 = 0
            if (r1 == 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r2
        L_0x000c:
            r6 = move-exception
            goto L_0x00a2
        L_0x000f:
            java.lang.String r1 = r6.getPath()     // Catch:{ all -> 0x000c }
            java.lang.String r3 = "/"
            java.lang.String[] r1 = r1.split(r3)     // Catch:{ all -> 0x000c }
            if (r1 == 0) goto L_0x00a0
            int r3 = r1.length     // Catch:{ all -> 0x000c }
            r4 = 5
            if (r3 >= r4) goto L_0x0021
            goto L_0x00a0
        L_0x0021:
            r3 = 2
            r3 = r1[r3]     // Catch:{ all -> 0x000c }
            r4 = 4
            r1 = r1[r4]     // Catch:{ all -> 0x000c }
            java.lang.String r4 = "ttopensdk.db"
            boolean r3 = r4.equals(r3)     // Catch:{ all -> 0x000c }
            if (r3 == 0) goto L_0x009e
            java.lang.String r3 = "execSQL"
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x000c }
            if (r3 == 0) goto L_0x0057
            java.lang.String r1 = "sql"
            java.lang.String r6 = r6.getQueryParameter(r1)     // Catch:{ all -> 0x000c }
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x000c }
            if (r1 != 0) goto L_0x009e
            android.content.Context r1 = r5.vDE()     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.eV r1 = com.bytedance.sdk.openadsdk.core.eV.Is(r1)     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.rJU$Eq r1 = r1.Is()     // Catch:{ all -> 0x000c }
            java.lang.String r6 = android.net.Uri.decode(r6)     // Catch:{ all -> 0x000c }
            r1.Is(r6)     // Catch:{ all -> 0x000c }
            goto L_0x009e
        L_0x0057:
            java.lang.String r6 = "transactionBegin"
            boolean r6 = r6.equals(r1)     // Catch:{ all -> 0x000c }
            if (r6 == 0) goto L_0x006f
            android.content.Context r6 = r5.vDE()     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.eV r6 = com.bytedance.sdk.openadsdk.core.eV.Is(r6)     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.rJU$Eq r6 = r6.Is()     // Catch:{ all -> 0x000c }
            r6.vDE()     // Catch:{ all -> 0x000c }
            goto L_0x009e
        L_0x006f:
            java.lang.String r6 = "transactionSetSuccess"
            boolean r6 = r6.equals(r1)     // Catch:{ all -> 0x000c }
            if (r6 == 0) goto L_0x0087
            android.content.Context r6 = r5.vDE()     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.eV r6 = com.bytedance.sdk.openadsdk.core.eV.Is(r6)     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.rJU$Eq r6 = r6.Is()     // Catch:{ all -> 0x000c }
            r6.Eq()     // Catch:{ all -> 0x000c }
            goto L_0x009e
        L_0x0087:
            java.lang.String r6 = "transactionEnd"
            boolean r6 = r6.equals(r1)     // Catch:{ all -> 0x000c }
            if (r6 == 0) goto L_0x009e
            android.content.Context r6 = r5.vDE()     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.eV r6 = com.bytedance.sdk.openadsdk.core.eV.Is(r6)     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.rJU$Eq r6 = r6.Is()     // Catch:{ all -> 0x000c }
            r6.EM()     // Catch:{ all -> 0x000c }
        L_0x009e:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r2
        L_0x00a0:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r2
        L_0x00a2:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.Is.vDE.Is(android.net.Uri):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003d, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003f, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.net.Uri Is(@androidx.annotation.NonNull android.net.Uri r5, @androidx.annotation.Nullable android.content.ContentValues r6) {
        /*
            r4 = this;
            java.lang.Object r0 = vDE
            monitor-enter(r0)
            boolean r1 = r4.vDE(r5)     // Catch:{ all -> 0x000c }
            r2 = 0
            if (r1 == 0) goto L_0x000e
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r2
        L_0x000c:
            r5 = move-exception
            goto L_0x0040
        L_0x000e:
            java.lang.String r5 = r5.getPath()     // Catch:{ all -> 0x000c }
            java.lang.String r1 = "/"
            java.lang.String[] r5 = r5.split(r1)     // Catch:{ all -> 0x000c }
            if (r5 == 0) goto L_0x003e
            int r1 = r5.length     // Catch:{ all -> 0x000c }
            r3 = 4
            if (r1 >= r3) goto L_0x001f
            goto L_0x003e
        L_0x001f:
            r1 = 2
            r1 = r5[r1]     // Catch:{ all -> 0x000c }
            r3 = 3
            r5 = r5[r3]     // Catch:{ all -> 0x000c }
            java.lang.String r3 = "ttopensdk.db"
            boolean r1 = r3.equals(r1)     // Catch:{ all -> 0x000c }
            if (r1 == 0) goto L_0x003c
            android.content.Context r1 = r4.vDE()     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.eV r1 = com.bytedance.sdk.openadsdk.core.eV.Is(r1)     // Catch:{ all -> 0x000c }
            com.bytedance.sdk.openadsdk.core.rJU$Eq r1 = r1.Is()     // Catch:{ all -> 0x000c }
            r1.Is((java.lang.String) r5, (java.lang.String) r2, (android.content.ContentValues) r6)     // Catch:{ all -> 0x000c }
        L_0x003c:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r2
        L_0x003e:
            monitor-exit(r0)     // Catch:{ all -> 0x000c }
            return r2
        L_0x0040:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.Is.vDE.Is(android.net.Uri, android.content.ContentValues):android.net.Uri");
    }

    public int Is(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        synchronized (vDE) {
            try {
                if (vDE(uri)) {
                    return 0;
                }
                String[] split = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING);
                if (split != null) {
                    if (split.length >= 4) {
                        String str2 = split[2];
                        String str3 = split[3];
                        if (!"ttopensdk.db".equals(str2)) {
                            return 0;
                        }
                        int Is2 = eV.Is(vDE()).Is().Is(str3, str, strArr);
                        return Is2;
                    }
                }
                return 0;
            } finally {
            }
        }
    }

    public int Is(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        synchronized (vDE) {
            try {
                if (vDE(uri)) {
                    return 0;
                }
                String[] split = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING);
                if (split != null) {
                    if (split.length >= 4) {
                        String str2 = split[2];
                        String str3 = split[3];
                        if (!"ttopensdk.db".equals(str2)) {
                            return 0;
                        }
                        int Is2 = eV.Is(vDE()).Is().Is(str3, contentValues, str, strArr);
                        return Is2;
                    }
                }
                return 0;
            } finally {
            }
        }
    }
}
