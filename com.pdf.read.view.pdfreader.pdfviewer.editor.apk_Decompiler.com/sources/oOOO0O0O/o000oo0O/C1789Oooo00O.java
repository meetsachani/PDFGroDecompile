package oOOO0O0O.o000oo0o;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* renamed from: oOOO0O0O.o000oo0o.Oooo00O  reason: case insensitive filesystem */
public final class C1789Oooo00O implements Spannable {
    private Spannable mDelegate;
    private boolean mSafeToWrite = false;

    public C1789Oooo00O(Spannable spannable) {
        this.mDelegate = spannable;
    }

    public final Spannable HISPj7KHQ7() {
        return this.mDelegate;
    }

    public final char charAt(int i) {
        return this.mDelegate.charAt(i);
    }

    public final IntStream chars() {
        return this.mDelegate.chars();
    }

    public final IntStream codePoints() {
        return this.mDelegate.codePoints();
    }

    public final int getSpanEnd(Object obj) {
        return this.mDelegate.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        return this.mDelegate.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        return this.mDelegate.getSpanStart(obj);
    }

    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.mDelegate.getSpans(i, i2, cls);
    }

    public final int length() {
        return this.mDelegate.length();
    }

    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.mDelegate.nextSpanTransition(i, i2, cls);
    }

    public final void removeSpan(Object obj) {
        Spannable spannable = this.mDelegate;
        if (!this.mSafeToWrite && (spannable instanceof PrecomputedText)) {
            this.mDelegate = new SpannableString(spannable);
        }
        this.mSafeToWrite = true;
        this.mDelegate.removeSpan(obj);
    }

    public final void setSpan(Object obj, int i, int i2, int i3) {
        Spannable spannable = this.mDelegate;
        if (!this.mSafeToWrite && (spannable instanceof PrecomputedText)) {
            this.mDelegate = new SpannableString(spannable);
        }
        this.mSafeToWrite = true;
        this.mDelegate.setSpan(obj, i, i2, i3);
    }

    public final CharSequence subSequence(int i, int i2) {
        return this.mDelegate.subSequence(i, i2);
    }

    public final String toString() {
        return this.mDelegate.toString();
    }

    public C1789Oooo00O(CharSequence charSequence) {
        this.mDelegate = new SpannableString(charSequence);
    }
}
