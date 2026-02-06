package oOOO0O0O.o0OoO0Oo;

import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar$Behavior;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoO0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5014HISPj7KHQ7 implements View.OnLayoutChangeListener {
    public final /* synthetic */ BottomAppBar$Behavior o0000OO0;

    public C5014HISPj7KHQ7(BottomAppBar$Behavior bottomAppBar$Behavior) {
        this.o0000OO0 = bottomAppBar$Behavior;
    }

    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C2371HISPj7KHQ7.OooOo00(this.o0000OO0.viewRef.get());
        view.removeOnLayoutChangeListener(this);
    }
}
