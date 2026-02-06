package com.facebook.share;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookCallback;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.internal.Mutable;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.Sharer;
import com.facebook.share.internal.ShareInternalUtility;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ShareApi {
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final String DEFAULT_GRAPH_NODE = "me";
    private static final String GRAPH_PATH_FORMAT = "%s/%s";
    private static final String PHOTOS_EDGE = "photos";
    private static final String TAG = "ShareApi";
    private String graphNode = "me";
    private String message;
    private final ShareContent shareContent;

    public ShareApi(ShareContent shareContent2) {
        this.shareContent = shareContent2;
    }

    public static void share(ShareContent shareContent2, FacebookCallback<Sharer.Result> facebookCallback) {
        Class<ShareApi> cls = ShareApi.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                new ShareApi(shareContent2).share(facebookCallback);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void BsUTWEAMAI(SharePhotoContent sharePhotoContent, FacebookCallback facebookCallback) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Mutable mutable = new Mutable(0);
                AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
                ArrayList arrayList = new ArrayList();
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(new ArrayList(), new ArrayList(), mutable, facebookCallback);
                for (SharePhoto next : sharePhotoContent.getPhotos()) {
                    try {
                        Bundle eyd3OXAZgV = eyd3OXAZgV(next, sharePhotoContent);
                        Bitmap bitmap = next.getBitmap();
                        Uri imageUrl = next.getImageUrl();
                        String caption = next.getCaption();
                        if (caption == null) {
                            caption = getMessage();
                        }
                        String str = caption;
                        if (bitmap != null) {
                            arrayList.add(GraphRequest.newUploadPhotoRequest(currentAccessToken, Wja3o2vx62(PHOTOS_EDGE), bitmap, str, eyd3OXAZgV, (GraphRequest.Callback) hISPj7KHQ7));
                        } else if (imageUrl != null) {
                            arrayList.add(GraphRequest.newUploadPhotoRequest(currentAccessToken, Wja3o2vx62(PHOTOS_EDGE), imageUrl, str, eyd3OXAZgV, (GraphRequest.Callback) hISPj7KHQ7));
                        }
                    } catch (JSONException e) {
                        ShareInternalUtility.invokeCallbackWithException(facebookCallback, e);
                        return;
                    }
                }
                mutable.value = Integer.valueOf(((Integer) mutable.value).intValue() + arrayList.size());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((GraphRequest) it2.next()).executeAsync();
                }
            } catch (FileNotFoundException e2) {
                ShareInternalUtility.invokeCallbackWithException(facebookCallback, e2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void DxDJysLV5r(ShareLinkContent shareLinkContent, FacebookCallback facebookCallback) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(facebookCallback);
                Bundle bundle = new Bundle();
                HISPj7KHQ7(bundle, shareLinkContent);
                bundle.putString("message", getMessage());
                bundle.putString("link", Utility.getUriString(shareLinkContent.getContentUrl()));
                bundle.putString("ref", shareLinkContent.getRef());
                new GraphRequest(AccessToken.getCurrentAccessToken(), Wja3o2vx62("feed"), bundle, HttpMethod.POST, wja3o2vx62).executeAsync();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void HISPj7KHQ7(Bundle bundle, ShareContent shareContent2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                List<String> peopleIds = shareContent2.getPeopleIds();
                if (!Utility.isNullOrEmpty((Collection<?>) peopleIds)) {
                    bundle.putString("tags", TextUtils.join(", ", peopleIds));
                }
                if (!Utility.isNullOrEmpty(shareContent2.getPlaceId())) {
                    bundle.putString("place", shareContent2.getPlaceId());
                }
                if (!Utility.isNullOrEmpty(shareContent2.getPageId())) {
                    bundle.putString("page", shareContent2.getPageId());
                }
                if (!Utility.isNullOrEmpty(shareContent2.getRef())) {
                    bundle.putString("ref", shareContent2.getRef());
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final String Wja3o2vx62(String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Locale locale = Locale.ROOT;
            String encode = URLEncoder.encode(getGraphNode(), "UTF-8");
            return encode + RemoteSettings.FORWARD_SLASH_STRING + str;
        } catch (UnsupportedEncodingException unused) {
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public boolean canShare() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            if (getShareContent() == null) {
                return false;
            }
            AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
            if (!AccessToken.isCurrentAccessTokenActive()) {
                return false;
            }
            Set<String> permissions = currentAccessToken.getPermissions();
            if (permissions != null) {
                if (permissions.contains("publish_actions")) {
                    return true;
                }
            }
            Log.w(TAG, "The publish_actions permissions are missing, the share will fail unless this app was authorized to publish in another installation.");
            return true;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final Bundle eyd3OXAZgV(SharePhoto sharePhoto, SharePhotoContent sharePhotoContent) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Bundle parameters = sharePhoto.getParameters();
            if (!parameters.containsKey("place") && !Utility.isNullOrEmpty(sharePhotoContent.getPlaceId())) {
                parameters.putString("place", sharePhotoContent.getPlaceId());
            }
            if (!parameters.containsKey("tags") && !Utility.isNullOrEmpty((Collection<?>) sharePhotoContent.getPeopleIds())) {
                List<String> peopleIds = sharePhotoContent.getPeopleIds();
                if (!Utility.isNullOrEmpty((Collection<?>) peopleIds)) {
                    JSONArray jSONArray = new JSONArray();
                    for (String put : peopleIds) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("tag_uid", put);
                        jSONArray.put(jSONObject);
                    }
                    parameters.putString("tags", jSONArray.toString());
                }
            }
            if (!parameters.containsKey("ref") && !Utility.isNullOrEmpty(sharePhotoContent.getRef())) {
                parameters.putString("ref", sharePhotoContent.getRef());
            }
            return parameters;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public String getGraphNode() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.graphNode;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public String getMessage() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.message;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public ShareContent getShareContent() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.shareContent;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public void setGraphNode(String str) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                this.graphNode = str;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public void setMessage(String str) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                this.message = str;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void share(com.facebook.FacebookCallback<com.facebook.share.Sharer.Result> r3) {
        /*
            r2 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            boolean r0 = r2.canShare()     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x0015
            java.lang.String r0 = "Insufficient permissions for sharing content via Api."
            com.facebook.share.internal.ShareInternalUtility.invokeCallbackWithError(r3, r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r3 = move-exception
            goto L_0x0055
        L_0x0015:
            com.facebook.share.model.ShareContent r0 = r2.getShareContent()     // Catch:{ all -> 0x0013 }
            com.facebook.share.internal.ShareContentValidation.validateForApiShare(r0)     // Catch:{ FacebookException -> 0x0050 }
            boolean r1 = r0 instanceof com.facebook.share.model.ShareLinkContent     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0026
            com.facebook.share.model.ShareLinkContent r0 = (com.facebook.share.model.ShareLinkContent) r0     // Catch:{ all -> 0x0013 }
            r2.DxDJysLV5r(r0, r3)     // Catch:{ all -> 0x0013 }
            goto L_0x004f
        L_0x0026:
            boolean r1 = r0 instanceof com.facebook.share.model.SharePhotoContent     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0030
            com.facebook.share.model.SharePhotoContent r0 = (com.facebook.share.model.SharePhotoContent) r0     // Catch:{ all -> 0x0013 }
            r2.BsUTWEAMAI(r0, r3)     // Catch:{ all -> 0x0013 }
            goto L_0x004f
        L_0x0030:
            boolean r1 = r0 instanceof com.facebook.share.model.ShareVideoContent     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x004f
            com.facebook.share.model.ShareVideoContent r0 = (com.facebook.share.model.ShareVideoContent) r0     // Catch:{ all -> 0x0013 }
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x003d
            goto L_0x004f
        L_0x003d:
            java.lang.String r1 = r2.getGraphNode()     // Catch:{ FileNotFoundException -> 0x0047 }
            com.facebook.share.internal.VideoUploader.uploadAsync(r0, r1, r3)     // Catch:{ FileNotFoundException -> 0x0047 }
            goto L_0x004f
        L_0x0045:
            r3 = move-exception
            goto L_0x004c
        L_0x0047:
            r0 = move-exception
            com.facebook.share.internal.ShareInternalUtility.invokeCallbackWithException(r3, r0)     // Catch:{ all -> 0x0045 }
            goto L_0x004f
        L_0x004c:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r2)     // Catch:{ all -> 0x0013 }
        L_0x004f:
            return
        L_0x0050:
            r0 = move-exception
            com.facebook.share.internal.ShareInternalUtility.invokeCallbackWithException(r3, r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0055:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.share.ShareApi.share(com.facebook.FacebookCallback):void");
    }
}
