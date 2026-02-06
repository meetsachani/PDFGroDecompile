package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class TopLayoutDislike2 extends eV implements Is<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private EM mCloseBtn;
    private View mImgDislike;
    /* access modifiers changed from: private */
    public ImageView mImgSound;
    /* access modifiers changed from: private */
    public boolean mIsSoundMute;
    private eV mPlayableNextAd;
    private CharSequence mProgressStr;
    /* access modifiers changed from: private */
    public ImageView mSkipIV;
    private TextView mTextViewCountDown;
    /* access modifiers changed from: private */
    public vDE mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private ImageView getCommonRingBGImageView() {
        EM em = new EM(getContext());
        int vDE = Ayh.vDE(getContext(), 5.0f);
        em.setPadding(vDE, vDE, vDE, vDE);
        em.setScaleType(ImageView.ScaleType.CENTER);
        em.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
        return em;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.vDE(view);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    boolean unused = topLayoutDislike2.mIsSoundMute = !topLayoutDislike2.mIsSoundMute;
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(TopLayoutDislike2.this.mSkipIV != null ? TopLayoutDislike2.this.mIsSoundMute ? iEF.Eq(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : iEF.Eq(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute") : TopLayoutDislike2.this.mIsSoundMute ? PLq.Is(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : PLq.Is(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper"));
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        Object tag = TopLayoutDislike2.this.mImgSound.getTag(TopLayoutDislike2.this.mImgSound.getId());
                        TopLayoutDislike2.this.mTopListener.Is(view, tag instanceof String ? tag.toString() : "nativeClick");
                    }
                    TopLayoutDislike2.this.mImgSound.setTag(TopLayoutDislike2.this.mImgSound.getId(), (Object) null);
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.Is(view);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.Is(view);
                        }
                    }
                });
            }
        }
        EM em = this.mCloseBtn;
        if (em != null) {
            em.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.Eq(view);
                    }
                }
            });
        }
        eV eVVar = this.mPlayableNextAd;
        if (eVVar != null) {
            eVVar.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.EM(view);
                    }
                }
            });
        }
    }

    private void initView(feP fep) {
        int vDE = Ayh.vDE(getContext(), 16.0f);
        int vDE2 = Ayh.vDE(getContext(), 20.0f);
        int vDE3 = Ayh.vDE(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(vDE3, vDE3);
        layoutParams.leftMargin = vDE;
        layoutParams.topMargin = vDE2;
        this.mImgSound.setId(YWK.oz);
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(vDE3, vDE3);
        layoutParams2.topMargin = vDE2;
        layoutParams2.leftMargin = vDE;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        Da da = new Da(getContext());
        this.mTextViewCountDown = da;
        da.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.vDE());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Ayh.vDE(getContext(), 28.0f));
        layoutParams4.topMargin = Ayh.vDE(getContext(), 20.0f);
        int vDE4 = Ayh.vDE(getContext(), 16.0f);
        layoutParams2.rightMargin = vDE4;
        layoutParams4.rightMargin = vDE4;
        int vDE5 = Ayh.vDE(getContext(), 12.0f);
        Ayh.vDE(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(vDE5, 0, vDE5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        eV eVVar = new eV(getContext());
        this.mPlayableNextAd = eVVar;
        eVVar.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, vDE3);
        layoutParams5.topMargin = Ayh.vDE(getContext(), 20.0f);
        layoutParams5.rightMargin = Ayh.vDE(getContext(), 16.0f);
        this.mPlayableNextAd.setLayoutParams(layoutParams5);
        this.mPlayableNextAd.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.vDE());
        this.mPlayableNextAd.setVisibility(8);
        Da da2 = new Da(getContext());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, Ayh.vDE(getContext(), 28.0f));
        layoutParams6.gravity = 16;
        da2.setLayoutParams(layoutParams6);
        da2.setPadding(vDE5, 0, 0, 0);
        String Xfp = SSI.Xfp(fep);
        if (!TextUtils.isEmpty(Xfp)) {
            da2.setText(Xfp);
        } else {
            da2.setText(iEF.vDE(getContext(), "tt_multiple_playable_next_ad_tips"));
        }
        da2.setGravity(17);
        da2.setTextColor(-1);
        da2.setTextSize(14.0f);
        EM em = new EM(getContext());
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(vDE5, vDE5);
        layoutParams7.rightMargin = vDE5;
        em.setScaleType(ImageView.ScaleType.CENTER);
        layoutParams7.gravity = 16;
        em.setLayoutParams(layoutParams7);
        em.setImageResource(iEF.EM(uQ.Is(), "tt_ad_arrow_right"));
        this.mPlayableNextAd.addView(da2);
        this.mPlayableNextAd.addView(em);
        ImageView commonRingBGImageView2 = getCommonRingBGImageView();
        this.mSkipIV = commonRingBGImageView2;
        commonRingBGImageView2.setId(520093714);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(vDE3, vDE3);
        layoutParams8.topMargin = vDE2;
        layoutParams8.rightMargin = vDE;
        this.mSkipIV.setLayoutParams(layoutParams8);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        EM vDE6 = rJU.vDE(getContext());
        this.mCloseBtn = vDE6;
        vDE6.setId(520093708);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.gravity = 8388661;
        layoutParams9.topMargin = Ayh.vDE(getContext(), 20.0f);
        layoutParams9.rightMargin = Ayh.vDE(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams9);
        this.mCloseBtn.setContentDescription(iEF.Is(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mTextViewCountDown);
        addView(this.mPlayableNextAd);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z) {
        if (!this.hasShowClose) {
            if (this.shouldShowSkipTime) {
                this.mSkipIV.setVisibility(8);
                this.mTextViewCountDown.setVisibility(0);
            } else if (z) {
                this.mTextViewCountDown.setVisibility(0);
                this.mSkipIV.setVisibility(8);
            } else {
                this.mTextViewCountDown.setVisibility(8);
                this.mSkipIV.setVisibility(0);
            }
        }
    }

    public void clickDislike() {
    }

    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    public void clickSound(String str) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setTag(imageView.getId(), str);
            this.mImgSound.performClick();
        }
    }

    public View getCloseButton() {
        return this.mCloseBtn;
    }

    public void setListener(vDE vde) {
        this.mTopListener = vde;
    }

    public void setShouldShowSkipTime(boolean z) {
        this.shouldShowSkipTime = z;
    }

    public void setShowDislike(boolean z) {
        View view = this.mImgDislike;
        if (view != null && !this.isVast) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setShowPlayableNextAd(boolean z) {
        eV eVVar = this.mPlayableNextAd;
        if (eVVar != null) {
            eVVar.setVisibility(z ? 0 : 8);
        }
    }

    public void setShowSkip(boolean z) {
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            if (!z) {
                textView.setText("");
            }
            if (this.mSkipIV.getVisibility() != 4) {
                this.hasShowClose = !z;
                int i = 8;
                this.mSkipIV.setVisibility((!z || !this.hasCutDown) ? 8 : 0);
                boolean z2 = z & (!TextUtils.isEmpty(this.mTextViewCountDown.getText()));
                TextView textView2 = this.mTextViewCountDown;
                if (z2) {
                    i = 0;
                }
                textView2.setVisibility(i);
            }
        }
    }

    public void setShowSound(boolean z) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public void setSkipEnable(boolean z) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z);
            this.mSkipIV.setClickable(z);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z);
            this.mTextViewCountDown.setClickable(z);
        }
    }

    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    public void setSkipText(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mTextViewCountDown.setText(charSequence);
            if (this.mTextViewCountDown.getVisibility() != 0) {
                this.mTextViewCountDown.setVisibility(0);
            }
            ImageView imageView = this.mSkipIV;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    public void setSoundMute(boolean z) {
        this.mIsSoundMute = z;
        this.mImgSound.setImageDrawable(this.mSkipIV != null ? z ? iEF.Eq(getContext(), "tt_reward_full_mute") : iEF.Eq(getContext(), "tt_reward_full_unmute") : z ? PLq.Is(getContext(), "tt_mute_wrapper") : PLq.Is(getContext(), "tt_unmute_wrapper"));
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV != null) {
            this.hasCutDown = true;
            if (this.shouldShowSkipTime) {
                TextView textView = this.mTextViewCountDown;
                textView.setText(this.mProgressStr + "s");
                updateTime(false);
                return;
            }
            String str = (String) this.mProgressStr;
            try {
                int i = this.skipTime;
                int parseInt = i == 0 ? Integer.parseInt(str) : i - (this.videoDuration - Integer.parseInt(str));
                if (parseInt <= 0) {
                    TextView textView2 = this.mTextViewCountDown;
                    textView2.setText(this.mProgressStr + "s");
                    updateTime(false);
                } else if (this.skipTime == 0) {
                    updateTime(false);
                } else {
                    TextView textView3 = this.mTextViewCountDown;
                    textView3.setText(parseInt + "s");
                    updateTime(true);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }

    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2 load(@NonNull feP fep) {
        initView(fep);
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(iEF.EM(uQ.Is(), "tt_reward_full_feedback"));
        if (!vZ.eC().vZ(String.valueOf(fep.aqf())) || fep.SFV() == 5 || fep.SFV() == 6) {
            this.mSkipIV.setImageResource(iEF.EM(uQ.Is(), "tt_close_btn"));
        } else {
            this.mSkipIV.setImageResource(iEF.EM(uQ.Is(), "tt_skip_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = fep.Zs() == null ? 0 : fep.Zs().OooO0O0() * ((int) fep.Zs().OooOo00());
        if (ID.EM(fep) && fep.ID() != null) {
            this.videoDuration = (int) fep.ID().vDE();
        } else if (ID.eV(fep) && fep.ID() != null) {
            this.videoDuration = (int) fep.ID().EM();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (fep.WE() != 8 || fep.yy() == null) {
            this.skipTime = fep.IU();
        } else {
            this.skipTime = fep.TWC();
        }
        if (SSI.Eq(fep)) {
            this.skipTime = uQ.EM().Is(String.valueOf(fep.aqf()), fep.hD());
            this.videoDuration = fep.YC();
        }
        int i = this.skipTime;
        this.shouldShowSkipTime = i == -1 || i >= this.videoDuration;
        if (fep.sZy()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgressStr = "";
        setOrientation(0);
    }
}
