package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.ArrayList;
import java.util.List;

public class AcquireRewardPopViewParameters {
    public int autoDismissTime = 5;
    public AcquireRewardPopViewBehaviourListener behaviourListener;
    public int buttonBackgroundDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_33EF7601;
    public int buttonBackgroundLightColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF8B00;
    public int buttonTextDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_D26700;
    public int buttonTextLightColor = -1;
    public boolean canClickMaskArea = true;
    public int containerBackgroundColor = AcquireRewardPopViewConst.DEFAULT_COLOR_50000000;
    public String failTip;
    public int failTipTextColor = -1;
    public String failTitle;
    public int failTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_8B6B45;
    public int failTitleGradientStartColor = -1;
    public int failTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_3B3127;
    public float failTitleShadowDx = 1.5f;
    public float failTitleShadowDy = 1.8f;
    public float failTitleShadowRadius = 3.0f;
    public int failTitleTextSize = 40;
    public String language;
    public String placementId;
    public int reduceTime = 0;
    public List<String> rightAnswerList;
    public String slideSuccessTitle;
    public String slideTip;
    public String slideTitle;
    public String successTip;
    public int successTipTextColor = -1;
    public String successTitle;
    public int successTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
    public int successTitleGradientStartColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
    public int successTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
    public float successTitleShadowDx = 1.5f;
    public float successTitleShadowDy = 1.8f;
    public float successTitleShadowRadius = 3.0f;
    public int successTitleTextSize = 40;
    public int tipTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_89664C;
    public String tips;
    public String title;
    public int titleTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_E56F19;
    public String unitId;
    public int viewBackLayerBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF932B;
    public int viewBackLayerTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFC27A;
    public int viewForegroundBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFE0B5;
    public int viewForegroundTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBE2;
    public int viewType;
    public List<String> wrongAnswerList;

    public static class Builder {
        private AcquireRewardPopViewParameters a;

        public Builder(String str, String str2, int i, String str3) {
            AcquireRewardPopViewParameters acquireRewardPopViewParameters = new AcquireRewardPopViewParameters();
            this.a = acquireRewardPopViewParameters;
            acquireRewardPopViewParameters.placementId = str;
            acquireRewardPopViewParameters.unitId = str2;
            acquireRewardPopViewParameters.viewType = i;
            acquireRewardPopViewParameters.language = str3;
            a(str3);
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x006b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a(java.lang.String r6) {
            /*
                r5 = this;
                boolean r0 = android.text.TextUtils.isEmpty(r6)
                java.lang.String r1 = "KO"
                java.lang.String r2 = "JA"
                java.lang.String r3 = "ZH"
                java.lang.String r4 = "EN"
                if (r0 == 0) goto L_0x0010
            L_0x000e:
                r6 = r4
                goto L_0x0036
            L_0x0010:
                java.lang.String r0 = "CN"
                boolean r0 = r6.equalsIgnoreCase(r0)
                if (r0 == 0) goto L_0x001a
                r6 = r3
                goto L_0x0036
            L_0x001a:
                java.lang.String r0 = "UK"
                boolean r0 = r6.equalsIgnoreCase(r0)
                if (r0 == 0) goto L_0x0023
                goto L_0x000e
            L_0x0023:
                java.lang.String r0 = "JP"
                boolean r0 = r6.equalsIgnoreCase(r0)
                if (r0 == 0) goto L_0x002d
                r6 = r2
                goto L_0x0036
            L_0x002d:
                java.lang.String r0 = "KR"
                boolean r6 = r6.equalsIgnoreCase(r0)
                if (r6 == 0) goto L_0x000e
                r6 = r1
            L_0x0036:
                boolean r0 = r6.equalsIgnoreCase(r3)
                if (r0 == 0) goto L_0x006b
                com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters r6 = r5.a
                java.lang.String r0 = "现在播放的是以下何广告?"
                r6.title = r0
                java.lang.String r0 = "答对问题即可提前%1$s秒跳过视频播放并获得奖励"
                r6.tips = r0
                java.lang.String r0 = "回答正确!"
                r6.successTitle = r0
                java.lang.String r0 = "恭喜您可提前%1$s秒跳过视频并获得奖励"
                r6.successTip = r0
                java.lang.String r0 = "回答错误!"
                r6.failTitle = r0
                java.lang.String r0 = "下次再接再厉"
                r6.failTip = r0
                java.lang.String r0 = "滑动视频 获得奖励"
                r6.slideTitle = r0
                java.lang.String r0 = "完成滑动即可提前%1$s秒跳过视频播放"
                r6.slideTip = r0
                java.lang.String r0 = "完成滑动!"
                r6.slideSuccessTitle = r0
                java.lang.String[] r0 = com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_CN
                java.util.List r0 = java.util.Arrays.asList(r0)
                r6.wrongAnswerList = r0
                return
            L_0x006b:
                boolean r0 = r6.equalsIgnoreCase(r4)
                if (r0 == 0) goto L_0x00a0
                com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters r6 = r5.a
                java.lang.String r0 = "Which of the following ads is currently playing?"
                r6.title = r0
                java.lang.String r0 = "Answer the question correctly to skip the video %1$ss early and get reward."
                r6.tips = r0
                java.lang.String r0 = "Correct!"
                r6.successTitle = r0
                java.lang.String r0 = "Congrats!You can skip the video %1$ss earlier and get the reward"
                r6.successTip = r0
                java.lang.String r0 = "Wrong answer!"
                r6.failTitle = r0
                java.lang.String r0 = "Try again next time"
                r6.failTip = r0
                java.lang.String r0 = "Scroll the video to get reward"
                r6.slideTitle = r0
                java.lang.String r0 = "Scroll the video to skip the video %1$ss early."
                r6.slideTip = r0
                java.lang.String r0 = "Finish scrolling!"
                r6.slideSuccessTitle = r0
                java.lang.String[] r0 = com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_EN
                java.util.List r0 = java.util.Arrays.asList(r0)
                r6.wrongAnswerList = r0
                return
            L_0x00a0:
                boolean r0 = r6.equalsIgnoreCase(r2)
                if (r0 == 0) goto L_0x00d5
                com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters r6 = r5.a
                java.lang.String r0 = "現在流れている広告はどれですか?"
                r6.title = r0
                java.lang.String r0 = "質問に正しく答えますとビデオを%1$s秒早めにスキップできます。"
                r6.tips = r0
                java.lang.String r0 = "正解です!"
                r6.successTitle = r0
                java.lang.String r0 = "おめでとう！ビデオ%1$s秒を早くスキップしてリワードを得ることができます。"
                r6.successTip = r0
                java.lang.String r0 = "間違えました！"
                r6.failTitle = r0
                java.lang.String r0 = "今度また挑戦してみてください"
                r6.failTip = r0
                java.lang.String r0 = "動画をスクロールしてリワードを獲得しましょう"
                r6.slideTitle = r0
                java.lang.String r0 = "スクロールしますとビデオを%1$s秒早めにスキップできます。"
                r6.slideTip = r0
                java.lang.String r0 = "スクロールㅈ完了！"
                r6.slideSuccessTitle = r0
                java.lang.String[] r0 = com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_JP
                java.util.List r0 = java.util.Arrays.asList(r0)
                r6.wrongAnswerList = r0
                return
            L_0x00d5:
                boolean r6 = r6.equalsIgnoreCase(r1)
                if (r6 == 0) goto L_0x0109
                com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters r6 = r5.a
                java.lang.String r0 = "지금  재생 중인 광고는 어느것입니까?"
                r6.title = r0
                java.lang.String r0 = "정답을 올리면 비디오를 %1$s초 일찍 건너뛸 수 있습니다."
                r6.tips = r0
                java.lang.String r0 = "정답입니다！"
                r6.successTitle = r0
                java.lang.String r0 = "축하합니다! 비디오 %1$s초를  일찍 건너뛰고 보상을 받을 수 있습니다."
                r6.successTip = r0
                java.lang.String r0 = "틀렸습니다！"
                r6.failTitle = r0
                java.lang.String r0 = "다음에 다시 도전해보세요"
                r6.failTip = r0
                java.lang.String r0 = "비디오를 스크롤해서 보상을 받으세요"
                r6.slideTitle = r0
                java.lang.String r0 = "스크롤하시면 비디오를 %1$s초 일찍 건너뛸 수 있습니다."
                r6.slideTip = r0
                java.lang.String r0 = "스크롤 완성!"
                r6.slideSuccessTitle = r0
                java.lang.String[] r0 = com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_KR
                java.util.List r0 = java.util.Arrays.asList(r0)
                r6.wrongAnswerList = r0
            L_0x0109:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters.Builder.a(java.lang.String):void");
        }

        public AcquireRewardPopViewParameters build() {
            return this.a;
        }

        public Builder setAutoDismissTime(int i) {
            this.a.autoDismissTime = i;
            return this;
        }

        public Builder setBehaviourListener(AcquireRewardPopViewBehaviourListener acquireRewardPopViewBehaviourListener) {
            this.a.behaviourListener = acquireRewardPopViewBehaviourListener;
            return this;
        }

        public Builder setButtonBackgroundDarkColor(int i) {
            this.a.buttonBackgroundDarkColor = i;
            return this;
        }

        public Builder setButtonBackgroundLightColor(int i) {
            this.a.buttonBackgroundLightColor = i;
            return this;
        }

        public Builder setButtonTextDarkColor(int i) {
            this.a.buttonTextDarkColor = i;
            return this;
        }

        public Builder setButtonTextLightColor(int i) {
            this.a.buttonTextLightColor = i;
            return this;
        }

        public Builder setCanClickMaskArea(boolean z) {
            this.a.canClickMaskArea = z;
            return this;
        }

        public Builder setContainerBackgroundColor(int i) {
            this.a.containerBackgroundColor = i;
            return this;
        }

        public Builder setFailTip(String str) {
            this.a.failTip = str;
            return this;
        }

        public Builder setFailTipTextColor(int i) {
            this.a.failTipTextColor = i;
            return this;
        }

        public Builder setFailTitle(String str) {
            this.a.failTitle = str;
            return this;
        }

        public Builder setFailTitleGradientEndColor(int i) {
            this.a.failTitleGradientEndColor = i;
            return this;
        }

        public Builder setFailTitleGradientStartColor(int i) {
            this.a.failTitleGradientStartColor = i;
            return this;
        }

        public Builder setFailTitleShadowColor(int i) {
            this.a.failTitleShadowColor = i;
            return this;
        }

        public Builder setFailTitleShadowDx(float f) {
            this.a.failTitleShadowDx = f;
            return this;
        }

        public Builder setFailTitleShadowDy(float f) {
            this.a.failTitleShadowDy = f;
            return this;
        }

        public Builder setFailTitleShadowRadius(float f) {
            this.a.failTitleShadowRadius = f;
            return this;
        }

        public Builder setFailTitleTextSize(int i) {
            this.a.failTitleTextSize = i;
            return this;
        }

        public Builder setReduceTime(int i) {
            this.a.reduceTime = i;
            return this;
        }

        public Builder setRightAnswerList(ArrayList<String> arrayList) {
            this.a.rightAnswerList = arrayList;
            return this;
        }

        public Builder setSlideSuccessTitle(String str) {
            this.a.slideSuccessTitle = str;
            return this;
        }

        public Builder setSlideTip(String str) {
            this.a.slideTip = str;
            return this;
        }

        public Builder setSlideTitle(String str) {
            this.a.slideTitle = str;
            return this;
        }

        public Builder setSuccessTip(String str) {
            this.a.successTip = str;
            return this;
        }

        public Builder setSuccessTipTextColor(int i) {
            this.a.successTipTextColor = i;
            return this;
        }

        public Builder setSuccessTitle(String str) {
            this.a.successTitle = str;
            return this;
        }

        public Builder setSuccessTitleGradientEndColor(int i) {
            this.a.successTitleGradientEndColor = i;
            return this;
        }

        public Builder setSuccessTitleGradientStartColor(int i) {
            this.a.successTitleGradientStartColor = i;
            return this;
        }

        public Builder setSuccessTitleShadowColor(int i) {
            this.a.successTitleShadowColor = i;
            return this;
        }

        public Builder setSuccessTitleShadowDx(float f) {
            this.a.successTitleShadowDx = f;
            return this;
        }

        public Builder setSuccessTitleShadowDy(float f) {
            this.a.successTitleShadowDy = f;
            return this;
        }

        public Builder setSuccessTitleShadowRadius(float f) {
            this.a.successTitleShadowRadius = f;
            return this;
        }

        public Builder setSuccessTitleTextSize(int i) {
            this.a.successTitleTextSize = i;
            return this;
        }

        public Builder setTipTextColor(int i) {
            this.a.tipTextColor = i;
            return this;
        }

        public Builder setTips(String str) {
            this.a.tips = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.a.title = str;
            return this;
        }

        public Builder setTitleTextColor(int i) {
            this.a.titleTextColor = i;
            return this;
        }

        public Builder setViewBackLayerBottomColor(int i) {
            this.a.viewBackLayerBottomColor = i;
            return this;
        }

        public Builder setViewBackLayerTopColor(int i) {
            this.a.viewBackLayerTopColor = i;
            return this;
        }

        public Builder setViewForegroundBottomColor(int i) {
            this.a.viewForegroundBottomColor = i;
            return this;
        }

        public Builder setViewForegroundTopColor(int i) {
            this.a.viewForegroundTopColor = i;
            return this;
        }

        public Builder setWrongAnswerList(ArrayList<String> arrayList) {
            this.a.wrongAnswerList = arrayList;
            return this;
        }
    }

    public static Builder builder(String str, String str2, int i, String str3) {
        if (TextUtils.isEmpty(str2)) {
            o0.b("AcquireRewardPopViewParameters", "Unit id must not null.");
            return null;
        }
        if (i == 0) {
            i = 1;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "EN";
        }
        return new Builder(str, str2, i, str3);
    }
}
