package oOOO0O0O.o0OOoOo;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.common.collect.ImmutableList;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.google.firebase.inappmessaging.internal.InstallationIdResult;
import com.google.firebase.inappmessaging.internal.Logging;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOo0O.C4142OooO00o;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0OOoo0O.C4477OooO0o0;
import oOOO0O0O.o0OOoo0O.C4479OooO0oo;
import oOOO0O0O.o0OOoo0O.OooOOO;
import oOOO0O0O.o0OOooo0.C4498HISPj7KHQ7;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0.o000oOoO;
import oOOO0O0O.o0Oo0.o0OoOo0;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.cWbN6pumKk;
import oOOO0O0O.o0Oo0OoO.C4701Wja3o2vx62;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5576eyd3OXAZgV;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7945OooO00o;

/* renamed from: oOOO0O0O.o0OOoOo.OooOo0  reason: case insensitive filesystem */
public final /* synthetic */ class C4430OooOo0 implements C4311OooO, C4479OooO0oo, OooOOO, C4498HISPj7KHQ7, cWbN6pumKk, C4142OooO00o, C4048cWbN6pumKk, LibraryVersionComponent.VersionExtractor, ComponentRegistrarProcessor, OnFailureListener, OnSuccessListener, C7869cWbN6pumKk, C7867SJowARcXwM, C7870eyd3OXAZgV, C7865OyIbF7L6XB {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4430OooOo0(int i) {
        this.o0000OO0 = i;
    }

    public int BsUTWEAMAI(Object obj) {
        C4477OooO0o0 oooO0o0 = (C4477OooO0o0) obj;
        switch (this.o0000OO0) {
            case 5:
                String str = oooO0o0.HISPj7KHQ7;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (C4650Oooo0o0.HISPj7KHQ7 >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return oooO0o0.HISPj7KHQ7.startsWith("OMX.google") ? 1 : 0;
        }
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 8:
                ((o000oOoO) obj).Wja3o2vx62.release();
                return;
            case 21:
                Logging.loge("Impression store write failure");
                return;
            case 22:
                Logging.loge("Rate limiter client write failure");
                return;
            case 26:
                Logging.logi("App foreground rate limited ? : " + ((Boolean) obj));
                return;
            default:
                Logging.logw("Impressions store read fail: " + ((Throwable) obj).getMessage());
                return;
        }
    }

    public Object apply(Object obj, Object obj2) {
        return InstallationIdResult.create((String) obj, (InstallationTokenResult) obj2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: oOOO0O0O.o0OOo0oO.OooO0o[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OOo0oO.C4316OooO0o[] createExtractors() {
        /*
            r4 = this;
            r0 = 0
            r1 = 1
            int r2 = r4.o0000OO0
            switch(r2) {
                case 0: goto L_0x0028;
                case 1: goto L_0x001b;
                case 2: goto L_0x0011;
                default: goto L_0x0007;
            }
        L_0x0007:
            oOOO0O0O.o0OOoo0.DxDJysLV5r r2 = new oOOO0O0O.o0OOoo0.DxDJysLV5r
            r2.<init>()
            oOOO0O0O.o0OOo0oO.OooO0o[] r1 = new oOOO0O0O.o0OOo0oO.C4316OooO0o[r1]
            r1[r0] = r2
            return r1
        L_0x0011:
            oOOO0O0O.o0OOoOo0.BsUTWEAMAI r2 = new oOOO0O0O.o0OOoOo0.BsUTWEAMAI
            r2.<init>()
            oOOO0O0O.o0OOo0oO.OooO0o[] r1 = new oOOO0O0O.o0OOo0oO.C4316OooO0o[r1]
            r1[r0] = r2
            return r1
        L_0x001b:
            oOOO0O0O.o0OOoOo.Oooo000 r2 = new oOOO0O0O.o0OOoOo.Oooo000
            r3 = 112800(0x1b8a0, float:1.58066E-40)
            r2.<init>(r1, r0, r3)
            oOOO0O0O.o0OOo0oO.OooO0o[] r1 = new oOOO0O0O.o0OOo0oO.C4316OooO0o[r1]
            r1[r0] = r2
            return r1
        L_0x0028:
            oOOO0O0O.o0OOoOo.OooOo0o r2 = new oOOO0O0O.o0OOoOo.OooOo0o
            r2.<init>()
            oOOO0O0O.o0OOo0oO.OooO0o[] r1 = new oOOO0O0O.o0OOo0oO.C4316OooO0o[r1]
            r1[r0] = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4430OooOo0.createExtractors():oOOO0O0O.o0OOo0oO.OooO0o[]");
    }

    public boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public String extract(Object obj) {
        Context context = (Context) obj;
        switch (this.o0000OO0) {
            case 14:
                return FirebaseCommonRegistrar.lambda$getComponents$0(context);
            case 15:
                return FirebaseCommonRegistrar.lambda$getComponents$1(context);
            case 16:
                return FirebaseCommonRegistrar.lambda$getComponents$2(context);
            default:
                return FirebaseCommonRegistrar.lambda$getComponents$3(context);
        }
    }

    public C4143OooO0O0 eyd3OXAZgV(Bundle bundle) {
        switch (this.o0000OO0) {
            case 9:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(0, 36));
                return new C4552Ooooooo(bundle.getString(Integer.toString(1, 36), ""), (Oooo000[]) (parcelableArrayList == null ? ImmutableList.of() : C4651Wja3o2vx62.OooOoO0(Oooo000.o000O0oo, parcelableArrayList)).toArray(new Oooo000[0]));
            case 10:
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                return parcelableArrayList2 == null ? new o0OoOo0(new C4552Ooooooo[0]) : new o0OoOo0((C4552Ooooooo[]) C4651Wja3o2vx62.OooOoO0(C4552Ooooooo.o0000OOo, parcelableArrayList2).toArray(new C4552Ooooooo[0]));
            case 11:
                C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7();
                CharSequence charSequence = bundle.getCharSequence(Integer.toString(0, 36));
                if (charSequence != null) {
                    hISPj7KHQ7.OooO0o(charSequence);
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(Integer.toString(1, 36));
                if (alignment != null) {
                    hISPj7KHQ7.OooO0oO(alignment);
                }
                Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(Integer.toString(2, 36));
                if (alignment2 != null) {
                    hISPj7KHQ7.OooO00o(alignment2);
                }
                Bitmap bitmap = (Bitmap) bundle.getParcelable(Integer.toString(3, 36));
                if (bitmap != null) {
                    hISPj7KHQ7.R7N8DF4OVS(bitmap);
                }
                if (bundle.containsKey(Integer.toString(4, 36)) && bundle.containsKey(Integer.toString(5, 36))) {
                    hISPj7KHQ7.SJowARcXwM(bundle.getFloat(Integer.toString(4, 36)), bundle.getInt(Integer.toString(5, 36)));
                }
                if (bundle.containsKey(Integer.toString(6, 36))) {
                    hISPj7KHQ7.OyIbF7L6XB(bundle.getInt(Integer.toString(6, 36)));
                }
                if (bundle.containsKey(Integer.toString(7, 36))) {
                    hISPj7KHQ7.OooO0O0(bundle.getFloat(Integer.toString(7, 36)));
                }
                if (bundle.containsKey(Integer.toString(8, 36))) {
                    hISPj7KHQ7.OooO0OO(bundle.getInt(Integer.toString(8, 36)));
                }
                if (bundle.containsKey(Integer.toString(10, 36)) && bundle.containsKey(Integer.toString(9, 36))) {
                    hISPj7KHQ7.OooO0oo(bundle.getFloat(Integer.toString(10, 36)), bundle.getInt(Integer.toString(9, 36)));
                }
                if (bundle.containsKey(Integer.toString(11, 36))) {
                    hISPj7KHQ7.OooO0o0(bundle.getFloat(Integer.toString(11, 36)));
                }
                if (bundle.containsKey(Integer.toString(12, 36))) {
                    hISPj7KHQ7.cWbN6pumKk(bundle.getFloat(Integer.toString(12, 36)));
                }
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    hISPj7KHQ7.OooOO0(bundle.getInt(Integer.toString(13, 36)));
                }
                if (!bundle.getBoolean(Integer.toString(14, 36), false)) {
                    hISPj7KHQ7.Wja3o2vx62();
                }
                if (bundle.containsKey(Integer.toString(15, 36))) {
                    hISPj7KHQ7.OooO(bundle.getInt(Integer.toString(15, 36)));
                }
                if (bundle.containsKey(Integer.toString(16, 36))) {
                    hISPj7KHQ7.OooO0Oo(bundle.getFloat(Integer.toString(16, 36)));
                }
                return hISPj7KHQ7.HISPj7KHQ7();
            default:
                return new C4701Wja3o2vx62(bundle.getInt(Integer.toString(0, 36), -1), bundle.getInt(Integer.toString(1, 36), -1), bundle.getInt(Integer.toString(2, 36), -1), bundle.getByteArray(Integer.toString(3, 36)));
        }
    }

    public void onFailure(Exception exc) {
        Logger.getLogger().e("Error fetching settings.", exc);
    }

    public void onSuccess(Object obj) {
        Logging.logi("Starting InAppMessaging runtime with Installation ID " + ((String) obj));
    }

    public List processRegistrar(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    public boolean test(Object obj) {
        return InAppMessageStreamManager.validIID((InstallationIdResult) obj);
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 13:
                return DataTransportCrashlyticsReportSender.TRANSFORM.reportToJson((CrashlyticsReport) obj).getBytes(Charset.forName(C.UTF8_NAME));
            case 23:
                return ((C5572R7N8DF4OVS) obj).eyd3OXAZgV();
            case 24:
                List list = (List) obj;
                C7880Wja3o2vx62.Wja3o2vx62(list, "source is null");
                return new C7945OooO00o(list);
            default:
                return ((C5576eyd3OXAZgV) obj).getCampaignId();
        }
    }
}
