package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.ui.text.font.Wja3o2vx62;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000.BsUTWEAMAI;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1344OooO0oO;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidParagraphIntrinsics$resolveTypeface$1 extends Lambda implements Function4<C1338OooO00o, C1345OooO0oo, C1342OooO0o, C1344OooO0oO, Typeface> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidParagraphIntrinsics$resolveTypeface$1(Wja3o2vx62 wja3o2vx62) {
        super(4);
        this.this$0 = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return m210invokeDPcqOEQ((C1338OooO00o) obj, (C1345OooO0oo) obj2, ((C1342OooO0o) obj3).BsUTWEAMAI(), ((C1344OooO0oO) obj4).cWbN6pumKk());
    }

    /* renamed from: invoke-DPcqOEQ  reason: not valid java name */
    public final Typeface m210invokeDPcqOEQ(C1338OooO00o oooO00o, C1345OooO0oo oooO0oo, int i, int i2) {
        C8255OooO0o0.OooOOO0(oooO0oo, TtmlNode.ATTR_TTS_FONT_WEIGHT);
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(((Wja3o2vx62) this.this$0.R7N8DF4OVS()).R7N8DF4OVS(oooO00o, oooO0oo, i, i2));
        this.this$0.resolvedTypefaces.add(bsUTWEAMAI);
        return bsUTWEAMAI.HISPj7KHQ7();
    }
}
