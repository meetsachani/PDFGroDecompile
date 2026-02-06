package oOOO0O0O.oOOOOoo;

/* renamed from: oOOO0O0O.oOOOOoo.Oooo0o0  reason: case insensitive filesystem */
public final class C9358Oooo0o0 {
    private C9354Oooo00o identityManager;
    private C9351Oooo0 identityStorage;
    private C9375OooooOo legacyIdentityStorage;
    private C9375OooooOo legacyPushStorage;
    private C9364OoooO0O pushDeviceIdStorage;

    public C9358Oooo0o0(C9375OooooOo oooooOo, C9375OooooOo oooooOo2, C9351Oooo0 oooo0, C9354Oooo00o oooo00o, C9364OoooO0O ooooO0O) {
        this.legacyIdentityStorage = oooooOo;
        this.legacyPushStorage = oooooOo2;
        this.identityStorage = oooo0;
        this.identityManager = oooo00o;
        this.pushDeviceIdStorage = ooooO0O;
    }

    /* JADX WARNING: type inference failed for: r6v10, types: [oOOO0O0O.oOOOOoo.SJowARcXwM, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bb A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0161 A[SYNTHETIC, Splitter:B:68:0x0161] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0192  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r11 = this;
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            java.lang.String r1 = "zendesk-identity-type"
            java.lang.String r0 = r0.eyd3OXAZgV(r1)
            zendesk.core.AuthenticationType r0 = zendesk.core.AuthenticationType.getAuthType(r0)
            java.lang.String r2 = "zendesk-identity"
            r3 = 0
            java.lang.String r4 = "LegacyIdentityStorage"
            r5 = 0
            if (r0 != 0) goto L_0x0017
        L_0x0014:
            r6 = r5
            goto L_0x00b9
        L_0x0017:
            int[] r6 = oOOO0O0O.oOOOOoo.C9356Oooo0OO.HISPj7KHQ7
            int r0 = r0.ordinal()
            r0 = r6[r0]
            r6 = 1
            if (r0 == r6) goto L_0x0060
            r6 = 2
            if (r0 == r6) goto L_0x0026
            goto L_0x0014
        L_0x0026:
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            java.lang.String r0 = r0.eyd3OXAZgV(r2)
            boolean r6 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.eyd3OXAZgV(r0)
            if (r6 == 0) goto L_0x0033
            goto L_0x0014
        L_0x0033:
            com.google.gson.JsonParser r6 = new com.google.gson.JsonParser     // Catch:{ JsonSyntaxException -> 0x0057 }
            r6.<init>()     // Catch:{ JsonSyntaxException -> 0x0057 }
            com.google.gson.JsonElement r0 = r6.parse((java.lang.String) r0)     // Catch:{ JsonSyntaxException -> 0x0057 }
            if (r0 != 0) goto L_0x003f
            goto L_0x0014
        L_0x003f:
            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch:{ JsonSyntaxException -> 0x0057 }
            if (r0 == 0) goto L_0x0014
            java.lang.String r6 = "token"
            com.google.gson.JsonElement r0 = r0.get(r6)     // Catch:{ JsonSyntaxException -> 0x0057 }
            if (r0 == 0) goto L_0x0014
            oOOO0O0O.oOOOOoo.Oooo0O0 r6 = new oOOO0O0O.oOOOOoo.Oooo0O0     // Catch:{ JsonSyntaxException -> 0x0057 }
            java.lang.String r0 = r0.getAsString()     // Catch:{ JsonSyntaxException -> 0x0057 }
            r6.<init>(r0)     // Catch:{ JsonSyntaxException -> 0x0057 }
            goto L_0x00b9
        L_0x0057:
            r0 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = "Unable to read legacy JwtIdentity."
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.SJowARcXwM(r4, r7, r0, r6)
            goto L_0x0014
        L_0x0060:
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            java.lang.String r0 = r0.eyd3OXAZgV(r2)
            boolean r6 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.eyd3OXAZgV(r0)
            if (r6 == 0) goto L_0x006d
            goto L_0x0014
        L_0x006d:
            com.google.gson.JsonParser r6 = new com.google.gson.JsonParser     // Catch:{ JsonSyntaxException -> 0x0098 }
            r6.<init>()     // Catch:{ JsonSyntaxException -> 0x0098 }
            com.google.gson.JsonElement r0 = r6.parse((java.lang.String) r0)     // Catch:{ JsonSyntaxException -> 0x0098 }
            if (r0 == 0) goto L_0x0014
            boolean r6 = r0.isJsonObject()     // Catch:{ JsonSyntaxException -> 0x0098 }
            if (r6 != 0) goto L_0x007f
            goto L_0x0014
        L_0x007f:
            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch:{ JsonSyntaxException -> 0x0098 }
            oOOO0O0O.oOOOOoo.SJowARcXwM r6 = new oOOO0O0O.oOOOOoo.SJowARcXwM     // Catch:{ JsonSyntaxException -> 0x0098 }
            r6.<init>()     // Catch:{ JsonSyntaxException -> 0x0098 }
            java.lang.String r7 = "email"
            com.google.gson.JsonElement r7 = r0.get(r7)     // Catch:{ JsonSyntaxException -> 0x0098 }
            if (r7 == 0) goto L_0x009a
            java.lang.String r7 = r7.getAsString()     // Catch:{ JsonSyntaxException -> 0x0098 }
            r6.eyd3OXAZgV(r7)     // Catch:{ JsonSyntaxException -> 0x0098 }
            goto L_0x009a
        L_0x0098:
            r0 = move-exception
            goto L_0x00b0
        L_0x009a:
            java.lang.String r7 = "name"
            com.google.gson.JsonElement r0 = r0.get(r7)     // Catch:{ JsonSyntaxException -> 0x0098 }
            if (r0 == 0) goto L_0x00a9
            java.lang.String r0 = r0.getAsString()     // Catch:{ JsonSyntaxException -> 0x0098 }
            r6.DxDJysLV5r(r0)     // Catch:{ JsonSyntaxException -> 0x0098 }
        L_0x00a9:
            oOOO0O0O.oOOOOoo.OyIbF7L6XB r0 = new oOOO0O0O.oOOOOoo.OyIbF7L6XB     // Catch:{ JsonSyntaxException -> 0x0098 }
            r0.<init>(r6)     // Catch:{ JsonSyntaxException -> 0x0098 }
            r6 = r0
            goto L_0x00b9
        L_0x00b0:
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = "Unable to read legacy AnonymousIdentity."
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.SJowARcXwM(r4, r7, r0, r6)
            goto L_0x0014
        L_0x00b9:
            if (r6 != 0) goto L_0x00bc
            return
        L_0x00bc:
            oOOO0O0O.oOOOOoo.Oooo0 r0 = r11.identityStorage
            oOOO0O0O.oOOOOoo.o00000oO r0 = (oOOO0O0O.oOOOOoo.C9389o00000oO) r0
            r0.SJowARcXwM(r6)
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            long r6 = r0.BsUTWEAMAI()
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x00da
            oOOO0O0O.oOOOOoo.Oooo0 r0 = r11.identityStorage
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            oOOO0O0O.oOOOOoo.o00000oO r0 = (oOOO0O0O.oOOOOoo.C9389o00000oO) r0
            r0.OooO00o(r6)
        L_0x00da:
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            java.lang.String r6 = "stored_token"
            java.lang.String r0 = r0.eyd3OXAZgV(r6)
            boolean r7 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.eyd3OXAZgV(r0)
            java.lang.String r8 = "user_id"
            if (r7 == 0) goto L_0x00ec
        L_0x00ea:
            r9 = r5
            goto L_0x0127
        L_0x00ec:
            com.google.gson.JsonParser r7 = new com.google.gson.JsonParser     // Catch:{ JsonSyntaxException -> 0x011e }
            r7.<init>()     // Catch:{ JsonSyntaxException -> 0x011e }
            com.google.gson.JsonElement r0 = r7.parse((java.lang.String) r0)     // Catch:{ JsonSyntaxException -> 0x011e }
            if (r0 == 0) goto L_0x00ea
            boolean r7 = r0.isJsonObject()     // Catch:{ JsonSyntaxException -> 0x011e }
            if (r7 != 0) goto L_0x00fe
            goto L_0x00ea
        L_0x00fe:
            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch:{ JsonSyntaxException -> 0x011e }
            java.lang.String r7 = "access_token"
            com.google.gson.JsonElement r7 = r0.get(r7)     // Catch:{ JsonSyntaxException -> 0x011e }
            com.google.gson.JsonElement r0 = r0.get(r8)     // Catch:{ JsonSyntaxException -> 0x011e }
            if (r7 == 0) goto L_0x00ea
            if (r0 == 0) goto L_0x00ea
            oOOO0O0O.oOOOOoo.BsUTWEAMAI r9 = new oOOO0O0O.oOOOOoo.BsUTWEAMAI     // Catch:{ JsonSyntaxException -> 0x011e }
            java.lang.String r7 = r7.getAsString()     // Catch:{ JsonSyntaxException -> 0x011e }
            java.lang.String r0 = r0.getAsString()     // Catch:{ JsonSyntaxException -> 0x011e }
            r9.<init>(r7, r0)     // Catch:{ JsonSyntaxException -> 0x011e }
            goto L_0x0127
        L_0x011e:
            r0 = move-exception
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.String r9 = "Unable to read legacy AccessToken."
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.SJowARcXwM(r4, r9, r0, r7)
            goto L_0x00ea
        L_0x0127:
            if (r9 == 0) goto L_0x0130
            oOOO0O0O.oOOOOoo.Oooo00o r0 = r11.identityManager
            oOOO0O0O.oOOOOoo.o00000o0 r0 = (oOOO0O0O.oOOOOoo.C9388o00000o0) r0
            r0.cWbN6pumKk(r9)
        L_0x0130:
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            java.lang.String r0 = r0.eyd3OXAZgV(r1)
            zendesk.core.AuthenticationType r0 = zendesk.core.AuthenticationType.getAuthType(r0)
            zendesk.core.AuthenticationType r7 = zendesk.core.AuthenticationType.ANONYMOUS
            java.lang.String r9 = "uuid"
            if (r0 != r7) goto L_0x0153
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            java.lang.String r0 = r0.eyd3OXAZgV(r9)
            boolean r7 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r0)
            if (r7 == 0) goto L_0x0153
            oOOO0O0O.oOOOOoo.Oooo0 r7 = r11.identityStorage
            oOOO0O0O.oOOOOoo.o00000oO r7 = (oOOO0O0O.oOOOOoo.C9389o00000oO) r7
            r7.OyIbF7L6XB(r0)
        L_0x0153:
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyPushStorage
            java.lang.String r7 = "pushRegResponseIdentifier"
            java.lang.String r0 = r0.eyd3OXAZgV(r7)
            boolean r10 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r0)
            if (r10 == 0) goto L_0x018c
            com.google.gson.JsonParser r10 = new com.google.gson.JsonParser     // Catch:{ JsonSyntaxException -> 0x0184 }
            r10.<init>()     // Catch:{ JsonSyntaxException -> 0x0184 }
            com.google.gson.JsonElement r0 = r10.parse((java.lang.String) r0)     // Catch:{ JsonSyntaxException -> 0x0184 }
            if (r0 == 0) goto L_0x018c
            boolean r10 = r0.isJsonObject()     // Catch:{ JsonSyntaxException -> 0x0184 }
            if (r10 != 0) goto L_0x0173
            goto L_0x018c
        L_0x0173:
            com.google.gson.JsonObject r0 = r0.getAsJsonObject()     // Catch:{ JsonSyntaxException -> 0x0184 }
            java.lang.String r10 = "identifier"
            com.google.gson.JsonElement r0 = r0.get(r10)     // Catch:{ JsonSyntaxException -> 0x0184 }
            if (r0 == 0) goto L_0x018c
            java.lang.String r5 = r0.getAsString()     // Catch:{ JsonSyntaxException -> 0x0184 }
            goto L_0x018c
        L_0x0184:
            r0 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r10 = "Unable to read legacy push device ID."
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.SJowARcXwM(r4, r10, r0, r3)
        L_0x018c:
            boolean r0 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r5)
            if (r0 == 0) goto L_0x0199
            oOOO0O0O.oOOOOoo.OoooO0O r0 = r11.pushDeviceIdStorage
            oOOO0O0O.oOOOOoo.o000OO00 r0 = (oOOO0O0O.oOOOOoo.o000OO00) r0
            r0.eyd3OXAZgV(r5)
        L_0x0199:
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            r0.remove(r1)
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            r0.remove(r2)
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            r0.remove(r6)
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            r0.remove(r9)
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyIdentityStorage
            r0.remove(r8)
            oOOO0O0O.oOOOOoo.OooooOo r0 = r11.legacyPushStorage
            r0.remove(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOoo.C9358Oooo0o0.HISPj7KHQ7():void");
    }
}
