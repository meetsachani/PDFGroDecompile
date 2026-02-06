package com.facebook.gamingservices;

import com.facebook.GraphRequest;
import com.facebook.bolts.TaskCompletionSource;

public final /* synthetic */ class OooO implements GraphRequest.Callback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ TaskCompletionSource Wja3o2vx62;

    public /* synthetic */ OooO(TaskCompletionSource taskCompletionSource, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = taskCompletionSource;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r3v4, types: [java.lang.Exception] */
    /* JADX WARNING: type inference failed for: r3v6 */
    /* JADX WARNING: type inference failed for: r3v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCompleted(com.facebook.GraphResponse r5) {
        /*
            r4 = this;
            int r0 = r4.HISPj7KHQ7
            switch(r0) {
                case 0: goto L_0x006b;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = "$task"
            com.facebook.bolts.TaskCompletionSource r1 = r4.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "response"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            com.facebook.FacebookRequestError r0 = r5.getError()
            java.lang.String r2 = "Graph API Error"
            r3 = 0
            if (r0 == 0) goto L_0x003f
            com.facebook.FacebookRequestError r0 = r5.getError()
            if (r0 == 0) goto L_0x0025
            com.facebook.FacebookException r0 = r0.getException()
            goto L_0x0026
        L_0x0025:
            r0 = r3
        L_0x0026:
            if (r0 == 0) goto L_0x0036
            com.facebook.FacebookRequestError r5 = r5.getError()
            if (r5 == 0) goto L_0x0032
            com.facebook.FacebookException r3 = r5.getException()
        L_0x0032:
            r1.setError(r3)
            goto L_0x006a
        L_0x0036:
            com.facebook.gamingservices.GraphAPIException r5 = new com.facebook.gamingservices.GraphAPIException
            r5.<init>(r2)
            r1.setError(r5)
            goto L_0x006a
        L_0x003f:
            org.json.JSONObject r5 = r5.getJSONObject()
            if (r5 == 0) goto L_0x004b
            java.lang.String r0 = "success"
            java.lang.String r3 = r5.optString(r0)
        L_0x004b:
            if (r3 == 0) goto L_0x0062
            int r5 = r3.length()
            if (r5 != 0) goto L_0x0054
            goto L_0x0062
        L_0x0054:
            java.lang.String r5 = "true"
            boolean r5 = r3.equals(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r1.setResult(r5)
            goto L_0x006a
        L_0x0062:
            com.facebook.gamingservices.GraphAPIException r5 = new com.facebook.gamingservices.GraphAPIException
            r5.<init>(r2)
            r1.setError(r5)
        L_0x006a:
            return
        L_0x006b:
            java.lang.String r0 = "$task"
            com.facebook.bolts.TaskCompletionSource r1 = r4.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "response"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            com.facebook.FacebookRequestError r0 = r5.getError()
            if (r0 == 0) goto L_0x00a6
            com.facebook.FacebookRequestError r0 = r5.getError()
            r2 = 0
            if (r0 == 0) goto L_0x0089
            com.facebook.FacebookException r0 = r0.getException()
            goto L_0x008a
        L_0x0089:
            r0 = r2
        L_0x008a:
            if (r0 == 0) goto L_0x009b
            com.facebook.FacebookRequestError r5 = r5.getError()
            if (r5 == 0) goto L_0x0096
            com.facebook.FacebookException r2 = r5.getException()
        L_0x0096:
            r1.setError(r2)
            goto L_0x0116
        L_0x009b:
            com.facebook.gamingservices.GraphAPIException r5 = new com.facebook.gamingservices.GraphAPIException
            java.lang.String r0 = "Graph API Error"
            r5.<init>(r0)
            r1.setError(r5)
            goto L_0x0116
        L_0x00a6:
            org.json.JSONObject r5 = r5.getJSONObject()     // Catch:{ JSONException -> 0x00b7 }
            if (r5 != 0) goto L_0x00b9
            java.lang.String r5 = "Failed to get response"
            com.facebook.gamingservices.GraphAPIException r0 = new com.facebook.gamingservices.GraphAPIException     // Catch:{ JSONException -> 0x00b7 }
            r0.<init>(r5)     // Catch:{ JSONException -> 0x00b7 }
            r1.setError(r0)     // Catch:{ JSONException -> 0x00b7 }
            goto L_0x0116
        L_0x00b7:
            r5 = move-exception
            goto L_0x0113
        L_0x00b9:
            java.lang.String r0 = "data"
            org.json.JSONArray r5 = r5.getJSONArray(r0)     // Catch:{ JSONException -> 0x00b7 }
            int r0 = r5.length()     // Catch:{ JSONException -> 0x00b7 }
            r2 = 1
            if (r0 >= r2) goto L_0x00ec
            java.util.Locale r0 = java.util.Locale.ROOT     // Catch:{ JSONException -> 0x00b7 }
            java.lang.String r3 = "No tournament found"
            int r5 = r5.length()     // Catch:{ JSONException -> 0x00b7 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ JSONException -> 0x00b7 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ JSONException -> 0x00b7 }
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r2}     // Catch:{ JSONException -> 0x00b7 }
            r2 = 2
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r2)     // Catch:{ JSONException -> 0x00b7 }
            java.lang.String r5 = java.lang.String.format(r0, r3, r5)     // Catch:{ JSONException -> 0x00b7 }
            com.facebook.gamingservices.GraphAPIException r0 = new com.facebook.gamingservices.GraphAPIException     // Catch:{ JSONException -> 0x00b7 }
            r0.<init>(r5)     // Catch:{ JSONException -> 0x00b7 }
            r1.setError(r0)     // Catch:{ JSONException -> 0x00b7 }
            goto L_0x0116
        L_0x00ec:
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder     // Catch:{ JSONException -> 0x00b7 }
            r0.<init>()     // Catch:{ JSONException -> 0x00b7 }
            com.google.gson.Gson r0 = r0.create()     // Catch:{ JSONException -> 0x00b7 }
            java.lang.String r5 = r5.toString()     // Catch:{ JSONException -> 0x00b7 }
            java.lang.String r2 = "data.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r2)     // Catch:{ JSONException -> 0x00b7 }
            java.lang.Class<com.facebook.gamingservices.Tournament[]> r2 = com.facebook.gamingservices.Tournament[].class
            java.lang.Object r5 = r0.fromJson((java.lang.String) r5, r2)     // Catch:{ JSONException -> 0x00b7 }
            java.lang.String r0 = "gson.fromJson(dataString…<Tournament>::class.java)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r0)     // Catch:{ JSONException -> 0x00b7 }
            java.lang.Object[] r5 = (java.lang.Object[]) r5     // Catch:{ JSONException -> 0x00b7 }
            java.util.List r5 = oOOO0O0O.oO0oO0.C8179OooO0oO.o000000(r5)     // Catch:{ JSONException -> 0x00b7 }
            r1.setResult(r5)     // Catch:{ JSONException -> 0x00b7 }
            goto L_0x0116
        L_0x0113:
            r1.setError(r5)
        L_0x0116:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.gamingservices.OooO.onCompleted(com.facebook.GraphResponse):void");
    }
}
