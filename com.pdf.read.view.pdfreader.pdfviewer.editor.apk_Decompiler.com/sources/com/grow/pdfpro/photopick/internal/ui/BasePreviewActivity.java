package com.grow.pdfpro.photopick.internal.ui;

import android.content.Intent;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.grow.pdfpro.photopick.internal.ui.widget.CheckView;
import com.grow.pdfpro.photopick.internal.ui.widget.PreviewViewPager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import java.util.ArrayList;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0oOoOoO.C6406eyd3OXAZgV;
import oOOO0O0O.o0oOooo0.C6432DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oOoooO.C6436BsUTWEAMAI;
import oOOO0O0O.o0oOoooo.C6441HISPj7KHQ7;
import oOOO0O0O.o0oo0000.OooO00o;
import oOOO0O0O.o0oo00OO.C6456HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oo00oO.R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BasePreviewActivity extends ParentBaseActivity implements View.OnClickListener, R7N8DF4OVS, C6456HISPj7KHQ7 {
    @Nullable
    private C6406eyd3OXAZgV binding;
    @Nullable
    private OooO00o mAdapter;
    /* access modifiers changed from: private */
    public boolean mOriginalEnable;
    private int mPreviousPos = -1;
    @NotNull
    private final C6436BsUTWEAMAI mSelectedCollection = new C6436BsUTWEAMAI(this);
    @Nullable
    private C6432DxDJysLV5r mSpec;

    public final C6432DxDJysLV5r OooO() {
        return this.mSpec;
    }

    public final C6406eyd3OXAZgV OooO0o() {
        return this.binding;
    }

    public final OooO00o OooO0oO() {
        return this.mAdapter;
    }

    public final C6436BsUTWEAMAI OooO0oo() {
        return this.mSelectedCollection;
    }

    public final void OooOO0(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList(this.mSelectedCollection.Wja3o2vx62()));
        bundle.putInt("state_collection_type", this.mSelectedCollection.cWbN6pumKk());
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", bundle);
        intent.putExtra("extra_result_apply", z);
        intent.putExtra("extra_result_original_enable", this.mOriginalEnable);
        setResult(-1, intent);
        finish();
        if (z && this.mSelectedCollection.R7N8DF4OVS() > 0) {
            LifecycleOwnerKt.getLifecycleScope(this).launchWhenStarted(new BasePreviewActivity$sendBackResult$1(this, (C9872eyd3OXAZgV<? super BasePreviewActivity$sendBackResult$1>) null));
        }
    }

    public final void OooOO0O(int i) {
        this.mPreviousPos = i;
    }

    public final void OooOO0o() {
        AppCompatTextView appCompatTextView;
        C6432DxDJysLV5r dxDJysLV5r;
        int R7N8DF4OVS = this.mSelectedCollection.R7N8DF4OVS();
        C6406eyd3OXAZgV eyd3oxazgv = this.binding;
        if (eyd3oxazgv != null && (appCompatTextView = eyd3oxazgv.eyd3OXAZgV) != null) {
            if (R7N8DF4OVS == 0) {
                appCompatTextView.setText(R.string.button_apply_default);
                appCompatTextView.setEnabled(false);
            } else if (R7N8DF4OVS != 1 || (dxDJysLV5r = this.mSpec) == null || dxDJysLV5r.HISPj7KHQ7 || dxDJysLV5r.BsUTWEAMAI != 1) {
                appCompatTextView.setEnabled(true);
                appCompatTextView.setText(getString(R.string.button_apply, new Object[]{Integer.valueOf(R7N8DF4OVS)}));
            } else {
                appCompatTextView.setText(R.string.button_apply_default);
                appCompatTextView.setEnabled(true);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0037, code lost:
        r5 = r5.R7N8DF4OVS;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(@org.jetbrains.annotations.NotNull android.view.View r5) {
        /*
            r4 = this;
            java.lang.String r0 = "v"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            int r5 = r5.getId()
            r0 = 2131362139(0x7f0a015b, float:1.834405E38)
            r1 = 1
            if (r5 != r0) goto L_0x0017
            r4.OooOO0(r1)
            r4.finish()
            goto L_0x00bf
        L_0x0017:
            r0 = 2131361852(0x7f0a003c, float:1.8343468E38)
            r2 = 0
            if (r5 != r0) goto L_0x0029
            r4.OooOO0(r2)
            androidx.activity.DxDJysLV5r r5 = r4.getOnBackPressedDispatcher()
            r5.OyIbF7L6XB()
            goto L_0x00bf
        L_0x0029:
            r0 = 2131362084(0x7f0a0124, float:1.8343939E38)
            if (r5 == r0) goto L_0x0033
            r0 = 2131362168(0x7f0a0178, float:1.8344109E38)
            if (r5 != r0) goto L_0x00bf
        L_0x0033:
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r5 = r4.binding
            if (r5 == 0) goto L_0x0040
            com.grow.pdfpro.photopick.internal.ui.widget.PreviewViewPager r5 = r5.R7N8DF4OVS
            if (r5 == 0) goto L_0x0040
            int r5 = r5.getCurrentItem()
            goto L_0x0041
        L_0x0040:
            r5 = r2
        L_0x0041:
            oOOO0O0O.o0oo0000.OooO00o r0 = r4.mAdapter
            if (r0 == 0) goto L_0x004a
            com.grow.pdfpro.photopick.internal.entity.Item r5 = r0.eyd3OXAZgV(r5)
            goto L_0x004b
        L_0x004a:
            r5 = 0
        L_0x004b:
            oOOO0O0O.o0oOoooO.BsUTWEAMAI r0 = r4.mSelectedCollection
            boolean r0 = r0.OooO00o(r5)
            if (r0 == 0) goto L_0x007a
            oOOO0O0O.o0oOoooO.BsUTWEAMAI r0 = r4.mSelectedCollection
            r0.OooO0o(r5)
            oOOO0O0O.o0oOooo0.DxDJysLV5r r5 = r4.mSpec
            if (r5 == 0) goto L_0x006e
            boolean r5 = r5.HISPj7KHQ7
            if (r5 != r1) goto L_0x006e
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r5 = r4.binding
            if (r5 == 0) goto L_0x00bc
            com.grow.pdfpro.photopick.internal.ui.widget.CheckView r5 = r5.DxDJysLV5r
            if (r5 == 0) goto L_0x00bc
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.setCheckedNum(r0)
            goto L_0x00bc
        L_0x006e:
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r5 = r4.binding
            if (r5 == 0) goto L_0x00bc
            com.grow.pdfpro.photopick.internal.ui.widget.CheckView r5 = r5.DxDJysLV5r
            if (r5 == 0) goto L_0x00bc
            r5.setChecked(r2)
            goto L_0x00bc
        L_0x007a:
            oOOO0O0O.o0oOoooO.BsUTWEAMAI r0 = r4.mSelectedCollection
            oOOO0O0O.o0oOooo0.Wja3o2vx62 r0 = r0.OyIbF7L6XB(r5)
            if (r0 != 0) goto L_0x0083
            goto L_0x0090
        L_0x0083:
            java.lang.String r3 = r0.mMessage
            if (r3 == 0) goto L_0x0090
            android.widget.Toast r2 = android.widget.Toast.makeText(r4, r3, r2)
            r2.show()
        L_0x0090:
            if (r0 != 0) goto L_0x00bc
            oOOO0O0O.o0oOoooO.BsUTWEAMAI r0 = r4.mSelectedCollection
            r0.HISPj7KHQ7(r5)
            oOOO0O0O.o0oOooo0.DxDJysLV5r r0 = r4.mSpec
            if (r0 == 0) goto L_0x00b1
            boolean r0 = r0.HISPj7KHQ7
            if (r0 != r1) goto L_0x00b1
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r0 = r4.binding
            if (r0 == 0) goto L_0x00bc
            com.grow.pdfpro.photopick.internal.ui.widget.CheckView r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x00bc
            oOOO0O0O.o0oOoooO.BsUTWEAMAI r1 = r4.mSelectedCollection
            int r5 = r1.BsUTWEAMAI(r5)
            r0.setCheckedNum(r5)
            goto L_0x00bc
        L_0x00b1:
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r5 = r4.binding
            if (r5 == 0) goto L_0x00bc
            com.grow.pdfpro.photopick.internal.ui.widget.CheckView r5 = r5.DxDJysLV5r
            if (r5 == 0) goto L_0x00bc
            r5.setChecked(r1)
        L_0x00bc:
            r4.OooOO0o()
        L_0x00bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.pdfpro.photopick.internal.ui.BasePreviewActivity.onClick(android.view.View):void");
    }

    public void onCreate(Bundle bundle) {
        PreviewViewPager previewViewPager;
        int i;
        setTheme(C6435eyd3OXAZgV.INSTANCE.OooO0OO);
        super.onCreate(bundle);
        HISPj7KHQ7.OooO0Oo(R.string.screen_image_preview, this);
        StatusbarColorUpdate(Wja3o2vx62.getColor(this, R.color.white));
        boolean z = false;
        if (!C6435eyd3OXAZgV.INSTANCE.eyd3OXAZgV) {
            setResult(0);
            finish();
            return;
        }
        View inflate = getLayoutInflater().inflate(R.layout.activity_media_preview, (ViewGroup) null, false);
        int i2 = R.id.act_picker_img_pre_back;
        AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.act_picker_img_pre_back, inflate);
        if (appCompatImageView != null) {
            i2 = R.id.act_picker_img_pre_foot;
            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.act_picker_img_pre_foot, inflate)) != null) {
                i2 = R.id.act_picker_img_pre_title;
                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.act_picker_img_pre_title, inflate)) != null) {
                    i2 = R.id.btnSelect;
                    LinearLayout linearLayout = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnSelect, inflate);
                    if (linearLayout != null) {
                        i2 = R.id.button_apply;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.button_apply, inflate);
                        if (appCompatTextView != null) {
                            i2 = R.id.check_view;
                            CheckView checkView = (CheckView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.check_view, inflate);
                            if (checkView != null) {
                                i2 = R.id.flNative;
                                FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                                if (frameLayout != null) {
                                    i2 = R.id.pager;
                                    PreviewViewPager previewViewPager2 = (PreviewViewPager) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.pager, inflate);
                                    if (previewViewPager2 != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                        i2 = R.id.shadow_view;
                                        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shadow_view, inflate);
                                        if (OooOO0o != null) {
                                            i2 = R.id.tvNumberPhoto;
                                            TextView textView = (TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvNumberPhoto, inflate);
                                            if (textView != null) {
                                                i2 = R.id.tv_select_text;
                                                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_select_text, inflate)) != null) {
                                                    C6406eyd3OXAZgV eyd3oxazgv = new C6406eyd3OXAZgV(constraintLayout, appCompatImageView, linearLayout, appCompatTextView, checkView, frameLayout, previewViewPager2, OooOO0o, textView);
                                                    this.binding = eyd3oxazgv;
                                                    setContentView((View) eyd3oxazgv.HISPj7KHQ7());
                                                    C6432DxDJysLV5r HISPj7KHQ7 = C6435eyd3OXAZgV.INSTANCE;
                                                    this.mSpec = HISPj7KHQ7;
                                                    if (!(HISPj7KHQ7 == null || (i = HISPj7KHQ7.SJowARcXwM) == -1)) {
                                                        if (HISPj7KHQ7 == null) {
                                                            i = 0;
                                                        }
                                                        setRequestedOrientation(i);
                                                    }
                                                    if (bundle == null) {
                                                        this.mSelectedCollection.OooO0OO(getIntent().getBundleExtra("extra_default_bundle"));
                                                        this.mOriginalEnable = getIntent().getBooleanExtra("extra_result_original_enable", false);
                                                    } else {
                                                        this.mSelectedCollection.OooO0OO(bundle);
                                                        this.mOriginalEnable = bundle.getBoolean("checkState");
                                                    }
                                                    C6406eyd3OXAZgV eyd3oxazgv2 = this.binding;
                                                    if (eyd3oxazgv2 != null) {
                                                        C6432DxDJysLV5r dxDJysLV5r = this.mSpec;
                                                        if (dxDJysLV5r != null) {
                                                            z = dxDJysLV5r.HISPj7KHQ7;
                                                        }
                                                        eyd3oxazgv2.DxDJysLV5r.setCountable(z);
                                                    }
                                                    C6406eyd3OXAZgV eyd3oxazgv3 = this.binding;
                                                    if (eyd3oxazgv3 != null) {
                                                        eyd3oxazgv3.eyd3OXAZgV.setOnClickListener(this);
                                                        eyd3oxazgv3.Wja3o2vx62.setOnClickListener(this);
                                                        eyd3oxazgv3.HISPj7KHQ7.setOnClickListener(this);
                                                        eyd3oxazgv3.R7N8DF4OVS.addOnPageChangeListener(this);
                                                        eyd3oxazgv3.DxDJysLV5r.setOnClickListener(this);
                                                    }
                                                    OooOO0O supportFragmentManager = getSupportFragmentManager();
                                                    C8255OooO0o0.OooOO0o(supportFragmentManager, "getSupportFragmentManager(...)");
                                                    OooO00o oooO00o = new OooO00o(supportFragmentManager);
                                                    this.mAdapter = oooO00o;
                                                    C6406eyd3OXAZgV eyd3oxazgv4 = this.binding;
                                                    if (!(eyd3oxazgv4 == null || (previewViewPager = eyd3oxazgv4.R7N8DF4OVS) == null)) {
                                                        previewViewPager.setAdapter(oooO00o);
                                                    }
                                                    OooOO0o();
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }

    public void onDestroy() {
        PreviewViewPager previewViewPager;
        super.onDestroy();
        C6406eyd3OXAZgV eyd3oxazgv = this.binding;
        if (!(eyd3oxazgv == null || (previewViewPager = eyd3oxazgv.R7N8DF4OVS) == null)) {
            previewViewPager.clearOnPageChangeListeners();
        }
        this.binding = null;
    }

    public final void onPageScrollStateChanged(int i) {
    }

    public final void onPageScrolled(int i, float f, int i2) {
    }

    public final void onPageSelected(int i) {
        PreviewViewPager previewViewPager;
        TextView textView;
        CheckView checkView;
        C6406eyd3OXAZgV eyd3oxazgv = this.binding;
        if (eyd3oxazgv != null && (previewViewPager = eyd3oxazgv.R7N8DF4OVS) != null) {
            int i2 = this.mPreviousPos;
            Integer num = null;
            if (!(i2 == -1 || i2 == i)) {
                OooO00o oooO00o = this.mAdapter;
                Object instantiateItem = oooO00o != null ? oooO00o.instantiateItem(previewViewPager, i2) : null;
                C6441HISPj7KHQ7 hISPj7KHQ7 = instantiateItem instanceof C6441HISPj7KHQ7 ? (C6441HISPj7KHQ7) instantiateItem : null;
                if (!(hISPj7KHQ7 == null || hISPj7KHQ7.getView() == null)) {
                    View findViewById = hISPj7KHQ7.requireView().findViewById(R.id.image_view);
                    C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type it.sephiroth.android.library.imagezoom.ImageViewTouch");
                    ImageViewTouch imageViewTouch = (ImageViewTouch) findViewById;
                    imageViewTouch.o0000OO = new Matrix();
                    float eyd3OXAZgV = imageViewTouch.eyd3OXAZgV(imageViewTouch.getDisplayType());
                    imageViewTouch.setImageMatrix(imageViewTouch.getImageViewMatrix());
                    if (eyd3OXAZgV != imageViewTouch.getScale()) {
                        imageViewTouch.OooO0O0(eyd3OXAZgV);
                    }
                    imageViewTouch.postInvalidate();
                }
            }
            OooO00o oooO00o2 = this.mAdapter;
            Item eyd3OXAZgV2 = oooO00o2 != null ? oooO00o2.eyd3OXAZgV(i) : null;
            C6406eyd3OXAZgV eyd3oxazgv2 = this.binding;
            if (!(eyd3oxazgv2 == null || (checkView = eyd3oxazgv2.DxDJysLV5r) == null)) {
                C6432DxDJysLV5r dxDJysLV5r = this.mSpec;
                boolean z = false;
                if (dxDJysLV5r == null || !dxDJysLV5r.HISPj7KHQ7) {
                    boolean OooO00o = this.mSelectedCollection.OooO00o(eyd3OXAZgV2);
                    checkView.setChecked(OooO00o);
                    if (OooO00o || !this.mSelectedCollection.OooO0O0()) {
                        z = true;
                    }
                    checkView.setEnabled(z);
                } else {
                    int BsUTWEAMAI = this.mSelectedCollection.BsUTWEAMAI(eyd3OXAZgV2);
                    checkView.setCheckedNum(BsUTWEAMAI);
                    if (BsUTWEAMAI > 0 || !this.mSelectedCollection.OooO0O0()) {
                        z = true;
                    }
                    checkView.setEnabled(z);
                }
            }
            this.mPreviousPos = i;
            C6406eyd3OXAZgV eyd3oxazgv3 = this.binding;
            if (eyd3oxazgv3 != null && (textView = eyd3oxazgv3.SJowARcXwM) != null) {
                int i3 = i + 1;
                OooO00o oooO00o3 = this.mAdapter;
                if (oooO00o3 != null) {
                    num = Integer.valueOf(oooO00o3.getCount());
                }
                textView.setText(i3 + RemoteSettings.FORWARD_SLASH_STRING + num);
            }
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        this.mSelectedCollection.OooO0Oo(bundle);
        bundle.putBoolean("checkState", this.mOriginalEnable);
        super.onSaveInstanceState(bundle);
    }
}
