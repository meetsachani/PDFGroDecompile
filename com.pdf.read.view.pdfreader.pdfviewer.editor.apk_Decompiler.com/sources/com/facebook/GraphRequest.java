package com.facebook;

import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.InternalSettings;
import com.facebook.internal.Logger;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class GraphRequest {
    @NotNull
    private static final String ACCEPT_LANGUAGE_HEADER = "Accept-Language";
    @NotNull
    public static final String ACCESS_TOKEN_PARAM = "access_token";
    @NotNull
    private static final String ATTACHED_FILES_PARAM = "attached_files";
    @NotNull
    private static final String ATTACHMENT_FILENAME_PREFIX = "file";
    @NotNull
    private static final String BATCH_APP_ID_PARAM = "batch_app_id";
    @NotNull
    private static final String BATCH_BODY_PARAM = "body";
    @NotNull
    private static final String BATCH_ENTRY_DEPENDS_ON_PARAM = "depends_on";
    @NotNull
    private static final String BATCH_ENTRY_NAME_PARAM = "name";
    @NotNull
    private static final String BATCH_ENTRY_OMIT_RESPONSE_ON_SUCCESS_PARAM = "omit_response_on_success";
    @NotNull
    private static final String BATCH_METHOD_PARAM = "method";
    @NotNull
    private static final String BATCH_PARAM = "batch";
    @NotNull
    private static final String BATCH_RELATIVE_URL_PARAM = "relative_url";
    @NotNull
    private static final String CAPTION_PARAM = "caption";
    @NotNull
    private static final String CONTENT_ENCODING_HEADER = "Content-Encoding";
    @NotNull
    private static final String CONTENT_TYPE_HEADER = "Content-Type";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String DEBUG_KEY = "__debug__";
    @NotNull
    private static final String DEBUG_MESSAGES_KEY = "messages";
    @NotNull
    private static final String DEBUG_MESSAGE_KEY = "message";
    @NotNull
    private static final String DEBUG_MESSAGE_LINK_KEY = "link";
    @NotNull
    private static final String DEBUG_MESSAGE_TYPE_KEY = "type";
    @NotNull
    private static final String DEBUG_PARAM = "debug";
    @NotNull
    private static final String DEBUG_SEVERITY_INFO = "info";
    @NotNull
    private static final String DEBUG_SEVERITY_WARNING = "warning";
    @NotNull
    public static final String FIELDS_PARAM = "fields";
    @NotNull
    private static final String FORMAT_JSON = "json";
    @NotNull
    private static final String FORMAT_PARAM = "format";
    @NotNull
    private static final String ISO_8601_FORMAT_STRING = "yyyy-MM-dd'T'HH:mm:ssZ";
    public static final int MAXIMUM_BATCH_SIZE = 50;
    @NotNull
    private static final String ME = "me";
    /* access modifiers changed from: private */
    @NotNull
    public static final String MIME_BOUNDARY;
    @NotNull
    private static final String MY_FRIENDS = "me/friends";
    @NotNull
    private static final String MY_PHOTOS = "me/photos";
    @NotNull
    private static final String PICTURE_PARAM = "picture";
    @NotNull
    private static final String SDK_ANDROID = "android";
    @NotNull
    private static final String SDK_PARAM = "sdk";
    @NotNull
    private static final String SEARCH = "search";
    public static final String TAG = "GraphRequest";
    @NotNull
    private static final String USER_AGENT_BASE = "FBAndroidSDK";
    @NotNull
    private static final String USER_AGENT_HEADER = "User-Agent";
    @NotNull
    private static final String VIDEOS_SUFFIX = "/videos";
    /* access modifiers changed from: private */
    @Nullable
    public static String defaultBatchApplicationId;
    /* access modifiers changed from: private */
    @Nullable
    public static volatile String userAgent;
    /* access modifiers changed from: private */
    public static final Pattern versionPattern = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    @Nullable
    private AccessToken accessToken;
    @Nullable
    private String batchEntryDependsOn;
    @Nullable
    private String batchEntryName;
    private boolean batchEntryOmitResultOnSuccess;
    @Nullable
    private Callback callback;
    private boolean forceApplicationRequest;
    @Nullable
    private JSONObject graphObject;
    @Nullable
    private String graphPath;
    @Nullable
    private HttpMethod httpMethod;
    @Nullable
    private String overriddenURL;
    @NotNull
    private Bundle parameters;
    @Nullable
    private Object tag;
    @Nullable
    private String version;

    public interface Callback {
        void onCompleted(@NotNull GraphResponse graphResponse);
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static void BsUTWEAMAI(GraphRequestBatch graphRequestBatch, Logger logger, int i, URL url, OutputStream outputStream, boolean z) {
            OooO0o oooO0o = new OooO0o(outputStream, logger, z);
            if (i == 1) {
                GraphRequest graphRequest = graphRequestBatch.get(0);
                HashMap hashMap = new HashMap();
                for (String next : graphRequest.getParameters().keySet()) {
                    Object obj = graphRequest.getParameters().get(next);
                    if (Wja3o2vx62(obj)) {
                        C8255OooO0o0.OooOO0o(next, "key");
                        hashMap.put(next, new C3554OooO0Oo(graphRequest, obj));
                    }
                }
                if (logger != null) {
                    logger.append("  Parameters:\n");
                }
                Bundle parameters = graphRequest.getParameters();
                for (String next2 : parameters.keySet()) {
                    Object obj2 = parameters.get(next2);
                    if ((obj2 instanceof String) || (obj2 instanceof Boolean) || (obj2 instanceof Number) || (obj2 instanceof Date)) {
                        C8255OooO0o0.OooOO0o(next2, "key");
                        oooO0o.R7N8DF4OVS(next2, obj2, graphRequest);
                    }
                }
                if (logger != null) {
                    logger.append("  Attachments:\n");
                }
                R7N8DF4OVS(hashMap, oooO0o);
                JSONObject graphObject = graphRequest.getGraphObject();
                if (graphObject != null) {
                    String path = url.getPath();
                    C8255OooO0o0.OooOO0o(path, "url.path");
                    eyd3OXAZgV(graphObject, path, oooO0o);
                    return;
                }
                return;
            }
            String batchApplicationId = graphRequestBatch.getBatchApplicationId();
            if (batchApplicationId == null || !(!graphRequestBatch.isEmpty())) {
                Iterator it2 = graphRequestBatch.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        AccessToken accessToken = ((GraphRequest) it2.next()).getAccessToken();
                        if (accessToken != null) {
                            batchApplicationId = accessToken.getApplicationId();
                            break;
                        }
                    } else {
                        batchApplicationId = GraphRequest.defaultBatchApplicationId;
                        if (batchApplicationId == null || batchApplicationId.length() <= 0) {
                            batchApplicationId = FacebookSdk.getApplicationId();
                        }
                    }
                }
            }
            if (batchApplicationId.length() != 0) {
                oooO0o.writeString(GraphRequest.BATCH_APP_ID_PARAM, batchApplicationId);
                HashMap hashMap2 = new HashMap();
                JSONArray jSONArray = new JSONArray();
                Iterator it3 = graphRequestBatch.iterator();
                while (it3.hasNext()) {
                    GraphRequest.access$serializeToBatch((GraphRequest) it3.next(), jSONArray, hashMap2);
                }
                oooO0o.SJowARcXwM(jSONArray, graphRequestBatch);
                if (logger != null) {
                    logger.append("  Attachments:\n");
                }
                R7N8DF4OVS(hashMap2, oooO0o);
                return;
            }
            throw new FacebookException("App ID was not specified at the request or Settings.");
        }

        public static void DxDJysLV5r(String str, Object obj, C3555OooO0o0 oooO0o0, boolean z) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                JSONObject jSONObject = (JSONObject) obj;
                if (z) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String format = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        Object opt = jSONObject.opt(next);
                        C8255OooO0o0.OooOO0o(opt, "jsonObject.opt(propertyName)");
                        DxDJysLV5r(format, opt, oooO0o0, z);
                    }
                } else if (jSONObject.has("id")) {
                    String optString = jSONObject.optString("id");
                    C8255OooO0o0.OooOO0o(optString, "jsonObject.optString(\"id\")");
                    DxDJysLV5r(str, optString, oooO0o0, z);
                } else if (jSONObject.has("url")) {
                    String optString2 = jSONObject.optString("url");
                    C8255OooO0o0.OooOO0o(optString2, "jsonObject.optString(\"url\")");
                    DxDJysLV5r(str, optString2, oooO0o0, z);
                } else if (jSONObject.has(NativeProtocol.OPEN_GRAPH_CREATE_OBJECT_KEY)) {
                    String jSONObject2 = jSONObject.toString();
                    C8255OooO0o0.OooOO0o(jSONObject2, "jsonObject.toString()");
                    DxDJysLV5r(str, jSONObject2, oooO0o0, z);
                }
            } else if (JSONArray.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String format2 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i)}, 2));
                    Object opt2 = jSONArray.opt(i);
                    C8255OooO0o0.OooOO0o(opt2, "jsonArray.opt(i)");
                    DxDJysLV5r(format2, opt2, oooO0o0, z);
                }
            } else if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                oooO0o0.writeString(str, obj.toString());
            } else if (Date.class.isAssignableFrom(cls)) {
                String format3 = new SimpleDateFormat(GraphRequest.ISO_8601_FORMAT_STRING, Locale.US).format((Date) obj);
                C8255OooO0o0.OooOO0o(format3, "iso8601DateFormat.format(date)");
                oooO0o0.writeString(str, format3);
            } else {
                String str2 = GraphRequest.TAG;
                Utility.logd(str2, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
            }
        }

        public static HttpURLConnection HISPj7KHQ7(URL url) {
            URLConnection openConnection = url.openConnection();
            C8255OooO0o0.OooOO0O(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            if (GraphRequest.userAgent == null) {
                GraphRequest.userAgent = String.format("%s.%s", Arrays.copyOf(new Object[]{GraphRequest.USER_AGENT_BASE, FacebookSdkVersion.BUILD}, 2));
                String customUserAgent = InternalSettings.getCustomUserAgent();
                if (!Utility.isNullOrEmpty(customUserAgent)) {
                    GraphRequest.userAgent = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{GraphRequest.userAgent, customUserAgent}, 2));
                }
            }
            httpURLConnection.setRequestProperty("User-Agent", GraphRequest.userAgent);
            httpURLConnection.setRequestProperty(GraphRequest.ACCEPT_LANGUAGE_HEADER, Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        public static void R7N8DF4OVS(HashMap hashMap, OooO0o oooO0o) {
            for (Map.Entry entry : hashMap.entrySet()) {
                Companion companion = GraphRequest.Companion;
                Object Wja3o2vx62 = ((C3554OooO0Oo) entry.getValue()).Wja3o2vx62();
                companion.getClass();
                if (Wja3o2vx62(Wja3o2vx62)) {
                    oooO0o.R7N8DF4OVS((String) entry.getKey(), ((C3554OooO0Oo) entry.getValue()).Wja3o2vx62(), ((C3554OooO0Oo) entry.getValue()).HISPj7KHQ7());
                }
            }
        }

        public static boolean Wja3o2vx62(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
        }

        public static final boolean access$isSupportedParameterType(Companion companion, Object obj) {
            companion.getClass();
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        public static final String access$parameterToString(Companion companion, Object obj) {
            companion.getClass();
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (obj instanceof Date) {
                String format = new SimpleDateFormat(GraphRequest.ISO_8601_FORMAT_STRING, Locale.US).format((Date) obj);
                C8255OooO0o0.OooOO0o(format, "iso8601DateFormat.format(value)");
                return format;
            }
            throw new IllegalArgumentException("Unsupported parameter type.");
        }

        public static final /* synthetic */ void access$processGraphObject(Companion companion, JSONObject jSONObject, String str, C3555OooO0o0 oooO0o0) {
            companion.getClass();
            eyd3OXAZgV(jSONObject, str, oooO0o0);
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x004e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static void eyd3OXAZgV(org.json.JSONObject r7, java.lang.String r8, com.facebook.C3555OooO0o0 r9) {
            /*
                java.util.regex.Pattern r0 = com.facebook.GraphRequest.versionPattern
                java.util.regex.Matcher r0 = r0.matcher(r8)
                boolean r1 = r0.matches()
                r2 = 1
                if (r1 == 0) goto L_0x0019
                java.lang.String r0 = r0.group(r2)
                java.lang.String r1 = "matcher.group(1)"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
                goto L_0x001a
            L_0x0019:
                r0 = r8
            L_0x001a:
                java.lang.String r1 = "me/"
                r3 = 0
                boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r1, r3)
                if (r1 != 0) goto L_0x002e
                java.lang.String r1 = "/me/"
                boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r0, r1, r3)
                if (r0 == 0) goto L_0x002c
                goto L_0x002e
            L_0x002c:
                r8 = r3
                goto L_0x0044
            L_0x002e:
                java.lang.String r0 = ":"
                r1 = 6
                int r0 = oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(r8, r0, r3, r3, r1)
                java.lang.String r4 = "?"
                int r8 = oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(r8, r4, r3, r3, r1)
                r1 = 3
                if (r0 <= r1) goto L_0x002c
                r1 = -1
                if (r8 == r1) goto L_0x0043
                if (r0 >= r8) goto L_0x002c
            L_0x0043:
                r8 = r2
            L_0x0044:
                java.util.Iterator r0 = r7.keys()
            L_0x0048:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L_0x0073
                java.lang.Object r1 = r0.next()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r4 = r7.opt(r1)
                if (r8 == 0) goto L_0x0064
                java.lang.String r5 = "image"
                boolean r5 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r1, r5, r2)
                if (r5 == 0) goto L_0x0064
                r5 = r2
                goto L_0x0065
            L_0x0064:
                r5 = r3
            L_0x0065:
                java.lang.String r6 = "key"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)
                java.lang.String r6 = "value"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r6)
                DxDJysLV5r(r1, r4, r9, r5)
                goto L_0x0048
            L_0x0073:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.Companion.eyd3OXAZgV(org.json.JSONObject, java.lang.String, com.facebook.OooO0o0):void");
        }

        public static /* synthetic */ void getTAG$facebook_core_release$annotations() {
        }

        @NotNull
        public final GraphResponse executeAndWait(@NotNull GraphRequest graphRequest) {
            C8255OooO0o0.OooOOO0(graphRequest, "request");
            List<GraphResponse> executeBatchAndWait = executeBatchAndWait(graphRequest);
            if (executeBatchAndWait.size() == 1) {
                return executeBatchAndWait.get(0);
            }
            throw new FacebookException("invalid state: expected a single response");
        }

        @NotNull
        public final List<GraphResponse> executeBatchAndWait(@NotNull GraphRequest... graphRequestArr) {
            C8255OooO0o0.OooOOO0(graphRequestArr, "requests");
            return executeBatchAndWait((Collection<GraphRequest>) C8179OooO0oO.o000000(graphRequestArr));
        }

        @NotNull
        public final GraphRequestAsyncTask executeBatchAsync(@NotNull GraphRequest... graphRequestArr) {
            C8255OooO0o0.OooOOO0(graphRequestArr, "requests");
            return executeBatchAsync((Collection<GraphRequest>) C8179OooO0oO.o000000(graphRequestArr));
        }

        @NotNull
        public final List<GraphResponse> executeConnectionAndWait(@NotNull HttpURLConnection httpURLConnection, @NotNull Collection<GraphRequest> collection) {
            C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
            C8255OooO0o0.OooOOO0(collection, "requests");
            return executeConnectionAndWait(httpURLConnection, new GraphRequestBatch(collection));
        }

        @NotNull
        public final GraphRequestAsyncTask executeConnectionAsync(@NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
            C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            return executeConnectionAsync((Handler) null, httpURLConnection, graphRequestBatch);
        }

        @Nullable
        public final String getDefaultBatchApplicationId() {
            return GraphRequest.defaultBatchApplicationId;
        }

        @NotNull
        public final GraphRequest newCustomAudienceThirdPartyIdRequest(@Nullable AccessToken accessToken, @NotNull Context context, @Nullable String str, @Nullable Callback callback) {
            String str2;
            C8255OooO0o0.OooOOO0(context, "context");
            if (str == null && accessToken != null) {
                str = accessToken.getApplicationId();
            }
            if (str == null) {
                str = Utility.getMetadataApplicationId(context);
            }
            if (str != null) {
                String concat = str.concat("/custom_audience_third_party_id");
                AttributionIdentifiers attributionIdentifiers = AttributionIdentifiers.Companion.getAttributionIdentifiers(context);
                Bundle bundle = new Bundle();
                if (accessToken == null) {
                    if (attributionIdentifiers != null) {
                        if (attributionIdentifiers.getAttributionId() != null) {
                            str2 = attributionIdentifiers.getAttributionId();
                        } else {
                            str2 = attributionIdentifiers.getAndroidAdvertiserId();
                        }
                        if (str2 != null) {
                            bundle.putString("udid", str2);
                        }
                    } else {
                        throw new FacebookException("There is no access token and attribution identifiers could not be retrieved");
                    }
                }
                if (FacebookSdk.getLimitEventAndDataUsage(context) || (attributionIdentifiers != null && attributionIdentifiers.isTrackingLimited())) {
                    bundle.putString("limit_event_usage", "1");
                }
                return new GraphRequest(accessToken, concat, bundle, HttpMethod.GET, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
            }
            throw new FacebookException("Facebook App ID cannot be determined");
        }

        @NotNull
        public final GraphRequest newDeleteObjectRequest(@Nullable AccessToken accessToken, @Nullable String str, @Nullable Callback callback) {
            return new GraphRequest(accessToken, str, (Bundle) null, HttpMethod.DELETE, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final GraphRequest newGraphPathRequest(@Nullable AccessToken accessToken, @Nullable String str, @Nullable Callback callback) {
            return new GraphRequest(accessToken, str, (Bundle) null, (HttpMethod) null, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final GraphRequest newMeRequest(@Nullable AccessToken accessToken, @Nullable GraphJSONObjectCallback graphJSONObjectCallback) {
            return new GraphRequest(accessToken, "me", (Bundle) null, (HttpMethod) null, new eyd3OXAZgV(graphJSONObjectCallback, 3), (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final GraphRequest newMyFriendsRequest(@Nullable AccessToken accessToken, @Nullable GraphJSONArrayCallback graphJSONArrayCallback) {
            return new GraphRequest(accessToken, GraphRequest.MY_FRIENDS, (Bundle) null, (HttpMethod) null, new GraphRequest$Companion$newMyFriendsRequest$wrapper$1(graphJSONArrayCallback), (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final GraphRequest newPlacesSearchRequest(@Nullable AccessToken accessToken, @Nullable Location location, int i, int i2, @Nullable String str, @Nullable GraphJSONArrayCallback graphJSONArrayCallback) {
            if (location != null || !Utility.isNullOrEmpty(str)) {
                Bundle bundle = new Bundle(5);
                bundle.putString("type", "place");
                bundle.putInt("limit", i2);
                if (location != null) {
                    bundle.putString(TtmlNode.CENTER, String.format(Locale.US, "%f,%f", Arrays.copyOf(new Object[]{Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude())}, 2)));
                    bundle.putInt("distance", i);
                }
                if (!Utility.isNullOrEmpty(str)) {
                    bundle.putString(CampaignEx.JSON_KEY_AD_Q, str);
                }
                return new GraphRequest(accessToken, "search", bundle, HttpMethod.GET, new eyd3OXAZgV(graphJSONArrayCallback, 2), (String) null, 32, (C8263OyIbF7L6XB) null);
            }
            throw new FacebookException("Either location or searchText must be specified.");
        }

        @NotNull
        public final GraphRequest newPostRequest(@Nullable AccessToken accessToken, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable Callback callback) {
            GraphRequest graphRequest = new GraphRequest(accessToken, str, (Bundle) null, HttpMethod.POST, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
            graphRequest.setGraphObject(jSONObject);
            return graphRequest;
        }

        @NotNull
        public final GraphRequest newPostRequestWithBundle(@Nullable AccessToken accessToken, @Nullable String str, @Nullable Bundle bundle, @Nullable Callback callback) {
            return new GraphRequest(accessToken, str, bundle, HttpMethod.POST, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final GraphRequest newUploadPhotoRequest(@Nullable AccessToken accessToken, @Nullable String str, @NotNull Bitmap bitmap, @Nullable String str2, @Nullable Bundle bundle, @Nullable Callback callback) {
            Bitmap bitmap2 = bitmap;
            String str3 = str2;
            Bundle bundle2 = bundle;
            C8255OooO0o0.OooOOO0(bitmap2, "image");
            Bundle bundle3 = new Bundle();
            if (bundle2 != null) {
                bundle3.putAll(bundle2);
            }
            bundle3.putParcelable("picture", bitmap2);
            if (str3 != null && str2.length() > 0) {
                bundle3.putString("caption", str3);
            }
            return new GraphRequest(accessToken, str == null ? GraphRequest.MY_PHOTOS : str, bundle3, HttpMethod.POST, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        public final void runCallbacks$facebook_core_release(@NotNull GraphRequestBatch graphRequestBatch, @NotNull List<GraphResponse> list) {
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            C8255OooO0o0.OooOOO0(list, "responses");
            int size = graphRequestBatch.size();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                GraphRequest graphRequest = graphRequestBatch.get(i);
                if (graphRequest.getCallback() != null) {
                    arrayList.add(new Pair(graphRequest.getCallback(), list.get(i)));
                }
            }
            if (arrayList.size() > 0) {
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(1, arrayList, graphRequestBatch);
                Handler callbackHandler = graphRequestBatch.getCallbackHandler();
                if (callbackHandler != null) {
                    callbackHandler.post(hISPj7KHQ7);
                } else {
                    hISPj7KHQ7.run();
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: com.facebook.ProgressOutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.io.OutputStream} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: com.facebook.ProgressOutputStream} */
        /* JADX WARNING: type inference failed for: r14v6, types: [java.io.OutputStream] */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x0131, code lost:
            r14 = new com.facebook.ProgressNoopOutputStream(r13.getCallbackHandler());
            BsUTWEAMAI(r13, (com.facebook.internal.Logger) null, r9, r11, r14, r10);
            r3 = new com.facebook.ProgressOutputStream(r1, r13, r14.getProgressMap(), (long) r14.getMaxProgress());
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x016c  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void serializeToUrlConnection$facebook_core_release(@org.jetbrains.annotations.NotNull com.facebook.GraphRequestBatch r13, @org.jetbrains.annotations.NotNull java.net.HttpURLConnection r14) throws java.io.IOException, org.json.JSONException {
            /*
                r12 = this;
                java.lang.String r0 = "requests"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
                java.lang.String r0 = "connection"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
                com.facebook.internal.Logger r0 = new com.facebook.internal.Logger
                com.facebook.LoggingBehavior r1 = com.facebook.LoggingBehavior.REQUESTS
                java.lang.String r2 = "Request"
                r0.<init>(r1, r2)
                int r9 = r13.size()
                java.util.Iterator r1 = r13.iterator()
            L_0x001b:
                boolean r2 = r1.hasNext()
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L_0x0051
                java.lang.Object r2 = r1.next()
                com.facebook.GraphRequest r2 = (com.facebook.GraphRequest) r2
                android.os.Bundle r5 = r2.getParameters()
                java.util.Set r5 = r5.keySet()
                java.util.Iterator r5 = r5.iterator()
            L_0x0035:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L_0x001b
                java.lang.Object r6 = r5.next()
                java.lang.String r6 = (java.lang.String) r6
                android.os.Bundle r7 = r2.getParameters()
                java.lang.Object r6 = r7.get(r6)
                boolean r6 = Wja3o2vx62(r6)
                if (r6 == 0) goto L_0x0035
                r10 = r3
                goto L_0x0052
            L_0x0051:
                r10 = r4
            L_0x0052:
                r1 = 0
                if (r9 != r4) goto L_0x005e
                com.facebook.GraphRequest r2 = r13.get((int) r3)
                com.facebook.HttpMethod r2 = r2.getHttpMethod()
                goto L_0x005f
            L_0x005e:
                r2 = r1
            L_0x005f:
                if (r2 != 0) goto L_0x0063
                com.facebook.HttpMethod r2 = com.facebook.HttpMethod.POST
            L_0x0063:
                java.lang.String r3 = r2.name()
                r14.setRequestMethod(r3)
                java.lang.String r3 = "Content-Type"
                if (r10 == 0) goto L_0x007b
                java.lang.String r5 = "application/x-www-form-urlencoded"
                r14.setRequestProperty(r3, r5)
                java.lang.String r5 = "Content-Encoding"
                java.lang.String r6 = "gzip"
                r14.setRequestProperty(r5, r6)
                goto L_0x0090
            L_0x007b:
                java.lang.String r5 = com.facebook.GraphRequest.MIME_BOUNDARY
                java.lang.Object[] r5 = new java.lang.Object[]{r5}
                java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r4)
                java.lang.String r6 = "multipart/form-data; boundary=%s"
                java.lang.String r5 = java.lang.String.format(r6, r5)
                r14.setRequestProperty(r3, r5)
            L_0x0090:
                java.net.URL r11 = r14.getURL()
                java.lang.String r5 = "Request:\n"
                r0.append((java.lang.String) r5)
                java.lang.String r5 = "Id"
                java.lang.String r6 = r13.getId()
                r0.appendKeyValue(r5, r6)
                java.lang.String r5 = "url"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r5)
                java.lang.String r5 = "URL"
                r0.appendKeyValue(r5, r11)
                java.lang.String r5 = r14.getRequestMethod()
                java.lang.String r6 = "connection.requestMethod"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
                java.lang.String r6 = "Method"
                r0.appendKeyValue(r6, r5)
                java.lang.String r5 = "User-Agent"
                java.lang.String r6 = r14.getRequestProperty(r5)
                java.lang.String r7 = "connection.getRequestProperty(\"User-Agent\")"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)
                r0.appendKeyValue(r5, r6)
                java.lang.String r5 = r14.getRequestProperty(r3)
                java.lang.String r6 = "connection.getRequestProperty(\"Content-Type\")"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
                r0.appendKeyValue(r3, r5)
                int r3 = r13.getTimeout()
                r14.setConnectTimeout(r3)
                int r3 = r13.getTimeout()
                r14.setReadTimeout(r3)
                com.facebook.HttpMethod r3 = com.facebook.HttpMethod.POST
                if (r2 != r3) goto L_0x0170
                r14.setDoOutput(r4)
                java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x0155 }
                java.io.OutputStream r14 = r14.getOutputStream()     // Catch:{ all -> 0x0155 }
                r2.<init>(r14)     // Catch:{ all -> 0x0155 }
                if (r10 == 0) goto L_0x00ff
                java.util.zip.GZIPOutputStream r14 = new java.util.zip.GZIPOutputStream     // Catch:{ all -> 0x00fb }
                r14.<init>(r2)     // Catch:{ all -> 0x00fb }
                r1 = r14
                goto L_0x0100
            L_0x00fb:
                r13 = move-exception
                r1 = r2
                goto L_0x016a
            L_0x00ff:
                r1 = r2
            L_0x0100:
                java.util.List r14 = r13.getCallbacks()     // Catch:{ all -> 0x0155 }
                java.util.Iterator r14 = r14.iterator()     // Catch:{ all -> 0x0155 }
            L_0x0108:
                boolean r2 = r14.hasNext()     // Catch:{ all -> 0x0155 }
                if (r2 == 0) goto L_0x0119
                java.lang.Object r2 = r14.next()     // Catch:{ all -> 0x0155 }
                com.facebook.GraphRequestBatch$Callback r2 = (com.facebook.GraphRequestBatch.Callback) r2     // Catch:{ all -> 0x0155 }
                boolean r2 = r2 instanceof com.facebook.GraphRequestBatch.OnProgressCallback     // Catch:{ all -> 0x0155 }
                if (r2 == 0) goto L_0x0108
                goto L_0x0131
            L_0x0119:
                java.util.Iterator r14 = r13.iterator()     // Catch:{ all -> 0x0155 }
            L_0x011d:
                boolean r2 = r14.hasNext()     // Catch:{ all -> 0x0155 }
                if (r2 == 0) goto L_0x0157
                java.lang.Object r2 = r14.next()     // Catch:{ all -> 0x0155 }
                com.facebook.GraphRequest r2 = (com.facebook.GraphRequest) r2     // Catch:{ all -> 0x0155 }
                com.facebook.GraphRequest$Callback r2 = r2.getCallback()     // Catch:{ all -> 0x0155 }
                boolean r2 = r2 instanceof com.facebook.GraphRequest.OnProgressCallback     // Catch:{ all -> 0x0155 }
                if (r2 == 0) goto L_0x011d
            L_0x0131:
                com.facebook.ProgressNoopOutputStream r14 = new com.facebook.ProgressNoopOutputStream     // Catch:{ all -> 0x0155 }
                android.os.Handler r2 = r13.getCallbackHandler()     // Catch:{ all -> 0x0155 }
                r14.<init>(r2)     // Catch:{ all -> 0x0155 }
                r4 = 0
                r3 = r13
                r5 = r9
                r6 = r11
                r7 = r14
                r8 = r10
                BsUTWEAMAI(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0155 }
                int r2 = r14.getMaxProgress()     // Catch:{ all -> 0x0155 }
                java.util.Map r6 = r14.getProgressMap()     // Catch:{ all -> 0x0155 }
                com.facebook.ProgressOutputStream r14 = new com.facebook.ProgressOutputStream     // Catch:{ all -> 0x0155 }
                long r7 = (long) r2     // Catch:{ all -> 0x0155 }
                r3 = r14
                r4 = r1
                r5 = r13
                r3.<init>(r4, r5, r6, r7)     // Catch:{ all -> 0x0155 }
                goto L_0x0158
            L_0x0155:
                r13 = move-exception
                goto L_0x016a
            L_0x0157:
                r14 = r1
            L_0x0158:
                r1 = r13
                r2 = r0
                r3 = r9
                r4 = r11
                r5 = r14
                r6 = r10
                BsUTWEAMAI(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0168 }
                r14.close()
                r0.log()
                return
            L_0x0168:
                r13 = move-exception
                r1 = r14
            L_0x016a:
                if (r1 == 0) goto L_0x016f
                r1.close()
            L_0x016f:
                throw r13
            L_0x0170:
                r0.log()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.Companion.serializeToUrlConnection$facebook_core_release(com.facebook.GraphRequestBatch, java.net.HttpURLConnection):void");
        }

        public final void setDefaultBatchApplicationId(@Nullable String str) {
            GraphRequest.defaultBatchApplicationId = str;
        }

        @NotNull
        public final HttpURLConnection toHttpConnection(@NotNull GraphRequest... graphRequestArr) {
            C8255OooO0o0.OooOOO0(graphRequestArr, "requests");
            return toHttpConnection((Collection<GraphRequest>) C8179OooO0oO.o000000(graphRequestArr));
        }

        public final void validateFieldsParamForGetRequests$facebook_core_release(@NotNull GraphRequestBatch graphRequestBatch) {
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            Iterator it2 = graphRequestBatch.iterator();
            while (it2.hasNext()) {
                GraphRequest graphRequest = (GraphRequest) it2.next();
                if (HttpMethod.GET == graphRequest.getHttpMethod() && Utility.isNullOrEmpty(graphRequest.getParameters().getString(GraphRequest.FIELDS_PARAM))) {
                    Logger.Companion companion = Logger.Companion;
                    LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
                    StringBuilder sb = new StringBuilder("GET requests for /");
                    String graphPath = graphRequest.getGraphPath();
                    if (graphPath == null) {
                        graphPath = "";
                    }
                    companion.log(loggingBehavior, 5, "Request", C2371HISPj7KHQ7.OooO0oO(sb, graphPath, " should contain an explicit \"fields\" parameter."));
                }
            }
        }

        @NotNull
        public final List<GraphResponse> executeBatchAndWait(@NotNull Collection<GraphRequest> collection) {
            C8255OooO0o0.OooOOO0(collection, "requests");
            return executeBatchAndWait(new GraphRequestBatch(collection));
        }

        @NotNull
        public final GraphRequestAsyncTask executeBatchAsync(@NotNull Collection<GraphRequest> collection) {
            C8255OooO0o0.OooOOO0(collection, "requests");
            return executeBatchAsync(new GraphRequestBatch(collection));
        }

        @NotNull
        public final List<GraphResponse> executeConnectionAndWait(@NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
            C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            List<GraphResponse> fromHttpConnection$facebook_core_release = GraphResponse.Companion.fromHttpConnection$facebook_core_release(httpURLConnection, graphRequestBatch);
            Utility.disconnectQuietly(httpURLConnection);
            int size = graphRequestBatch.size();
            if (size == fromHttpConnection$facebook_core_release.size()) {
                runCallbacks$facebook_core_release(graphRequestBatch, fromHttpConnection$facebook_core_release);
                AccessTokenManager.Companion.getInstance().extendAccessTokenIfNeeded();
                return fromHttpConnection$facebook_core_release;
            }
            throw new FacebookException(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(fromHttpConnection$facebook_core_release.size()), Integer.valueOf(size)}, 2)));
        }

        @NotNull
        public final GraphRequestAsyncTask executeConnectionAsync(@Nullable Handler handler, @NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
            C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            GraphRequestAsyncTask graphRequestAsyncTask = new GraphRequestAsyncTask(httpURLConnection, graphRequestBatch);
            graphRequestBatch.setCallbackHandler(handler);
            graphRequestAsyncTask.executeOnExecutor(FacebookSdk.getExecutor(), new Void[0]);
            return graphRequestAsyncTask;
        }

        @NotNull
        public final HttpURLConnection toHttpConnection(@NotNull Collection<GraphRequest> collection) {
            C8255OooO0o0.OooOOO0(collection, "requests");
            Validate.notEmpty(collection, "requests");
            return toHttpConnection(new GraphRequestBatch(collection));
        }

        @NotNull
        public final List<GraphResponse> executeBatchAndWait(@NotNull GraphRequestBatch graphRequestBatch) {
            Exception exc;
            HttpURLConnection httpURLConnection;
            List<GraphResponse> list;
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            Validate.notEmptyAndContainsNoNulls(graphRequestBatch, "requests");
            HttpURLConnection httpURLConnection2 = null;
            try {
                httpURLConnection = toHttpConnection(graphRequestBatch);
                exc = null;
            } catch (Exception e) {
                exc = e;
                httpURLConnection = null;
            } catch (Throwable th) {
                th = th;
                Utility.disconnectQuietly(httpURLConnection2);
                throw th;
            }
            if (httpURLConnection != null) {
                try {
                    list = executeConnectionAndWait(httpURLConnection, graphRequestBatch);
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    Utility.disconnectQuietly(httpURLConnection2);
                    throw th;
                }
            } else {
                List<GraphResponse> constructErrorResponses = GraphResponse.Companion.constructErrorResponses(graphRequestBatch.getRequests(), (HttpURLConnection) null, new FacebookException((Throwable) exc));
                runCallbacks$facebook_core_release(graphRequestBatch, constructErrorResponses);
                list = constructErrorResponses;
            }
            Utility.disconnectQuietly(httpURLConnection);
            return list;
        }

        @NotNull
        public final GraphRequestAsyncTask executeBatchAsync(@NotNull GraphRequestBatch graphRequestBatch) {
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            Validate.notEmptyAndContainsNoNulls(graphRequestBatch, "requests");
            GraphRequestAsyncTask graphRequestAsyncTask = new GraphRequestAsyncTask(graphRequestBatch);
            graphRequestAsyncTask.executeOnExecutor(FacebookSdk.getExecutor(), new Void[0]);
            return graphRequestAsyncTask;
        }

        @NotNull
        public final HttpURLConnection toHttpConnection(@NotNull GraphRequestBatch graphRequestBatch) {
            URL url;
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            validateFieldsParamForGetRequests$facebook_core_release(graphRequestBatch);
            try {
                if (graphRequestBatch.size() == 1) {
                    url = new URL(graphRequestBatch.get(0).getUrlForSingleRequest());
                } else {
                    url = new URL(ServerProtocol.getGraphUrlBase());
                }
                HttpURLConnection httpURLConnection = null;
                try {
                    httpURLConnection = HISPj7KHQ7(url);
                    serializeToUrlConnection$facebook_core_release(graphRequestBatch, httpURLConnection);
                    return httpURLConnection;
                } catch (IOException e) {
                    Utility.disconnectQuietly(httpURLConnection);
                    throw new FacebookException("could not construct request body", (Throwable) e);
                } catch (JSONException e2) {
                    Utility.disconnectQuietly(httpURLConnection);
                    throw new FacebookException("could not construct request body", (Throwable) e2);
                }
            } catch (MalformedURLException e3) {
                throw new FacebookException("could not construct URL for request", (Throwable) e3);
            }
        }

        @NotNull
        public final GraphRequest newUploadPhotoRequest(@Nullable AccessToken accessToken, @Nullable String str, @NotNull File file, @Nullable String str2, @Nullable Bundle bundle, @Nullable Callback callback) throws FileNotFoundException {
            C8255OooO0o0.OooOOO0(file, "file");
            ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
            Bundle bundle2 = new Bundle();
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            bundle2.putParcelable("picture", open);
            if (str2 != null && str2.length() > 0) {
                bundle2.putString("caption", str2);
            }
            if (str == null) {
                str = GraphRequest.MY_PHOTOS;
            }
            return new GraphRequest(accessToken, str, bundle2, HttpMethod.POST, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final GraphRequest newCustomAudienceThirdPartyIdRequest(@Nullable AccessToken accessToken, @NotNull Context context, @Nullable Callback callback) {
            C8255OooO0o0.OooOOO0(context, "context");
            return newCustomAudienceThirdPartyIdRequest(accessToken, context, (String) null, callback);
        }

        @NotNull
        public final GraphRequest newUploadPhotoRequest(@Nullable AccessToken accessToken, @Nullable String str, @NotNull Uri uri, @Nullable String str2, @Nullable Bundle bundle, @Nullable Callback callback) throws FileNotFoundException, FacebookException {
            Uri uri2 = uri;
            String str3 = str2;
            Bundle bundle2 = bundle;
            C8255OooO0o0.OooOOO0(uri, "photoUri");
            if (Utility.isFileUri(uri)) {
                return newUploadPhotoRequest(accessToken, str, new File(uri.getPath()), str2, bundle, callback);
            } else if (Utility.isContentUri(uri)) {
                Bundle bundle3 = new Bundle();
                if (bundle2 != null) {
                    bundle3.putAll(bundle2);
                }
                bundle3.putParcelable("picture", uri);
                if (str3 != null && str2.length() > 0) {
                    bundle3.putString("caption", str2);
                }
                return new GraphRequest(accessToken, str == null ? GraphRequest.MY_PHOTOS : str, bundle3, HttpMethod.POST, callback, (String) null, 32, (C8263OyIbF7L6XB) null);
            } else {
                throw new FacebookException("The photo Uri must be either a file:// or content:// Uri");
            }
        }
    }

    public interface GraphJSONArrayCallback {
        void onCompleted(@Nullable JSONArray jSONArray, @Nullable GraphResponse graphResponse);
    }

    public interface GraphJSONObjectCallback {
        void onCompleted(@Nullable JSONObject jSONObject, @Nullable GraphResponse graphResponse);
    }

    public interface OnProgressCallback extends Callback {
        void onProgress(long j, long j2);
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        C8255OooO0o0.OooOO0o(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt(11) + 30;
        for (int i = 0; i < nextInt; i++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "buffer.toString()");
        MIME_BOUNDARY = sb2;
    }

    public GraphRequest() {
        this((AccessToken) null, (String) null, (Bundle) null, (HttpMethod) null, (Callback) null, (String) null, 63, (C8263OyIbF7L6XB) null);
    }

    public static String DxDJysLV5r() {
        String applicationId = FacebookSdk.getApplicationId();
        String clientToken = FacebookSdk.getClientToken();
        if (applicationId.length() <= 0 || clientToken.length() <= 0) {
            Utility.logd(TAG, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return applicationId + '|' + clientToken;
    }

    public static final void access$serializeToBatch(GraphRequest graphRequest, JSONArray jSONArray, Map map) {
        graphRequest.getClass();
        JSONObject jSONObject = new JSONObject();
        String str = graphRequest.batchEntryName;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put(BATCH_ENTRY_OMIT_RESPONSE_ON_SUCCESS_PARAM, graphRequest.batchEntryOmitResultOnSuccess);
        }
        String str2 = graphRequest.batchEntryDependsOn;
        if (str2 != null) {
            jSONObject.put(BATCH_ENTRY_DEPENDS_ON_PARAM, str2);
        }
        String relativeUrlForBatchedRequest = graphRequest.getRelativeUrlForBatchedRequest();
        jSONObject.put(BATCH_RELATIVE_URL_PARAM, relativeUrlForBatchedRequest);
        jSONObject.put("method", graphRequest.httpMethod);
        AccessToken accessToken2 = graphRequest.accessToken;
        if (accessToken2 != null) {
            Logger.Companion.registerAccessToken(accessToken2.getToken());
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : graphRequest.parameters.keySet()) {
            Object obj = graphRequest.parameters.get(str3);
            if (Companion.getClass()) {
                String format = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                arrayList.add(format);
                map.put(format, new C3554OooO0Oo(graphRequest, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put(ATTACHED_FILES_PARAM, TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = graphRequest.graphObject;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Companion.access$processGraphObject(Companion, jSONObject2, relativeUrlForBatchedRequest, new GraphRequest$serializeToBatch$1(arrayList2));
            jSONObject.put("body", TextUtils.join(d9.i.c, arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    @NotNull
    public static final GraphResponse executeAndWait(@NotNull GraphRequest graphRequest) {
        return Companion.executeAndWait(graphRequest);
    }

    @NotNull
    public static final List<GraphResponse> executeBatchAndWait(@NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.executeBatchAndWait(graphRequestBatch);
    }

    @NotNull
    public static final GraphRequestAsyncTask executeBatchAsync(@NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.executeBatchAsync(graphRequestBatch);
    }

    @NotNull
    public static final List<GraphResponse> executeConnectionAndWait(@NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.executeConnectionAndWait(httpURLConnection, graphRequestBatch);
    }

    @NotNull
    public static final GraphRequestAsyncTask executeConnectionAsync(@Nullable Handler handler, @NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.executeConnectionAsync(handler, httpURLConnection, graphRequestBatch);
    }

    @Nullable
    public static final String getDefaultBatchApplicationId() {
        return Companion.getDefaultBatchApplicationId();
    }

    @NotNull
    public static final GraphRequest newCustomAudienceThirdPartyIdRequest(@Nullable AccessToken accessToken2, @NotNull Context context, @Nullable Callback callback2) {
        return Companion.newCustomAudienceThirdPartyIdRequest(accessToken2, context, callback2);
    }

    @NotNull
    public static final GraphRequest newDeleteObjectRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Callback callback2) {
        return Companion.newDeleteObjectRequest(accessToken2, str, callback2);
    }

    @NotNull
    public static final GraphRequest newGraphPathRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Callback callback2) {
        return Companion.newGraphPathRequest(accessToken2, str, callback2);
    }

    @NotNull
    public static final GraphRequest newMeRequest(@Nullable AccessToken accessToken2, @Nullable GraphJSONObjectCallback graphJSONObjectCallback) {
        return Companion.newMeRequest(accessToken2, graphJSONObjectCallback);
    }

    @NotNull
    public static final GraphRequest newMyFriendsRequest(@Nullable AccessToken accessToken2, @Nullable GraphJSONArrayCallback graphJSONArrayCallback) {
        return Companion.newMyFriendsRequest(accessToken2, graphJSONArrayCallback);
    }

    @NotNull
    public static final GraphRequest newPlacesSearchRequest(@Nullable AccessToken accessToken2, @Nullable Location location, int i, int i2, @Nullable String str, @Nullable GraphJSONArrayCallback graphJSONArrayCallback) {
        return Companion.newPlacesSearchRequest(accessToken2, location, i, i2, str, graphJSONArrayCallback);
    }

    @NotNull
    public static final GraphRequest newPostRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable Callback callback2) {
        return Companion.newPostRequest(accessToken2, str, jSONObject, callback2);
    }

    @NotNull
    public static final GraphRequest newPostRequestWithBundle(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Bundle bundle, @Nullable Callback callback2) {
        return Companion.newPostRequestWithBundle(accessToken2, str, bundle, callback2);
    }

    @NotNull
    public static final GraphRequest newUploadPhotoRequest(@Nullable AccessToken accessToken2, @Nullable String str, @NotNull Bitmap bitmap, @Nullable String str2, @Nullable Bundle bundle, @Nullable Callback callback2) {
        return Companion.newUploadPhotoRequest(accessToken2, str, bitmap, str2, bundle, callback2);
    }

    public static final void runCallbacks$facebook_core_release(@NotNull GraphRequestBatch graphRequestBatch, @NotNull List<GraphResponse> list) {
        Companion.runCallbacks$facebook_core_release(graphRequestBatch, list);
    }

    public static final void serializeToUrlConnection$facebook_core_release(@NotNull GraphRequestBatch graphRequestBatch, @NotNull HttpURLConnection httpURLConnection) throws IOException, JSONException {
        Companion.serializeToUrlConnection$facebook_core_release(graphRequestBatch, httpURLConnection);
    }

    public static final void setDefaultBatchApplicationId(@Nullable String str) {
        Companion.setDefaultBatchApplicationId(str);
    }

    @NotNull
    public static final HttpURLConnection toHttpConnection(@NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.toHttpConnection(graphRequestBatch);
    }

    public static final void validateFieldsParamForGetRequests$facebook_core_release(@NotNull GraphRequestBatch graphRequestBatch) {
        Companion.validateFieldsParamForGetRequests$facebook_core_release(graphRequestBatch);
    }

    public final String BsUTWEAMAI(String str) {
        boolean z = true;
        if (C8255OooO0o0.OooO0o(FacebookSdk.getGraphDomain(), FacebookSdk.INSTAGRAM_COM)) {
            z = true ^ R7N8DF4OVS();
        }
        if (!z) {
            str = ServerProtocol.getFacebookGraphUrlBase();
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, versionPattern.matcher(this.graphPath).matches() ? this.graphPath : String.format("%s/%s", Arrays.copyOf(new Object[]{this.version, this.graphPath}, 2))}, 2));
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0083  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r6 = this;
            android.os.Bundle r0 = r6.parameters
            java.lang.String r1 = r6.eyd3OXAZgV()
            r2 = 0
            if (r1 == 0) goto L_0x0010
            java.lang.String r3 = "|"
            boolean r3 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r1, r3, r2)
            goto L_0x0011
        L_0x0010:
            r3 = r2
        L_0x0011:
            java.lang.String r4 = "access_token"
            if (r1 == 0) goto L_0x0026
            java.lang.String r5 = "IG"
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r1, r5, r2)
            if (r1 == 0) goto L_0x0026
            if (r3 != 0) goto L_0x0026
            boolean r1 = r6.R7N8DF4OVS()
            if (r1 == 0) goto L_0x0026
            goto L_0x003d
        L_0x0026:
            java.lang.String r1 = com.facebook.FacebookSdk.getGraphDomain()
            java.lang.String r2 = "instagram.com"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x0034
            goto L_0x0039
        L_0x0034:
            boolean r1 = r6.R7N8DF4OVS()
            r2 = r2 ^ r1
        L_0x0039:
            if (r2 != 0) goto L_0x0045
            if (r3 != 0) goto L_0x0045
        L_0x003d:
            java.lang.String r1 = DxDJysLV5r()
            r0.putString(r4, r1)
            goto L_0x004e
        L_0x0045:
            java.lang.String r1 = r6.eyd3OXAZgV()
            if (r1 == 0) goto L_0x004e
            r0.putString(r4, r1)
        L_0x004e:
            boolean r1 = r0.containsKey(r4)
            if (r1 != 0) goto L_0x0065
            java.lang.String r1 = com.facebook.FacebookSdk.getClientToken()
            boolean r1 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r1)
            if (r1 == 0) goto L_0x0065
            java.lang.String r1 = TAG
            java.lang.String r2 = "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change."
            android.util.Log.w(r1, r2)
        L_0x0065:
            java.lang.String r1 = "sdk"
            java.lang.String r2 = "android"
            r0.putString(r1, r2)
            java.lang.String r1 = "format"
            java.lang.String r2 = "json"
            r0.putString(r1, r2)
            com.facebook.LoggingBehavior r1 = com.facebook.LoggingBehavior.GRAPH_API_DEBUG_INFO
            boolean r1 = com.facebook.FacebookSdk.isLoggingBehaviorEnabled(r1)
            java.lang.String r2 = "debug"
            if (r1 == 0) goto L_0x0083
            java.lang.String r1 = "info"
            r0.putString(r2, r1)
            goto L_0x0090
        L_0x0083:
            com.facebook.LoggingBehavior r1 = com.facebook.LoggingBehavior.GRAPH_API_DEBUG_WARNING
            boolean r1 = com.facebook.FacebookSdk.isLoggingBehaviorEnabled(r1)
            if (r1 == 0) goto L_0x0090
            java.lang.String r1 = "warning"
            r0.putString(r2, r1)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.HISPj7KHQ7():void");
    }

    public final boolean R7N8DF4OVS() {
        if (this.graphPath == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(FacebookSdk.getApplicationId());
        sb.append("/?.*");
        return this.forceApplicationRequest || Pattern.matches(sb.toString(), this.graphPath) || Pattern.matches("^/?app/?.*", this.graphPath);
    }

    public final String Wja3o2vx62(String str, boolean z) {
        if (!z && this.httpMethod == HttpMethod.POST) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (String next : this.parameters.keySet()) {
            Object obj = this.parameters.get(next);
            if (obj == null) {
                obj = "";
            }
            Companion companion = Companion;
            if (Companion.access$isSupportedParameterType(companion, obj)) {
                buildUpon.appendQueryParameter(next, Companion.access$parameterToString(companion, obj).toString());
            } else if (this.httpMethod != HttpMethod.GET) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
            }
        }
        String builder = buildUpon.toString();
        C8255OooO0o0.OooOO0o(builder, "uriBuilder.toString()");
        return builder;
    }

    @NotNull
    public final GraphRequestAsyncTask executeAsync() {
        return Companion.executeBatchAsync(this);
    }

    public final String eyd3OXAZgV() {
        AccessToken accessToken2 = this.accessToken;
        if (accessToken2 != null) {
            if (!this.parameters.containsKey("access_token")) {
                String token = accessToken2.getToken();
                Logger.Companion.registerAccessToken(token);
                return token;
            }
        } else if (!this.parameters.containsKey("access_token")) {
            return DxDJysLV5r();
        }
        return this.parameters.getString("access_token");
    }

    @Nullable
    public final AccessToken getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getBatchEntryDependsOn() {
        return this.batchEntryDependsOn;
    }

    @Nullable
    public final String getBatchEntryName() {
        return this.batchEntryName;
    }

    public final boolean getBatchEntryOmitResultOnSuccess() {
        return this.batchEntryOmitResultOnSuccess;
    }

    @Nullable
    public final Callback getCallback() {
        return this.callback;
    }

    @Nullable
    public final JSONObject getGraphObject() {
        return this.graphObject;
    }

    @Nullable
    public final String getGraphPath() {
        return this.graphPath;
    }

    @Nullable
    public final HttpMethod getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    public final Bundle getParameters() {
        return this.parameters;
    }

    @NotNull
    public final String getRelativeUrlForBatchedRequest() {
        if (this.overriddenURL == null) {
            String BsUTWEAMAI = BsUTWEAMAI(ServerProtocol.getGraphUrlBase());
            HISPj7KHQ7();
            Uri parse = Uri.parse(Wja3o2vx62(BsUTWEAMAI, true));
            return String.format("%s?%s", Arrays.copyOf(new Object[]{parse.getPath(), parse.getQuery()}, 2));
        }
        throw new FacebookException("Can't override URL for a batch request");
    }

    @Nullable
    public final Object getTag() {
        return this.tag;
    }

    @NotNull
    public final String getUrlForSingleRequest() {
        String str = this.overriddenURL;
        if (str != null) {
            return str;
        }
        String str2 = this.graphPath;
        String BsUTWEAMAI = BsUTWEAMAI((this.httpMethod != HttpMethod.POST || str2 == null || !C8337OooOOo0.o00O0O(str2, VIDEOS_SUFFIX, false)) ? ServerProtocol.getGraphUrlBaseForSubdomain(FacebookSdk.getGraphDomain()) : ServerProtocol.getGraphVideoUrlBase());
        HISPj7KHQ7();
        return Wja3o2vx62(BsUTWEAMAI, false);
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public final void setAccessToken(@Nullable AccessToken accessToken2) {
        this.accessToken = accessToken2;
    }

    public final void setBatchEntryDependsOn(@Nullable String str) {
        this.batchEntryDependsOn = str;
    }

    public final void setBatchEntryName(@Nullable String str) {
        this.batchEntryName = str;
    }

    public final void setBatchEntryOmitResultOnSuccess(boolean z) {
        this.batchEntryOmitResultOnSuccess = z;
    }

    public final void setCallback(@Nullable Callback callback2) {
        if (FacebookSdk.isLoggingBehaviorEnabled(LoggingBehavior.GRAPH_API_DEBUG_INFO) || FacebookSdk.isLoggingBehaviorEnabled(LoggingBehavior.GRAPH_API_DEBUG_WARNING)) {
            this.callback = new eyd3OXAZgV(callback2, 1);
        } else {
            this.callback = callback2;
        }
    }

    public final void setForceApplicationRequest(boolean z) {
        this.forceApplicationRequest = z;
    }

    public final void setGraphObject(@Nullable JSONObject jSONObject) {
        this.graphObject = jSONObject;
    }

    public final void setGraphPath(@Nullable String str) {
        this.graphPath = str;
    }

    public final void setHttpMethod(@Nullable HttpMethod httpMethod2) {
        if (this.overriddenURL == null || httpMethod2 == HttpMethod.GET) {
            if (httpMethod2 == null) {
                httpMethod2 = HttpMethod.GET;
            }
            this.httpMethod = httpMethod2;
            return;
        }
        throw new FacebookException("Can't change HTTP method on request with overridden URL.");
    }

    public final void setParameters(@NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "<set-?>");
        this.parameters = bundle;
    }

    public final void setTag(@Nullable Object obj) {
        this.tag = obj;
    }

    public final void setVersion(@Nullable String str) {
        this.version = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.accessToken;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.graphPath);
        sb.append(", graphObject: ");
        sb.append(this.graphObject);
        sb.append(", httpMethod: ");
        sb.append(this.httpMethod);
        sb.append(", parameters: ");
        sb.append(this.parameters);
        sb.append("}");
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return sb2;
    }

    public GraphRequest(@Nullable AccessToken accessToken2) {
        this(accessToken2, (String) null, (Bundle) null, (HttpMethod) null, (Callback) null, (String) null, 62, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public static final List<GraphResponse> executeBatchAndWait(@NotNull Collection<GraphRequest> collection) {
        return Companion.executeBatchAndWait(collection);
    }

    @NotNull
    public static final GraphRequestAsyncTask executeBatchAsync(@NotNull Collection<GraphRequest> collection) {
        return Companion.executeBatchAsync(collection);
    }

    @NotNull
    public static final List<GraphResponse> executeConnectionAndWait(@NotNull HttpURLConnection httpURLConnection, @NotNull Collection<GraphRequest> collection) {
        return Companion.executeConnectionAndWait(httpURLConnection, collection);
    }

    @NotNull
    public static final GraphRequestAsyncTask executeConnectionAsync(@NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.executeConnectionAsync(httpURLConnection, graphRequestBatch);
    }

    @NotNull
    public static final GraphRequest newCustomAudienceThirdPartyIdRequest(@Nullable AccessToken accessToken2, @NotNull Context context, @Nullable String str, @Nullable Callback callback2) {
        return Companion.newCustomAudienceThirdPartyIdRequest(accessToken2, context, str, callback2);
    }

    @NotNull
    public static final GraphRequest newUploadPhotoRequest(@Nullable AccessToken accessToken2, @Nullable String str, @NotNull Uri uri, @Nullable String str2, @Nullable Bundle bundle, @Nullable Callback callback2) throws FileNotFoundException, FacebookException {
        return Companion.newUploadPhotoRequest(accessToken2, str, uri, str2, bundle, callback2);
    }

    @NotNull
    public static final HttpURLConnection toHttpConnection(@NotNull Collection<GraphRequest> collection) {
        return Companion.toHttpConnection(collection);
    }

    @NotNull
    public final GraphResponse executeAndWait() {
        return Companion.executeAndWait(this);
    }

    public static final class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<ParcelableResourceWithMimeType<?>> CREATOR = new Object();
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @Nullable
        private final String mimeType;
        @Nullable
        private final RESOURCE resource;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }
        }

        public ParcelableResourceWithMimeType(RESOURCE resource2, @Nullable String str) {
            this.mimeType = str;
            this.resource = resource2;
        }

        public int describeContents() {
            return 1;
        }

        @Nullable
        public final String getMimeType() {
            return this.mimeType;
        }

        @Nullable
        public final RESOURCE getResource() {
            return this.resource;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i) {
            C8255OooO0o0.OooOOO0(parcel, "out");
            parcel.writeString(this.mimeType);
            parcel.writeParcelable(this.resource, i);
        }

        public ParcelableResourceWithMimeType(Parcel parcel, C8263OyIbF7L6XB oyIbF7L6XB) {
            this.mimeType = parcel.readString();
            this.resource = parcel.readParcelable(FacebookSdk.getApplicationContext().getClassLoader());
        }
    }

    public GraphRequest(@Nullable AccessToken accessToken2, @Nullable String str) {
        this(accessToken2, str, (Bundle) null, (HttpMethod) null, (Callback) null, (String) null, 60, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public static final List<GraphResponse> executeBatchAndWait(@NotNull GraphRequest... graphRequestArr) {
        return Companion.executeBatchAndWait(graphRequestArr);
    }

    @NotNull
    public static final GraphRequestAsyncTask executeBatchAsync(@NotNull GraphRequest... graphRequestArr) {
        return Companion.executeBatchAsync(graphRequestArr);
    }

    @NotNull
    public static final GraphRequest newUploadPhotoRequest(@Nullable AccessToken accessToken2, @Nullable String str, @NotNull File file, @Nullable String str2, @Nullable Bundle bundle, @Nullable Callback callback2) throws FileNotFoundException {
        return Companion.newUploadPhotoRequest(accessToken2, str, file, str2, bundle, callback2);
    }

    @NotNull
    public static final HttpURLConnection toHttpConnection(@NotNull GraphRequest... graphRequestArr) {
        return Companion.toHttpConnection(graphRequestArr);
    }

    public GraphRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Bundle bundle) {
        this(accessToken2, str, bundle, (HttpMethod) null, (Callback) null, (String) null, 56, (C8263OyIbF7L6XB) null);
    }

    public GraphRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Bundle bundle, @Nullable HttpMethod httpMethod2) {
        this(accessToken2, str, bundle, httpMethod2, (Callback) null, (String) null, 48, (C8263OyIbF7L6XB) null);
    }

    public GraphRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Bundle bundle, @Nullable HttpMethod httpMethod2, @Nullable Callback callback2) {
        this(accessToken2, str, bundle, httpMethod2, callback2, (String) null, 32, (C8263OyIbF7L6XB) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ GraphRequest(com.facebook.AccessToken r6, java.lang.String r7, android.os.Bundle r8, com.facebook.HttpMethod r9, com.facebook.GraphRequest.Callback r10, java.lang.String r11, int r12, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphRequest.<init>(com.facebook.AccessToken, java.lang.String, android.os.Bundle, com.facebook.HttpMethod, com.facebook.GraphRequest$Callback, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    public GraphRequest(@Nullable AccessToken accessToken2, @Nullable String str, @Nullable Bundle bundle, @Nullable HttpMethod httpMethod2, @Nullable Callback callback2, @Nullable String str2) {
        this.batchEntryOmitResultOnSuccess = true;
        this.accessToken = accessToken2;
        this.graphPath = str;
        this.version = str2;
        setCallback(callback2);
        setHttpMethod(httpMethod2);
        if (bundle != null) {
            this.parameters = new Bundle(bundle);
        } else {
            this.parameters = new Bundle();
        }
        if (this.version == null) {
            this.version = FacebookSdk.getGraphApiVersion();
        }
    }

    public GraphRequest(@Nullable AccessToken accessToken2, @NotNull URL url) {
        C8255OooO0o0.OooOOO0(url, "overriddenURL");
        this.batchEntryOmitResultOnSuccess = true;
        this.accessToken = accessToken2;
        this.overriddenURL = url.toString();
        setHttpMethod(HttpMethod.GET);
        this.parameters = new Bundle();
    }
}
