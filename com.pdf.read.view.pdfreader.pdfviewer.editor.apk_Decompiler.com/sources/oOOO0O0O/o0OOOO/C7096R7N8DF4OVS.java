package oOOO0O0O.o0oooo;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C7096R7N8DF4OVS implements Function0 {
    public final /* synthetic */ Function0 o000;
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ AdsCacheController o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ Function1 o0000Oo0;
    public final /* synthetic */ ViewGroup o0000OoO;
    public final /* synthetic */ boolean o0000o;
    public final /* synthetic */ Activity o0000o0;
    public final /* synthetic */ String o0000o0O;
    public final /* synthetic */ boolean o0000o0o;
    public final /* synthetic */ FrameLayout o0000oO0;
    public final /* synthetic */ boolean o0000oOO;
    public final /* synthetic */ Function0 o0000oOo;
    public final /* synthetic */ Function0 o0000oo0;
    public final /* synthetic */ boolean o0000ooO;
    public final /* synthetic */ boolean o000O000;
    public final /* synthetic */ Function0 o000O0o;
    public final /* synthetic */ Function0 o000OoO;

    public /* synthetic */ C7096R7N8DF4OVS(AdsCacheController adsCacheController, String str, boolean z, boolean z2, C7080BsUTWEAMAI bsUTWEAMAI, boolean z3, ViewGroup viewGroup, Activity activity, String str2, boolean z4, boolean z5, FrameLayout frameLayout, boolean z6, Function0 function0, Function0 function02, boolean z7, C7081DxDJysLV5r dxDJysLV5r, boolean z8, Function0 function03, Function0 function04) {
        this.o0000OO0 = adsCacheController;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = z2;
        this.o0000Oo0 = bsUTWEAMAI;
        this.o0000Oo = z3;
        this.o0000OoO = viewGroup;
        this.o0000o0 = activity;
        this.o0000o0O = str2;
        this.o0000o0o = z4;
        this.o0000o = z5;
        this.o0000oO0 = frameLayout;
        this.o0000oOO = z6;
        this.o0000oOo = function0;
        this.o0000oo0 = function02;
        this.o0000ooO = z7;
        this.o000 = dxDJysLV5r;
        this.o000O000 = z8;
        this.o000OoO = function03;
        this.o000O0o = function04;
    }

    public final Object invoke() {
        T t;
        Function0 function0 = this.o000O0o;
        ViewGroup viewGroup = this.o0000OoO;
        Activity activity = this.o0000o0;
        String str = this.o0000o0O;
        boolean z = this.o0000o0o;
        boolean z2 = this.o0000o;
        boolean z3 = this.o0000OOO;
        FrameLayout frameLayout = this.o0000oO0;
        boolean z4 = this.o0000oOO;
        Function0 function02 = this.o0000oOo;
        Function0 function03 = this.o0000oo0;
        boolean z5 = this.o0000ooO;
        String str2 = this.o0000OO;
        boolean z6 = z3;
        String str3 = str2;
        C7086OooO0OO oooO0OO = r1;
        C7086OooO0OO oooO0OO2 = new C7086OooO0OO(viewGroup, activity, str, z, z2, z3, frameLayout, z4, function02, function03, z5, (C7081DxDJysLV5r) this.o000, str2, this.o000O000, this.o000OoO, function0);
        AdsCacheController adsCacheController = this.o0000OO0;
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("native", str3, "ca-app-pub-2613001078711441/4001245171");
        if (!z6) {
            return new Pair(adMobMainID.getKeyFrom(), oooO0OO.invoke(adMobMainID));
        }
        boolean z7 = this.o0000OOo;
        Function1 function1 = this.o0000Oo0;
        if (z7) {
            function1.invoke("gen");
        } else if (this.o0000Oo) {
            function1.invoke(EventKeys.backUpID);
        }
        String keyFrom = adMobMainID.getKeyFrom();
        C8255OooO0o0.OooOOO0(keyFrom, "key");
        if (AdModuleController.Companion.with().isNativeAdLoaded(keyFrom)) {
            return new Pair(adMobMainID.getKeyFrom(), oooO0OO.invoke(adMobMainID));
        }
        C7086OooO0OO oooO0OO3 = oooO0OO;
        Iterator<T> it2 = adsCacheController.getAdmobBackUpID("native").iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (AdModuleController.Companion.with().isNativeAdLoaded(((RCBackupAdAdIdDataModel) t).getKeyFrom())) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        return rCBackupAdAdIdDataModel != null ? new Pair(rCBackupAdAdIdDataModel.getKeyFrom(), oooO0OO3.invoke(rCBackupAdAdIdDataModel)) : new Pair(adMobMainID.getKeyFrom(), oooO0OO3.invoke(adMobMainID));
    }
}
