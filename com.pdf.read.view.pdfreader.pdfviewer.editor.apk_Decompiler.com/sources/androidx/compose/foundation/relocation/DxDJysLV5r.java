package androidx.compose.foundation.relocation;

import androidx.compose.foundation.gestures.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.Ooooooo.C1064R7N8DF4OVS;
import oOOO0O0O.Ooooooo.C1065Wja3o2vx62;
import oOOO0O0O.Ooooooo.C1066eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OOO.BsUTWEAMAI;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r extends C1065Wja3o2vx62 implements eyd3OXAZgV, C1066eyd3OXAZgV {
    /* access modifiers changed from: private */
    public Pair<oOOO0O0O.o00000OO.DxDJysLV5r, ? extends C8395OoooOoO> newestDispatchedRequest;
    /* access modifiers changed from: private */
    public Pair<oOOO0O0O.o00000OO.DxDJysLV5r, ? extends C8395OoooOoO> newestReceivedRequest;
    public C1064R7N8DF4OVS o0000OO0;

    public static final Object OooO0Oo(DxDJysLV5r dxDJysLV5r, Pair pair, C1174OooO0Oo oooO0Oo, C9872eyd3OXAZgV eyd3oxazgv) {
        dxDJysLV5r.newestDispatchedRequest = pair;
        oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r2 = (oOOO0O0O.o00000OO.DxDJysLV5r) pair.getFirst();
        C1064R7N8DF4OVS r7n8df4ovs = dxDJysLV5r.o0000OO0;
        if (r7n8df4ovs != null) {
            Object OooOo0O = C6887OooO0oo.OooOo0O(new BringIntoViewResponderModifier$dispatchRequest$2(dxDJysLV5r, ((HISPj7KHQ7) r7n8df4ovs).SJowARcXwM(dxDJysLV5r2), oooO0Oo, dxDJysLV5r2, (C9872eyd3OXAZgV<? super BringIntoViewResponderModifier$dispatchRequest$2>) null), eyd3oxazgv);
            return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
        }
        C8255OooO0o0.Ooooo00("responder");
        throw null;
    }

    public final Object R7N8DF4OVS(oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r, C1174OooO0Oo oooO0Oo, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new BringIntoViewResponderModifier$bringChildIntoView$2(this, oooO0Oo, dxDJysLV5r, (C9872eyd3OXAZgV<? super BringIntoViewResponderModifier$bringChildIntoView$2>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public final BsUTWEAMAI getKey() {
        return HISPj7KHQ7.HISPj7KHQ7();
    }

    public final Object getValue() {
        return this;
    }
}
