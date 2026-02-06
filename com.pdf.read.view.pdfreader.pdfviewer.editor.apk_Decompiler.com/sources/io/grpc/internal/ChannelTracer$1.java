package io.grpc.internal;

import java.util.ArrayDeque;
import oOOO0O0O.oO00ooOo.C7587Oooo0OO;

class ChannelTracer$1 extends ArrayDeque<C7587Oooo0OO> {
    final /* synthetic */ eyd3OXAZgV this$0;
    final /* synthetic */ int val$maxEvents;

    public ChannelTracer$1(eyd3OXAZgV eyd3oxazgv, int i) {
        this.this$0 = eyd3oxazgv;
        this.val$maxEvents = i;
    }

    public boolean add(C7587Oooo0OO oooo0OO) {
        if (size() == this.val$maxEvents) {
            removeFirst();
        }
        eyd3OXAZgV.HISPj7KHQ7(this.this$0);
        return super.add(oooo0OO);
    }
}
