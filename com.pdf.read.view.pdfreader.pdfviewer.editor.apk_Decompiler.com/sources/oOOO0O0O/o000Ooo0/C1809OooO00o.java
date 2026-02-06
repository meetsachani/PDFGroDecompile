package oOOO0O0O.o000ooO0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import oOOO0O0O.o000oo0o.C1776OooOOo;

/* renamed from: oOOO0O0O.o000ooO0.OooO00o  reason: case insensitive filesystem */
public final class C1809OooO00o implements KeyListener {
    private final C1815OyIbF7L6XB mEmojiCompatHandleKeyDownHelper;
    private final KeyListener mKeyListener;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o000ooO0.OyIbF7L6XB, java.lang.Object] */
    public C1809OooO00o(KeyListener keyListener) {
        ? obj = new Object();
        this.mKeyListener = keyListener;
        this.mEmojiCompatHandleKeyDownHelper = obj;
    }

    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.mKeyListener.clearMetaKeyState(view, editable, i);
    }

    public final int getInputType() {
        return this.mKeyListener.getInputType();
    }

    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean z;
        this.mEmojiCompatHandleKeyDownHelper.getClass();
        if (i != 67 ? i != 112 ? false : C1776OooOOo.HISPj7KHQ7(editable, keyEvent, true) : C1776OooOOo.HISPj7KHQ7(editable, keyEvent, false)) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z = true;
        } else {
            z = false;
        }
        return z || this.mKeyListener.onKeyDown(view, editable, i, keyEvent);
    }

    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.mKeyListener.onKeyOther(view, editable, keyEvent);
    }

    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.mKeyListener.onKeyUp(view, editable, i, keyEvent);
    }
}
