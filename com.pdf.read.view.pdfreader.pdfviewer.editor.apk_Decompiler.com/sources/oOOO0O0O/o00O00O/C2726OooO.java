package oOOO0O0O.o00o00o;

import oOOO0O0O.o00o00o0.C2755OooO0O0;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* renamed from: oOOO0O0O.o00o00o.OooO  reason: case insensitive filesystem */
public final class C2726OooO implements WebMessageListenerBoundaryInterface {
    private C2755OooO0O0 mWebMessageListener;

    public C2726OooO(C2755OooO0O0 oooO0O0) {
        this.mWebMessageListener = oooO0O0;
    }

    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onPostMessage(android.webkit.WebView r9, java.lang.reflect.InvocationHandler r10, android.net.Uri r11, boolean r12, java.lang.reflect.InvocationHandler r13) {
        /*
            r8 = this;
            java.lang.Class<org.chromium.support_lib_boundary.WebMessageBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessageBoundaryInterface.class
            java.lang.Object r10 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0o0(r0, r10)
            org.chromium.support_lib_boundary.WebMessageBoundaryInterface r10 = (org.chromium.support_lib_boundary.WebMessageBoundaryInterface) r10
            java.lang.reflect.InvocationHandler[] r0 = r10.getPorts()
            int r1 = r0.length
            oOOO0O0O.o00o00o0.BsUTWEAMAI[] r1 = new oOOO0O0O.o00o00o0.C2751BsUTWEAMAI[r1]
            r2 = 0
        L_0x0010:
            int r3 = r0.length
            if (r2 >= r3) goto L_0x001f
            oOOO0O0O.o00o00o.OooOO0 r3 = new oOOO0O0O.o00o00o.OooOO0
            r4 = r0[r2]
            r3.<init>((java.lang.reflect.InvocationHandler) r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L_0x0010
        L_0x001f:
            oOOO0O0O.o00o00o.Wja3o2vx62 r0 = oOOO0O0O.o00o00o.C2738OooOOO.DxDJysLV5r
            boolean r0 = r0.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0054
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface.class
            java.lang.reflect.InvocationHandler r10 = r10.getMessagePayload()
            java.lang.Object r10 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0o0(r0, r10)
            org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface r10 = (org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface) r10
            int r0 = r10.getType()
            if (r0 == 0) goto L_0x004a
            r2 = 1
            if (r0 == r2) goto L_0x003f
            r10 = 0
            r4 = r10
            goto L_0x005e
        L_0x003f:
            oOOO0O0O.o00o00o0.eyd3OXAZgV r0 = new oOOO0O0O.o00o00o0.eyd3OXAZgV
            byte[] r10 = r10.getAsArrayBuffer()
            r0.<init>((byte[]) r10, (oOOO0O0O.o00o00o0.C2751BsUTWEAMAI[]) r1)
        L_0x0048:
            r4 = r0
            goto L_0x005e
        L_0x004a:
            oOOO0O0O.o00o00o0.eyd3OXAZgV r0 = new oOOO0O0O.o00o00o0.eyd3OXAZgV
            java.lang.String r10 = r10.getAsString()
            r0.<init>((java.lang.String) r10, (oOOO0O0O.o00o00o0.C2751BsUTWEAMAI[]) r1)
            goto L_0x0048
        L_0x0054:
            oOOO0O0O.o00o00o0.eyd3OXAZgV r0 = new oOOO0O0O.o00o00o0.eyd3OXAZgV
            java.lang.String r10 = r10.getData()
            r0.<init>((java.lang.String) r10, (oOOO0O0O.o00o00o0.C2751BsUTWEAMAI[]) r1)
            goto L_0x0048
        L_0x005e:
            if (r4 == 0) goto L_0x007d
            java.lang.Class<org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface> r10 = org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface.class
            java.lang.Object r10 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0o0(r10, r13)
            org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface r10 = (org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface) r10
            com.moloco.sdk.acm.db.R7N8DF4OVS r13 = new com.moloco.sdk.acm.db.R7N8DF4OVS
            r0 = 1
            r13.<init>(r10, r0)
            java.lang.Object r10 = r10.getOrCreatePeer(r13)
            r7 = r10
            oOOO0O0O.o00o00o.OooO0o0 r7 = (oOOO0O0O.o00o00o.C2732OooO0o0) r7
            oOOO0O0O.o00o00o0.OooO0O0 r2 = r8.mWebMessageListener
            r3 = r9
            r5 = r11
            r6 = r12
            r2.onPostMessage(r3, r4, r5, r6, r7)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o00o.C2726OooO.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }
}
