package oOOO0O0O.o0Oo0OOo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.google.common.collect.ImmutableList;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooO0O0;
import oOOO0O0O.o0Oo0OoO.C4697OooOOOO;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOoO0  reason: case insensitive filesystem */
public final class C4611OooOoO0 extends FrameLayout implements C4588HISPj7KHQ7 {
    private static final int SURFACE_TYPE_NONE = 0;
    private static final int SURFACE_TYPE_SPHERICAL_GL_SURFACE_VIEW = 3;
    private static final int SURFACE_TYPE_SURFACE_VIEW = 1;
    private static final int SURFACE_TYPE_TEXTURE_VIEW = 2;
    private static final int SURFACE_TYPE_VIDEO_DECODER_GL_SURFACE_VIEW = 4;
    @Nullable
    private final FrameLayout adOverlayFrameLayout;
    @Nullable
    private final ImageView artworkView;
    @Nullable
    private final View bufferingView;
    private final C4608OooOo0O componentListener;
    @Nullable
    private final AspectRatioFrameLayout contentFrame;
    @Nullable
    private final C4603OooOOOo controller;
    private boolean controllerAutoShow;
    /* access modifiers changed from: private */
    public boolean controllerHideDuringAds;
    private boolean controllerHideOnTouch;
    private int controllerShowTimeoutMs;
    @Nullable
    private C4609OooOo0o controllerVisibilityListener;
    @Nullable
    private CharSequence customErrorMessage;
    @Nullable
    private Drawable defaultArtwork;
    @Nullable
    private OooO0O0 errorMessageProvider;
    @Nullable
    private final TextView errorMessageView;
    @Nullable
    private OooOo fullscreenButtonClickListener;
    private boolean isTouching;
    private boolean keepContentOnPlayerReset;
    @Nullable
    private OooOOOO legacyControllerVisibilityListener;
    @Nullable
    private final FrameLayout overlayFrameLayout;
    /* access modifiers changed from: private */
    @Nullable
    public C4209o0ooOO0 player;
    private int showBuffering;
    /* access modifiers changed from: private */
    @Nullable
    public final View shutterView;
    /* access modifiers changed from: private */
    @Nullable
    public final SubtitleView subtitleView;
    @Nullable
    private final View surfaceView;
    private final boolean surfaceViewIgnoresVideoAspectRatio;
    /* access modifiers changed from: private */
    public int textureViewRotation;
    private boolean useArtwork;
    private boolean useController;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4611OooOoO0(Context context) {
        super(context, (AttributeSet) null, 0);
        boolean z = false;
        C4608OooOo0O oooOo0O = new C4608OooOo0O(this);
        this.componentListener = oooOo0O;
        if (isInEditMode()) {
            this.contentFrame = null;
            this.shutterView = null;
            this.surfaceView = null;
            this.surfaceViewIgnoresVideoAspectRatio = false;
            this.artworkView = null;
            this.subtitleView = null;
            this.bufferingView = null;
            this.errorMessageView = null;
            this.controller = null;
            this.adOverlayFrameLayout = null;
            this.overlayFrameLayout = null;
            ImageView imageView = new ImageView(context);
            if (C4650Oooo0o0.HISPj7KHQ7 >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(resources.getDrawable(2131231256, (Resources.Theme) null));
                imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, (Resources.Theme) null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(resources2.getDrawable(2131231256));
                imageView.setBackgroundColor(resources2.getColor(R.color.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        LayoutInflater.from(context).inflate(R.layout.exo_styled_player_view, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.contentFrame = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(0);
        }
        this.shutterView = findViewById(R.id.exo_shutter);
        if (aspectRatioFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            SurfaceView surfaceView2 = new SurfaceView(context);
            this.surfaceView = surfaceView2;
            surfaceView2.setLayoutParams(layoutParams);
            surfaceView2.setOnClickListener(oooOo0O);
            surfaceView2.setClickable(false);
            aspectRatioFrameLayout.addView(surfaceView2, 0);
        } else {
            this.surfaceView = null;
        }
        this.surfaceViewIgnoresVideoAspectRatio = false;
        this.adOverlayFrameLayout = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.overlayFrameLayout = (FrameLayout) findViewById(R.id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.artworkView = imageView2;
        this.useArtwork = imageView2 != null;
        SubtitleView subtitleView2 = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.subtitleView = subtitleView2;
        if (subtitleView2 != null) {
            subtitleView2.HISPj7KHQ7();
            subtitleView2.Wja3o2vx62();
        }
        View findViewById = findViewById(R.id.exo_buffering);
        this.bufferingView = findViewById;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        this.showBuffering = 0;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.errorMessageView = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C4603OooOOOo oooOOOo = (C4603OooOOOo) findViewById(R.id.exo_controller);
        View findViewById2 = findViewById(R.id.exo_controller_placeholder);
        if (oooOOOo != null) {
            this.controller = oooOOOo;
        } else if (findViewById2 != null) {
            C4603OooOOOo oooOOOo2 = new C4603OooOOOo(context);
            this.controller = oooOOOo2;
            oooOOOo2.setId(R.id.exo_controller);
            oooOOOo2.setLayoutParams(findViewById2.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById2.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById2);
            viewGroup.removeView(findViewById2);
            viewGroup.addView(oooOOOo2, indexOfChild);
        } else {
            this.controller = null;
        }
        C4603OooOOOo oooOOOo3 = this.controller;
        this.controllerShowTimeoutMs = oooOOOo3 != null ? 5000 : 0;
        this.controllerHideOnTouch = true;
        this.controllerAutoShow = true;
        this.controllerHideDuringAds = true;
        this.useController = oooOOOo3 != null ? true : z;
        if (oooOOOo3 != null) {
            oooOOOo3.OooOooO();
            this.controller.OooOoO0(oooOo0O);
        }
        setClickable(true);
        OooO();
    }

    public static void BsUTWEAMAI(C4611OooOoO0 oooOoO0) {
        if (!oooOoO0.OyIbF7L6XB() || !oooOoO0.controllerHideDuringAds) {
            oooOoO0.OooO00o(false);
        } else {
            oooOoO0.SJowARcXwM();
        }
    }

    public static void cWbN6pumKk(TextureView textureView, int i) {
        Matrix matrix = new Matrix();
        float width = (float) textureView.getWidth();
        float height = (float) textureView.getHeight();
        if (!(width == 0.0f || height == 0.0f || i == 0)) {
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            matrix.postRotate((float) i, f, f2);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f, f2);
        }
        textureView.setTransform(matrix);
    }

    public final void OooO() {
        C4603OooOOOo oooOOOo = this.controller;
        String str = null;
        if (oooOOOo == null || !this.useController) {
            setContentDescription((CharSequence) null);
        } else if (oooOOOo.OooOooo()) {
            if (this.controllerHideOnTouch) {
                str = getResources().getString(R.string.exo_controls_hide);
            }
            setContentDescription(str);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    public final void OooO00o(boolean z) {
        if ((!OyIbF7L6XB() || !this.controllerHideDuringAds) && OooOO0o()) {
            int i = 0;
            boolean z2 = this.controller.OooOooo() && this.controller.getShowTimeoutMs() <= 0;
            boolean OooO0o0 = OooO0o0();
            if ((z || z2 || OooO0o0) && OooOO0o()) {
                C4603OooOOOo oooOOOo = this.controller;
                if (!OooO0o0) {
                    i = this.controllerShowTimeoutMs;
                }
                oooOOOo.setShowTimeoutMs(i);
                this.controller.Oooo0O0();
            }
        }
    }

    public final void OooO0O0() {
        View view = this.surfaceView;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    public final void OooO0OO() {
        View view = this.surfaceView;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    public final boolean OooO0Oo(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f = ((float) intrinsicWidth) / ((float) intrinsicHeight);
                AspectRatioFrameLayout aspectRatioFrameLayout = this.contentFrame;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f);
                }
                this.artworkView.setImageDrawable(drawable);
                this.artworkView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final void OooO0o() {
        if (OooOO0o() && this.player != null) {
            if (!this.controller.OooOooo()) {
                OooO00o(true);
            } else if (this.controllerHideOnTouch) {
                this.controller.OooOoo();
            }
        }
    }

    public final boolean OooO0o0() {
        C4209o0ooOO0 o0oooo0 = this.player;
        if (o0oooo0 == null) {
            return true;
        }
        int o00Ooo = ((C4159OooOo0o) o0oooo0).o00Ooo();
        if (this.controllerAutoShow && !((C4159OooOo0o) this.player).Oooooo().OooO0oo()) {
            if (o00Ooo == 1 || o00Ooo == 4) {
                return true;
            }
            C4209o0ooOO0 o0oooo02 = this.player;
            o0oooo02.getClass();
            if (!((C4159OooOo0o) o0oooo02).o00O0O()) {
                return true;
            }
        }
        return false;
    }

    public final void OooO0oO() {
        C4209o0ooOO0 o0oooo0 = this.player;
        C4697OooOOOO o0Oo0oo = o0oooo0 != null ? ((C4159OooOo0o) o0oooo0).o0Oo0oo() : C4697OooOOOO.o0000Oo0;
        int i = o0Oo0oo.o0000OO0;
        float f = 0.0f;
        int i2 = o0Oo0oo.o0000OO;
        float f2 = (i2 == 0 || i == 0) ? 0.0f : (((float) i) * o0Oo0oo.o0000OOo) / ((float) i2);
        View view = this.surfaceView;
        if (view instanceof TextureView) {
            int i3 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            int i4 = o0Oo0oo.o0000OOO;
            if (i3 > 0 && (i4 == 90 || i4 == 270)) {
                f2 = 1.0f / f2;
            }
            if (this.textureViewRotation != 0) {
                view.removeOnLayoutChangeListener(this.componentListener);
            }
            this.textureViewRotation = i4;
            if (i4 != 0) {
                this.surfaceView.addOnLayoutChangeListener(this.componentListener);
            }
            cWbN6pumKk((TextureView) this.surfaceView, this.textureViewRotation);
        }
        AspectRatioFrameLayout aspectRatioFrameLayout = this.contentFrame;
        if (!this.surfaceViewIgnoresVideoAspectRatio) {
            f = f2;
        }
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (((oOOO0O0O.o0OOo0O.C4159OooOo0o) r4.player).o00O0O() == false) goto L_0x0024;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo() {
        /*
            r4 = this;
            android.view.View r0 = r4.bufferingView
            if (r0 == 0) goto L_0x002f
            oOOO0O0O.o0OOo0O.o0ooOO0 r0 = r4.player
            r1 = 0
            if (r0 == 0) goto L_0x0024
            oOOO0O0O.o0OOo0O.OooOo0o r0 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r0
            int r0 = r0.o00Ooo()
            r2 = 2
            if (r0 != r2) goto L_0x0024
            int r0 = r4.showBuffering
            r3 = 1
            if (r0 == r2) goto L_0x0025
            if (r0 != r3) goto L_0x0024
            oOOO0O0O.o0OOo0O.o0ooOO0 r0 = r4.player
            oOOO0O0O.o0OOo0O.OooOo0o r0 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r0
            boolean r0 = r0.o00O0O()
            if (r0 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r3 = r1
        L_0x0025:
            android.view.View r0 = r4.bufferingView
            if (r3 == 0) goto L_0x002a
            goto L_0x002c
        L_0x002a:
            r1 = 8
        L_0x002c:
            r0.setVisibility(r1)
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4611OooOoO0.OooO0oo():void");
    }

    public final void OooOO0() {
        TextView textView = this.errorMessageView;
        if (textView != null) {
            CharSequence charSequence = this.customErrorMessage;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.errorMessageView.setVisibility(0);
                return;
            }
            C4209o0ooOO0 o0oooo0 = this.player;
            if (o0oooo0 != null) {
                ((C4159OooOo0o) o0oooo0).o00ooo();
            }
            this.errorMessageView.setVisibility(8);
        }
    }

    public final void OooOO0O(boolean z) {
        View view;
        C4209o0ooOO0 o0oooo0 = this.player;
        boolean z2 = false;
        if (o0oooo0 != null) {
            C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
            if (!oooOo0o.OoooooO().Wja3o2vx62()) {
                if (z && !this.keepContentOnPlayerReset && (view = this.shutterView) != null) {
                    view.setVisibility(0);
                }
                if (oooOo0o.OoooooO().eyd3OXAZgV(2)) {
                    ImageView imageView = this.artworkView;
                    if (imageView != null) {
                        imageView.setImageResource(17170445);
                        this.artworkView.setVisibility(4);
                        return;
                    }
                    return;
                }
                View view2 = this.shutterView;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                if (this.useArtwork) {
                    C3607eyd3OXAZgV.OooO0o0(this.artworkView);
                    byte[] bArr = oooOo0o.ooOO().o0000o0o;
                    if (bArr != null) {
                        z2 = OooO0Oo(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                    }
                    if (z2 || OooO0Oo(this.defaultArtwork)) {
                        return;
                    }
                }
                ImageView imageView2 = this.artworkView;
                if (imageView2 != null) {
                    imageView2.setImageResource(17170445);
                    this.artworkView.setVisibility(4);
                    return;
                }
                return;
            }
        }
        if (!this.keepContentOnPlayerReset) {
            ImageView imageView3 = this.artworkView;
            if (imageView3 != null) {
                imageView3.setImageResource(17170445);
                this.artworkView.setVisibility(4);
            }
            View view3 = this.shutterView;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
    }

    public final boolean OooOO0o() {
        if (!this.useController) {
            return false;
        }
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        return true;
    }

    public final boolean OyIbF7L6XB() {
        C4209o0ooOO0 o0oooo0 = this.player;
        return o0oooo0 != null && ((C4159OooOo0o) o0oooo0).oo0o0Oo() && ((C4159OooOo0o) this.player).o00O0O();
    }

    public final void SJowARcXwM() {
        C4603OooOOOo oooOOOo = this.controller;
        if (oooOOOo != null) {
            oooOOOo.OooOoo();
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C4209o0ooOO0 o0oooo0 = this.player;
        if (o0oooo0 != null && ((C4159OooOo0o) o0oooo0).oo0o0Oo()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        if (z && OooOO0o() && !this.controller.OooOooo()) {
            OooO00o(true);
        } else if ((OooOO0o() && this.controller.OooOoO(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            OooO00o(true);
        } else if (!z || !OooOO0o()) {
            return false;
        } else {
            OooO00o(true);
            return false;
        }
        return true;
    }

    public List<SJowARcXwM> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.overlayFrameLayout;
        if (frameLayout != null) {
            arrayList.add(new SJowARcXwM(frameLayout, 14));
        }
        C4603OooOOOo oooOOOo = this.controller;
        if (oooOOOo != null) {
            arrayList.add(new SJowARcXwM(oooOOOo, 14));
        }
        return ImmutableList.copyOf(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.adOverlayFrameLayout;
        if (frameLayout != null) {
            return frameLayout;
        }
        throw new IllegalStateException("exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.controllerAutoShow;
    }

    public boolean getControllerHideOnTouch() {
        return this.controllerHideOnTouch;
    }

    public int getControllerShowTimeoutMs() {
        return this.controllerShowTimeoutMs;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.defaultArtwork;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.overlayFrameLayout;
    }

    @Nullable
    public C4209o0ooOO0 getPlayer() {
        return this.player;
    }

    public int getResizeMode() {
        C3607eyd3OXAZgV.OooO0o0(this.contentFrame);
        return this.contentFrame.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.subtitleView;
    }

    public boolean getUseArtwork() {
        return this.useArtwork;
    }

    public boolean getUseController() {
        return this.useController;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.surfaceView;
    }

    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!OooOO0o() || this.player == null) {
            return false;
        }
        OooO00o(true);
        return true;
    }

    public final boolean performClick() {
        OooO0o();
        return super.performClick();
    }

    public void setAspectRatioListener(@Nullable C4622Wja3o2vx62 wja3o2vx62) {
        C3607eyd3OXAZgV.OooO0o0(this.contentFrame);
        this.contentFrame.setAspectRatioListener(wja3o2vx62);
    }

    public void setControllerAutoShow(boolean z) {
        this.controllerAutoShow = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.controllerHideDuringAds = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controllerHideOnTouch = z;
        OooO();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@Nullable C4595OooO0o0 oooO0o0) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setOnFullScreenModeChangedListener(oooO0o0);
    }

    public void setControllerShowTimeoutMs(int i) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controllerShowTimeoutMs = i;
        if (this.controller.OooOooo()) {
            boolean OooO0o0 = OooO0o0();
            if (OooOO0o()) {
                this.controller.setShowTimeoutMs(OooO0o0 ? 0 : this.controllerShowTimeoutMs);
                this.controller.Oooo0O0();
            }
        }
    }

    public void setControllerVisibilityListener(@Nullable C4609OooOo0o oooOo0o) {
        setControllerVisibilityListener((OooOOOO) null);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        C3607eyd3OXAZgV.OooO0Oo(this.errorMessageView != null);
        this.customErrorMessage = charSequence;
        OooOO0();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.defaultArtwork != drawable) {
            this.defaultArtwork = drawable;
            OooOO0O(false);
        }
    }

    public void setErrorMessageProvider(@Nullable OooO0O0 oooO0O0) {
        if (oooO0O0 != null) {
            OooOO0();
        }
    }

    public void setFullscreenButtonClickListener(@Nullable OooOo oooOo) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setOnFullScreenModeChangedListener(this.componentListener);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.keepContentOnPlayerReset != z) {
            this.keepContentOnPlayerReset = z;
            OooOO0O(false);
        }
    }

    public void setPlayer(@Nullable C4209o0ooOO0 o0oooo0) {
        C3607eyd3OXAZgV.OooO0Oo(Looper.myLooper() == Looper.getMainLooper());
        C3607eyd3OXAZgV.OooO00o(o0oooo0 == null || ((C4159OooOo0o) o0oooo0).OoooOOO() == Looper.getMainLooper());
        C4209o0ooOO0 o0oooo02 = this.player;
        if (o0oooo02 != o0oooo0) {
            if (o0oooo02 != null) {
                C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo02;
                oooOo0o.o00000(this.componentListener);
                View view = this.surfaceView;
                if (view instanceof TextureView) {
                    oooOo0o.OoooOO0((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    oooOo0o.OoooO((SurfaceView) view);
                }
            }
            SubtitleView subtitleView2 = this.subtitleView;
            if (subtitleView2 != null) {
                subtitleView2.setCues((List<C4567Wja3o2vx62>) null);
            }
            this.player = o0oooo0;
            if (OooOO0o()) {
                this.controller.setPlayer(o0oooo0);
            }
            OooO0oo();
            OooOO0();
            OooOO0O(true);
            if (o0oooo0 != null) {
                C0501eyd3OXAZgV eyd3oxazgv = (C0501eyd3OXAZgV) o0oooo0;
                if (eyd3oxazgv.OooOO0O(27)) {
                    View view2 = this.surfaceView;
                    if (view2 instanceof TextureView) {
                        ((C4159OooOo0o) o0oooo0).o0000O((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        ((C4159OooOo0o) o0oooo0).o000OO((SurfaceView) view2);
                    }
                    OooO0oO();
                }
                if (this.subtitleView != null && eyd3oxazgv.OooOO0O(28)) {
                    this.subtitleView.setCues(((C4159OooOo0o) o0oooo0).Ooooo0o().o0000OO0);
                }
                ((C4159OooOo0o) o0oooo0).OoooO00(this.componentListener);
                OooO00o(false);
                return;
            }
            SJowARcXwM();
        }
    }

    public void setRepeatToggleModes(int i) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C3607eyd3OXAZgV.OooO0o0(this.contentFrame);
        this.contentFrame.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.showBuffering != i) {
            this.showBuffering = i;
            OooO0oo();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        this.controller.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.shutterView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C3607eyd3OXAZgV.OooO0Oo(!z || this.artworkView != null);
        if (this.useArtwork != z) {
            this.useArtwork = z;
            OooOO0O(false);
        }
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        C3607eyd3OXAZgV.OooO0Oo(!z || this.controller != null);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.useController != z) {
            this.useController = z;
            if (OooOO0o()) {
                this.controller.setPlayer(this.player);
            } else {
                C4603OooOOOo oooOOOo = this.controller;
                if (oooOOOo != null) {
                    oooOOOo.OooOoo();
                    this.controller.setPlayer((C4209o0ooOO0) null);
                }
            }
            OooO();
        }
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.surfaceView;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(@Nullable OooOOOO oooOOOO) {
        C3607eyd3OXAZgV.OooO0o0(this.controller);
        OooOOOO oooOOOO2 = this.legacyControllerVisibilityListener;
        if (oooOOOO2 != oooOOOO) {
            if (oooOOOO2 != null) {
                this.controller.Oooo00o(oooOOOO2);
            }
            this.legacyControllerVisibilityListener = oooOOOO;
            if (oooOOOO != null) {
                this.controller.OooOoO0(oooOOOO);
            }
            setControllerVisibilityListener((C4609OooOo0o) null);
        }
    }
}
