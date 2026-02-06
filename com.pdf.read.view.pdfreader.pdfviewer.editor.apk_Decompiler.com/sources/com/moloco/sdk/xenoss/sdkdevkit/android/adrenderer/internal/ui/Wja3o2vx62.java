package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.facebook.cWbN6pumKk;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends FrameLayout {
    public final ImageButton o0000OO;
    public final OooOOOO o0000OO0;
    public Function1 o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(OooOOOO oooOOOO, Context context) {
        super(context, (AttributeSet) null, 0);
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        C8255OooO0o0.OooOOO0(context, "context");
        this.o0000OO0 = oooOOOO;
        ImageButton imageButton = new ImageButton(context);
        float f = (float) 12;
        imageButton.setLayoutParams(new FrameLayout.LayoutParams((int) (context.getResources().getDisplayMetrics().density * f), (int) (f * context.getResources().getDisplayMetrics().density)));
        imageButton.setImageResource(R.drawable.info_badge);
        imageButton.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageButton.setClipToOutline(true);
        imageButton.setBackground((Drawable) null);
        imageButton.setOnClickListener(new cWbN6pumKk(this, 4));
        this.o0000OO = imageButton;
        addView(imageButton);
        imageButton.setContentDescription("Ad Badge");
        imageButton.setTag("Ad Badge");
    }

    @NotNull
    public final ImageButton getAdButton() {
        return this.o0000OO;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            float f = getResources().getDisplayMetrics().density;
            int[] iArr = new int[2];
            ImageButton imageButton = this.o0000OO;
            imageButton.getLocationOnScreen(iArr);
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(a$a$c$a.AD_BADGE, new R7N8DF4OVS(((float) iArr[0]) / f, ((float) iArr[1]) / f), new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.cWbN6pumKk(((float) imageButton.getWidth()) / f, ((float) imageButton.getHeight()) / f));
            Function1 function1 = this.o0000OOO;
            if (function1 != null) {
                function1.invoke(eyd3oxazgv);
            }
        }
    }

    public final void setOnButtonRenderedListener(@NotNull Function1<? super eyd3OXAZgV, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.o0000OOO = function1;
    }

    public final void setPrivacyUrl(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        this.o0000OO.setOnClickListener(new HISPj7KHQ7(0, this, str));
    }
}
