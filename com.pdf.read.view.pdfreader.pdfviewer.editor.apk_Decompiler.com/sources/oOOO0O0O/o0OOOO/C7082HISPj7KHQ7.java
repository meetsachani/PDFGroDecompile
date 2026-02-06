package oOOO0O0O.o0oooo;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.ironsource.s;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C7082HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Activity o0000OO0;
    public final /* synthetic */ AdsCacheController o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ Function1 o0000Oo0;

    public /* synthetic */ C7082HISPj7KHQ7(Activity activity, String str, AdsCacheController adsCacheController, boolean z, Function1 function1) {
        this.o0000OO0 = activity;
        this.o0000OO = str;
        this.o0000OOO = adsCacheController;
        this.o0000OOo = z;
        this.o0000Oo0 = function1;
    }

    public final Object invoke(Object obj) {
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) obj;
        C8255OooO0o0.OooOOO0(rCBackupAdAdIdDataModel, "item");
        String adID = this.o0000OOO.getAdID(s.j, rCBackupAdAdIdDataModel.getAdid());
        String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
        AdModuleController with = AdModuleController.Companion.with();
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        Activity activity = this.o0000OO0;
        boolean isSubscribed = preferenceHolder.isSubscribed(activity);
        Function1 function1 = this.o0000Oo0;
        String str = this.o0000OO;
        boolean z = this.o0000OOo;
        with.showRewardAd(activity, str, keyFrom, adID, z, isSubscribed, false, new C7094OooOOo0(activity, str, function1, z));
        return Unit.INSTANCE;
    }
}
