package com.google.common.collect;

import java.util.List;

class Sets$CartesianSet$1 extends ImmutableList<List<Object>> {
    final /* synthetic */ ImmutableList val$axes;

    public Sets$CartesianSet$1(ImmutableList immutableList) {
        this.val$axes = immutableList;
    }

    public boolean isPartialView() {
        return true;
    }

    public int size() {
        return this.val$axes.size();
    }

    public Object writeReplace() {
        return super.writeReplace();
    }

    public List<Object> get(int i) {
        return ((ImmutableSet) this.val$axes.get(i)).asList();
    }
}
