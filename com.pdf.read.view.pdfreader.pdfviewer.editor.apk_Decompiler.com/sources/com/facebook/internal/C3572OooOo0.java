package com.facebook.internal;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdk;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.qt;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.facebook.internal.OooOo0  reason: case insensitive filesystem */
public final class C3572OooOo0 extends AsyncTask {
    public final /* synthetic */ WebDialog HISPj7KHQ7;
    @NotNull
    private final String action;
    @NotNull
    private Exception[] exceptions = new Exception[0];
    @NotNull
    private final Bundle parameters;

    public C3572OooOo0(WebDialog webDialog, String str, Bundle bundle) {
        C8255OooO0o0.OooOOO0(str, "action");
        this.HISPj7KHQ7 = webDialog;
        this.action = str;
        this.parameters = bundle;
    }

    public static void HISPj7KHQ7(String[] strArr, int i, C3572OooOo0 oooOo0, CountDownLatch countDownLatch, GraphResponse graphResponse) {
        C8255OooO0o0.OooOOO0(oooOo0, "this$0");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        try {
            FacebookRequestError error = graphResponse.getError();
            String str = "Error staging photo.";
            if (error != null) {
                String errorMessage = error.getErrorMessage();
                if (errorMessage != null) {
                    str = errorMessage;
                }
                throw new FacebookGraphResponseException(graphResponse, str);
            }
            JSONObject jSONObject = graphResponse.getJSONObject();
            if (jSONObject != null) {
                String optString = jSONObject.optString(ShareConstants.MEDIA_URI);
                if (optString != null) {
                    strArr[i] = optString;
                    countDownLatch.countDown();
                    return;
                }
                throw new FacebookException(str);
            }
            throw new FacebookException(str);
        } catch (Exception e) {
            oooOo0.exceptions[i] = e;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:29|30|(2:33|31)|42|34) */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r12 = r3.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008d, code lost:
        if (r12.hasNext() != false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008f, code lost:
        ((com.facebook.GraphRequestAsyncTask) r12.next()).cancel(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0099, code lost:
        return null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0085 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String[] Wja3o2vx62(java.lang.Void... r12) {
        /*
            r11 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r11)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.String r0 = "p0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)     // Catch:{ all -> 0x0050 }
            android.os.Bundle r12 = r11.parameters     // Catch:{ all -> 0x0050 }
            java.lang.String r0 = "media"
            java.lang.String[] r12 = r12.getStringArray(r0)     // Catch:{ all -> 0x0050 }
            if (r12 != 0) goto L_0x0018
            return r1
        L_0x0018:
            int r0 = r12.length     // Catch:{ all -> 0x0050 }
            java.lang.String[] r0 = new java.lang.String[r0]     // Catch:{ all -> 0x0050 }
            int r2 = r12.length     // Catch:{ all -> 0x0050 }
            java.lang.Exception[] r2 = new java.lang.Exception[r2]     // Catch:{ all -> 0x0050 }
            r11.exceptions = r2     // Catch:{ all -> 0x0050 }
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch     // Catch:{ all -> 0x0050 }
            int r3 = r12.length     // Catch:{ all -> 0x0050 }
            r2.<init>(r3)     // Catch:{ all -> 0x0050 }
            java.util.concurrent.ConcurrentLinkedQueue r3 = new java.util.concurrent.ConcurrentLinkedQueue     // Catch:{ all -> 0x0050 }
            r3.<init>()     // Catch:{ all -> 0x0050 }
            com.facebook.AccessToken$Companion r4 = com.facebook.AccessToken.Companion     // Catch:{ all -> 0x0050 }
            com.facebook.AccessToken r4 = r4.getCurrentAccessToken()     // Catch:{ all -> 0x0050 }
            r5 = 1
            int r6 = r12.length     // Catch:{ Exception -> 0x0085 }
            r7 = 0
        L_0x0034:
            if (r7 >= r6) goto L_0x0081
            boolean r8 = r11.isCancelled()     // Catch:{ Exception -> 0x0085 }
            if (r8 == 0) goto L_0x0053
            java.util.Iterator r12 = r3.iterator()     // Catch:{ Exception -> 0x0085 }
        L_0x0040:
            boolean r0 = r12.hasNext()     // Catch:{ Exception -> 0x0085 }
            if (r0 == 0) goto L_0x0052
            java.lang.Object r0 = r12.next()     // Catch:{ Exception -> 0x0085 }
            com.facebook.GraphRequestAsyncTask r0 = (com.facebook.GraphRequestAsyncTask) r0     // Catch:{ Exception -> 0x0085 }
            r0.cancel(r5)     // Catch:{ Exception -> 0x0085 }
            goto L_0x0040
        L_0x0050:
            r12 = move-exception
            goto L_0x009a
        L_0x0052:
            return r1
        L_0x0053:
            r8 = r12[r7]     // Catch:{ Exception -> 0x0085 }
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch:{ Exception -> 0x0085 }
            boolean r9 = com.facebook.internal.Utility.isWebUri(r8)     // Catch:{ Exception -> 0x0085 }
            if (r9 == 0) goto L_0x0069
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x0085 }
            r0[r7] = r8     // Catch:{ Exception -> 0x0085 }
            r2.countDown()     // Catch:{ Exception -> 0x0085 }
            goto L_0x007e
        L_0x0069:
            com.facebook.internal.OooOo00 r9 = new com.facebook.internal.OooOo00     // Catch:{ Exception -> 0x0085 }
            r9.<init>(r0, r7, r11, r2)     // Catch:{ Exception -> 0x0085 }
            java.lang.String r10 = "uri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r10)     // Catch:{ Exception -> 0x0085 }
            com.facebook.GraphRequest r8 = com.facebook.share.internal.ShareInternalUtility.newUploadStagingResourceWithImageRequest((com.facebook.AccessToken) r4, (android.net.Uri) r8, (com.facebook.GraphRequest.Callback) r9)     // Catch:{ Exception -> 0x0085 }
            com.facebook.GraphRequestAsyncTask r8 = r8.executeAsync()     // Catch:{ Exception -> 0x0085 }
            r3.add(r8)     // Catch:{ Exception -> 0x0085 }
        L_0x007e:
            int r7 = r7 + 1
            goto L_0x0034
        L_0x0081:
            r2.await()     // Catch:{ Exception -> 0x0085 }
            return r0
        L_0x0085:
            java.util.Iterator r12 = r3.iterator()     // Catch:{ all -> 0x0050 }
        L_0x0089:
            boolean r0 = r12.hasNext()     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x0099
            java.lang.Object r0 = r12.next()     // Catch:{ all -> 0x0050 }
            com.facebook.GraphRequestAsyncTask r0 = (com.facebook.GraphRequestAsyncTask) r0     // Catch:{ all -> 0x0050 }
            r0.cancel(r5)     // Catch:{ all -> 0x0050 }
            goto L_0x0089
        L_0x0099:
            return r1
        L_0x009a:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r12, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.C3572OooOo0.Wja3o2vx62(java.lang.Void[]):java.lang.String[]");
    }

    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return Wja3o2vx62((Void[]) objArr);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final void eyd3OXAZgV(String[] strArr) {
        WebDialog webDialog = this.HISPj7KHQ7;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                ProgressDialog access$getSpinner$p = webDialog.spinner;
                if (access$getSpinner$p != null) {
                    access$getSpinner$p.dismiss();
                }
                for (Exception exc : this.exceptions) {
                    if (exc != null) {
                        webDialog.R7N8DF4OVS(exc);
                        return;
                    }
                }
                if (strArr == null) {
                    webDialog.R7N8DF4OVS(new FacebookException("Failed to stage photos for web dialog"));
                    return;
                }
                List OoooOo0 = C8179OooO0oO.OoooOo0(strArr);
                if (OoooOo0.contains((Object) null)) {
                    webDialog.R7N8DF4OVS(new FacebookException("Failed to stage photos for web dialog"));
                    return;
                }
                Utility.putJSONValueInBundle(this.parameters, "media", new JSONArray(OoooOo0));
                webDialog.url = Utility.buildUri(ServerProtocol.getDialogAuthority(), FacebookSdk.getGraphApiVersion() + "/dialog/" + this.action, this.parameters).toString();
                ImageView access$getCrossImageView$p = webDialog.crossImageView;
                if (access$getCrossImageView$p != null) {
                    webDialog.OyIbF7L6XB((access$getCrossImageView$p.getDrawable().getIntrinsicWidth() / 2) + 1);
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                eyd3OXAZgV((String[]) obj);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
