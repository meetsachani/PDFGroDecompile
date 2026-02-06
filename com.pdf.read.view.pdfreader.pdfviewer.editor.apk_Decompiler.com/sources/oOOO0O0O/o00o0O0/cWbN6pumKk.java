package oOOO0O0O.o00o0O0;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import androidx.window.embedding.HISPj7KHQ7;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o00o00oO.C2763DxDJysLV5r;
import oOOO0O0O.o00o00oO.C2764HISPj7KHQ7;
import oOOO0O0O.o00o00oO.C2766eyd3OXAZgV;
import oOOO0O0O.o00o0O00.C2789OooO0Oo;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Binder INVALID_ACTIVITY_STACK_TOKEN = new Binder();
    /* access modifiers changed from: private */
    public static final Binder INVALID_SPLIT_INFO_TOKEN = new Binder();
    private final HISPj7KHQ7 api1Impl;
    private final R7N8DF4OVS api2Impl = new R7N8DF4OVS(this);
    private final C2789OooO0Oo predicateAdapter;

    public cWbN6pumKk(C2789OooO0Oo oooO0Oo) {
        this.predicateAdapter = oooO0Oo;
        this.api1Impl = new HISPj7KHQ7(this, oooO0Oo);
    }

    public static OooOOO R7N8DF4OVS(SplitAttributes splitAttributes) {
        new OooOO0O();
        SplitAttributes.SplitType splitType = splitAttributes.getSplitType();
        C8255OooO0o0.OooOO0o(splitType, "splitAttributes.splitType");
        throw new IllegalArgumentException("Unknown split type: " + splitType);
    }

    public static int Wja3o2vx62() {
        C2763DxDJysLV5r HISPj7KHQ72 = C2766eyd3OXAZgV.decorator;
        C2766eyd3OXAZgV eyd3oxazgv = new C2766eyd3OXAZgV();
        ((C2764HISPj7KHQ7) HISPj7KHQ72).getClass();
        return eyd3oxazgv.Wja3o2vx62();
    }

    public final C2780OooOOo0 BsUTWEAMAI(SplitInfo splitInfo) {
        int Wja3o2vx62 = Wja3o2vx62();
        if (Wja3o2vx62 == 1) {
            this.api1Impl.getClass();
            return HISPj7KHQ7.eyd3OXAZgV(splitInfo);
        } else if (Wja3o2vx62 == 2) {
            return this.api2Impl.HISPj7KHQ7(splitInfo);
        } else {
            ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            C8255OooO0o0.OooOO0o(primaryActivityStack, "splitInfo.primaryActivityStack");
            ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            C8255OooO0o0.OooOO0o(secondaryActivityStack, "splitInfo.secondaryActivityStack");
            List activities = primaryActivityStack.getActivities();
            C8255OooO0o0.OooOO0o(activities, "primaryActivityStack.activities");
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(activities, primaryActivityStack.isEmpty());
            List activities2 = secondaryActivityStack.getActivities();
            C8255OooO0o0.OooOO0o(activities2, "secondaryActivityStack.activities");
            DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(activities2, secondaryActivityStack.isEmpty());
            SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
            C8255OooO0o0.OooOO0o(splitAttributes, "splitInfo.splitAttributes");
            OooOOO R7N8DF4OVS = R7N8DF4OVS(splitAttributes);
            IBinder token = splitInfo.getToken();
            C8255OooO0o0.OooOO0o(token, "splitInfo.token");
            return new C2780OooOOo0(dxDJysLV5r, dxDJysLV5r2, R7N8DF4OVS, token);
        }
    }

    public final Set DxDJysLV5r(Context context, Set set) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(set, "rules");
        Class Wja3o2vx62 = this.predicateAdapter.Wja3o2vx62();
        if (Wja3o2vx62 == null) {
            return C8194OooOooO.Ooooo0o();
        }
        Iterable<C2774OooO0o0> iterable = set;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (C2774OooO0o0 oooO0o0 : iterable) {
            if (oooO0o0 instanceof C2782eyd3OXAZgV) {
                arrayList.add(cWbN6pumKk((C2782eyd3OXAZgV) oooO0o0, Wja3o2vx62));
            } else {
                throw new IllegalArgumentException("Unsupported rule type");
            }
        }
        return OooOO0.o000OoO(arrayList);
    }

    public final ActivityRule cWbN6pumKk(C2782eyd3OXAZgV eyd3oxazgv, Class cls) {
        if (Wja3o2vx62() < 2) {
            return this.api1Impl.Wja3o2vx62(eyd3oxazgv, cls);
        }
        ActivityRule.Builder shouldAlwaysExpand = new ActivityRule.Builder(new BsUTWEAMAI(eyd3oxazgv, 0), new BsUTWEAMAI(eyd3oxazgv, 1)).setShouldAlwaysExpand(eyd3oxazgv.Wja3o2vx62());
        C8255OooO0o0.OooOO0o(shouldAlwaysExpand, "ActivityRuleBuilder(acti…Expand(rule.alwaysExpand)");
        String HISPj7KHQ72 = eyd3oxazgv.HISPj7KHQ7();
        if (HISPj7KHQ72 != null) {
            shouldAlwaysExpand.setTag(HISPj7KHQ72);
        }
        ActivityRule build = shouldAlwaysExpand.build();
        C8255OooO0o0.OooOO0o(build, "builder.build()");
        return build;
    }

    public final ArrayList eyd3OXAZgV(List list) {
        C8255OooO0o0.OooOOO0(list, "splitInfoList");
        Iterable<SplitInfo> iterable = list;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (SplitInfo BsUTWEAMAI : iterable) {
            arrayList.add(BsUTWEAMAI(BsUTWEAMAI));
        }
        return arrayList;
    }
}
