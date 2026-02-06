package io.reactivex.rxjava3.internal.queue;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;

public final class HISPj7KHQ7 implements C8135BsUTWEAMAI {
    private final AtomicReference<MpscLinkedQueue$LinkedQueueNode<Object>> consumerNode;
    private final AtomicReference<MpscLinkedQueue$LinkedQueueNode<Object>> producerNode;

    public HISPj7KHQ7() {
        AtomicReference<MpscLinkedQueue$LinkedQueueNode<Object>> atomicReference = new AtomicReference<>();
        this.producerNode = atomicReference;
        AtomicReference<MpscLinkedQueue$LinkedQueueNode<Object>> atomicReference2 = new AtomicReference<>();
        this.consumerNode = atomicReference2;
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = new MpscLinkedQueue$LinkedQueueNode();
        atomicReference2.lazySet(mpscLinkedQueue$LinkedQueueNode);
        MpscLinkedQueue$LinkedQueueNode andSet = atomicReference.getAndSet(mpscLinkedQueue$LinkedQueueNode);
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void clear() {
        /*
            r1 = this;
        L_0x0000:
            java.lang.Object r0 = r1.poll()
            if (r0 == 0) goto L_0x000d
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L_0x000d
            goto L_0x0000
        L_0x000d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.queue.HISPj7KHQ7.clear():void");
    }

    public final boolean isEmpty() {
        return this.consumerNode.get() == this.producerNode.get();
    }

    public final boolean offer(Object obj) {
        if (obj != null) {
            MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = new MpscLinkedQueue$LinkedQueueNode(obj);
            this.producerNode.getAndSet(mpscLinkedQueue$LinkedQueueNode).soNext(mpscLinkedQueue$LinkedQueueNode);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public final Object poll() {
        MpscLinkedQueue$LinkedQueueNode lvNext;
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = this.consumerNode.get();
        MpscLinkedQueue$LinkedQueueNode lvNext2 = mpscLinkedQueue$LinkedQueueNode.lvNext();
        if (lvNext2 != null) {
            Object andNullValue = lvNext2.getAndNullValue();
            this.consumerNode.lazySet(lvNext2);
            return andNullValue;
        } else if (mpscLinkedQueue$LinkedQueueNode == this.producerNode.get()) {
            return null;
        } else {
            do {
                lvNext = mpscLinkedQueue$LinkedQueueNode.lvNext();
            } while (lvNext == null);
            Object andNullValue2 = lvNext.getAndNullValue();
            this.consumerNode.lazySet(lvNext);
            return andNullValue2;
        }
    }
}
