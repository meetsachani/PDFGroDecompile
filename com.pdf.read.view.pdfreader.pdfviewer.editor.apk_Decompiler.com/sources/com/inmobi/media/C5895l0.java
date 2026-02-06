package com.inmobi.media;

import android.graphics.Bitmap;
import com.inmobi.adquality.models.AdQualityControl;
import java.io.ByteArrayOutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.l0  reason: case insensitive filesystem */
public final class C5895l0 implements X9 {
    public final /* synthetic */ C5925n0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ T1 f4524b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ La d;

    public C5895l0(C5925n0 n0Var, T1 t1, boolean z, La la) {
        this.a = n0Var;
        this.f4524b = t1;
        this.c = z;
        this.d = la;
    }

    public final void a(Object obj) {
        String beacon;
        Bitmap bitmap = (Bitmap) obj;
        C5925n0 n0Var = this.a;
        T1 t1 = this.f4524b;
        boolean z = this.c;
        La la = this.d;
        n0Var.getClass();
        C8255OooO0o0.OooOOO0(t1, "process");
        n0Var.a("Screen shot result received - isReporting - " + z);
        n0Var.f.remove(t1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (!(bitmap == null || la == null)) {
            la.a.b("window.mraidview.broadcastEvent('ScreenshotSuccess')");
        }
        if (!z) {
            AdQualityControl adQualityControl = n0Var.g;
            if (!(adQualityControl == null || (beacon = adQualityControl.getBeacon()) == null)) {
                n0Var.a("saving to file - beacon - ".concat(beacon));
                C8255OooO0o0.OooOO0(byteArray);
                n0Var.a(beacon, byteArray, false);
            }
        } else {
            String str = n0Var.j;
            C8255OooO0o0.OooOO0(byteArray);
            n0Var.a(str, byteArray, true);
        }
        n0Var.l.set(false);
    }

    public final void onError(Exception exc) {
        C5925n0 n0Var = this.a;
        T1 t1 = this.f4524b;
        n0Var.getClass();
        C8255OooO0o0.OooOOO0(t1, "process");
        n0Var.a(exc, "error in running process - ".concat(t1.getClass().getSimpleName()));
        n0Var.f.remove(t1);
        n0Var.a(true);
    }
}
