package com.facebook.bolts;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Task$Companion$whenAllResult$1 implements Continuation<Void, List<? extends TResult>> {
    public final /* synthetic */ Collection HISPj7KHQ7;

    public Task$Companion$whenAllResult$1(Collection collection) {
        this.HISPj7KHQ7 = collection;
    }

    @NotNull
    public List<TResult> then(@NotNull Task<Void> task) {
        C8255OooO0o0.OooOOO0(task, "task");
        Collection<Task> collection = this.HISPj7KHQ7;
        if (collection.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Task result : collection) {
            arrayList.add(result.getResult());
        }
        return arrayList;
    }
}
