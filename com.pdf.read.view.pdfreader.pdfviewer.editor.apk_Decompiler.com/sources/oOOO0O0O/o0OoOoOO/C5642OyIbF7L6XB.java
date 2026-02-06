package oOOO0O0O.o0oOoOoo;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.cWbN6pumKk;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.C1582Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o00oOoo0.C3185OooOO0;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOOoO.C5082eyd3OXAZgV;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o0oOoOoo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5642OyIbF7L6XB extends C5631OooO0o0 {
    private static final int DEFAULT_ANIMATION_FADE_IN_DURATION = 67;
    private static final int DEFAULT_ANIMATION_FADE_OUT_DURATION = 50;
    private static final boolean IS_LOLLIPOP = true;
    @Nullable
    private AccessibilityManager accessibilityManager;
    private final int animationFadeInDuration;
    @NonNull
    private final TimeInterpolator animationFadeInterpolator;
    private final int animationFadeOutDuration;
    @Nullable
    private AutoCompleteTextView autoCompleteTextView;
    private long dropdownPopupActivatedAt = Long.MAX_VALUE;
    private boolean dropdownPopupDirty;
    private boolean editTextHasFocus;
    /* access modifiers changed from: private */
    public ValueAnimator fadeInAnim;
    private ValueAnimator fadeOutAnim;
    private boolean isEndIconChecked;
    private final View.OnFocusChangeListener onEditTextFocusChangeListener = new C5082eyd3OXAZgV(this, 2);
    private final View.OnClickListener onIconClickListener = new cWbN6pumKk(this, 22);
    private final C1582Wja3o2vx62 touchExplorationStateChangeListener = new C4762BsUTWEAMAI(this, 13);

    public C5642OyIbF7L6XB(C5629OooO0Oo oooO0Oo) {
        super(oooO0Oo);
        this.animationFadeInDuration = C5654OooO0O0.eyd3OXAZgV(oooO0Oo.getContext(), R.attr.motionDurationShort3, 67);
        this.animationFadeOutDuration = C5654OooO0O0.eyd3OXAZgV(oooO0Oo.getContext(), R.attr.motionDurationShort3, 50);
        this.animationFadeInterpolator = C5654OooO0O0.DxDJysLV5r(oooO0Oo.getContext(), R.attr.motionEasingLinearInterpolator, C5010HISPj7KHQ7.HISPj7KHQ7);
    }

    public static /* synthetic */ void OooOO0O(C5642OyIbF7L6XB oyIbF7L6XB) {
        boolean isPopupShowing = oyIbF7L6XB.autoCompleteTextView.isPopupShowing();
        oyIbF7L6XB.OooOOOo(isPopupShowing);
        oyIbF7L6XB.dropdownPopupDirty = isPopupShowing;
    }

    public static void OooOO0o(C5642OyIbF7L6XB oyIbF7L6XB, boolean z) {
        AutoCompleteTextView autoCompleteTextView2 = oyIbF7L6XB.autoCompleteTextView;
        if (autoCompleteTextView2 != null && !C8253OooO0Oo.OooOo0O(autoCompleteTextView2)) {
            int i = z ? 2 : 1;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            oyIbF7L6XB.DxDJysLV5r.setImportantForAccessibility(i);
        }
    }

    public static void OooOOO(C5642OyIbF7L6XB oyIbF7L6XB, MotionEvent motionEvent) {
        oyIbF7L6XB.getClass();
        if (motionEvent.getAction() == 1) {
            long currentTimeMillis = System.currentTimeMillis() - oyIbF7L6XB.dropdownPopupActivatedAt;
            if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                oyIbF7L6XB.dropdownPopupDirty = false;
            }
            oyIbF7L6XB.OooOOo0();
            oyIbF7L6XB.OooOOo();
        }
    }

    public static /* synthetic */ void OooOOO0(C5642OyIbF7L6XB oyIbF7L6XB, boolean z) {
        oyIbF7L6XB.editTextHasFocus = z;
        oyIbF7L6XB.OooO0oo();
        if (!z) {
            oyIbF7L6XB.OooOOOo(false);
            oyIbF7L6XB.dropdownPopupDirty = false;
        }
    }

    public final View.OnFocusChangeListener BsUTWEAMAI() {
        return this.onEditTextFocusChangeListener;
    }

    public final int DxDJysLV5r() {
        return IS_LOLLIPOP ? R.drawable.mtrl_dropdown_arrow : R.drawable.mtrl_ic_arrow_drop_down;
    }

    public final void HISPj7KHQ7() {
        if (this.accessibilityManager.isTouchExplorationEnabled() && C8253OooO0Oo.OooOo0O(this.autoCompleteTextView) && !this.DxDJysLV5r.hasFocus()) {
            this.autoCompleteTextView.dismissDropDown();
        }
        this.autoCompleteTextView.post(new C4299cWbN6pumKk(this, 17));
    }

    public final void OooO() {
        int i = this.animationFadeInDuration;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setInterpolator(this.animationFadeInterpolator);
        ofFloat.setDuration((long) i);
        ofFloat.addUpdateListener(new C3185OooOO0(this, 4));
        this.fadeInAnim = ofFloat;
        int i2 = this.animationFadeOutDuration;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat2.setInterpolator(this.animationFadeInterpolator);
        ofFloat2.setDuration((long) i2);
        ofFloat2.addUpdateListener(new C3185OooOO0(this, 4));
        this.fadeOutAnim = ofFloat2;
        ofFloat2.addListener(new C0385OooOo0O(this, 10));
        this.accessibilityManager = (AccessibilityManager) this.eyd3OXAZgV.getSystemService("accessibility");
    }

    public final boolean OooO00o() {
        return this.editTextHasFocus;
    }

    public final boolean OooO0OO() {
        return this.isEndIconChecked;
    }

    public final void OooO0Oo(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView2 = (AutoCompleteTextView) editText;
            this.autoCompleteTextView = autoCompleteTextView2;
            autoCompleteTextView2.setOnTouchListener(new C5646cWbN6pumKk(this, 0));
            if (IS_LOLLIPOP) {
                this.autoCompleteTextView.setOnDismissListener(new C5644SJowARcXwM(this));
            }
            this.autoCompleteTextView.setThreshold(0);
            TextInputLayout textInputLayout = this.HISPj7KHQ7;
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!C8253OooO0Oo.OooOo0O(editText) && this.accessibilityManager.isTouchExplorationEnabled()) {
                int i = C1550OoooOo0.HISPj7KHQ7;
                this.DxDJysLV5r.setImportantForAccessibility(2);
            }
            textInputLayout.setEndIconVisible(true);
            return;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public final void OooO0o(AccessibilityEvent accessibilityEvent) {
        if (this.accessibilityManager.isEnabled() && !C8253OooO0Oo.OooOo0O(this.autoCompleteTextView)) {
            boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.isEndIconChecked && !this.autoCompleteTextView.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z) {
                OooOOo0();
                OooOOo();
            }
        }
    }

    public final void OooO0o0(R7N8DF4OVS r7n8df4ovs) {
        if (!C8253OooO0Oo.OooOo0O(this.autoCompleteTextView)) {
            r7n8df4ovs.OooOoOO(Spinner.class.getName());
        }
        if (r7n8df4ovs.OooOOo0()) {
            r7n8df4ovs.Oooo0oO((String) null);
        }
    }

    public final void OooOO0() {
        AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        if (autoCompleteTextView2 != null) {
            autoCompleteTextView2.setOnTouchListener((View.OnTouchListener) null);
            if (IS_LOLLIPOP) {
                this.autoCompleteTextView.setOnDismissListener((AutoCompleteTextView.OnDismissListener) null);
            }
        }
    }

    public final void OooOOOo(boolean z) {
        if (this.isEndIconChecked != z) {
            this.isEndIconChecked = z;
            this.fadeInAnim.cancel();
            this.fadeOutAnim.start();
        }
    }

    public final void OooOOo() {
        this.dropdownPopupDirty = true;
        this.dropdownPopupActivatedAt = System.currentTimeMillis();
    }

    public final void OooOOo0() {
        if (this.autoCompleteTextView != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.dropdownPopupActivatedAt;
            if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                this.dropdownPopupDirty = false;
            }
            if (!this.dropdownPopupDirty) {
                if (IS_LOLLIPOP) {
                    OooOOOo(!this.isEndIconChecked);
                } else {
                    this.isEndIconChecked = !this.isEndIconChecked;
                    OooO0oo();
                }
                if (this.isEndIconChecked) {
                    this.autoCompleteTextView.requestFocus();
                    this.autoCompleteTextView.showDropDown();
                    return;
                }
                this.autoCompleteTextView.dismissDropDown();
                return;
            }
            this.dropdownPopupDirty = false;
        }
    }

    public final boolean OyIbF7L6XB(int i) {
        return i != 0;
    }

    public final View.OnClickListener R7N8DF4OVS() {
        return this.onIconClickListener;
    }

    public final C1582Wja3o2vx62 SJowARcXwM() {
        return this.touchExplorationStateChangeListener;
    }

    public final int eyd3OXAZgV() {
        return R.string.exposed_dropdown_menu_content_description;
    }
}
