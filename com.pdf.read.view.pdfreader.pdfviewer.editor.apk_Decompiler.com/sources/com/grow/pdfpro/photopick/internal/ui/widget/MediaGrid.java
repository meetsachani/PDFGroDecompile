package com.grow.pdfpro.photopick.internal.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.o0O000oo.C3599OooO0OO;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oo0000.BsUTWEAMAI;
import oOOO0O0O.o0oo00O0.C6452DxDJysLV5r;
import oOOO0O0O.o0oo00O0.C6454Wja3o2vx62;
import oOOO0O0O.o0oo00O0.C6455eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MediaGrid extends SquareFrameLayout {
    @Nullable
    private AppCompatImageView mBtnShowPreview = ((AppCompatImageView) findViewById(R.id.pdf_item_pic_big));
    @Nullable
    private CheckView mCheckView = ((CheckView) findViewById(R.id.check_view));
    @Nullable
    private AppCompatImageView mGifTag = ((AppCompatImageView) findViewById(R.id.gif));
    @Nullable
    private C6455eyd3OXAZgV mListener;
    @Nullable
    private Item mMedia;
    @Nullable
    private C6452DxDJysLV5r mPreBindInfo;
    @Nullable
    private AppCompatImageView mThumbnail = ((AppCompatImageView) findViewById(R.id.media_thumbnail));
    @Nullable
    private TextView mVideoDuration = ((TextView) findViewById(R.id.video_duration));
    @Nullable
    private AppCompatImageView pdfSelectForeground = ((AppCompatImageView) findViewById(R.id.pdfSelectForeground));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MediaGrid(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        LayoutInflater.from(context).inflate(R.layout.media_grid_content, this, true);
        AppCompatImageView appCompatImageView = this.pdfSelectForeground;
        if (appCompatImageView != null) {
            HISPj7KHQ7.eyd3OXAZgV(this, new C6454Wja3o2vx62(this, appCompatImageView, 0));
            AppCompatImageView appCompatImageView2 = this.mBtnShowPreview;
            if (appCompatImageView2 != null) {
                HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C6454Wja3o2vx62(this, appCompatImageView, 1));
            }
            CheckView checkView = this.mCheckView;
            if (checkView != null) {
                HISPj7KHQ7.eyd3OXAZgV(checkView, new C6454Wja3o2vx62(this, appCompatImageView, 2));
            }
        }
    }

    public static Unit HISPj7KHQ7(MediaGrid mediaGrid, AppCompatImageView appCompatImageView, View view) {
        C6455eyd3OXAZgV eyd3oxazgv;
        C8255OooO0o0.OooOOO0(view, "it");
        Item item = mediaGrid.mMedia;
        if (!(item == null || (eyd3oxazgv = mediaGrid.mListener) == null)) {
            C6452DxDJysLV5r dxDJysLV5r = mediaGrid.mPreBindInfo;
            C8255OooO0o0.OooOO0(dxDJysLV5r);
            C0372OooOO0o DxDJysLV5r = dxDJysLV5r.DxDJysLV5r();
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) eyd3oxazgv;
            C8255OooO0o0.OooOOO0(DxDJysLV5r, "holder");
            C8255OooO0o0.OooOOO0(appCompatImageView, "pdfSelectForeground");
            bsUTWEAMAI.OooO00o(item, DxDJysLV5r, appCompatImageView);
            bsUTWEAMAI.cWbN6pumKk();
        }
        return Unit.INSTANCE;
    }

    public static Unit Wja3o2vx62(MediaGrid mediaGrid, AppCompatImageView appCompatImageView, View view) {
        C6455eyd3OXAZgV eyd3oxazgv;
        C8255OooO0o0.OooOOO0(view, "it");
        Item item = mediaGrid.mMedia;
        if (!(item == null || (eyd3oxazgv = mediaGrid.mListener) == null)) {
            C6452DxDJysLV5r dxDJysLV5r = mediaGrid.mPreBindInfo;
            C8255OooO0o0.OooOO0(dxDJysLV5r);
            ((BsUTWEAMAI) eyd3oxazgv).R7N8DF4OVS(item, dxDJysLV5r.DxDJysLV5r(), appCompatImageView);
        }
        return Unit.INSTANCE;
    }

    public static Unit eyd3OXAZgV(MediaGrid mediaGrid, AppCompatImageView appCompatImageView, View view) {
        C6455eyd3OXAZgV eyd3oxazgv;
        C8255OooO0o0.OooOOO0(view, "it");
        Item item = mediaGrid.mMedia;
        if (!(item == null || (eyd3oxazgv = mediaGrid.mListener) == null)) {
            C6452DxDJysLV5r dxDJysLV5r = mediaGrid.mPreBindInfo;
            C8255OooO0o0.OooOO0(dxDJysLV5r);
            C0372OooOO0o DxDJysLV5r = dxDJysLV5r.DxDJysLV5r();
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) eyd3oxazgv;
            C8255OooO0o0.OooOOO0(DxDJysLV5r, "holder");
            C8255OooO0o0.OooOOO0(appCompatImageView, "pdfSelectForeground");
            bsUTWEAMAI.OooO00o(item, DxDJysLV5r, appCompatImageView);
            bsUTWEAMAI.cWbN6pumKk();
        }
        return Unit.INSTANCE;
    }

    public final void BsUTWEAMAI(C6452DxDJysLV5r dxDJysLV5r) {
        this.mPreBindInfo = dxDJysLV5r;
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    public final void DxDJysLV5r(Item item) {
        C6452DxDJysLV5r dxDJysLV5r;
        AppCompatImageView appCompatImageView;
        this.mMedia = item;
        AppCompatImageView appCompatImageView2 = this.mGifTag;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(item.isGif() ? 0 : 8);
        }
        CheckView checkView = this.mCheckView;
        if (checkView != null) {
            C6452DxDJysLV5r dxDJysLV5r2 = this.mPreBindInfo;
            checkView.setCountable(dxDJysLV5r2 != null && dxDJysLV5r2.HISPj7KHQ7());
        }
        Item item2 = this.mMedia;
        if (!(item2 == null || (dxDJysLV5r = this.mPreBindInfo) == null || (appCompatImageView = this.mThumbnail) == null)) {
            if (item2.isGif()) {
                C4456OooO0O0 oooO0O0 = C6435eyd3OXAZgV.INSTANCE.DxDJysLV5r;
                Context context = getContext();
                C8255OooO0o0.OooOO0o(context, "getContext(...)");
                int eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
                Drawable Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
                Uri contentUri = item2.getContentUri();
                C8255OooO0o0.OooOO0o(contentUri, "getContentUri(...)");
                oooO0O0.getClass();
                C3599OooO0OO Ooooo0o = com.bumptech.glide.HISPj7KHQ7.OooO0OO(context).eyd3OXAZgV().Ooooo0o(contentUri);
                C3764R7N8DF4OVS r7n8df4ovs = (C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().OooOoo(eyd3OXAZgV, eyd3OXAZgV)).OooOooo(Wja3o2vx62);
                r7n8df4ovs.getClass();
                Ooooo0o.HISPj7KHQ7(r7n8df4ovs.OoooO0(C3729OooO0oo.eyd3OXAZgV, new Object())).OoooOoo(appCompatImageView);
            } else {
                C4456OooO0O0 oooO0O02 = C6435eyd3OXAZgV.INSTANCE.DxDJysLV5r;
                Context context2 = getContext();
                C8255OooO0o0.OooOO0o(context2, "getContext(...)");
                int eyd3OXAZgV2 = dxDJysLV5r.eyd3OXAZgV();
                Drawable Wja3o2vx622 = dxDJysLV5r.Wja3o2vx62();
                Uri contentUri2 = item2.getContentUri();
                C8255OooO0o0.OooOO0o(contentUri2, "getContentUri(...)");
                oooO0O02.getClass();
                C4456OooO0O0.OooOO0(context2, eyd3OXAZgV2, Wja3o2vx622, appCompatImageView, contentUri2);
            }
        }
        Item item3 = this.mMedia;
        if (item3 == null || !item3.isVideo()) {
            TextView textView = this.mVideoDuration;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.mVideoDuration;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.mVideoDuration;
        if (textView3 != null) {
            Item item4 = this.mMedia;
            C8255OooO0o0.OooOO0(item4);
            textView3.setText(DateUtils.formatElapsedTime(item4.duration / ((long) 1000)));
        }
    }

    @Nullable
    public final Item getMedia() {
        return this.mMedia;
    }

    public final void setCheckEnabled(boolean z) {
        CheckView checkView = this.mCheckView;
        if (checkView != null) {
            checkView.setEnabled(z);
        }
    }

    public final void setChecked(boolean z) {
        CheckView checkView = this.mCheckView;
        if (checkView != null) {
            checkView.setChecked(z);
        }
    }

    public final void setCheckedNum(int i) {
        CheckView checkView = this.mCheckView;
        if (checkView != null) {
            checkView.setCheckedNum(i);
        }
    }

    public final void setOnMediaGridClickListener(@NotNull C6455eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.mListener = eyd3oxazgv;
    }
}
