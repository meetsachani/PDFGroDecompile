package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OoooO0.C0671OooO0oo;
import oOOO0O0O.OoooO0.o00000;

public class SearchView$SearchAutoComplete extends C0671OooO0oo {
    private boolean mHasPendingShowSoftInputRequest;
    private o00000 mSearchView;
    private int mThreshold = getThreshold();
    public final C0404OooO0Oo o0000OO0 = new C0404OooO0Oo((Object) this, 8);

    public SearchView$SearchAutoComplete(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private int getSearchViewTextMinWidthDp() {
        Configuration configuration = getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
            return 256;
        }
        if (i >= 600) {
            return PsExtractor.AUDIO_STREAM;
        }
        if (i < 640 || i2 < 480) {
            return 160;
        }
        return PsExtractor.AUDIO_STREAM;
    }

    public final void HISPj7KHQ7() {
        if (this.mHasPendingShowSoftInputRequest) {
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
            this.mHasPendingShowSoftInputRequest = false;
        }
    }

    public final boolean enoughToFilter() {
        return this.mThreshold <= 0 || super.enoughToFilter();
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.mHasPendingShowSoftInputRequest) {
            C0404OooO0Oo oooO0Oo = this.o0000OO0;
            removeCallbacks(oooO0Oo);
            post(oooO0Oo);
        }
        return onCreateInputConnection;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
    }

    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        throw null;
    }

    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            } else if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    throw null;
                }
            }
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            throw null;
        }
    }

    public final void performCompletion() {
    }

    public final void replaceText(CharSequence charSequence) {
    }

    public void setImeVisibility(boolean z) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        C0404OooO0Oo oooO0Oo = this.o0000OO0;
        if (!z) {
            this.mHasPendingShowSoftInputRequest = false;
            removeCallbacks(oooO0Oo);
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        } else if (inputMethodManager.isActive(this)) {
            this.mHasPendingShowSoftInputRequest = false;
            removeCallbacks(oooO0Oo);
            inputMethodManager.showSoftInput(this, 0);
        } else {
            this.mHasPendingShowSoftInputRequest = true;
        }
    }

    public void setSearchView(o00000 o00000) {
    }

    public void setThreshold(int i) {
        super.setThreshold(i);
        this.mThreshold = i;
    }
}
