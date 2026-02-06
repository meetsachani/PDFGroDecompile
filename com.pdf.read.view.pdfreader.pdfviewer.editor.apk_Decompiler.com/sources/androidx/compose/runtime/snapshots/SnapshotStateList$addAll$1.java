package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class SnapshotStateList$addAll$1 extends Lambda implements Function1<List<Object>, Boolean> {
    final /* synthetic */ Collection<Object> $elements;
    final /* synthetic */ int $index;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateList$addAll$1(int i, Collection<Object> collection) {
        super(1);
        this.$index = i;
        this.$elements = collection;
    }

    public final Boolean invoke(List<Object> list) {
        return Boolean.valueOf(list.addAll(this.$index, this.$elements));
    }
}
