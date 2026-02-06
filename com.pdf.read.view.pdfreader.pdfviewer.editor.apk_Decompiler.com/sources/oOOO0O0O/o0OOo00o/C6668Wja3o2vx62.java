package oOOO0O0O.o0ooO00O;

import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.NativeAdListener;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6671HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6675OooO0Oo;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.o0ooO0O.C6687DxDJysLV5r;
import oOOO0O0O.o0ooO0OO.C6735Oooo0oo;
import oOOO0O0O.o0ooO0OO.o0000;
import oOOO0O0O.o0ooo0.C6820eyd3OXAZgV;
import oOOO0O0O.o0ooo0o.C6829DxDJysLV5r;
import oOOO0O0O.oO0000oO.BsUTWEAMAI;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOoo.C7322HISPj7KHQ7;
import oOOO0O0O.oO00OOoo.C7323OooO00o;
import oOOO0O0O.oO00ooO0.C7544HISPj7KHQ7;
import oOOO0O0O.oOo0000O.C9722o00O0Ooo;
import oOOO0O0O.oOo0000O.o00O0O0O;
import oOOO0O0O.oOo0000O.oo000o;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o0ooO00O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6668Wja3o2vx62 implements C6667HISPj7KHQ7, C6687DxDJysLV5r, C6820eyd3OXAZgV, C6829DxDJysLV5r, FullScreenLoadListener, NativeAdListener, BsUTWEAMAI, C7322HISPj7KHQ7, OooO0OO, C7544HISPj7KHQ7, o00O0O0O, C9722o00O0Ooo, C9871cWbN6pumKk {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6668Wja3o2vx62(int i) {
        this.o0000OO0 = i;
    }

    private final void OooO() {
    }

    private final void OooO0O0() {
    }

    private final void OooO0Oo() {
    }

    private final void OooO0o0() {
    }

    private final void OooO0oO() {
    }

    private final void OooO0oo() {
    }

    private final void OooOO0() {
    }

    private final void OooOO0O() {
    }

    private final void OooOO0o() {
    }

    private final void OooOOO() {
    }

    private final void OooOOO0() {
    }

    private final void OooOOOO() {
    }

    private final void OooOOOo() {
    }

    private final void OooOOo() {
    }

    private final void OooOOo0() {
    }

    private final void OooOOoo() {
    }

    private final void OooOo() {
    }

    private final void OooOo0() {
    }

    private final void OooOo00() {
    }

    private final void OooOo0O() {
    }

    private final void OooOo0o() {
    }

    private final void OooOoO(boolean z) {
    }

    private final void OooOoO0(boolean z) {
    }

    private final void OyIbF7L6XB() {
    }

    private final void R7N8DF4OVS() {
    }

    private final void SJowARcXwM() {
    }

    private final void cWbN6pumKk() {
    }

    public C6735Oooo0oo BsUTWEAMAI(String str) {
        String OooO0o = C0810OooO0o.OooO0o("com/itextpdf/text/pdf/fonts/cmaps/", str);
        InputStream o00oO0O = C6676OooO0o.o00oO0O((ClassLoader) null, OooO0o);
        if (o00oO0O != null) {
            try {
                byte[] bArr = new byte[8192];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int read = o00oO0O.read(bArr);
                    if (read < 1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.close();
                return new C6735Oooo0oo(new o0000((C6675OooO0Oo) new C6671HISPj7KHQ7(byteArrayOutputStream.toByteArray())));
            } finally {
                try {
                    o00oO0O.close();
                } catch (IOException unused) {
                }
            }
        } else {
            throw new IOException(C6665HISPj7KHQ7.Wja3o2vx62("the.cmap.1.was.not.found", OooO0o));
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 DxDJysLV5r() {
        /*
            r1 = this;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.eventHandler
            if (r0 != 0) goto L_0x001c
            monitor-enter(r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.eventHandler     // Catch:{ all -> 0x0016 }
            if (r0 != 0) goto L_0x0018
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7 r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7     // Catch:{ all -> 0x0016 }
            r0.<init>()     // Catch:{ all -> 0x0016 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.eventHandler = r0     // Catch:{ all -> 0x0016 }
            goto L_0x0018
        L_0x0016:
            r0 = move-exception
            goto L_0x001a
        L_0x0018:
            monitor-exit(r1)
            goto L_0x001c
        L_0x001a:
            monitor-exit(r1)
            throw r0
        L_0x001c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO00O.C6668Wja3o2vx62.DxDJysLV5r():com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7");
    }

    public boolean HISPj7KHQ7(String str) {
        return false;
    }

    public void OooO00o() {
        int i = this.o0000OO0;
    }

    public void OooO0OO() {
        int i = this.o0000OO0;
    }

    public void OooO0o(boolean z) {
        int i = this.o0000OO0;
    }

    public Object Wja3o2vx62() {
        return Executors.newCachedThreadPool(oo000o.R7N8DF4OVS("grpc-okhttp-%d"));
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 25:
                return Boolean.valueOf(Arrays.asList(((Constructor) obj).getParameterTypes()).contains(String.class));
            default:
                return obj;
        }
    }

    public void eyd3OXAZgV(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    public void onAdClick() {
    }

    public void onAdClosed() {
    }

    public void onAdDisable() {
        int i = this.o0000OO0;
    }

    public void onAdException() {
        int i = this.o0000OO0;
    }

    public void onAdFailToLoad() {
        int i = this.o0000OO0;
    }

    public void onAdFree() {
        int i = this.o0000OO0;
    }

    public void onAdImpression(Boolean bool) {
    }

    public void onAdLoad() {
        int i = this.o0000OO0;
    }

    public void onAdNoIDFound() {
        int i = this.o0000OO0;
    }

    public void onAdNoInternet() {
        int i = this.o0000OO0;
    }

    public void onAdOpened() {
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 16:
                return "Adobe XMP Core 5.1.0-jc003";
            default:
                return super.toString();
        }
    }

    /* renamed from: apply  reason: collision with other method in class */
    public C7323OooO00o m4317apply(Object obj) {
        return (C7323OooO00o) obj;
    }
}
