package oOOO0O0O.o0oooo;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.OooO0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C7086OooO0OO implements Function1 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ ViewGroup o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ boolean o0000Oo0;
    public final /* synthetic */ FrameLayout o0000OoO;
    public final /* synthetic */ boolean o0000o;
    public final /* synthetic */ boolean o0000o0;
    public final /* synthetic */ Function0 o0000o0O;
    public final /* synthetic */ Function0 o0000o0o;
    public final /* synthetic */ Function0 o0000oO0;
    public final /* synthetic */ String o0000oOO;
    public final /* synthetic */ boolean o0000oOo;
    public final /* synthetic */ Function0 o0000oo0;
    public final /* synthetic */ Function0 o0000ooO;

    public /* synthetic */ C7086OooO0OO(ViewGroup viewGroup, Activity activity, String str, boolean z, boolean z2, boolean z3, FrameLayout frameLayout, boolean z4, Function0 function0, Function0 function02, boolean z5, C7081DxDJysLV5r dxDJysLV5r, String str2, boolean z6, Function0 function03, Function0 function04) {
        this.o0000OO0 = viewGroup;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = z;
        this.o0000Oo0 = z2;
        this.o0000Oo = z3;
        this.o0000OoO = frameLayout;
        this.o0000o0 = z4;
        this.o0000o0O = function0;
        this.o0000o0o = function02;
        this.o0000o = z5;
        this.o0000oO0 = dxDJysLV5r;
        this.o0000oOO = str2;
        this.o0000oOo = z6;
        this.o0000oo0 = function03;
        this.o0000ooO = function04;
    }

    public final Object invoke(Object obj) {
        int i;
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) obj;
        C8255OooO0o0.OooOOO0(rCBackupAdAdIdDataModel, "item");
        ViewGroup viewGroup = this.o0000OO0;
        Function0 function0 = this.o0000o0O;
        if (viewGroup != null) {
            String adid = rCBackupAdAdIdDataModel.getAdid();
            String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
            Function0 function02 = this.o0000ooO;
            Function0 function03 = this.o0000o0o;
            boolean z = this.o0000o;
            Activity activity = this.o0000OO;
            String str = this.o0000OOO;
            String str2 = this.o0000oOO;
            boolean z2 = this.o0000Oo0;
            FrameLayout frameLayout = this.o0000OoO;
            Function0 function04 = function03;
            boolean z3 = z;
            OooOO0O oooOO0O = new OooOO0O(function04, z3, (C7081DxDJysLV5r) this.o0000oO0, activity, str, str2, z2, frameLayout, function0, this.o0000oOo, this.o0000oo0, function02);
            AdModuleController with = AdModuleController.Companion.with();
            boolean z4 = this.o0000Oo;
            i = with.loadAndShowNativeAd(activity, str, adid, this.o0000OOo, z2, this.o0000o0, z4, false, false, frameLayout, viewGroup, (Pair<Integer, Integer>) null, keyFrom, oooOO0O);
        } else {
            function0.invoke();
            i = -1;
        }
        return Integer.valueOf(i);
    }
}
