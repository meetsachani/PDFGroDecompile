package org.koin.core.scope;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.koin.core.definition.Kind;

public final class Scope$declare$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $allowOverride;
    final /* synthetic */ Object $instance;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ List<KClass<?>> $secondaryTypes;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Scope$declare$1(HISPj7KHQ7 hISPj7KHQ7, Object obj, C9249HISPj7KHQ7 hISPj7KHQ72, List<? extends KClass<?>> list, boolean z) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$instance = obj;
        this.$qualifier = hISPj7KHQ72;
        this.$secondaryTypes = list;
        this.$allowOverride = z;
    }

    public final void invoke() {
        this.this$0.OyIbF7L6XB().DxDJysLV5r();
        this.this$0.SJowARcXwM();
        this.this$0.BsUTWEAMAI();
        Kind kind = Kind.Singleton;
        C8255OooO0o0.OoooOoo();
        throw null;
    }
}
