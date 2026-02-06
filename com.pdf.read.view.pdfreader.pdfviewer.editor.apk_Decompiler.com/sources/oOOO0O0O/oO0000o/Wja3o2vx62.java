package oOOO0O0O.oO0000O;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.data.ProductDetailsModel;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oooOoO.C7077Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8335OooOOOo;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

public abstract class Wja3o2vx62 {
    public static final String BsUTWEAMAI(Context context, Integer num) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        if (num.intValue() == 1) {
            String string = context.getString(R.string.tag_day);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.tag_days);
        C8255OooO0o0.OooOO0o(string2, "getString(...)");
        return string2;
    }

    public static final String DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        try {
            if (OooOO0.o0Oo0oo(str, ".", false) && str.length() > OooOO0.o00000Oo(str, ".", 0, false, 6)) {
                String substring = str.substring(OooOO0.o00000Oo(str, ".", 0, false, 6) + 1, str.length());
                C8255OooO0o0.OooOO0o(substring, "substring(...)");
                if (substring.charAt(0) == '0') {
                    String substring2 = str.substring(0, OooOO0.o00000Oo(str, ".", 0, false, 6));
                    C8255OooO0o0.OooOO0o(substring2, "substring(...)");
                    return substring2;
                } else if (substring.length() == 1) {
                    return str.concat("0");
                } else {
                    if (substring.length() > 2) {
                        return String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(Double.parseDouble(str))}, 1));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    public static final String HISPj7KHQ7(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, FirebaseAnalytics.Param.DISCOUNT);
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            char charAt = str2.charAt(i);
            if (Character.isDigit(charAt) || charAt == '.') {
                sb.append(charAt);
            }
        }
        Double OoooooO = C8335OooOOOo.OoooooO(sb.toString());
        double doubleValue = OoooooO != null ? OoooooO.doubleValue() : 0.0d;
        Pair OyIbF7L6XB = OyIbF7L6XB(str);
        String str3 = (String) OyIbF7L6XB.component1();
        Double OoooooO2 = C8335OooOOOo.OoooooO((String) OyIbF7L6XB.component2());
        if (OoooooO2 != null) {
            double doubleValue2 = OoooooO2.doubleValue();
            if (doubleValue >= 100.0d) {
                return String.format(Locale.getDefault(), "%s%.2f", Arrays.copyOf(new Object[]{str3, Double.valueOf(0.0d)}, 2));
            }
            double d = (double) 100;
            return String.format(Locale.getDefault(), "%s%.2f", Arrays.copyOf(new Object[]{str3, Double.valueOf((doubleValue2 * d) / (d - doubleValue))}, 2));
        }
        StringBuilder sb2 = new StringBuilder();
        int length2 = str.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char charAt2 = str.charAt(i2);
            if (Character.isDigit(charAt2) || charAt2 == '.' || charAt2 == ',') {
                sb2.append(charAt2);
            }
        }
        return String.valueOf(sb2.toString());
    }

    public static final AnimatorSet OooO00o(Activity activity, View view, View view2) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        C8255OooO0o0.OooOOO0(view, "sliderImageView");
        C8255OooO0o0.OooOOO0(view2, "sliderMainView");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", new float[]{-500.0f, (((float) (view.getWidth() + 500)) * activity.getResources().getDisplayMetrics().density) + 0.5f});
        ofFloat.setDuration(2000);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view2, new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe("scaleX", new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.5f, 1.05f), Keyframe.ofFloat(1.0f, 1.0f)}), PropertyValuesHolder.ofKeyframe("scaleY", new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.5f, 1.05f), Keyframe.ofFloat(1.0f, 1.0f)})});
        ofPropertyValuesHolder.setDuration(2000);
        ofPropertyValuesHolder.setInterpolator(new OvershootInterpolator());
        ofPropertyValuesHolder.setRepeatCount(-1);
        ofPropertyValuesHolder.setRepeatMode(1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, ofPropertyValuesHolder});
        animatorSet.start();
        return animatorSet;
    }

    public static final void OooO0O0(Activity activity, Function0 function0) {
        PaywallAllDataModel.PaywallDetailsModel payWallData;
        ProductDetailsModel productDetailsModel;
        C8255OooO0o0.OooOOO0(activity, "<this>");
        if (!PreferenceHolder.INSTANCE.isSubscribed(activity)) {
            Application application = activity.getApplication();
            BaseApplication baseApplication = application instanceof BaseApplication ? (BaseApplication) application : null;
            if (baseApplication != null && (payWallData = baseApplication.getPayWallData()) != null && C8337OooOOo0.o00Oo0(payWallData.getSubPaywall().getWantToShowSubPaywall(), "true", true)) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ArrayList<PaywallModel> allPurchaseDataList = new HISPj7KHQ7().DxDJysLV5r().getAllPurchaseDataList();
                if (allPurchaseDataList != null) {
                    for (PaywallModel paywallModel : allPurchaseDataList) {
                        if (!(paywallModel == null || (productDetailsModel = paywallModel.getProductDetailsModel()) == null)) {
                            if (C8255OooO0o0.OooO0o(payWallData.getSubPaywall().getBasePlan(), productDetailsModel.getSubscriptionPlanId())) {
                                ref$ObjectRef.element = new PaywallAllDataModel(payWallData, paywallModel);
                            } else if (productDetailsModel.getSubscriptionPlanId() == null && C8255OooO0o0.OooO0o(productDetailsModel.getPurchaseType(), "inapp") && C8255OooO0o0.OooO0o(payWallData.getSubPaywall().getBasePlan(), productDetailsModel.getPurchaseProductId())) {
                                ref$ObjectRef.element = new PaywallAllDataModel(payWallData, paywallModel);
                            }
                        }
                    }
                }
                if (ref$ObjectRef.element != null) {
                    activity.runOnUiThread(new C6585OooO0o0(27, activity, new C7077Wja3o2vx62(activity, ref$ObjectRef, function0, 2)));
                }
            }
        }
    }

    public static final Pair OyIbF7L6XB(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isLetter(charAt) || (!Character.isDigit(charAt) && !C8253OooO0Oo.OooOo(charAt) && charAt != '.' && charAt != ',')) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        int length2 = str.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char charAt2 = str.charAt(i2);
            if (Character.isDigit(charAt2) || charAt2 == '.') {
                sb3.append(charAt2);
            }
        }
        return new Pair(sb2, sb3.toString());
    }

    public static final String R7N8DF4OVS(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 100) {
                if (hashCode != 109) {
                    if (hashCode != 119) {
                        if (hashCode == 121 && str.equals("y")) {
                            String string = context.getString(R.string.tag_year);
                            C8255OooO0o0.OooOO0o(string, "getString(...)");
                            return string;
                        }
                    } else if (str.equals("w")) {
                        String string2 = context.getString(R.string.tag_week);
                        C8255OooO0o0.OooOO0o(string2, "getString(...)");
                        return string2;
                    }
                } else if (str.equals("m")) {
                    String string3 = context.getString(R.string.tag_month);
                    C8255OooO0o0.OooOO0o(string3, "getString(...)");
                    return string3;
                }
            } else if (str.equals("d")) {
                String string4 = context.getString(R.string.tag_day);
                C8255OooO0o0.OooOO0o(string4, "getString(...)");
                return string4;
            }
        }
        String string5 = context.getString(R.string.tag_month);
        C8255OooO0o0.OooOO0o(string5, "getString(...)");
        return string5;
    }

    public static final boolean SJowARcXwM(PaywallAllDataModel paywallAllDataModel) {
        C8255OooO0o0.OooOOO0(paywallAllDataModel, "<this>");
        try {
            if (paywallAllDataModel.getPaywallDataModel().getOneTimePurchaseOfferDetails() == null) {
                return false;
            }
            OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetails = paywallAllDataModel.getPaywallDataModel().getOneTimePurchaseOfferDetails();
            if ((oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getFormattedPrice() : null) == null) {
                return false;
            }
            String lowerCase = paywallAllDataModel.getPaywallDetailsModel().getMainPaywall().getPaywallPlanDetails().getPaywallOffer().getBasePlan().toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
            return OooOO0.o0Oo0oo(lowerCase, "lifetime", false);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0020, code lost:
        r1 = (r1 = r1.getIntroductoryDetails()).isIntroductoryOfferAvailable();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int Wja3o2vx62(com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r6) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "M"
            java.lang.String r1 = "W"
            java.lang.String r2 = "P"
            java.lang.String r3 = "D"
            java.lang.String r4 = "Y"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1, r3, r4}
            com.grow.common.utilities.subscription_module.data.PaywallModel r1 = r6.getPaywallDataModel()
            r2 = 0
            if (r1 == 0) goto L_0x002b
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r1 = r1.getIntroductoryDetails()
            if (r1 == 0) goto L_0x002b
            java.lang.Boolean r1 = r1.isIntroductoryOfferAvailable()
            if (r1 == 0) goto L_0x002b
            boolean r1 = r1.booleanValue()
            goto L_0x002c
        L_0x002b:
            r1 = r2
        L_0x002c:
            java.lang.String r3 = ""
            if (r1 == 0) goto L_0x0044
            com.grow.common.utilities.subscription_module.data.PaywallModel r6 = r6.getPaywallDataModel()
            if (r6 == 0) goto L_0x0042
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r6 = r6.getIntroductoryDetails()
            if (r6 == 0) goto L_0x0042
            java.lang.String r6 = r6.getBillingPeriodOriginal()
            if (r6 != 0) goto L_0x0057
        L_0x0042:
            r6 = r3
            goto L_0x0057
        L_0x0044:
            com.grow.common.utilities.subscription_module.data.PaywallModel r6 = r6.getPaywallDataModel()
            if (r6 == 0) goto L_0x0042
            com.grow.common.utilities.subscription_module.data.BillingDataModel r6 = r6.getBillingDataModel()
            if (r6 == 0) goto L_0x0042
            java.lang.String r6 = r6.getBillingPeriodOriginal()
            if (r6 != 0) goto L_0x0057
            goto L_0x0042
        L_0x0057:
            r1 = r2
        L_0x0058:
            r4 = 5
            if (r1 >= r4) goto L_0x006a
            r4 = r0[r1]
            boolean r5 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, r4, r2)
            if (r5 == 0) goto L_0x0067
            java.lang.String r6 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r6, r4, r3, r2)
        L_0x0067:
            int r1 = r1 + 1
            goto L_0x0058
        L_0x006a:
            int r6 = java.lang.Integer.parseInt(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0000O.Wja3o2vx62.Wja3o2vx62(com.grow.common.utilities.subscription_module.model.PaywallAllDataModel):int");
    }

    public static final boolean cWbN6pumKk(PaywallAllDataModel paywallAllDataModel) {
        OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetails;
        C8255OooO0o0.OooOOO0(paywallAllDataModel, "<this>");
        try {
            PaywallModel paywallDataModel = paywallAllDataModel.getPaywallDataModel();
            String str = null;
            if ((paywallDataModel != null ? paywallDataModel.getOneTimePurchaseOfferDetails() : null) == null) {
                return false;
            }
            PaywallModel paywallDataModel2 = paywallAllDataModel.getPaywallDataModel();
            if (!(paywallDataModel2 == null || (oneTimePurchaseOfferDetails = paywallDataModel2.getOneTimePurchaseOfferDetails()) == null)) {
                str = oneTimePurchaseOfferDetails.getFormattedPrice();
            }
            return str != null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = (r0 = r0.getIntroductoryDetails()).isIntroductoryOfferAvailable();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String eyd3OXAZgV(com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r2) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            com.grow.common.utilities.subscription_module.data.PaywallModel r0 = r2.getPaywallDataModel()
            if (r0 == 0) goto L_0x001c
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r0 = r0.getIntroductoryDetails()
            if (r0 == 0) goto L_0x001c
            java.lang.Boolean r0 = r0.isIntroductoryOfferAvailable()
            if (r0 == 0) goto L_0x001c
            boolean r0 = r0.booleanValue()
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0036
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r2.getPaywallDataModel()
            if (r2 == 0) goto L_0x0048
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r2 = r2.getIntroductoryDetails()
            if (r2 == 0) goto L_0x0048
            java.lang.String r2 = r2.getTrialPeriodType()
            if (r2 != 0) goto L_0x0034
            goto L_0x0048
        L_0x0034:
            r1 = r2
            goto L_0x0048
        L_0x0036:
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r2.getPaywallDataModel()
            if (r2 == 0) goto L_0x0048
            com.grow.common.utilities.subscription_module.data.BillingDataModel r2 = r2.getBillingDataModel()
            if (r2 == 0) goto L_0x0048
            java.lang.String r2 = r2.getBillingPeriodPeriodType()
            if (r2 != 0) goto L_0x0034
        L_0x0048:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0000O.Wja3o2vx62.eyd3OXAZgV(com.grow.common.utilities.subscription_module.model.PaywallAllDataModel):java.lang.String");
    }
}
