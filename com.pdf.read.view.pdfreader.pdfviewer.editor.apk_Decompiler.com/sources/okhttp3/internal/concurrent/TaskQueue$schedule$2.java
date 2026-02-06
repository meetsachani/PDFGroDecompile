package okhttp3.internal.concurrent;

import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class TaskQueue$schedule$2 extends Task {
    final /* synthetic */ Function0<Long> $block;
    final /* synthetic */ String $name;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TaskQueue$schedule$2(String str, Function0<Long> function0) {
        super(str, false, 2, (C8263OyIbF7L6XB) null);
        this.$name = str;
        this.$block = function0;
    }

    public long runOnce() {
        return this.$block.invoke().longValue();
    }
}
