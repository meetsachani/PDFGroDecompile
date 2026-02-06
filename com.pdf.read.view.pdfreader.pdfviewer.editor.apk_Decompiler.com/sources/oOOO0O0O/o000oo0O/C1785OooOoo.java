package oOOO0O0O.o000oo0o;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: oOOO0O0O.o000oo0o.OooOoo  reason: case insensitive filesystem */
public final class C1785OooOoo implements TextWatcher, SpanWatcher {
    private final AtomicInteger mBlockCalls = new AtomicInteger(0);
    public final Object o0000OO0;

    public C1785OooOoo(Object obj) {
        this.o0000OO0 = obj;
    }

    public final void HISPj7KHQ7() {
        this.mBlockCalls.incrementAndGet();
    }

    public final void Wja3o2vx62() {
        this.mBlockCalls.decrementAndGet();
    }

    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.o0000OO0).afterTextChanged(editable);
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.o0000OO0).beforeTextChanged(charSequence, i, i2, i3);
    }

    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if (this.mBlockCalls.get() <= 0 || !(obj instanceof C1778OooOOoo)) {
            ((SpanWatcher) this.o0000OO0).onSpanAdded(spannable, obj, i, i2);
        }
    }

    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
        if (this.mBlockCalls.get() <= 0 || !(obj instanceof C1778OooOOoo)) {
            ((SpanWatcher) this.o0000OO0).onSpanChanged(spannable, obj, i, i2, i3, i4);
        }
    }

    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if (this.mBlockCalls.get() <= 0 || !(obj instanceof C1778OooOOoo)) {
            ((SpanWatcher) this.o0000OO0).onSpanRemoved(spannable, obj, i, i2);
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.o0000OO0).onTextChanged(charSequence, i, i2, i3);
    }
}
