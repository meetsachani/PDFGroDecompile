package oOOO0O0O.o00o0O0;

import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitInfo;
import java.util.List;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    public final /* synthetic */ cWbN6pumKk HISPj7KHQ7;

    public R7N8DF4OVS(cWbN6pumKk cwbn6pumkk) {
        this.HISPj7KHQ7 = cwbn6pumkk;
    }

    public final C2780OooOOo0 HISPj7KHQ7(SplitInfo splitInfo) {
        C8255OooO0o0.OooOOO0(splitInfo, "splitInfo");
        ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
        C8255OooO0o0.OooOO0o(primaryActivityStack, "splitInfo.primaryActivityStack");
        List activities = primaryActivityStack.getActivities();
        C8255OooO0o0.OooOO0o(activities, "primaryActivityStack.activities");
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(activities, primaryActivityStack.isEmpty());
        ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
        C8255OooO0o0.OooOO0o(secondaryActivityStack, "splitInfo.secondaryActivityStack");
        List activities2 = secondaryActivityStack.getActivities();
        C8255OooO0o0.OooOO0o(activities2, "secondaryActivityStack.activities");
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(activities2, secondaryActivityStack.isEmpty());
        SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
        C8255OooO0o0.OooOO0o(splitAttributes, "splitInfo.splitAttributes");
        this.HISPj7KHQ7.getClass();
        return new C2780OooOOo0(dxDJysLV5r, dxDJysLV5r2, cWbN6pumKk.R7N8DF4OVS(splitAttributes), OooO0O0.OooOO0O());
    }
}
