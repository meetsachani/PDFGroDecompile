package oOOO0O0O.oOOOOoOO;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OyIbF7L6XB extends FrameLayout {
    public static final /* synthetic */ int o0000OO0 = 0;
    private final int a = getStatusBarHeight();

    /* renamed from: b  reason: collision with root package name */
    private int f6924b = -1;
    /* access modifiers changed from: private */
    public int c = -1;
    /* access modifiers changed from: private */
    public boolean d = false;
    /* access modifiers changed from: private */
    public List<WeakReference<Object>> e = new ArrayList();
    private SJowARcXwM f;
    private EditText g;

    public OyIbF7L6XB(Activity activity) {
        super(activity);
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(R.dimen._166sdp);
        setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        EditText editText = new EditText(activity);
        this.g = editText;
        editText.setFocusable(true);
        this.g.setFocusableInTouchMode(true);
        this.g.setVisibility(0);
        this.g.setImeOptions(268435456);
        this.g.setInputType(16384);
        addView(this.g);
        activity.getWindow().getDecorView().findViewById(16908290).getViewTreeObserver().addOnGlobalLayoutListener(new cWbN6pumKk(this, activity));
    }

    public static void R7N8DF4OVS(OyIbF7L6XB oyIbF7L6XB) {
        for (WeakReference next : oyIbF7L6XB.e) {
            if (next.get() != null) {
                C2371HISPj7KHQ7.OooOo00(next.get());
                throw null;
            }
        }
    }

    public static int Wja3o2vx62(OyIbF7L6XB oyIbF7L6XB, Activity activity) {
        oyIbF7L6XB.getClass();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return oyIbF7L6XB.getViewPortHeight() - (rect.bottom - rect.top);
    }

    public static void cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB) {
        for (WeakReference next : oyIbF7L6XB.e) {
            if (next.get() != null) {
                C2371HISPj7KHQ7.OooOo00(next.get());
                throw null;
            }
        }
    }

    private int getCachedInset() {
        if (this.f6924b == -1) {
            this.f6924b = getViewInset();
        }
        return this.f6924b;
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private int getViewInset() {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            if (obj == null) {
                return 0;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("mStableInsets");
            declaredField2.setAccessible(true);
            return ((Rect) declaredField2.get(obj)).bottom;
        } catch (Exception unused) {
            return 0;
        }
    }

    private int getViewPortHeight() {
        return (getRootView().getHeight() - this.a) - getCachedInset();
    }

    public EditText getInputTrap() {
        return this.g;
    }

    public int getKeyboardHeight() {
        return this.c;
    }

    public void setKeyboardHeightListener(SJowARcXwM sJowARcXwM) {
    }
}
