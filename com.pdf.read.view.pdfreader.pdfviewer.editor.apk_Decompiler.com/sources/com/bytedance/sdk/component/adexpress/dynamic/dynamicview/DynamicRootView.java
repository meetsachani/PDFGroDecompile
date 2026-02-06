package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import com.bytedance.sdk.component.adexpress.dynamic.eV;
import com.bytedance.sdk.component.adexpress.dynamic.vDE;
import com.bytedance.sdk.component.adexpress.theme.Is;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.PLq;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DynamicRootView extends FrameLayout implements EM, Is {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private eV dynamicBaseWidget;
    private int logoUnionHeight = 0;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.rJU.Is mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private PLq mRenderListener;
    private vZ mRenderRequest;
    private ViewGroup mTimeOut = null;
    private vDE muteListener;
    protected final Bm renderResult;
    private int scoreCountWithIcon = 0;
    private List<Eq> timeOutListener = new ArrayList();
    private int timedown = 0;
    private eV videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, vZ vZVar, com.bytedance.sdk.component.adexpress.dynamic.rJU.Is is) {
        super(context);
        this.mContext = context;
        Bm bm = new Bm();
        this.renderResult = bm;
        bm.Is(2);
        this.mDynamicClickListener = is;
        is.Is((View) this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.Is(this);
        this.mIsMute = z;
        this.mRenderRequest = vZVar;
    }

    private void checkCanOpenLandingPage(Da da) {
        rJU eV;
        com.bytedance.sdk.component.adexpress.dynamic.EM.eV nO = da.nO();
        if (nO != null && (eV = nO.eV()) != null) {
            this.renderResult.vDE(eV.iM());
        }
    }

    private boolean checkSizeValid() {
        eV eVVar = this.dynamicBaseWidget;
        return eVVar.eV > 0.0f && eVVar.rJU > 0.0f;
    }

    private void setClipChildren(ViewGroup viewGroup, Da da) {
        ViewGroup viewGroup2;
        if (viewGroup != null && (viewGroup2 = (ViewGroup) viewGroup.getParent()) != null && da.Xfp()) {
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(false);
                viewGroup3.setClipToPadding(false);
            }
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void callBackRenderFail(int i, String str) {
        this.renderResult.Is(false);
        this.renderResult.vDE(i);
        this.renderResult.Is(str);
        this.mRenderListener.Is(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.rJU.Is getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public PLq getRenderListener() {
        return this.mRenderListener;
    }

    public vZ getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<Eq> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    public void onThemeChanged(int i) {
        eV eVVar = this.dynamicBaseWidget;
        if (eVVar != null) {
            eVVar.Is(i);
        }
    }

    public void onvideoComplate() {
        try {
            this.videoListener.Is();
        } catch (Exception unused) {
        }
    }

    public void render(Da da, int i) {
        this.dynamicBaseWidget = renderDynamicView(da, this, i);
        this.renderResult.Is(true);
        this.renderResult.Is((double) this.dynamicBaseWidget.eV);
        this.renderResult.vDE((double) this.dynamicBaseWidget.rJU);
        this.renderResult.Is(this.videoView);
        this.mRenderListener.Is(this.renderResult);
    }

    public eV renderDynamicView(Da da, ViewGroup viewGroup, int i) {
        if (da == null) {
            return null;
        }
        List<Da> PLq = da.PLq();
        eV Is = com.bytedance.sdk.component.adexpress.dynamic.Is.vDE.Is(this.mContext, this, da);
        if (Is instanceof vW) {
            callBackRenderFail(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(da);
        Is.Eq();
        if (viewGroup != null) {
            viewGroup.addView(Is);
            setClipChildren(viewGroup, da);
        }
        if (PLq == null || PLq.size() <= 0) {
            return null;
        }
        for (Da renderDynamicView : PLq) {
            renderDynamicView(renderDynamicView, Is, i);
        }
        return Is;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.vDE(view);
    }

    public void setLogoUnionHeight(int i) {
        this.logoUnionHeight = i;
    }

    public void setMuteListener(vDE vde) {
        this.muteListener = vde;
    }

    public void setRenderListener(PLq pLq) {
        this.mRenderListener = pLq;
        this.mDynamicClickListener.Is(pLq);
    }

    public void setScoreCountWithIcon(int i) {
        this.scoreCountWithIcon = i;
    }

    public void setSoundMute(boolean z) {
        vDE vde = this.muteListener;
        if (vde != null) {
            vde.setSoundMute(z);
        }
    }

    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.timeOutListener.size(); i3++) {
            if (this.timeOutListener.get(i3) != null) {
                Eq eq = this.timeOutListener.get(i3);
                boolean z2 = true;
                if (i != 1) {
                    z2 = false;
                }
                eq.Is(charSequence, z2, i2, z);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(Eq eq) {
        this.timeOutListener.add(eq);
    }

    public void setTimeUpdate(int i) {
        this.videoListener.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.timedown = i;
    }

    public void setVideoListener(eV eVVar) {
        this.videoListener = eVVar;
    }

    public void updateRenderInfoForVideo(double d, double d2, double d3, double d4, float f) {
        this.renderResult.Eq(d);
        this.renderResult.EM(d2);
        this.renderResult.eV(d3);
        this.renderResult.rJU(d4);
        this.renderResult.Is(f);
        this.renderResult.vDE(f);
        this.renderResult.Eq(f);
        this.renderResult.EM(f);
    }

    public void beginShowFromInvisible(eV eVVar, int i) {
        if (eVVar != null) {
            if (eVVar.getBeginInvisibleAndShow()) {
                eVVar.setVisibility(i);
                View view = eVVar.sWS;
                if (view != null) {
                    view.setVisibility(i);
                }
            }
            int childCount = eVVar.getChildCount();
            if (childCount > 0) {
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (eVVar.getChildAt(i2) instanceof eV) {
                        beginShowFromInvisible((eV) eVVar.getChildAt(i2), i);
                    }
                }
            }
        }
    }
}
