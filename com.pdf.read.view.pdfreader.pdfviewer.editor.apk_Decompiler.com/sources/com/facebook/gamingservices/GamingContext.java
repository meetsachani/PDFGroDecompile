package com.facebook.gamingservices;

import com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GamingContext {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int DEFAULT_TIMEOUT = 5;
    /* access modifiers changed from: private */
    @Nullable
    public static GamingContext currentContext;
    @NotNull
    private final String contextID;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
            r0 = r0.getJSONObject();
         */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.facebook.gamingservices.GamingContext getCurrentGamingContext() {
            /*
                r4 = this;
                boolean r0 = com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler.isRunningInCloud()
                if (r0 == 0) goto L_0x002b
                android.content.Context r0 = com.facebook.FacebookSdk.getApplicationContext()
                com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum r1 = com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum.CONTEXT_GET_ID
                r2 = 5
                r3 = 0
                com.facebook.GraphResponse r0 = com.facebook.gamingservices.cloudgaming.DaemonRequest.executeAndWait(r0, r3, r1, r2)
                if (r0 == 0) goto L_0x0021
                org.json.JSONObject r0 = r0.getJSONObject()
                if (r0 == 0) goto L_0x0021
                java.lang.String r1 = "id"
                java.lang.String r0 = r0.getString(r1)
                goto L_0x0022
            L_0x0021:
                r0 = r3
            L_0x0022:
                if (r0 != 0) goto L_0x0025
                return r3
            L_0x0025:
                com.facebook.gamingservices.GamingContext r1 = new com.facebook.gamingservices.GamingContext
                r1.<init>(r0)
                return r1
            L_0x002b:
                com.facebook.gamingservices.GamingContext r0 = com.facebook.gamingservices.GamingContext.currentContext
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.gamingservices.GamingContext.Companion.getCurrentGamingContext():com.facebook.gamingservices.GamingContext");
        }

        public final void setCurrentGamingContext(@NotNull GamingContext gamingContext) {
            C8255OooO0o0.OooOOO0(gamingContext, "ctx");
            if (!CloudGameLoginHandler.isRunningInCloud()) {
                GamingContext.currentContext = gamingContext;
            }
        }
    }

    public GamingContext(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "contextID");
        this.contextID = str;
    }

    public static /* synthetic */ GamingContext copy$default(GamingContext gamingContext, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gamingContext.contextID;
        }
        return gamingContext.copy(str);
    }

    @Nullable
    public static final GamingContext getCurrentGamingContext() {
        return Companion.getCurrentGamingContext();
    }

    public static final void setCurrentGamingContext(@NotNull GamingContext gamingContext) {
        Companion.setCurrentGamingContext(gamingContext);
    }

    @NotNull
    public final String component1() {
        return this.contextID;
    }

    @NotNull
    public final GamingContext copy(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "contextID");
        return new GamingContext(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GamingContext) && C8255OooO0o0.OooO0o(this.contextID, ((GamingContext) obj).contextID);
    }

    @NotNull
    public final String getContextID() {
        return this.contextID;
    }

    public int hashCode() {
        return this.contextID.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("GamingContext(contextID="), this.contextID, ')');
    }
}
