package oOOO0O0O.o0OoO0o0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.Oooo0o0.C0631OooOoO;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0ooOOoo.C5659cWbN6pumKk;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OoO0o0.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C5020SJowARcXwM extends C0631OooOoO {
    @Nullable
    private C5659cWbN6pumKk backOrchestrator;
    /* access modifiers changed from: private */
    public BottomSheetBehavior<FrameLayout> behavior;
    /* access modifiers changed from: private */
    public FrameLayout bottomSheet;
    @NonNull
    private C5021Wja3o2vx62 bottomSheetCallback = new C5019R7N8DF4OVS((C7134Wja3o2vx62) this);
    private boolean canceledOnTouchOutside = true;
    private boolean canceledOnTouchOutsideSet;
    private FrameLayout container;
    private CoordinatorLayout coordinator;
    /* access modifiers changed from: private */
    public C5022cWbN6pumKk edgeToEdgeCallback;
    private boolean edgeToEdgeEnabled;
    public boolean o0000OO0 = true;

    public C5020SJowARcXwM(Context context) {
        super(context, R.style.MyBottomSheetDialogTheme);
        DxDJysLV5r().OooOO0(1);
        this.edgeToEdgeEnabled = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    public final void OooO0O0() {
        if (this.container == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, (ViewGroup) null);
            this.container = frameLayout;
            this.coordinator = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.container.findViewById(R.id.design_bottom_sheet);
            this.bottomSheet = frameLayout2;
            BottomSheetBehavior<FrameLayout> Oooo0 = BottomSheetBehavior.Oooo0(frameLayout2);
            this.behavior = Oooo0;
            Oooo0.OooOoo(this.bottomSheetCallback);
            this.behavior.OoooO00(this.o0000OO0);
            this.backOrchestrator = new C5659cWbN6pumKk(this.behavior, this.bottomSheet);
        }
    }

    public final boolean OooO0OO() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.canceledOnTouchOutside = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    public final FrameLayout OooO0Oo(View view, int i, ViewGroup.LayoutParams layoutParams) {
        OooO0O0();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.container.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, coordinatorLayout, false);
        }
        if (this.edgeToEdgeEnabled) {
            FrameLayout frameLayout = this.bottomSheet;
            SJowARcXwM sJowARcXwM = new SJowARcXwM(this, 16);
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0Oo(frameLayout, sJowARcXwM);
        }
        this.bottomSheet.removeAllViews();
        if (layoutParams == null) {
            this.bottomSheet.addView(view);
        } else {
            this.bottomSheet.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new C0463HISPj7KHQ7(this, 8));
        C1550OoooOo0.OooO0o0(this.bottomSheet, new C5016DxDJysLV5r(this, 0));
        this.bottomSheet.setOnTouchListener(new C5015BsUTWEAMAI(0));
        return this.container;
    }

    public final void cancel() {
        if (this.behavior == null) {
            OooO0O0();
        }
        super.cancel();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.edgeToEdgeEnabled && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.container;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.coordinator;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            DxDJysLV5r.OooOoOO(window, !z);
            C5022cWbN6pumKk cwbn6pumkk = this.edgeToEdgeCallback;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.BsUTWEAMAI(window);
            }
        }
        C5659cWbN6pumKk cwbn6pumkk2 = this.backOrchestrator;
        if (cwbn6pumkk2 != null) {
            if (this.o0000OO0) {
                cwbn6pumkk2.Wja3o2vx62(false);
            } else {
                cwbn6pumkk2.eyd3OXAZgV();
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    public final void onDetachedFromWindow() {
        C5022cWbN6pumKk cwbn6pumkk = this.edgeToEdgeCallback;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.BsUTWEAMAI((Window) null);
        }
        C5659cWbN6pumKk cwbn6pumkk2 = this.backOrchestrator;
        if (cwbn6pumkk2 != null) {
            cwbn6pumkk2.eyd3OXAZgV();
        }
    }

    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null && bottomSheetBehavior.o0000o0 == 5) {
            bottomSheetBehavior.OoooO(4);
        }
    }

    public final void setCancelable(boolean z) {
        C5659cWbN6pumKk cwbn6pumkk;
        super.setCancelable(z);
        if (this.o0000OO0 != z) {
            this.o0000OO0 = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.OoooO00(z);
            }
            if (getWindow() != null && (cwbn6pumkk = this.backOrchestrator) != null) {
                if (this.o0000OO0) {
                    cwbn6pumkk.Wja3o2vx62(false);
                } else {
                    cwbn6pumkk.eyd3OXAZgV();
                }
            }
        }
    }

    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.o0000OO0) {
            this.o0000OO0 = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    public final void setContentView(int i) {
        super.setContentView((View) OooO0Oo((View) null, i, (ViewGroup.LayoutParams) null));
    }

    public final void setContentView(View view) {
        super.setContentView((View) OooO0Oo(view, 0, (ViewGroup.LayoutParams) null));
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView((View) OooO0Oo(view, 0, layoutParams));
    }
}
