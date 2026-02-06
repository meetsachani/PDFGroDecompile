package com.facebook;

import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class GraphResponse {
    @NotNull
    private static final String BODY_KEY = "body";
    @NotNull
    private static final String CODE_KEY = "code";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String NON_JSON_RESPONSE_PROPERTY = "FACEBOOK_NON_JSON_RESULT";
    @NotNull
    private static final String RESPONSE_LOG_TAG = "Response";
    @NotNull
    public static final String SUCCESS_KEY = "success";
    /* access modifiers changed from: private */
    @Nullable
    public static final String TAG = GraphResponse.class.getCanonicalName();
    @Nullable
    private final HttpURLConnection connection;
    @Nullable
    private final FacebookRequestError error;
    @Nullable
    private final JSONObject graphObject;
    @Nullable
    private final JSONArray graphObjectArray;
    @Nullable
    private final JSONArray jsonArray;
    @Nullable
    private final JSONObject jsonObject;
    @Nullable
    private final String rawResponse;
    @NotNull
    private final GraphRequest request;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static GraphResponse HISPj7KHQ7(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object obj, Object obj2) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                FacebookRequestError checkResponseAndCreateError = FacebookRequestError.Companion.checkResponseAndCreateError(jSONObject, obj2, httpURLConnection);
                if (checkResponseAndCreateError != null) {
                    Log.e(GraphResponse.TAG, checkResponseAndCreateError.toString());
                    if (checkResponseAndCreateError.getErrorCode() == 190 && Utility.isCurrentAccessToken(graphRequest.getAccessToken())) {
                        if (checkResponseAndCreateError.getSubErrorCode() != 493) {
                            AccessToken.Companion.setCurrentAccessToken((AccessToken) null);
                        } else {
                            AccessToken.Companion companion = AccessToken.Companion;
                            AccessToken currentAccessToken = companion.getCurrentAccessToken();
                            if (currentAccessToken != null && !currentAccessToken.isExpired()) {
                                companion.expireCurrentAccessToken();
                            }
                        }
                    }
                    return new GraphResponse(graphRequest, httpURLConnection, checkResponseAndCreateError);
                }
                Object stringPropertyAsJSON = Utility.getStringPropertyAsJSON(jSONObject, "body", GraphResponse.NON_JSON_RESPONSE_PROPERTY);
                if (stringPropertyAsJSON instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) stringPropertyAsJSON;
                    return new GraphResponse(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                } else if (stringPropertyAsJSON instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) stringPropertyAsJSON;
                    return new GraphResponse(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                } else {
                    obj = JSONObject.NULL;
                    C8255OooO0o0.OooOO0o(obj, "NULL");
                }
            }
            if (obj == JSONObject.NULL) {
                return new GraphResponse(graphRequest, httpURLConnection, obj.toString(), (JSONObject) null);
            }
            throw new FacebookException("Got unexpected object type in response, class: ".concat(obj.getClass().getSimpleName()));
        }

        @NotNull
        public final List<GraphResponse> constructErrorResponses(@NotNull List<GraphRequest> list, @Nullable HttpURLConnection httpURLConnection, @Nullable FacebookException facebookException) {
            C8255OooO0o0.OooOOO0(list, "requests");
            Iterable<GraphRequest> iterable = list;
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (GraphRequest graphResponse : iterable) {
                arrayList.add(new GraphResponse(graphResponse, httpURLConnection, new FacebookRequestError(httpURLConnection, (Exception) facebookException)));
            }
            return arrayList;
        }

        @NotNull
        public final List<GraphResponse> createResponsesFromStream$facebook_core_release(@Nullable InputStream inputStream, @Nullable HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) throws FacebookException, JSONException, IOException {
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            String readStreamToString = Utility.readStreamToString(inputStream);
            Logger.Companion.log(LoggingBehavior.INCLUDE_RAW_RESPONSES, GraphResponse.RESPONSE_LOG_TAG, "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(readStreamToString.length()), readStreamToString);
            return createResponsesFromString$facebook_core_release(readStreamToString, httpURLConnection, graphRequestBatch);
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0070  */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<com.facebook.GraphResponse> createResponsesFromString$facebook_core_release(@org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.Nullable java.net.HttpURLConnection r11, @org.jetbrains.annotations.NotNull com.facebook.GraphRequestBatch r12) throws com.facebook.FacebookException, org.json.JSONException, java.io.IOException {
            /*
                r9 = this;
                java.lang.String r0 = "responseString"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
                java.lang.String r0 = "requests"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
                org.json.JSONTokener r0 = new org.json.JSONTokener
                r0.<init>(r10)
                java.lang.Object r0 = r0.nextValue()
                java.lang.String r1 = "resultObject"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
                int r1 = r12.size()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r1)
                r3 = 1
                r4 = 0
                if (r1 != r3) goto L_0x006b
                java.lang.Object r3 = r12.get(r4)
                com.facebook.GraphRequest r3 = (com.facebook.GraphRequest) r3
                org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                r5.<init>()     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                java.lang.String r6 = "body"
                r5.put(r6, r0)     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                if (r11 == 0) goto L_0x0040
                int r6 = r11.getResponseCode()     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                goto L_0x0042
            L_0x003c:
                r5 = move-exception
                goto L_0x0050
            L_0x003e:
                r5 = move-exception
                goto L_0x005e
            L_0x0040:
                r6 = 200(0xc8, float:2.8E-43)
            L_0x0042:
                java.lang.String r7 = "code"
                r5.put(r7, r6)     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                org.json.JSONArray r6 = new org.json.JSONArray     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                r6.<init>()     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                r6.put(r5)     // Catch:{ JSONException -> 0x003e, IOException -> 0x003c }
                goto L_0x006c
            L_0x0050:
                com.facebook.GraphResponse r6 = new com.facebook.GraphResponse
                com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
                r7.<init>((java.net.HttpURLConnection) r11, (java.lang.Exception) r5)
                r6.<init>(r3, r11, r7)
                r2.add(r6)
                goto L_0x006b
            L_0x005e:
                com.facebook.GraphResponse r6 = new com.facebook.GraphResponse
                com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
                r7.<init>((java.net.HttpURLConnection) r11, (java.lang.Exception) r5)
                r6.<init>(r3, r11, r7)
                r2.add(r6)
            L_0x006b:
                r6 = r0
            L_0x006c:
                boolean r3 = r6 instanceof org.json.JSONArray
                if (r3 == 0) goto L_0x00d7
                r3 = r6
                org.json.JSONArray r3 = (org.json.JSONArray) r3
                int r5 = r3.length()
                if (r5 != r1) goto L_0x00d7
                int r1 = r3.length()
            L_0x007d:
                if (r4 >= r1) goto L_0x00bb
                java.lang.Object r3 = r12.get(r4)
                com.facebook.GraphRequest r3 = (com.facebook.GraphRequest) r3
                r5 = r6
                org.json.JSONArray r5 = (org.json.JSONArray) r5     // Catch:{ JSONException -> 0x009b, FacebookException -> 0x0099 }
                java.lang.Object r5 = r5.get(r4)     // Catch:{ JSONException -> 0x009b, FacebookException -> 0x0099 }
                java.lang.String r7 = "obj"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r7)     // Catch:{ JSONException -> 0x009b, FacebookException -> 0x0099 }
                com.facebook.GraphResponse r5 = HISPj7KHQ7(r3, r11, r5, r0)     // Catch:{ JSONException -> 0x009b, FacebookException -> 0x0099 }
                r2.add(r5)     // Catch:{ JSONException -> 0x009b, FacebookException -> 0x0099 }
                goto L_0x00b8
            L_0x0099:
                r5 = move-exception
                goto L_0x009d
            L_0x009b:
                r5 = move-exception
                goto L_0x00ab
            L_0x009d:
                com.facebook.GraphResponse r7 = new com.facebook.GraphResponse
                com.facebook.FacebookRequestError r8 = new com.facebook.FacebookRequestError
                r8.<init>((java.net.HttpURLConnection) r11, (java.lang.Exception) r5)
                r7.<init>(r3, r11, r8)
                r2.add(r7)
                goto L_0x00b8
            L_0x00ab:
                com.facebook.GraphResponse r7 = new com.facebook.GraphResponse
                com.facebook.FacebookRequestError r8 = new com.facebook.FacebookRequestError
                r8.<init>((java.net.HttpURLConnection) r11, (java.lang.Exception) r5)
                r7.<init>(r3, r11, r8)
                r2.add(r7)
            L_0x00b8:
                int r4 = r4 + 1
                goto L_0x007d
            L_0x00bb:
                com.facebook.internal.Logger$Companion r11 = com.facebook.internal.Logger.Companion
                com.facebook.LoggingBehavior r0 = com.facebook.LoggingBehavior.REQUESTS
                java.lang.String r12 = r12.getId()
                int r10 = r10.length()
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
                java.lang.Object[] r10 = new java.lang.Object[]{r12, r10, r2}
                java.lang.String r12 = "Response"
                java.lang.String r1 = "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n"
                r11.log((com.facebook.LoggingBehavior) r0, (java.lang.String) r12, (java.lang.String) r1, (java.lang.Object[]) r10)
                return r2
            L_0x00d7:
                com.facebook.FacebookException r10 = new com.facebook.FacebookException
                java.lang.String r11 = "Unexpected number of results"
                r10.<init>((java.lang.String) r11)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.GraphResponse.Companion.createResponsesFromString$facebook_core_release(java.lang.String, java.net.HttpURLConnection, com.facebook.GraphRequestBatch):java.util.List");
        }

        @NotNull
        public final List<GraphResponse> fromHttpConnection$facebook_core_release(@NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
            List<GraphResponse> list;
            C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
            C8255OooO0o0.OooOOO0(graphRequestBatch, "requests");
            InputStream inputStream = null;
            try {
                if (FacebookSdk.isFullyInitialized()) {
                    inputStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                    list = createResponsesFromStream$facebook_core_release(inputStream, httpURLConnection, graphRequestBatch);
                    Utility.closeQuietly(inputStream);
                    return list;
                }
                Log.e(GraphResponse.TAG, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
            } catch (FacebookException e) {
                Logger.Companion.log(LoggingBehavior.REQUESTS, GraphResponse.RESPONSE_LOG_TAG, "Response <Error>: %s", e);
                list = constructErrorResponses(graphRequestBatch, httpURLConnection, e);
            } catch (Exception e2) {
                Logger.Companion.log(LoggingBehavior.REQUESTS, GraphResponse.RESPONSE_LOG_TAG, "Response <Error>: %s", e2);
                list = constructErrorResponses(graphRequestBatch, httpURLConnection, new FacebookException((Throwable) e2));
            } catch (Throwable th) {
                Utility.closeQuietly((Closeable) null);
                throw th;
            }
        }
    }

    public enum PagingDirection {
        NEXT,
        PREVIOUS
    }

    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @Nullable String str, @Nullable JSONObject jSONObject, @Nullable JSONArray jSONArray, @Nullable FacebookRequestError facebookRequestError) {
        C8255OooO0o0.OooOOO0(graphRequest, "request");
        this.request = graphRequest;
        this.connection = httpURLConnection;
        this.rawResponse = str;
        this.graphObject = jSONObject;
        this.graphObjectArray = jSONArray;
        this.error = facebookRequestError;
        this.jsonObject = jSONObject;
        this.jsonArray = jSONArray;
    }

    @NotNull
    public static final List<GraphResponse> constructErrorResponses(@NotNull List<GraphRequest> list, @Nullable HttpURLConnection httpURLConnection, @Nullable FacebookException facebookException) {
        return Companion.constructErrorResponses(list, httpURLConnection, facebookException);
    }

    @NotNull
    public static final List<GraphResponse> createResponsesFromStream$facebook_core_release(@Nullable InputStream inputStream, @Nullable HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) throws FacebookException, JSONException, IOException {
        return Companion.createResponsesFromStream$facebook_core_release(inputStream, httpURLConnection, graphRequestBatch);
    }

    @NotNull
    public static final List<GraphResponse> createResponsesFromString$facebook_core_release(@NotNull String str, @Nullable HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) throws FacebookException, JSONException, IOException {
        return Companion.createResponsesFromString$facebook_core_release(str, httpURLConnection, graphRequestBatch);
    }

    @NotNull
    public static final List<GraphResponse> fromHttpConnection$facebook_core_release(@NotNull HttpURLConnection httpURLConnection, @NotNull GraphRequestBatch graphRequestBatch) {
        return Companion.fromHttpConnection$facebook_core_release(httpURLConnection, graphRequestBatch);
    }

    @Nullable
    public final HttpURLConnection getConnection() {
        return this.connection;
    }

    @Nullable
    public final FacebookRequestError getError() {
        return this.error;
    }

    @Nullable
    public final JSONArray getJSONArray() {
        return this.graphObjectArray;
    }

    @Nullable
    public final JSONObject getJSONObject() {
        return this.graphObject;
    }

    @Nullable
    public final JSONArray getJsonArray() {
        return this.jsonArray;
    }

    @Nullable
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @Nullable
    public final String getRawResponse() {
        return this.rawResponse;
    }

    @NotNull
    public final GraphRequest getRequest() {
        return this.request;
    }

    @Nullable
    public final GraphRequest getRequestForPagedResults(@NotNull PagingDirection pagingDirection) {
        JSONObject optJSONObject;
        C8255OooO0o0.OooOOO0(pagingDirection, "direction");
        JSONObject jSONObject = this.graphObject;
        String optString = (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("paging")) == null) ? null : pagingDirection == PagingDirection.NEXT ? optJSONObject.optString("next") : optJSONObject.optString("previous");
        if (Utility.isNullOrEmpty(optString)) {
            return null;
        }
        if (optString != null && optString.equals(this.request.getUrlForSingleRequest())) {
            return null;
        }
        try {
            return new GraphRequest(this.request.getAccessToken(), new URL(optString));
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    @NotNull
    public String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.connection;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("{Response:  responseCode: ", str, ", graphObject: ");
        OooOOO0.append(this.graphObject);
        OooOOO0.append(", error: ");
        OooOOO0.append(this.error);
        OooOOO0.append("}");
        String sb = OooOOO0.toString();
        C8255OooO0o0.OooOO0o(sb, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return sb;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @NotNull String str, @Nullable JSONObject jSONObject) {
        this(graphRequest, httpURLConnection, str, jSONObject, (JSONArray) null, (FacebookRequestError) null);
        C8255OooO0o0.OooOOO0(graphRequest, "request");
        C8255OooO0o0.OooOOO0(str, "rawResponse");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @NotNull String str, @NotNull JSONArray jSONArray) {
        this(graphRequest, httpURLConnection, str, (JSONObject) null, jSONArray, (FacebookRequestError) null);
        C8255OooO0o0.OooOOO0(graphRequest, "request");
        C8255OooO0o0.OooOOO0(str, "rawResponse");
        C8255OooO0o0.OooOOO0(jSONArray, "graphObjects");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public GraphResponse(@NotNull GraphRequest graphRequest, @Nullable HttpURLConnection httpURLConnection, @NotNull FacebookRequestError facebookRequestError) {
        this(graphRequest, httpURLConnection, (String) null, (JSONObject) null, (JSONArray) null, facebookRequestError);
        C8255OooO0o0.OooOOO0(graphRequest, "request");
        C8255OooO0o0.OooOOO0(facebookRequestError, "error");
    }
}
