package androidx.compose.runtime.saveable;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.OooO00o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;

final class SaveableStateHolderImpl$SaveableStateProvider$1$1$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ Object $key;
    final /* synthetic */ DxDJysLV5r $registryHolder;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SaveableStateHolderImpl$SaveableStateProvider$1$1$1(BsUTWEAMAI bsUTWEAMAI, Object obj, DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.this$0 = bsUTWEAMAI;
        this.$key = obj;
        this.$registryHolder = dxDJysLV5r;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        boolean z = !this.this$0.registryHolders.containsKey(this.$key);
        Object obj = this.$key;
        if (z) {
            this.this$0.savedStates.remove(this.$key);
            this.this$0.registryHolders.put(this.$key, this.$registryHolder);
            return new OooO00o(this.$registryHolder, 2, this.this$0, this.$key);
        }
        throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
    }
}
