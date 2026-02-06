package oOOO0O0O.o0OOo0o;

import com.google.android.exoplayer2.drm.HISPj7KHQ7;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.util.concurrent.R7N8DF4OVS;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.inappmessaging.internal.ForegroundNotifier;
import com.google.firebase.installations.FirebaseInstallations;
import com.grow.pdfpro.ui.OpeningDocumentActivity;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.media.C1;
import com.inmobi.media.E1;
import com.inmobi.media.F;
import com.inmobi.media.I;
import java.io.Closeable;
import java.io.File;
import oOOO0O0O.o0OOoo0O.C4473BsUTWEAMAI;
import oOOO0O0O.o0Oo0OOo.C4603OooOOOo;
import oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS;
import oOOO0O0O.o0Oo0oOo.C4714OooO0o;
import oOOO0O0O.o0Ooo0.C5297BsUTWEAMAI;
import oOOO0O0O.o0Ooo000.C5319BsUTWEAMAI;
import oOOO0O0O.o0oOoOoo.C5642OyIbF7L6XB;
import oOOO0O0O.o0oOoOoo.C5647eyd3OXAZgV;
import oOOO0O0O.o0oOoo0.C6416BsUTWEAMAI;
import oOOO0O0O.o0oOoo0.C6417DxDJysLV5r;
import oOOO0O0O.o0oOoo0.C6418HISPj7KHQ7;
import oOOO0O0O.o0oOoo0.C6419R7N8DF4OVS;
import oOOO0O0O.o0oOoo0.C6421cWbN6pumKk;
import oOOO0O0O.o0oOoo0.SJowARcXwM;
import oOOO0O0O.o0oo00oO.OooO0O0;
import oOOO0O0O.o0ooOOoo.C5659cWbN6pumKk;

/* renamed from: oOOO0O0O.o0OOo0o.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C4299cWbN6pumKk implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4299cWbN6pumKk(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C4297SJowARcXwM.Wja3o2vx62((C4297SJowARcXwM) this.o0000OO);
                return;
            case 1:
                ((HISPj7KHQ7) this.o0000OO).BsUTWEAMAI((C4277OooO0o) null);
                return;
            case 2:
                C4473BsUTWEAMAI.HISPj7KHQ7((C4473BsUTWEAMAI) this.o0000OO);
                return;
            case 3:
                ((C4620R7N8DF4OVS) this.o0000OO).OooO0O0(false);
                return;
            case 4:
                ((C4603OooOOOo) this.o0000OO).Oooo();
                return;
            case 5:
                C4714OooO0o.HISPj7KHQ7((C4714OooO0o) this.o0000OO);
                return;
            case 6:
                ((CarouselLayoutManager) this.o0000OO).OooOO0();
                return;
            case 7:
                ((C5659cWbN6pumKk) this.o0000OO).Wja3o2vx62(true);
                return;
            case 8:
                ((C5297BsUTWEAMAI) this.o0000OO).OooO0oO();
                return;
            case 9:
                C5319BsUTWEAMAI.HISPj7KHQ7((C5319BsUTWEAMAI) this.o0000OO);
                return;
            case 10:
                R7N8DF4OVS.HISPj7KHQ7((Closeable) this.o0000OO);
                return;
            case 11:
                ((UserMetadata) this.o0000OO).serializeUserDataIfNeeded();
                return;
            case 12:
                ((ForegroundNotifier) this.o0000OO).lambda$onActivityPaused$0();
                return;
            case 13:
                ((FirebaseInstallations) this.o0000OO).lambda$getId$1();
                return;
            case 14:
                File file = (File) this.o0000OO;
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                    File parentFile = file.getParentFile();
                    if (parentFile != null && parentFile.exists() && parentFile.listFiles() != null && parentFile.listFiles().length == 0) {
                        parentFile.delete();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 15:
                try {
                    ((OooO0O0) this.o0000OO).show();
                    return;
                } catch (IllegalStateException e2) {
                    e2.printStackTrace();
                    return;
                }
            case 16:
                ((C5647eyd3OXAZgV) this.o0000OO).OooOO0o(true);
                return;
            case 17:
                C5642OyIbF7L6XB.OooOO0O((C5642OyIbF7L6XB) this.o0000OO);
                return;
            case 18:
                ((TextInputLayout) this.o0000OO).o0000OO0.requestLayout();
                return;
            case 19:
                C6418HISPj7KHQ7.Wja3o2vx62((C6418HISPj7KHQ7) this.o0000OO);
                return;
            case 20:
                C6417DxDJysLV5r.HISPj7KHQ7((C6417DxDJysLV5r) this.o0000OO);
                return;
            case 21:
                C6416BsUTWEAMAI.HISPj7KHQ7((C6416BsUTWEAMAI) this.o0000OO);
                return;
            case 22:
                C6419R7N8DF4OVS.Wja3o2vx62((C6419R7N8DF4OVS) this.o0000OO);
                return;
            case 23:
                C6421cWbN6pumKk.Wja3o2vx62((C6421cWbN6pumKk) this.o0000OO);
                return;
            case 24:
                SJowARcXwM.HISPj7KHQ7((SJowARcXwM) this.o0000OO);
                return;
            case 25:
                OpeningDocumentActivity.OooO0Oo((OpeningDocumentActivity) this.o0000OO);
                return;
            case 26:
                InMobiAudio.a((InMobiAudio) this.o0000OO);
                return;
            case 27:
                C1.a((C1) this.o0000OO);
                return;
            case 28:
                E1.a((E1) this.o0000OO);
                return;
            default:
                F.a((I) this.o0000OO);
                return;
        }
    }
}
