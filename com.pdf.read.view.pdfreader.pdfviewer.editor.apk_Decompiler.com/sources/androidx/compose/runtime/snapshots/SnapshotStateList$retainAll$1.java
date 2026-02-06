package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class SnapshotStateList$retainAll$1 extends Lambda implements Function1<List<Object>, Boolean> {
    final /* synthetic */ Collection<Object> $elements;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateList$retainAll$1(Collection<Object> collection) {
        super(1);
        this.$elements = collection;
    }

    public final Boolean invoke(List<Object> list) {
        return Boolean.valueOf(list.retainAll(this.$elements));
    }
}
