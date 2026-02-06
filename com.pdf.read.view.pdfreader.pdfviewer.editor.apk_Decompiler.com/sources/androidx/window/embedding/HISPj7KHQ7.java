package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.SplitInfo;
import java.util.List;
import oOOO0O0O.o00o0O0.C2777OooOO0o;
import oOOO0O0O.o00o0O0.C2780OooOOo0;
import oOOO0O0O.o00o0O0.C2782eyd3OXAZgV;
import oOOO0O0O.o00o0O0.DxDJysLV5r;
import oOOO0O0O.o00o0O0.OooOO0O;
import oOOO0O0O.o00o0O0.OooOOO;
import oOOO0O0O.o00o0O0.OooOOO0;
import oOOO0O0O.o00o0O0.cWbN6pumKk;
import oOOO0O0O.o00o0O00.C2789OooO0Oo;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

public final class HISPj7KHQ7 {
    private final C2789OooO0Oo predicateAdapter;

    public HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, C2789OooO0Oo oooO0Oo) {
        this.predicateAdapter = oooO0Oo;
    }

    public static OooOOO HISPj7KHQ7(SplitInfo splitInfo) {
        C8255OooO0o0.OooOOO0(splitInfo, "splitInfo");
        OooOO0O oooOO0O = new OooOO0O();
        OooOOO0 oooOOO0 = OooOOO0.HISPj7KHQ7;
        oooOO0O.eyd3OXAZgV(R7N8DF4OVS.HISPj7KHQ7(splitInfo.getSplitRatio()));
        oooOO0O.Wja3o2vx62(C2777OooOO0o.HISPj7KHQ7);
        return oooOO0O.HISPj7KHQ7();
    }

    public static C2780OooOOo0 eyd3OXAZgV(SplitInfo splitInfo) {
        C8255OooO0o0.OooOOO0(splitInfo, "splitInfo");
        List activities = splitInfo.getPrimaryActivityStack().getActivities();
        C8255OooO0o0.OooOO0o(activities, "splitInfo.primaryActivityStack.activities");
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(activities, splitInfo.getPrimaryActivityStack().isEmpty());
        List activities2 = splitInfo.getSecondaryActivityStack().getActivities();
        C8255OooO0o0.OooOO0o(activities2, "splitInfo.secondaryActivityStack.activities");
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(activities2, splitInfo.getSecondaryActivityStack().isEmpty());
        OooOOO HISPj7KHQ7 = HISPj7KHQ7(splitInfo);
        int i = cWbN6pumKk.HISPj7KHQ7;
        return new C2780OooOOo0(dxDJysLV5r, dxDJysLV5r2, HISPj7KHQ7, OooO0O0.OooOO0O());
    }

    public final ActivityRule Wja3o2vx62(C2782eyd3OXAZgV eyd3oxazgv, Class cls) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "rule");
        ActivityRule build = ActivityRule.Builder.class.getConstructor(new Class[]{cls, cls}).newInstance(new Object[]{this.predicateAdapter.HISPj7KHQ7(C8256OooO0oO.Wja3o2vx62(Activity.class), new EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1(eyd3oxazgv.eyd3OXAZgV())), this.predicateAdapter.HISPj7KHQ7(C8256OooO0oO.Wja3o2vx62(Intent.class), new EmbeddingAdapter$VendorApiLevel1Impl$translateIntentPredicates$1(eyd3oxazgv.eyd3OXAZgV()))}).setShouldAlwaysExpand(eyd3oxazgv.Wja3o2vx62()).build();
        C8255OooO0o0.OooOO0o(build, "ActivityRuleBuilder::cla…\n                .build()");
        return build;
    }
}
