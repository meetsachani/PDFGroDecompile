package androidx.test.espresso;

import android.view.View;
import java.util.List;
import oOOO0O0O.oOOO0OOo.C9221eyd3OXAZgV;

public final class NoMatchingViewException extends RuntimeException {
    /* access modifiers changed from: private */
    public String adapterViewWarning;
    /* access modifiers changed from: private */
    public List<View> adapterViews;
    /* access modifiers changed from: private */
    public boolean includeViewHierarchy;
    /* access modifiers changed from: private */
    public View rootView;
    /* access modifiers changed from: private */
    public C9221eyd3OXAZgV viewMatcher;

    public static class Builder {
    }

    private static String getErrorMessage(Builder builder) {
        throw null;
    }

    public View getRootView() {
        return this.rootView;
    }

    public String getViewMatcherDescription() {
        C9221eyd3OXAZgV eyd3oxazgv = this.viewMatcher;
        return eyd3oxazgv != null ? eyd3oxazgv.toString() : "unknown";
    }

    private NoMatchingViewException(Builder builder) {
        getErrorMessage(builder);
        throw null;
    }
}
