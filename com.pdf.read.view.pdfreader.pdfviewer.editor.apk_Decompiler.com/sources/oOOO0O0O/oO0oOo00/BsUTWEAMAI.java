package oOOO0O0O.oO0oOo00;

import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI implements C8310OooO00o {
    /* access modifiers changed from: private */
    @NotNull
    public final Function2<CharSequence, Integer, Pair<Integer, Integer>> getNextMatch;
    /* access modifiers changed from: private */
    @NotNull
    public final CharSequence input;
    /* access modifiers changed from: private */
    public final int limit;
    /* access modifiers changed from: private */
    public final int startIndex;

    public BsUTWEAMAI(CharSequence charSequence, int i, int i2, Function2 function2) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        this.input = charSequence;
        this.startIndex = i;
        this.limit = i2;
        this.getNextMatch = function2;
    }

    public final Iterator iterator() {
        return new DxDJysLV5r(this);
    }
}
