package androidx.window.embedding;

import android.content.Context;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import com.facebook.login.BsUTWEAMAI;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o00o0O0.C2773OooO0Oo;
import oOOO0O0O.o00o0O0.C2774OooO0o0;
import oOOO0O0O.o00o0O0.C2775OooO0oO;
import oOOO0O0O.o00o0O0.cWbN6pumKk;
import oOOO0O0O.o00o0O00.C2792R7N8DF4OVS;
import oOOO0O0O.o00o0O00.C2795cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

public final class eyd3OXAZgV implements C2773OooO0Oo {
    private static final String TAG = "EmbeddingCompat";
    /* access modifiers changed from: private */
    public final cWbN6pumKk adapter;
    private final Context applicationContext;
    private final C2792R7N8DF4OVS consumerAdapter;
    private final ActivityEmbeddingComponent embeddingExtension;

    public eyd3OXAZgV(ActivityEmbeddingComponent activityEmbeddingComponent, cWbN6pumKk cwbn6pumkk, C2792R7N8DF4OVS r7n8df4ovs, Context context) {
        this.embeddingExtension = activityEmbeddingComponent;
        this.adapter = cwbn6pumkk;
        this.consumerAdapter = r7n8df4ovs;
        this.applicationContext = context;
    }

    public static void HISPj7KHQ7(C2775OooO0oO oooO0oO, eyd3OXAZgV eyd3oxazgv, List list) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "this$0");
        cWbN6pumKk cwbn6pumkk = eyd3oxazgv.adapter;
        C8255OooO0o0.OooOO0o(list, "splitInfoList");
        oooO0oO.Wja3o2vx62(cwbn6pumkk.eyd3OXAZgV(list));
    }

    public final void DxDJysLV5r(Set set) {
        C8255OooO0o0.OooOOO0(set, "rules");
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            C2774OooO0o0 oooO0o0 = (C2774OooO0o0) it2.next();
        }
        this.embeddingExtension.setEmbeddingRules(this.adapter.DxDJysLV5r(this.applicationContext, set));
    }

    public final void eyd3OXAZgV(C2775OooO0oO oooO0oO) {
        if (C2795cWbN6pumKk.HISPj7KHQ7() < 2) {
            this.consumerAdapter.HISPj7KHQ7(this.embeddingExtension, C8256OooO0oO.Wja3o2vx62(List.class), new EmbeddingCompat$setEmbeddingCallback$1(oooO0oO, this));
            return;
        }
        this.embeddingExtension.setSplitInfoCallback(new BsUTWEAMAI(9, oooO0oO, this));
    }
}
