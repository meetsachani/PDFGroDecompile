package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.EM;

public class PAGVideoMediaView extends PAGMediaView implements Is.C0087Is {
    private feP EM;
    private final com.bytedance.sdk.openadsdk.Is.vDE.Is Eq;
    private rJU vDE;

    public PAGVideoMediaView(Context context, @Nullable View view, @Nullable com.bytedance.sdk.openadsdk.Is.vDE.Is is) {
        super(context);
        Is(view);
        this.Eq = is;
    }

    private void Is(View view) {
        if (view instanceof rJU) {
            rJU rju = (rJU) view;
            this.vDE = rju;
            addView(rju, -1, -1);
        }
    }

    private boolean vDE() {
        rJU rju = this.vDE;
        if (rju != null) {
            return rju.vZ();
        }
        return false;
    }

    public void close() {
        rJU rju = this.vDE;
        if (rju != null) {
            rju.YWK();
        }
    }

    public long getVideoProgress() {
        rJU rju = this.vDE;
        if (rju == null || rju.getNativeVideoController() == null) {
            return 0;
        }
        return this.vDE.getNativeVideoController().rJU();
    }

    public void handleInterruptVideo() {
        if (!vDE()) {
            Is();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM.Is((ViewGroup) this, this.EM);
    }

    public void setMaterialMeta(feP fep) {
        this.EM = fep;
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof Is) {
            ((Is) onClickListener).Is((Is.C0087Is) this);
        }
    }

    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.Is.vDE.Is is = this.Eq;
        if (is != null) {
            is.Is((PAGVideoAdListener) new PAGVideoAdListener() {
                public void onVideoAdComplete() {
                    PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                    if (pAGVideoAdListener != null) {
                        pAGVideoAdListener.onVideoAdComplete();
                    }
                }

                public void onVideoAdPaused() {
                    PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                    if (pAGVideoAdListener != null) {
                        pAGVideoAdListener.onVideoAdPaused();
                    }
                }

                public void onVideoAdPlay() {
                    PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                    if (pAGVideoAdListener != null) {
                        pAGVideoAdListener.onVideoAdPlay();
                    }
                }

                public void onVideoError() {
                    PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                    if (pAGVideoAdListener != null) {
                        pAGVideoAdListener.onVideoError();
                    }
                }
            });
        }
    }

    private void Is() {
        rJU rju = this.vDE;
        if (rju != null) {
            rju.sWS();
        }
    }
}
