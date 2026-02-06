package com.facebook.appevents.cloudbridge;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppEventsConversionsAPITransformerWebRequests {
    /* access modifiers changed from: private */
    @NotNull
    public static final HashSet<Integer> ACCEPTABLE_HTTP_RESPONSE = C8194OooOooO.OooooO0(200, 202);
    @NotNull
    public static final AppEventsConversionsAPITransformerWebRequests INSTANCE = new Object();
    public static final int MAX_CACHED_TRANSFORMED_EVENTS = 1000;
    private static final int MAX_PROCESSED_TRANSFORMED_EVENTS = 10;
    public static final int MAX_RETRY_COUNT = 5;
    @NotNull
    private static final HashSet<Integer> RETRY_EVENTS_HTTP_RESPONSE = C8194OooOooO.OooooO0(Integer.valueOf(PglCryptUtils.COMPRESS_FAILED), Integer.valueOf(PglCryptUtils.BASE64_FAILED), 429);
    @NotNull
    private static final String TAG = "CAPITransformerWebRequests";
    private static final int TIMEOUT_INTERVAL = 60000;
    public static CloudBridgeCredentials credentials;
    private static int currentRetryCount;
    public static List<Map<String, Object>> transformedEvents;

    public static final class CloudBridgeCredentials {
        @NotNull
        private final String accessKey;
        @NotNull
        private final String cloudBridgeURL;
        @NotNull
        private final String datasetID;

        public CloudBridgeCredentials(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            C8255OooO0o0.OooOOO0(str, "datasetID");
            C8255OooO0o0.OooOOO0(str2, "cloudBridgeURL");
            C8255OooO0o0.OooOOO0(str3, "accessKey");
            this.datasetID = str;
            this.cloudBridgeURL = str2;
            this.accessKey = str3;
        }

        public static /* synthetic */ CloudBridgeCredentials copy$default(CloudBridgeCredentials cloudBridgeCredentials, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cloudBridgeCredentials.datasetID;
            }
            if ((i & 2) != 0) {
                str2 = cloudBridgeCredentials.cloudBridgeURL;
            }
            if ((i & 4) != 0) {
                str3 = cloudBridgeCredentials.accessKey;
            }
            return cloudBridgeCredentials.copy(str, str2, str3);
        }

        @NotNull
        public final String component1() {
            return this.datasetID;
        }

        @NotNull
        public final String component2() {
            return this.cloudBridgeURL;
        }

        @NotNull
        public final String component3() {
            return this.accessKey;
        }

        @NotNull
        public final CloudBridgeCredentials copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            C8255OooO0o0.OooOOO0(str, "datasetID");
            C8255OooO0o0.OooOOO0(str2, "cloudBridgeURL");
            C8255OooO0o0.OooOOO0(str3, "accessKey");
            return new CloudBridgeCredentials(str, str2, str3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloudBridgeCredentials)) {
                return false;
            }
            CloudBridgeCredentials cloudBridgeCredentials = (CloudBridgeCredentials) obj;
            return C8255OooO0o0.OooO0o(this.datasetID, cloudBridgeCredentials.datasetID) && C8255OooO0o0.OooO0o(this.cloudBridgeURL, cloudBridgeCredentials.cloudBridgeURL) && C8255OooO0o0.OooO0o(this.accessKey, cloudBridgeCredentials.accessKey);
        }

        @NotNull
        public final String getAccessKey() {
            return this.accessKey;
        }

        @NotNull
        public final String getCloudBridgeURL() {
            return this.cloudBridgeURL;
        }

        @NotNull
        public final String getDatasetID() {
            return this.datasetID;
        }

        public int hashCode() {
            return this.accessKey.hashCode() + OooOOO0.HISPj7KHQ7(this.datasetID.hashCode() * 31, 31, this.cloudBridgeURL);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("CloudBridgeCredentials(datasetID=");
            sb.append(this.datasetID);
            sb.append(", cloudBridgeURL=");
            sb.append(this.cloudBridgeURL);
            sb.append(", accessKey=");
            return OooOOO0.OooO0OO(sb, this.accessKey, ')');
        }
    }

    public static final void configure(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "datasetID");
        C8255OooO0o0.OooOOO0(str2, "url");
        C8255OooO0o0.OooOOO0(str3, "accessKey");
        Logger.Companion.log(LoggingBehavior.APP_EVENTS, TAG, " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = INSTANCE;
        appEventsConversionsAPITransformerWebRequests.setCredentials$facebook_core_release(new CloudBridgeCredentials(str, str2, str3));
        appEventsConversionsAPITransformerWebRequests.setTransformedEvents$facebook_core_release(new ArrayList());
    }

    @Nullable
    public static final String getCredentials() {
        try {
            CloudBridgeCredentials credentials$facebook_core_release = INSTANCE.getCredentials$facebook_core_release();
            if (credentials$facebook_core_release != null) {
                return credentials$facebook_core_release.toString();
            }
            return null;
        } catch (UninitializedPropertyAccessException unused) {
            return null;
        }
    }

    public static /* synthetic */ void handleError$facebook_core_release$default(AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests, Integer num, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 5;
        }
        appEventsConversionsAPITransformerWebRequests.handleError$facebook_core_release(num, list, i);
    }

    public static /* synthetic */ void makeHttpRequest$facebook_core_release$default(AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests, String str, String str2, String str3, Map map, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = TIMEOUT_INTERVAL;
        }
        appEventsConversionsAPITransformerWebRequests.makeHttpRequest$facebook_core_release(str, str2, str3, map, i, function2);
    }

    public static final void transformGraphRequestAndSendToCAPIGEndPoint(@NotNull GraphRequest graphRequest) {
        C8255OooO0o0.OooOOO0(graphRequest, "request");
        Utility.runOnNonUiThread(new HISPj7KHQ7(graphRequest));
    }

    public final void appendEvents$facebook_core_release(@Nullable List<? extends Map<String, ? extends Object>> list) {
        if (list != null) {
            getTransformedEvents$facebook_core_release().addAll(list);
        }
        int max = Math.max(0, getTransformedEvents$facebook_core_release().size() - 1000);
        if (max > 0) {
            List o00000OO = OooOO0.o00000OO(getTransformedEvents$facebook_core_release(), max);
            C8255OooO0o0.OooOO0O(o00000OO, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            setTransformedEvents$facebook_core_release(C8259OooOO0O.OooO00o(o00000OO));
        }
    }

    @NotNull
    public final CloudBridgeCredentials getCredentials$facebook_core_release() {
        CloudBridgeCredentials cloudBridgeCredentials = credentials;
        if (cloudBridgeCredentials != null) {
            return cloudBridgeCredentials;
        }
        C8255OooO0o0.Ooooo00("credentials");
        throw null;
    }

    public final int getCurrentRetryCount$facebook_core_release() {
        return currentRetryCount;
    }

    @NotNull
    public final List<Map<String, Object>> getTransformedEvents$facebook_core_release() {
        List<Map<String, Object>> list = transformedEvents;
        if (list != null) {
            return list;
        }
        C8255OooO0o0.Ooooo00("transformedEvents");
        throw null;
    }

    public final void handleError$facebook_core_release(@Nullable Integer num, @NotNull List<? extends Map<String, ? extends Object>> list, int i) {
        C8255OooO0o0.OooOOO0(list, "processedEvents");
        if (!OooOO0.o00000(RETRY_EVENTS_HTTP_RESPONSE, num)) {
            return;
        }
        if (currentRetryCount >= i) {
            getTransformedEvents$facebook_core_release().clear();
            currentRetryCount = 0;
            return;
        }
        getTransformedEvents$facebook_core_release().addAll(0, list);
        currentRetryCount++;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a2 A[Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e8 A[Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void makeHttpRequest$facebook_core_release(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.Nullable java.lang.String r8, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r9, int r10, @org.jetbrains.annotations.Nullable kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, kotlin.Unit> r11) {
        /*
            r5 = this;
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = "CAPITransformerWebRequests"
            java.lang.String r2 = "urlStr"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r2)
            java.lang.String r2 = "requestMethod"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r2)
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r3.<init>(r6)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.net.URLConnection r6 = r3.openConnection()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r3 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r3)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r6.setRequestMethod(r7)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r9 == 0) goto L_0x004c
            java.util.Set r7 = r9.keySet()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r7 == 0) goto L_0x004c
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
        L_0x0030:
            boolean r3 = r7.hasNext()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r3 == 0) goto L_0x004c
            java.lang.Object r3 = r7.next()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.Object r4 = r9.get(r3)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r6.setRequestProperty(r3, r4)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            goto L_0x0030
        L_0x0046:
            r6 = move-exception
            goto L_0x00f4
        L_0x0049:
            r6 = move-exception
            goto L_0x0106
        L_0x004c:
            java.lang.String r7 = r6.getRequestMethod()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r9 = "POST"
            boolean r7 = r7.equals(r9)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r7 != 0) goto L_0x0067
            java.lang.String r7 = r6.getRequestMethod()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r9 = "PUT"
            boolean r7 = r7.equals(r9)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r7 == 0) goto L_0x0065
            goto L_0x0067
        L_0x0065:
            r7 = 0
            goto L_0x0068
        L_0x0067:
            r7 = 1
        L_0x0068:
            r6.setDoOutput(r7)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r6.setConnectTimeout(r10)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.io.BufferedOutputStream r7 = new java.io.BufferedOutputStream     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.io.OutputStream r9 = r6.getOutputStream()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r7.<init>(r9)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.io.BufferedWriter r9 = new java.io.BufferedWriter     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.io.OutputStreamWriter r10 = new java.io.OutputStreamWriter     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r10.<init>(r7, r0)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r9.<init>(r10)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r9.write(r8)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r9.flush()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r9.close()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r7.close()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r7.<init>()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.util.HashSet<java.lang.Integer> r8 = ACCEPTABLE_HTTP_RESPONSE     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            int r9 = r6.getResponseCode()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            boolean r8 = r8.contains(r9)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r8 == 0) goto L_0x00c8
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.io.InputStreamReader r9 = new java.io.InputStreamReader     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.io.InputStream r10 = r6.getInputStream()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r9.<init>(r10, r0)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r8.<init>(r9)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
        L_0x00b0:
            java.lang.String r9 = r8.readLine()     // Catch:{ all -> 0x00ba }
            if (r9 == 0) goto L_0x00bc
            r7.append(r9)     // Catch:{ all -> 0x00ba }
            goto L_0x00b0
        L_0x00ba:
            r6 = move-exception
            goto L_0x00c2
        L_0x00bc:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00ba }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r2)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            goto L_0x00c8
        L_0x00c2:
            throw r6     // Catch:{ all -> 0x00c3 }
        L_0x00c3:
            r7 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r6)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            throw r7     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
        L_0x00c8:
            java.lang.String r7 = r7.toString()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r8 = "connResponseSB.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            com.facebook.internal.Logger$Companion r8 = com.facebook.internal.Logger.Companion     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            com.facebook.LoggingBehavior r9 = com.facebook.LoggingBehavior.APP_EVENTS     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.String r10 = "\nResponse Received: \n%s\n%s"
            int r0 = r6.getResponseCode()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.Object[] r0 = new java.lang.Object[]{r7, r0}     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r8.log((com.facebook.LoggingBehavior) r9, (java.lang.String) r1, (java.lang.String) r10, (java.lang.Object[]) r0)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            if (r11 == 0) goto L_0x0122
            int r6 = r6.getResponseCode()     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            r11.invoke(r7, r6)     // Catch:{ UnknownHostException -> 0x0049, IOException -> 0x0046 }
            goto L_0x0122
        L_0x00f4:
            com.facebook.internal.Logger$Companion r7 = com.facebook.internal.Logger.Companion
            com.facebook.LoggingBehavior r8 = com.facebook.LoggingBehavior.DEVELOPER_ERRORS
            java.lang.String r6 = r6.toString()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r9 = "Send to server failed: \n%s"
            r7.log((com.facebook.LoggingBehavior) r8, (java.lang.String) r1, (java.lang.String) r9, (java.lang.Object[]) r6)
            goto L_0x0122
        L_0x0106:
            com.facebook.internal.Logger$Companion r7 = com.facebook.internal.Logger.Companion
            com.facebook.LoggingBehavior r8 = com.facebook.LoggingBehavior.APP_EVENTS
            java.lang.String r6 = r6.toString()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r9 = "Connection failed, retrying: \n%s"
            r7.log((com.facebook.LoggingBehavior) r8, (java.lang.String) r1, (java.lang.String) r9, (java.lang.Object[]) r6)
            if (r11 == 0) goto L_0x0122
            r6 = 503(0x1f7, float:7.05E-43)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r11.invoke(r2, r6)
        L_0x0122:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests.makeHttpRequest$facebook_core_release(java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.functions.Function2):void");
    }

    public final void setCredentials$facebook_core_release(@NotNull CloudBridgeCredentials cloudBridgeCredentials) {
        C8255OooO0o0.OooOOO0(cloudBridgeCredentials, "<set-?>");
        credentials = cloudBridgeCredentials;
    }

    public final void setCurrentRetryCount$facebook_core_release(int i) {
        currentRetryCount = i;
    }

    public final void setTransformedEvents$facebook_core_release(@NotNull List<Map<String, Object>> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        transformedEvents = list;
    }
}
