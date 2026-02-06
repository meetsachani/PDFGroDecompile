package androidx.compose.ui.platform;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.ui.platform.OooOO0o  reason: case insensitive filesystem */
public final class C0352OooOO0o implements C3001OooO0OO, LifecycleEventObserver {
    /* access modifiers changed from: private */
    public Lifecycle addedToLifecycle;
    /* access modifiers changed from: private */
    public boolean disposed;
    /* access modifiers changed from: private */
    public Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> lastContent = OyIbF7L6XB.HISPj7KHQ7;
    private final C3001OooO0OO original;
    private final eyd3OXAZgV owner;

    public C0352OooOO0o(eyd3OXAZgV eyd3oxazgv, C3005OooO0oO oooO0oO) {
        this.owner = eyd3oxazgv;
        this.original = oooO0oO;
    }

    public final boolean BsUTWEAMAI() {
        return this.original.BsUTWEAMAI();
    }

    public final eyd3OXAZgV SJowARcXwM() {
        return this.owner;
    }

    public final void Wja3o2vx62(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "content");
        this.owner.setOnViewTreeOwnersAvailable(new WrappedComposition$setContent$1(this, function2));
    }

    public final C3001OooO0OO cWbN6pumKk() {
        return this.original;
    }

    public final void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(R.id.wrapped_composition_tag, (Object) null);
            Lifecycle lifecycle = this.addedToLifecycle;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        }
        this.original.dispose();
    }

    public final boolean isDisposed() {
        return this.original.isDisposed();
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "source");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else if (event == Lifecycle.Event.ON_CREATE && !this.disposed) {
            Wja3o2vx62(this.lastContent);
        }
    }
}
