package androidx.compose.ui.text.font;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o0000oOo.C1363eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", l = {304}, m = "loadWithTimeoutOrNull$ui_text_release")
final class AsyncFontListLoader$loadWithTimeoutOrNull$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C1363eyd3OXAZgV this$0;

    public AsyncFontListLoader$loadWithTimeoutOrNull$1(C1363eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super AsyncFontListLoader$loadWithTimeoutOrNull$1> eyd3oxazgv2) {
        super(eyd3oxazgv2);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.eyd3OXAZgV(this);
    }
}
