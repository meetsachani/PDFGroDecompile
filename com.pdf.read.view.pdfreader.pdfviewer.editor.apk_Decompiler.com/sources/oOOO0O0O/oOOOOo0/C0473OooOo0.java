package oOOO0O0O.OooOoO0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.supportv1.v7.appcompat.R;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import oOOO0O0O.OooOooo.C0532Oooo00O;
import oOOO0O0O.OooOooo.C0564eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.OooOoO0.OooOo0  reason: case insensitive filesystem */
public final class C0473OooOo0 extends C8258OooOO0 {
    private static final long FADE_IN_DURATION_MS = 200;
    private static final long FADE_OUT_DURATION_MS = 100;
    private static final int INVALID_POSITION = -1;
    private static final String TAG = "WindowDecorActionBar";
    private static final Interpolator sHideInterpolator = new AccelerateInterpolator();
    private static final Interpolator sShowInterpolator = new DecelerateInterpolator();
    public final boolean HISPj7KHQ7 = true;
    private Activity mActivity;
    private int mCurWindowVisibility = 0;
    private Dialog mDialog;
    private boolean mDisplayHomeAsUpSet;
    private boolean mHasEmbeddedTabs;
    private boolean mLastMenuVisibility;
    private ArrayList<Object> mMenuVisibilityListeners = new ArrayList<>();
    private boolean mNowShowing = true;
    private int mSavedTabPosition = -1;
    private OooOo00 mSelectedTab;
    private boolean mShowHideAnimationEnabled;
    private boolean mShowingForMode;
    private ArrayList<OooOo00> mTabs = new ArrayList<>();
    private Context mThemedContext;

    public C0473OooOo0(Activity activity) {
        new C0472OooOOoo(this, 0);
        new C0472OooOOoo(this, 1);
        this.mActivity = activity;
        Oooo00O(activity.getWindow().getDecorView());
        throw null;
    }

    public final void Oooo00O(View view) {
        C2371HISPj7KHQ7.OooOOo(view.findViewById(R.id.decor_content_parent));
        View findViewById = view.findViewById(R.id.action_bar);
        if (!(findViewById instanceof C0532Oooo00O)) {
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
        }
        C0532Oooo00O oooo00O = (C0532Oooo00O) findViewById;
        C0564eyd3OXAZgV eyd3oxazgv = (C0564eyd3OXAZgV) view.findViewById(R.id.action_context_bar);
        C2371HISPj7KHQ7.OooOOo(view.findViewById(R.id.action_bar_container));
        throw new IllegalStateException(C0473OooOo0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public C0473OooOo0(Dialog dialog) {
        new C0472OooOOoo(this, 0);
        new C0472OooOOoo(this, 1);
        this.mDialog = dialog;
        Oooo00O(dialog.getWindow().getDecorView());
        throw null;
    }
}
