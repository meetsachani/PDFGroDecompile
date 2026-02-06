package oOOO0O0O.o0oooo;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.OooO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C7088OooO0o implements Function1 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ AdsCacheController o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ Function1 o0000Oo;
    public final /* synthetic */ List o0000Oo0;

    public /* synthetic */ C7088OooO0o(AdsCacheController adsCacheController, Activity activity, boolean z, boolean z2, ArrayList arrayList, Function1 function1) {
        this.o0000OO0 = adsCacheController;
        this.o0000OO = activity;
        this.o0000OOO = z;
        this.o0000OOo = z2;
        this.o0000Oo0 = arrayList;
        this.o0000Oo = function1;
    }

    public final Object invoke(Object obj) {
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) obj;
        C8255OooO0o0.OooOOO0(rCBackupAdAdIdDataModel, "item");
        String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
        String adID = this.o0000OO0.getAdID("appOpen", rCBackupAdAdIdDataModel.getAdid());
        int volume = rCBackupAdAdIdDataModel.getVolume();
        AdModuleController with = AdModuleController.Companion.with();
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        Activity activity = this.o0000OO;
        boolean isSubscribed = preferenceHolder.isSubscribed(activity);
        List list = this.o0000Oo0;
        Function1 function1 = this.o0000Oo;
        boolean z = this.o0000OOo;
        String str = keyFrom;
        boolean z2 = this.o0000OOO;
        with.showAppOpenInResume(activity, adID, z2, isSubscribed, str, list, false, new OooOOOO(function1, z, (ArrayList) list, activity, str, adID, z2, volume));
        return Unit.INSTANCE;
    }
}
