package oOOO0O0O.o0OO00oo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.login.R;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0OO00oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3963Wja3o2vx62 extends FrameLayout {
    @NotNull
    private final View bodyFrame;
    @NotNull
    private final ImageView bottomArrow;
    @NotNull
    private final ImageView topArrow;
    @NotNull
    private final ImageView xOut;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3963Wja3o2vx62(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        LayoutInflater.from(context).inflate(R.layout.com_facebook_tooltip_bubble, this);
        View findViewById = findViewById(R.id.com_facebook_tooltip_bubble_view_top_pointer);
        C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.topArrow = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.com_facebook_tooltip_bubble_view_bottom_pointer);
        C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        this.bottomArrow = (ImageView) findViewById2;
        View findViewById3 = findViewById(R.id.com_facebook_body_frame);
        C8255OooO0o0.OooOO0o(findViewById3, "findViewById(R.id.com_facebook_body_frame)");
        this.bodyFrame = findViewById3;
        View findViewById4 = findViewById(R.id.com_facebook_button_xout);
        C8255OooO0o0.OooOO0O(findViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        this.xOut = (ImageView) findViewById4;
    }

    public final void BsUTWEAMAI() {
        this.topArrow.setVisibility(4);
        this.bottomArrow.setVisibility(0);
    }

    public final ImageView DxDJysLV5r() {
        return this.xOut;
    }

    public final View HISPj7KHQ7() {
        return this.bodyFrame;
    }

    public final void R7N8DF4OVS() {
        this.topArrow.setVisibility(0);
        this.bottomArrow.setVisibility(4);
    }

    public final ImageView Wja3o2vx62() {
        return this.bottomArrow;
    }

    public final ImageView eyd3OXAZgV() {
        return this.topArrow;
    }
}
