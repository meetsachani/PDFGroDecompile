package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public class TTAdDislikeToast extends Eq {
    private static String sDislikeSendTip;
    private static String sDislikeTip;
    private static String sSkipText;
    private final Handler mHandler;
    /* access modifiers changed from: private */
    public TextView mTextView;

    public TTAdDislikeToast(Context context) {
        this(context, (AttributeSet) null);
    }

    public static String getDislikeSendTip() {
        if (sDislikeSendTip == null) {
            Context Is = uQ.Is();
            sDislikeSendTip = iEF.Is(Is, "tt_feedback_thank_text") + "\n" + iEF.Is(Is, "tt_feedback_experience_text");
        }
        return sDislikeSendTip;
    }

    public static String getDislikeTip() {
        if (sDislikeTip == null) {
            sDislikeTip = iEF.Is(uQ.Is(), "tt_feedback_submit_text");
        }
        return sDislikeTip;
    }

    public static String getSkipText() {
        if (sSkipText == null) {
            sSkipText = iEF.Is(uQ.Is(), "tt_reward_screen_skip_tx");
        }
        return sSkipText;
    }

    private void initToast(Context context) {
        TextView textView = new TextView(context);
        this.mTextView = textView;
        textView.setClickable(false);
        this.mTextView.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = Ayh.vDE(getContext(), 75.0f);
        int vDE = Ayh.vDE(uQ.Is(), 16.0f);
        int vDE2 = Ayh.vDE(uQ.Is(), 12.0f);
        this.mTextView.setPadding(vDE, vDE2, vDE, vDE2);
        this.mTextView.setLayoutParams(layoutParams);
        this.mTextView.setTextColor(-1);
        this.mTextView.setTextSize(16.0f);
        this.mTextView.setGravity(8388611);
        Drawable Eq = iEF.Eq(getContext(), "tt_dislike_toast");
        int vDE3 = Ayh.vDE(getContext(), 16.0f);
        Eq.setBounds(0, 0, vDE3, vDE3);
        this.mTextView.setCompoundDrawablePadding(vDE3 / 2);
        this.mTextView.setCompoundDrawables(Eq, (Drawable) null, (Drawable) null, (Drawable) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 37, 37, 37));
        gradientDrawable.setCornerRadius((float) Ayh.vDE(uQ.Is(), 12.0f));
        this.mTextView.setBackground(gradientDrawable);
        addView(this.mTextView);
    }

    public static void onResourceUpdated() {
        Context Is = uQ.Is();
        sSkipText = iEF.Is(Is, "tt_reward_screen_skip_tx");
        sDislikeTip = iEF.Is(Is, "tt_feedback_submit_text");
        sDislikeSendTip = iEF.Is(Is, "tt_feedback_thank_text") + "\n" + iEF.Is(Is, "tt_feedback_experience_text");
    }

    public void hide() {
        setVisibility(8);
        this.mHandler.removeCallbacksAndMessages((Object) null);
    }

    public void onDestroy() {
        setVisibility(8);
        this.mHandler.removeCallbacksAndMessages((Object) null);
    }

    public void show(final String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mHandler.removeCallbacksAndMessages((Object) null);
            this.mHandler.post(new Runnable() {
                public void run() {
                    if (TTAdDislikeToast.this.mTextView != null) {
                        TTAdDislikeToast.this.mTextView.setText(String.valueOf(str));
                    }
                    TTAdDislikeToast.this.setVisibility(0);
                }
            });
            this.mHandler.postDelayed(new Runnable() {
                public void run() {
                    TTAdDislikeToast.this.setVisibility(8);
                }
            }, 2000);
        }
    }

    public TTAdDislikeToast(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTAdDislikeToast(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHandler = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        initToast(context);
    }
}
