package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

public final class OooO0o {
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0068 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006e A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(java.lang.String r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j$a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j$a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.d = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.j$a
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f6624b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r4) goto L_0x002e
            java.lang.Object r8 = r0.a
            java.io.Closeable r8 = (java.io.Closeable) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x002c }
            goto L_0x0064
        L_0x002c:
            r9 = move-exception
            goto L_0x007d
        L_0x002e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.io.StringReader r9 = new java.io.StringReader     // Catch:{ Exception -> 0x0083 }
            r9.<init>(r8)     // Catch:{ Exception -> 0x0083 }
            org.xmlpull.v1.XmlPullParser r8 = android.util.Xml.newPullParser()     // Catch:{ all -> 0x0079 }
            java.lang.String r2 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r5 = 0
            r8.setFeature(r2, r5)     // Catch:{ all -> 0x0079 }
            r8.setInput(r9)     // Catch:{ all -> 0x0079 }
            r0.a = r9     // Catch:{ all -> 0x0079 }
            r0.d = r4     // Catch:{ all -> 0x0079 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7     // Catch:{ all -> 0x0079 }
            kotlinx.coroutines.eyd3OXAZgV r2 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ all -> 0x0079 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$s0 r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$s0     // Catch:{ all -> 0x0079 }
            r4.<init>(r8, r3)     // Catch:{ all -> 0x0079 }
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r4, r0)     // Catch:{ all -> 0x0079 }
            if (r8 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x0064:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOoo r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6949OooOOoo) r9     // Catch:{ all -> 0x002c }
            if (r9 == 0) goto L_0x006e
            com.moloco.sdk.internal.OooOO0o r0 = new com.moloco.sdk.internal.OooOO0o     // Catch:{ all -> 0x002c }
            r0.<init>(r9)     // Catch:{ all -> 0x002c }
            goto L_0x0075
        L_0x006e:
            com.moloco.sdk.internal.OooOO0O r0 = new com.moloco.sdk.internal.OooOO0O     // Catch:{ all -> 0x002c }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_NO_XML_TAG_ERROR     // Catch:{ all -> 0x002c }
            r0.<init>(r9)     // Catch:{ all -> 0x002c }
        L_0x0075:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r3)     // Catch:{ Exception -> 0x0083 }
            goto L_0x008a
        L_0x0079:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x007d:
            throw r9     // Catch:{ all -> 0x007e }
        L_0x007e:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r9)     // Catch:{ Exception -> 0x0083 }
            throw r0     // Catch:{ Exception -> 0x0083 }
        L_0x0083:
            com.moloco.sdk.internal.OooOO0O r0 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k.VAST_AD_LOAD_XML_PARSE_ERROR
            r0.<init>(r8)
        L_0x008a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0o.HISPj7KHQ7(java.lang.String, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
