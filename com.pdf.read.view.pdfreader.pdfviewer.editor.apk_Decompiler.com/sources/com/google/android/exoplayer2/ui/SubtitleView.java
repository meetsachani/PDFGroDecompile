package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0OO.Wja3o2vx62;
import oOOO0O0O.o0Oo0OOo.C4586BsUTWEAMAI;
import oOOO0O0O.o0Oo0OOo.C4587DxDJysLV5r;
import oOOO0O0O.o0Oo0OOo.C4612OooOoOO;
import oOOO0O0O.o0Oo0OOo.C4618Oooo00o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class SubtitleView extends FrameLayout {
    private boolean applyEmbeddedFontSizes = true;
    private boolean applyEmbeddedStyles = true;
    private float bottomPaddingFraction = 0.08f;
    private List<C4567Wja3o2vx62> cues = Collections.emptyList();
    private float defaultTextSize = 0.0533f;
    private int defaultTextSizeType = 0;
    private View innerSubtitleView;
    private C4612OooOoOO output;
    private C4586BsUTWEAMAI style = C4586BsUTWEAMAI.cWbN6pumKk;
    private int viewType;

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C4587DxDJysLV5r dxDJysLV5r = new C4587DxDJysLV5r(context);
        this.output = dxDJysLV5r;
        this.innerSubtitleView = dxDJysLV5r;
        addView(dxDJysLV5r);
        this.viewType = 1;
    }

    private List<C4567Wja3o2vx62> getCuesWithStylingPreferencesApplied() {
        if (this.applyEmbeddedStyles && this.applyEmbeddedFontSizes) {
            return this.cues;
        }
        ArrayList arrayList = new ArrayList(this.cues.size());
        for (int i = 0; i < this.cues.size(); i++) {
            C4567Wja3o2vx62 wja3o2vx62 = this.cues.get(i);
            wja3o2vx62.getClass();
            C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7(wja3o2vx62);
            if (!this.applyEmbeddedStyles) {
                hISPj7KHQ7.Wja3o2vx62();
                if (hISPj7KHQ7.BsUTWEAMAI() instanceof Spanned) {
                    if (!(hISPj7KHQ7.BsUTWEAMAI() instanceof Spannable)) {
                        hISPj7KHQ7.OooO0o(SpannableString.valueOf(hISPj7KHQ7.BsUTWEAMAI()));
                    }
                    CharSequence BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI();
                    BsUTWEAMAI.getClass();
                    Spannable spannable = (Spannable) BsUTWEAMAI;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof Wja3o2vx62)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                OooO0O0.OooOo(hISPj7KHQ7);
            } else if (!this.applyEmbeddedFontSizes) {
                OooO0O0.OooOo(hISPj7KHQ7);
            }
            arrayList.add(hISPj7KHQ7.HISPj7KHQ7());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (C4650Oooo0o0.HISPj7KHQ7 < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C4586BsUTWEAMAI getUserCaptionStyle() {
        CaptioningManager captioningManager;
        C4586BsUTWEAMAI bsUTWEAMAI;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        C4586BsUTWEAMAI bsUTWEAMAI2 = C4586BsUTWEAMAI.cWbN6pumKk;
        if (i < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return bsUTWEAMAI2;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        if (i >= 21) {
            int i2 = -1;
            int i3 = userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1;
            int i4 = userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216;
            int i5 = 0;
            int i6 = userStyle.hasWindowColor() ? userStyle.windowColor : 0;
            if (userStyle.hasEdgeType()) {
                i5 = userStyle.edgeType;
            }
            int i7 = i5;
            if (userStyle.hasEdgeColor()) {
                i2 = userStyle.edgeColor;
            }
            bsUTWEAMAI = new C4586BsUTWEAMAI(i3, i4, i6, i7, i2, userStyle.getTypeface());
        } else {
            bsUTWEAMAI = new C4586BsUTWEAMAI(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
        }
        return bsUTWEAMAI;
    }

    private <T extends View & C4612OooOoOO> void setView(T t) {
        removeView(this.innerSubtitleView);
        View view = this.innerSubtitleView;
        if (view instanceof C4618Oooo00o) {
            ((C4618Oooo00o) view).eyd3OXAZgV();
        }
        this.innerSubtitleView = t;
        this.output = (C4612OooOoOO) t;
        addView(t);
    }

    public final void HISPj7KHQ7() {
        setStyle(getUserCaptionStyle());
    }

    public final void Wja3o2vx62() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public final void eyd3OXAZgV() {
        this.output.HISPj7KHQ7(getCuesWithStylingPreferencesApplied(), this.style, this.defaultTextSize, this.defaultTextSizeType, this.bottomPaddingFraction);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.applyEmbeddedFontSizes = z;
        eyd3OXAZgV();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.applyEmbeddedStyles = z;
        eyd3OXAZgV();
    }

    public void setBottomPaddingFraction(float f) {
        this.bottomPaddingFraction = f;
        eyd3OXAZgV();
    }

    public void setCues(@Nullable List<C4567Wja3o2vx62> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.cues = list;
        eyd3OXAZgV();
    }

    public void setFractionalTextSize(float f) {
        this.defaultTextSizeType = 0;
        this.defaultTextSize = f;
        eyd3OXAZgV();
    }

    public void setStyle(C4586BsUTWEAMAI bsUTWEAMAI) {
        this.style = bsUTWEAMAI;
        eyd3OXAZgV();
    }

    public void setViewType(int i) {
        if (this.viewType != i) {
            if (i == 1) {
                setView(new C4587DxDJysLV5r(getContext()));
            } else if (i == 2) {
                setView(new C4618Oooo00o(getContext()));
            } else {
                throw new IllegalArgumentException();
            }
            this.viewType = i;
        }
    }
}
