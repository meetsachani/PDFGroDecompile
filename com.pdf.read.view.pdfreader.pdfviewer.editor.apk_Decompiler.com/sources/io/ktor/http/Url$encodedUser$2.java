package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.Nullable;

final class Url$encodedUser$2 extends Lambda implements Function0<String> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Url$encodedUser$2(SJowARcXwM sJowARcXwM) {
        super(0);
        this.this$0 = sJowARcXwM;
    }

    @Nullable
    public final String invoke() {
        if (this.this$0.OooO0o0() == null) {
            return null;
        }
        if (this.this$0.OooO0o0().length() == 0) {
            return "";
        }
        int length = this.this$0.OooO0O0().R7N8DF4OVS().length() + 3;
        String substring = this.this$0.urlString.substring(length, OooOO0.o00000o0(this.this$0.urlString, new char[]{':', '@'}, length, false));
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
