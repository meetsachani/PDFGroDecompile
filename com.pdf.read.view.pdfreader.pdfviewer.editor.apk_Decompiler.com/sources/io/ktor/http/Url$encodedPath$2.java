package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

final class Url$encodedPath$2 extends Lambda implements Function0<String> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Url$encodedPath$2(SJowARcXwM sJowARcXwM) {
        super(0);
        this.this$0 = sJowARcXwM;
    }

    @NotNull
    public final String invoke() {
        int o00000OO;
        if (this.this$0.OyIbF7L6XB().isEmpty() || (o00000OO = OooOO0.o00000OO(this.this$0.urlString, '/', this.this$0.OooO0O0().R7N8DF4OVS().length() + 3, false, 4)) == -1) {
            return "";
        }
        int o00000o0 = OooOO0.o00000o0(this.this$0.urlString, new char[]{'?', '#'}, o00000OO, false);
        if (o00000o0 == -1) {
            String substring = this.this$0.urlString.substring(o00000OO);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
            return substring;
        }
        String substring2 = this.this$0.urlString.substring(o00000OO, o00000o0);
        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring2;
    }
}
