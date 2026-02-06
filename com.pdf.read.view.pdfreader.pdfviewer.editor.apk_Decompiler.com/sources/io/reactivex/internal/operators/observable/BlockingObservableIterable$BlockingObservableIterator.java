package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class BlockingObservableIterable$BlockingObservableIterator<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Iterator<T>, Wja3o2vx62 {
    private static final long serialVersionUID = 6695226475494099826L;
    final Condition condition;
    volatile boolean done;
    volatile Throwable error;
    final Lock lock;
    final C7960HISPj7KHQ7 queue;

    public BlockingObservableIterable$BlockingObservableIterator(int i) {
        this.queue = new C7960HISPj7KHQ7(i);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        signalConsumer();
    }

    public boolean hasNext() {
        while (!isDisposed()) {
            boolean z = this.done;
            boolean isEmpty = this.queue.isEmpty();
            if (z) {
                Throwable th = this.error;
                if (th != null) {
                    throw HISPj7KHQ7.DxDJysLV5r(th);
                } else if (isEmpty) {
                    return false;
                }
            }
            if (!isEmpty) {
                return true;
            }
            try {
                this.lock.lock();
                while (!this.done && this.queue.isEmpty() && !isDisposed()) {
                    this.condition.await();
                }
                this.lock.unlock();
            } catch (InterruptedException e) {
                DisposableHelper.dispose(this);
                signalConsumer();
                throw HISPj7KHQ7.DxDJysLV5r(e);
            } catch (Throwable th2) {
                this.lock.unlock();
                throw th2;
            }
        }
        Throwable th3 = this.error;
        if (th3 == null) {
            return false;
        }
        throw HISPj7KHQ7.DxDJysLV5r(th3);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public T next() {
        if (hasNext()) {
            return this.queue.poll();
        }
        throw new NoSuchElementException();
    }

    public void onComplete() {
        this.done = true;
        signalConsumer();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        signalConsumer();
    }

    public void onNext(T t) {
        this.queue.offer(t);
        signalConsumer();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    public void signalConsumer() {
        this.lock.lock();
        try {
            this.condition.signalAll();
        } finally {
            this.lock.unlock();
        }
    }
}
