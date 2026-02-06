package com.google.firebase.sessions;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class InstallationId {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "InstallationId";
    @NotNull
    private final String authToken;
    @NotNull
    private final String fid;

    public static final class Companion {
        private Companion() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0046  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0087 A[Catch:{ Exception -> 0x0032 }, RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object create(@org.jetbrains.annotations.NotNull com.google.firebase.installations.FirebaseInstallationsApi r9, @org.jetbrains.annotations.NotNull oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super com.google.firebase.sessions.InstallationId> r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.google.firebase.sessions.InstallationId$Companion$create$1
                if (r0 == 0) goto L_0x0013
                r0 = r10
                com.google.firebase.sessions.InstallationId$Companion$create$1 r0 = (com.google.firebase.sessions.InstallationId$Companion$create$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.google.firebase.sessions.InstallationId$Companion$create$1 r0 = new com.google.firebase.sessions.InstallationId$Companion$create$1
                r0.<init>(r8, r10)
            L_0x0018:
                java.lang.Object r10 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                java.lang.String r3 = ""
                java.lang.String r4 = "InstallationId"
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L_0x0046
                if (r2 == r6) goto L_0x003c
                if (r2 != r5) goto L_0x0034
                java.lang.Object r9 = r0.L$0
                java.lang.String r9 = (java.lang.String) r9
                kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ Exception -> 0x0032 }
                goto L_0x0088
            L_0x0032:
                r10 = move-exception
                goto L_0x0091
            L_0x0034:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x003c:
                java.lang.Object r9 = r0.L$0
                com.google.firebase.installations.FirebaseInstallationsApi r9 = (com.google.firebase.installations.FirebaseInstallationsApi) r9
                kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ Exception -> 0x0044 }
                goto L_0x005e
            L_0x0044:
                r10 = move-exception
                goto L_0x006d
            L_0x0046:
                kotlin.Wja3o2vx62.Wja3o2vx62(r10)
                r10 = 0
                com.google.android.gms.tasks.Task r10 = r9.getToken(r10)     // Catch:{ Exception -> 0x0044 }
                java.lang.String r2 = "firebaseInstallations.getToken(false)"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r2)     // Catch:{ Exception -> 0x0044 }
                r0.L$0 = r9     // Catch:{ Exception -> 0x0044 }
                r0.label = r6     // Catch:{ Exception -> 0x0044 }
                java.lang.Object r10 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OyIbF7L6XB(r10, r0)     // Catch:{ Exception -> 0x0044 }
                if (r10 != r1) goto L_0x005e
                return r1
            L_0x005e:
                com.google.firebase.installations.InstallationTokenResult r10 = (com.google.firebase.installations.InstallationTokenResult) r10     // Catch:{ Exception -> 0x0044 }
                java.lang.String r10 = r10.getToken()     // Catch:{ Exception -> 0x0044 }
                java.lang.String r2 = "{\n          firebaseInst…).await().token\n        }"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r2)     // Catch:{ Exception -> 0x0044 }
                r7 = r10
                r10 = r9
                r9 = r7
                goto L_0x0074
            L_0x006d:
                java.lang.String r2 = "Error getting authentication token."
                android.util.Log.w(r4, r2, r10)
                r10 = r9
                r9 = r3
            L_0x0074:
                com.google.android.gms.tasks.Task r10 = r10.getId()     // Catch:{ Exception -> 0x0032 }
                java.lang.String r2 = "firebaseInstallations.id"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r2)     // Catch:{ Exception -> 0x0032 }
                r0.L$0 = r9     // Catch:{ Exception -> 0x0032 }
                r0.label = r5     // Catch:{ Exception -> 0x0032 }
                java.lang.Object r10 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OyIbF7L6XB(r10, r0)     // Catch:{ Exception -> 0x0032 }
                if (r10 != r1) goto L_0x0088
                return r1
            L_0x0088:
                java.lang.String r0 = "{\n          firebaseInst…ions.id.await()\n        }"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r0)     // Catch:{ Exception -> 0x0032 }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x0032 }
                r3 = r10
                goto L_0x0096
            L_0x0091:
                java.lang.String r0 = "Error getting Firebase installation id ."
                android.util.Log.w(r4, r0, r10)
            L_0x0096:
                com.google.firebase.sessions.InstallationId r10 = new com.google.firebase.sessions.InstallationId
                r0 = 0
                r10.<init>(r3, r9, r0)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.InstallationId.Companion.create(com.google.firebase.installations.FirebaseInstallationsApi, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ InstallationId(String str, String str2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2);
    }

    @NotNull
    public final String getAuthToken() {
        return this.authToken;
    }

    @NotNull
    public final String getFid() {
        return this.fid;
    }

    private InstallationId(String str, String str2) {
        this.fid = str;
        this.authToken = str2;
    }
}
