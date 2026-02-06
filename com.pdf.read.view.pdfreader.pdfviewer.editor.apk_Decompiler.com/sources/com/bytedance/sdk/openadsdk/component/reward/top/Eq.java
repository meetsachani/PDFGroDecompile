package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Eq extends View implements Is<Eq> {
    private Is<Eq> Is;

    public Eq(Context context) {
        this(context, (AttributeSet) null);
    }

    public Eq Is(@NonNull feP fep) {
        if (this.Is != null) {
            return this;
        }
        TopLayoutDislike2 load = new TopLayoutDislike2(getContext()).load(fep);
        this.Is = load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            Is(load, (ViewGroup) parent);
        }
        return this;
    }

    public void clickSkip() {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.clickSkip();
        }
    }

    public void clickSound(String str) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.clickSound(str);
        }
    }

    public void dispatchDraw(Canvas canvas) {
    }

    public void draw(Canvas canvas) {
    }

    public View getCloseButton() {
        Is<Eq> is = this.Is;
        if (is != null) {
            return is.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Is<Eq> is = this.Is;
        if (!(is instanceof View)) {
            return null;
        }
        return (View) is;
    }

    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setListener(vDE vde) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setListener(vde);
        }
    }

    public void setShowDislike(boolean z) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setShowDislike(z);
        }
    }

    public void setShowPlayableNextAd(boolean z) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setShowPlayableNextAd(z);
        }
    }

    public void setShowSkip(boolean z) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setShowSkip(z);
        }
    }

    public void setShowSound(boolean z) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setShowSound(z);
        }
    }

    public void setSkipEnable(boolean z) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setSkipEnable(z);
        }
    }

    public void setSkipInvisiable() {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setSkipInvisiable();
        }
    }

    public void setSkipText(CharSequence charSequence) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setSkipText(charSequence);
        }
    }

    public void setSoundMute(boolean z) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setSoundMute(z);
        }
    }

    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.setTime(charSequence, charSequence2);
        }
    }

    public void showCloseButton() {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.showCloseButton();
        }
    }

    public void showCountDownText() {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.showCountDownText();
        }
    }

    public void showSkipButton() {
        Is<Eq> is = this.Is;
        if (is != null) {
            is.showSkipButton();
        }
    }

    public Eq(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Eq(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void Is(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
        if (view != null) {
            view.setId(YWK.YC);
        }
    }
}
