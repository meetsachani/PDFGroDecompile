package oOOO0O0O.oO000O0O;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class Wja3o2vx62 implements Function0 {
    public final /* synthetic */ DxDJysLV5r o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(DxDJysLV5r dxDJysLV5r, int i) {
        this.o0000OO0 = i;
        this.o0000OO = dxDJysLV5r;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                return DxDJysLV5r.OooOOOO(this.o0000OO);
            case 1:
                return DxDJysLV5r.OooOO0O(this.o0000OO);
            default:
                DxDJysLV5r dxDJysLV5r = this.o0000OO;
                Context context = dxDJysLV5r.getContext();
                C8255OooO0o0.OooOO0o(context, "getContext(...)");
                C8255OooO0o0.OooOooo(context).deleteDocumentById(dxDJysLV5r.documentId);
                return Unit.INSTANCE;
        }
    }
}
