package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.Nullable;

final class Url$encodedPassword$2 extends Lambda implements Function0<String> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Url$encodedPassword$2(SJowARcXwM sJowARcXwM) {
        super(0);
        this.this$0 = sJowARcXwM;
    }

    @Nullable
    public final String invoke() {
        if (this.this$0.SJowARcXwM() == null) {
            return null;
        }
        if (this.this$0.SJowARcXwM().length() == 0) {
            return "";
        }
        int o00000OO = OooOO0.o00000OO(this.this$0.urlString, '@', 0, false, 6);
        String substring = this.this$0.urlString.substring(OooOO0.o00000OO(this.this$0.urlString, ':', this.this$0.OooO0O0().R7N8DF4OVS().length() + 3, false, 4) + 1, o00000OO);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
