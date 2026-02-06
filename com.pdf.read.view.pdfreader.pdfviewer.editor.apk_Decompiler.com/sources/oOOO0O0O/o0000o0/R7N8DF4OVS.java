package oOOO0O0O.o0000o0;

import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class R7N8DF4OVS {
    private final Function0<Float> maxValue;
    private final boolean reverseScrolling;
    private final Function0<Float> value;

    public R7N8DF4OVS(Function0 function0, Function0 function02, boolean z) {
        this.value = function0;
        this.maxValue = function02;
        this.reverseScrolling = z;
    }

    public final Function0 HISPj7KHQ7() {
        return this.maxValue;
    }

    public final boolean Wja3o2vx62() {
        return this.reverseScrolling;
    }

    public final Function0 eyd3OXAZgV() {
        return this.value;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollAxisRange(value=");
        sb.append(this.value.invoke().floatValue());
        sb.append(", maxValue=");
        sb.append(this.maxValue.invoke().floatValue());
        sb.append(", reverseScrolling=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.reverseScrolling, ')');
    }
}
