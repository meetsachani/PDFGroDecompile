package oOOO0O0O.o0oOoO;

import android.content.Context;
import com.android.billingclient.api.Purchase;
import com.grow.common.utilities.subscription_module.data.BillingDataModel;
import com.grow.common.utilities.subscription_module.data.IntroductoryDetails;
import com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.data.ProductDetailsModel;
import com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel;
import com.grow.common.utilities.subscription_module.helper.ProductBillingClientListener;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseFoundListener;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseHandleListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.HISPj7KHQ7;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00ooO0O.C3328DxDJysLV5r;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.C3343OooOOoo;
import oOOO0O0O.o00ooO0O.C3369Wja3o2vx62;
import oOOO0O0O.o00ooO0O.C3371eyd3OXAZgV;
import oOOO0O0O.o00ooO0O.OooOO0;
import oOOO0O0O.o00ooO0O.OooOO0O;
import oOOO0O0O.o00ooO0O.OooOOO;
import oOOO0O0O.o00ooO0O.OooOOO0;
import oOOO0O0O.o00ooO0O.OooOo00;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6366BsUTWEAMAI {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8218SJowARcXwM instance$delegate = HISPj7KHQ7.Wja3o2vx62(new C6368HISPj7KHQ7(0));
    @Nullable
    private C3328DxDJysLV5r billingClient;
    private boolean isAppAdFree;
    @Nullable
    private ProductBillingClientListener productBillingClientListener;
    @Nullable
    private ProductPurchaseHandleListener productPurchaseHandleListener;
    @Nullable
    private ArrayList<PaywallModel> purchaseList;

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, oOOO0O0O.o00ooO0O.HISPj7KHQ7] */
    public static void BsUTWEAMAI(C6366BsUTWEAMAI bsUTWEAMAI, Context context, C3336OooO0o0 oooO0o0, List list) {
        C8255OooO0o0.OooOOO0(oooO0o0, "billingResult");
        int Wja3o2vx62 = oooO0o0.Wja3o2vx62();
        if (Wja3o2vx62 != 0) {
            if (Wja3o2vx62 != 7) {
                ProductPurchaseHandleListener productPurchaseHandleListener2 = bsUTWEAMAI.productPurchaseHandleListener;
                if (productPurchaseHandleListener2 != null) {
                    int Wja3o2vx622 = oooO0o0.Wja3o2vx62();
                    String OooO00o = OooO00o(oooO0o0.Wja3o2vx62());
                    String json = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooO0o0);
                    C8255OooO0o0.OooOO0o(json, "toJson(...)");
                    productPurchaseHandleListener2.onPurchaseFailed(Wja3o2vx622, OooO00o, json);
                    return;
                }
                return;
            }
            bsUTWEAMAI.isAppAdFree = true;
            ProductPurchaseHandleListener productPurchaseHandleListener3 = bsUTWEAMAI.productPurchaseHandleListener;
            if (productPurchaseHandleListener3 != null) {
                productPurchaseHandleListener3.onPurchaseSuccess(OooO00o(oooO0o0.Wja3o2vx62()), (String) null, (String) null);
            }
        } else if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Purchase purchase = (Purchase) it2.next();
                C8255OooO0o0.OooOO0(purchase);
                bsUTWEAMAI.getClass();
                if (purchase.eyd3OXAZgV() == 1 && !purchase.BsUTWEAMAI()) {
                    ? obj = new Object();
                    obj.Wja3o2vx62(purchase.DxDJysLV5r());
                    C3369Wja3o2vx62 HISPj7KHQ72 = obj.HISPj7KHQ7();
                    C3328DxDJysLV5r OooO0OO = bsUTWEAMAI.OooO0OO(context);
                    if (OooO0OO != null) {
                        OooO0OO.HISPj7KHQ7(HISPj7KHQ72, new C4784OyIbF7L6XB(9, bsUTWEAMAI, purchase));
                    }
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x001a: MOVE  (r0v6 java.util.Collection) = (r9v0 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static kotlin.Unit DxDJysLV5r(android.content.Context r7, java.util.List r8, java.util.List r9, kotlin.jvm.functions.Function1 r10, oOOO0O0O.o0oOoO.C6366BsUTWEAMAI r11) {
        /*
            java.util.ArrayList<com.grow.common.utilities.subscription_module.data.PaywallModel> r0 = r11.purchaseList
            if (r0 == 0) goto L_0x0007
            r0.clear()
        L_0x0007:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r11.purchaseList = r0
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0019
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x003a
        L_0x0019:
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x003a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0025
            goto L_0x003a
        L_0x0025:
            if (r0 == 0) goto L_0x004a
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L_0x002e
            goto L_0x004a
        L_0x002e:
            oOOO0O0O.o00OoOo.DxDJysLV5r r8 = new oOOO0O0O.o00OoOo.DxDJysLV5r
            r0 = 7
            r8.<init>(r0, r11, r10)
            java.lang.String r10 = "subs"
            r11.OooO0O0(r7, r10, r9, r8)
            goto L_0x004a
        L_0x003a:
            oOOO0O0O.o0oOoO.eyd3OXAZgV r6 = new oOOO0O0O.o0oOoO.eyd3OXAZgV
            r5 = 0
            r0 = r6
            r1 = r11
            r2 = r7
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.String r9 = "inapp"
            r11.OooO0O0(r7, r9, r8, r6)
        L_0x004a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoO.C6366BsUTWEAMAI.DxDJysLV5r(android.content.Context, java.util.List, java.util.List, kotlin.jvm.functions.Function1, oOOO0O0O.o0oOoO.BsUTWEAMAI):kotlin.Unit");
    }

    public static void HISPj7KHQ7(C6366BsUTWEAMAI bsUTWEAMAI, ProductPurchaseFoundListener productPurchaseFoundListener, String str, Function0 function0, C3336OooO0o0 oooO0o0, List list) {
        C8255OooO0o0.OooOOO0(oooO0o0, "billingResult");
        C8255OooO0o0.OooOOO0(list, "purchaseList");
        int Wja3o2vx62 = oooO0o0.Wja3o2vx62();
        if (Wja3o2vx62 != 0 && Wja3o2vx62 != 7) {
            function0.invoke();
        } else if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.addAll(((Purchase) it2.next()).Wja3o2vx62());
            }
            bsUTWEAMAI.isAppAdFree = true;
            if (productPurchaseFoundListener != null) {
                String json = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) list);
                C8255OooO0o0.OooOO0o(json, "toJson(...)");
                productPurchaseFoundListener.onPurchaseFound(str, arrayList, json);
            }
        } else {
            bsUTWEAMAI.isAppAdFree = false;
            function0.invoke();
        }
    }

    public static String OooO00o(int i) {
        String str;
        switch (i) {
            case -3:
                str = "SERVICE_TIMEOUT";
                break;
            case -2:
                str = "FEATURE_NOT_SUPPORTED";
                break;
            case -1:
                str = "SERVICE_DISCONNECTED";
                break;
            case 0:
                str = "RESULT_OK";
                break;
            case 1:
                str = "USER_CANCELED";
                break;
            case 2:
                str = "SERVICE_UNAVAILABLE";
                break;
            case 3:
                str = "BILLING_UNAVAILABLE";
                break;
            case 4:
                str = "ITEM_UNAVAILABLE";
                break;
            case 5:
                str = "DEVELOPER_ERROR";
                break;
            case 6:
                str = "ERROR";
                break;
            case 7:
                str = "ITEM_ALREADY_OWNED";
                break;
            case 8:
                str = "ITEM_NOT_OWNED";
                break;
            default:
                str = "unDefined Error";
                break;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static Triple OooO0Oo(String str) {
        String str2;
        float intValue;
        String str3 = "not_found";
        float f = 1.0f;
        try {
            int length = str.length();
            int i = length - 1;
            String substring = str.substring(1, i);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            String substring2 = str.substring(i, length);
            C8255OooO0o0.OooOO0o(substring2, "substring(...)");
            Locale locale = Locale.ROOT;
            C8255OooO0o0.OooOO0o(locale, "ROOT");
            str2 = substring2.toLowerCase(locale);
            C8255OooO0o0.OooOO0o(str2, "toLowerCase(...)");
            int hashCode = str2.hashCode();
            if (hashCode != 100) {
                if (hashCode != 109) {
                    if (hashCode != 119) {
                        if (hashCode == 121) {
                            if (str2.equals("y")) {
                                intValue = substring.length() > 0 ? (float) (Integer.valueOf(substring).intValue() * 365) : 365.0f;
                            }
                        }
                        str2 = str3;
                        return new Triple(str3, str2, Float.valueOf(f));
                    } else if (!str2.equals("w")) {
                        str2 = str3;
                        return new Triple(str3, str2, Float.valueOf(f));
                    } else {
                        intValue = substring.length() > 0 ? (float) (Integer.valueOf(substring).intValue() * 7) : 7.0f;
                    }
                } else if (!str2.equals("m")) {
                    str2 = str3;
                    return new Triple(str3, str2, Float.valueOf(f));
                } else {
                    intValue = substring.length() > 0 ? (float) (Integer.valueOf(substring).intValue() * 30) : 30.0f;
                }
                f = intValue;
            } else {
                if (str2.equals("d")) {
                    if (substring.length() > 0) {
                        f = (float) Integer.valueOf(substring).intValue();
                    }
                }
                str2 = str3;
                return new Triple(str3, str2, Float.valueOf(f));
            }
            str3 = substring;
        } catch (Exception unused) {
        }
        return new Triple(str3, str2, Float.valueOf(f));
    }

    public static void R7N8DF4OVS(Function1 function1, C6366BsUTWEAMAI bsUTWEAMAI, C3336OooO0o0 oooO0o0, ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(oooO0o0, "billingResult");
        if (oooO0o0.Wja3o2vx62() == 0) {
            function1.invoke(arrayList);
            return;
        }
        ProductPurchaseHandleListener productPurchaseHandleListener2 = bsUTWEAMAI.productPurchaseHandleListener;
        if (productPurchaseHandleListener2 != null) {
            int Wja3o2vx62 = oooO0o0.Wja3o2vx62();
            String OooO00o = OooO00o(oooO0o0.Wja3o2vx62());
            String json = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooO0o0);
            C8255OooO0o0.OooOO0o(json, "toJson(...)");
            productPurchaseHandleListener2.onPurchaseFailed(Wja3o2vx62, OooO00o, json);
        }
    }

    public static Unit Wja3o2vx62(C6366BsUTWEAMAI bsUTWEAMAI, Function1 function1, List list) {
        IntroductoryDetails introductoryDetails;
        Float f;
        String str;
        String str2;
        String str3;
        Float f2;
        Integer num;
        Integer num2;
        Long l;
        String str4;
        String str5;
        String str6;
        String str7;
        ProductDetailsModel productDetailsModel;
        ProductDetailsModel productDetailsModel2;
        C6366BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        Function1 function12 = function1;
        List list2 = list;
        C8255OooO0o0.OooOOO0(list2, "subscriptionList");
        bsUTWEAMAI.getClass();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            OooOOO oooOOO = (OooOOO) it2.next();
            String DxDJysLV5r = oooOOO.DxDJysLV5r();
            C8255OooO0o0.OooOO0o(DxDJysLV5r, "getProductId(...)");
            String Wja3o2vx62 = oooOOO.Wja3o2vx62();
            C8255OooO0o0.OooOO0o(Wja3o2vx62, "getName(...)");
            String HISPj7KHQ72 = oooOOO.HISPj7KHQ7();
            C8255OooO0o0.OooOO0o(HISPj7KHQ72, "getDescription(...)");
            String cWbN6pumKk = oooOOO.cWbN6pumKk();
            C8255OooO0o0.OooOO0o(cWbN6pumKk, "getTitle(...)");
            String json = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooOOO.eyd3OXAZgV());
            String str8 = "toJson(...)";
            C8255OooO0o0.OooOO0o(json, str8);
            List<OooOOO0> R7N8DF4OVS = oooOOO.R7N8DF4OVS();
            if (R7N8DF4OVS != null) {
                for (OooOOO0 oooOOO0 : R7N8DF4OVS) {
                    String json2 = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooOOO0);
                    C8255OooO0o0.OooOO0o(json2, str8);
                    String DxDJysLV5r2 = oooOOO0.DxDJysLV5r();
                    C8255OooO0o0.OooOO0o(DxDJysLV5r2, "getOfferToken(...)");
                    String HISPj7KHQ73 = oooOOO0.HISPj7KHQ7();
                    C8255OooO0o0.OooOO0o(HISPj7KHQ73, "getBasePlanId(...)");
                    String Wja3o2vx622 = oooOOO0.Wja3o2vx62();
                    List eyd3OXAZgV = oooOOO0.eyd3OXAZgV();
                    C8255OooO0o0.OooOO0o(eyd3OXAZgV, "getOfferTags(...)");
                    List HISPj7KHQ74 = oooOOO0.BsUTWEAMAI().HISPj7KHQ7();
                    C8255OooO0o0.OooOO0o(HISPj7KHQ74, "getPricingPhaseList(...)");
                    Iterator it3 = it2;
                    String str9 = HISPj7KHQ73;
                    if (HISPj7KHQ74.size() == 1) {
                        OooOO0O oooOO0O = (OooOO0O) HISPj7KHQ74.get(0);
                        String eyd3OXAZgV2 = oooOO0O.eyd3OXAZgV();
                        String BsUTWEAMAI = oooOO0O.BsUTWEAMAI();
                        String Wja3o2vx623 = oooOO0O.Wja3o2vx62();
                        long DxDJysLV5r3 = oooOO0O.DxDJysLV5r();
                        Long valueOf = Long.valueOf(DxDJysLV5r3);
                        Integer valueOf2 = Integer.valueOf(oooOO0O.R7N8DF4OVS());
                        Integer valueOf3 = Integer.valueOf(oooOO0O.HISPj7KHQ7());
                        String str10 = eyd3OXAZgV2;
                        String Wja3o2vx624 = oooOO0O.Wja3o2vx62();
                        C8255OooO0o0.OooOO0o(Wja3o2vx624, "getBillingPeriod(...)");
                        Float f3 = (Float) OooO0Oo(Wja3o2vx624).getThird();
                        String str11 = BsUTWEAMAI;
                        String Wja3o2vx625 = oooOO0O.Wja3o2vx62();
                        C8255OooO0o0.OooOO0o(Wja3o2vx625, "getBillingPeriod(...)");
                        String Wja3o2vx626 = oooOO0O.Wja3o2vx62();
                        C8255OooO0o0.OooOO0o(Wja3o2vx626, "getBillingPeriod(...)");
                        String str12 = (String) OooO0Oo(Wja3o2vx625).getFirst();
                        str6 = DxDJysLV5r2;
                        str = (String) OooO0Oo(Wja3o2vx626).getSecond();
                        f = Float.valueOf(((float) (DxDJysLV5r3 / ((long) 1000000))) / f3.floatValue());
                        f2 = f3;
                        str2 = str12;
                        str3 = Wja3o2vx623;
                        l = valueOf;
                        num2 = valueOf2;
                        num = valueOf3;
                        str5 = str10;
                        str4 = str11;
                        introductoryDetails = null;
                        str7 = json2;
                    } else {
                        str6 = DxDJysLV5r2;
                        if (HISPj7KHQ74.size() == 2) {
                            OooOO0O oooOO0O2 = (OooOO0O) HISPj7KHQ74.get(0);
                            IntroductoryDetails introductoryDetails2 = new IntroductoryDetails((String) null, (Boolean) null, (String) null, (String) null, (Long) null, (Integer) null, (Integer) null, (String) null, (Float) null, (Float) null, (String) null, 2047, (C8263OyIbF7L6XB) null);
                            introductoryDetails2.setFormattedPrice(oooOO0O2.eyd3OXAZgV());
                            introductoryDetails2.setIntroductoryOfferAvailable(Boolean.valueOf(oooOO0O2.DxDJysLV5r() != 0));
                            introductoryDetails2.setPriceCurrencyCode(oooOO0O2.BsUTWEAMAI());
                            introductoryDetails2.setBillingPeriodOriginal(oooOO0O2.Wja3o2vx62());
                            introductoryDetails2.setPriceAmountMicros(Long.valueOf(oooOO0O2.DxDJysLV5r()));
                            introductoryDetails2.setRecurrenceMode(Integer.valueOf(oooOO0O2.R7N8DF4OVS()));
                            introductoryDetails2.setBillingCycleCount(Integer.valueOf(oooOO0O2.HISPj7KHQ7()));
                            String Wja3o2vx627 = oooOO0O2.Wja3o2vx62();
                            C8255OooO0o0.OooOO0o(Wja3o2vx627, "getBillingPeriod(...)");
                            introductoryDetails2.setFreeTrialPeriod((String) OooO0Oo(Wja3o2vx627).getFirst());
                            String Wja3o2vx628 = oooOO0O2.Wja3o2vx62();
                            C8255OooO0o0.OooOO0o(Wja3o2vx628, "getBillingPeriod(...)");
                            introductoryDetails2.setTrialPeriodType((String) OooO0Oo(Wja3o2vx628).getSecond());
                            String Wja3o2vx629 = oooOO0O2.Wja3o2vx62();
                            C8255OooO0o0.OooOO0o(Wja3o2vx629, "getBillingPeriod(...)");
                            introductoryDetails2.setFreeTrialInDays((Float) OooO0Oo(Wja3o2vx629).getThird());
                            Long priceAmountMicros = introductoryDetails2.getPriceAmountMicros();
                            C8255OooO0o0.OooOO0(priceAmountMicros);
                            str7 = json2;
                            long j = (long) 1000000;
                            Float freeTrialInDays = introductoryDetails2.getFreeTrialInDays();
                            C8255OooO0o0.OooOO0(freeTrialInDays);
                            introductoryDetails2.setPricePerDay(Float.valueOf(((float) (priceAmountMicros.longValue() / j)) / freeTrialInDays.floatValue()));
                            OooOO0O oooOO0O3 = (OooOO0O) HISPj7KHQ74.get(1);
                            String eyd3OXAZgV3 = oooOO0O3.eyd3OXAZgV();
                            String BsUTWEAMAI2 = oooOO0O3.BsUTWEAMAI();
                            String Wja3o2vx6210 = oooOO0O3.Wja3o2vx62();
                            long DxDJysLV5r4 = oooOO0O3.DxDJysLV5r();
                            Long valueOf4 = Long.valueOf(DxDJysLV5r4);
                            Integer valueOf5 = Integer.valueOf(oooOO0O3.R7N8DF4OVS());
                            Integer valueOf6 = Integer.valueOf(oooOO0O3.HISPj7KHQ7());
                            String str13 = eyd3OXAZgV3;
                            String Wja3o2vx6211 = oooOO0O3.Wja3o2vx62();
                            C8255OooO0o0.OooOO0o(Wja3o2vx6211, "getBillingPeriod(...)");
                            Float f4 = (Float) OooO0Oo(Wja3o2vx6211).getThird();
                            String str14 = BsUTWEAMAI2;
                            String Wja3o2vx6212 = oooOO0O3.Wja3o2vx62();
                            C8255OooO0o0.OooOO0o(Wja3o2vx6212, "getBillingPeriod(...)");
                            String Wja3o2vx6213 = oooOO0O3.Wja3o2vx62();
                            C8255OooO0o0.OooOO0o(Wja3o2vx6213, "getBillingPeriod(...)");
                            f2 = f4;
                            str2 = (String) OooO0Oo(Wja3o2vx6213).getFirst();
                            f = Float.valueOf(((float) (DxDJysLV5r4 / j)) / f4.floatValue());
                            str = (String) OooO0Oo(Wja3o2vx6212).getSecond();
                            l = valueOf4;
                            introductoryDetails = introductoryDetails2;
                            str3 = Wja3o2vx6210;
                            num2 = valueOf5;
                            str5 = str13;
                            num = valueOf6;
                            str4 = str14;
                        } else {
                            str7 = json2;
                            str5 = null;
                            str4 = null;
                            l = null;
                            num2 = null;
                            num = null;
                            f2 = null;
                            str3 = null;
                            str2 = null;
                            str = null;
                            f = null;
                            introductoryDetails = null;
                        }
                    }
                    String json3 = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooOOO);
                    C8255OooO0o0.OooOO0o(json3, str8);
                    String str15 = str8;
                    String str16 = json;
                    String str17 = cWbN6pumKk;
                    String str18 = HISPj7KHQ72;
                    PaywallModel paywallModel = new PaywallModel(new ProductDetailsModel(DxDJysLV5r, "subs", str9, cWbN6pumKk, HISPj7KHQ72, Wja3o2vx62, json3), new SubscriptionOfferDetailsModel(str7, str6, Wja3o2vx622, new ArrayList(eyd3OXAZgV), str5, str4, l, num2), new OneTimePurchaseOfferDetailsModel(str16, (String) null, (String) null, (Long) null, 14, (C8263OyIbF7L6XB) null), new BillingDataModel(num, f2, str3, str2, str, f), introductoryDetails);
                    C6366BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI;
                    ArrayList<PaywallModel> arrayList = bsUTWEAMAI3.purchaseList;
                    if (arrayList != null) {
                        if (!arrayList.isEmpty()) {
                            Iterator<T> it4 = arrayList.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                PaywallModel paywallModel2 = (PaywallModel) it4.next();
                                String purchaseProductId = (paywallModel2 == null || (productDetailsModel2 = paywallModel2.getProductDetailsModel()) == null) ? null : productDetailsModel2.getPurchaseProductId();
                                ProductDetailsModel productDetailsModel3 = paywallModel.getProductDetailsModel();
                                if (C8255OooO0o0.OooO0o(purchaseProductId, productDetailsModel3 != null ? productDetailsModel3.getPurchaseProductId() : null)) {
                                    String subscriptionPlanId = (paywallModel2 == null || (productDetailsModel = paywallModel2.getProductDetailsModel()) == null) ? null : productDetailsModel.getSubscriptionPlanId();
                                    ProductDetailsModel productDetailsModel4 = paywallModel.getProductDetailsModel();
                                    if (C8255OooO0o0.OooO0o(subscriptionPlanId, productDetailsModel4 != null ? productDetailsModel4.getSubscriptionPlanId() : null)) {
                                        break;
                                    }
                                }
                            }
                        }
                        ArrayList<PaywallModel> arrayList2 = bsUTWEAMAI3.purchaseList;
                        if (arrayList2 != null) {
                            arrayList2.add(paywallModel);
                        }
                    }
                    str8 = str15;
                    bsUTWEAMAI2 = bsUTWEAMAI3;
                    it2 = it3;
                    json = str16;
                    cWbN6pumKk = str17;
                    HISPj7KHQ72 = str18;
                    Function1 function13 = function1;
                }
            }
            function12 = function1;
            bsUTWEAMAI2 = bsUTWEAMAI2;
            it2 = it2;
        }
        C6366BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI2;
        Function1 function14 = function12;
        if (function14 != null) {
            ArrayList<PaywallModel> arrayList3 = bsUTWEAMAI4.purchaseList;
            function14.invoke(Boolean.valueOf(arrayList3 != null && (arrayList3.isEmpty() ^ true)));
        }
        return Unit.INSTANCE;
    }

    public static void cWbN6pumKk(C6366BsUTWEAMAI bsUTWEAMAI, Purchase purchase, C3336OooO0o0 oooO0o0) {
        C8255OooO0o0.OooOOO0(oooO0o0, "billingResult");
        if (oooO0o0.Wja3o2vx62() == 0) {
            bsUTWEAMAI.isAppAdFree = true;
            ProductPurchaseHandleListener productPurchaseHandleListener2 = bsUTWEAMAI.productPurchaseHandleListener;
            if (productPurchaseHandleListener2 != null) {
                productPurchaseHandleListener2.onPurchaseSuccess(OooO00o(oooO0o0.Wja3o2vx62()), purchase.HISPj7KHQ7(), purchase.DxDJysLV5r());
            }
        }
    }

    public static Unit eyd3OXAZgV(Context context, List list, List list2, Function1 function1, C6366BsUTWEAMAI bsUTWEAMAI) {
        String str;
        Long l;
        Float f;
        Object obj;
        ArrayList<PaywallModel> arrayList;
        Context context2 = context;
        List list3 = list;
        List list4 = list2;
        C6366BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        C8255OooO0o0.OooOOO0(list4, "inAppProductList");
        bsUTWEAMAI.getClass();
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            OooOOO oooOOO = (OooOOO) it2.next();
            String DxDJysLV5r = oooOOO.DxDJysLV5r();
            C8255OooO0o0.OooOO0o(DxDJysLV5r, "getProductId(...)");
            String Wja3o2vx62 = oooOOO.Wja3o2vx62();
            C8255OooO0o0.OooOO0o(Wja3o2vx62, "getName(...)");
            String HISPj7KHQ72 = oooOOO.HISPj7KHQ7();
            C8255OooO0o0.OooOO0o(HISPj7KHQ72, "getDescription(...)");
            String cWbN6pumKk = oooOOO.cWbN6pumKk();
            C8255OooO0o0.OooOO0o(cWbN6pumKk, "getTitle(...)");
            String json = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooOOO.eyd3OXAZgV());
            C8255OooO0o0.OooOO0o(json, "toJson(...)");
            String json2 = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooOOO.R7N8DF4OVS());
            C8255OooO0o0.OooOO0o(json2, "toJson(...)");
            OooOO0 eyd3OXAZgV = oooOOO.eyd3OXAZgV();
            String HISPj7KHQ73 = eyd3OXAZgV != null ? eyd3OXAZgV.HISPj7KHQ7() : null;
            OooOO0 eyd3OXAZgV2 = oooOOO.eyd3OXAZgV();
            String eyd3OXAZgV3 = eyd3OXAZgV2 != null ? eyd3OXAZgV2.eyd3OXAZgV() : null;
            OooOO0 eyd3OXAZgV4 = oooOOO.eyd3OXAZgV();
            Long valueOf = eyd3OXAZgV4 != null ? Long.valueOf(eyd3OXAZgV4.Wja3o2vx62()) : null;
            String string = context2.getString(R.string.paylib_one_time);
            Iterator it3 = it2;
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            if (valueOf != null) {
                l = valueOf;
                str = string;
                f = Float.valueOf(((float) (valueOf.longValue() / ((long) 1000000))) / 1.0f);
            } else {
                l = valueOf;
                str = string;
                f = null;
            }
            String json3 = C6369R7N8DF4OVS.HISPj7KHQ7().toJson((Object) oooOOO);
            C8255OooO0o0.OooOO0o(json3, "toJson(...)");
            String str2 = str;
            new PaywallModel(new ProductDetailsModel(DxDJysLV5r, "inapp", (String) null, cWbN6pumKk, HISPj7KHQ72, Wja3o2vx62, json3, 4, (C8263OyIbF7L6XB) null), new SubscriptionOfferDetailsModel(json2, (String) null, (String) null, (ArrayList) null, (String) null, (String) null, (Long) null, (Integer) null, 254, (C8263OyIbF7L6XB) null), new OneTimePurchaseOfferDetailsModel(json, HISPj7KHQ73, eyd3OXAZgV3, l), new BillingDataModel((Integer) null, Float.valueOf(1.0f), str2, str2, (String) null, f, 17, (C8263OyIbF7L6XB) null), (IntroductoryDetails) null, 16, (C8263OyIbF7L6XB) null);
            ArrayList<PaywallModel> arrayList2 = bsUTWEAMAI2.purchaseList;
            if (arrayList2 != null) {
                Object obj2 = obj;
                if (!arrayList2.contains(obj2) && (arrayList = bsUTWEAMAI2.purchaseList) != null) {
                    arrayList.add(obj2);
                }
            }
            it2 = it3;
        }
        Collection collection = list3;
        if (collection != null && !collection.isEmpty()) {
            bsUTWEAMAI2.OooO0O0(context2, "subs", list3, new C2516DxDJysLV5r(7, bsUTWEAMAI2, function1));
        }
        return Unit.INSTANCE;
    }

    public final void OooO(ProductBillingClientListener productBillingClientListener2) {
        this.productBillingClientListener = productBillingClientListener2;
    }

    public final void OooO0O0(Context context, String str, List list, Function1 function1) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                OooO0oO(context, str, oOOO0O0O.oO0oOo00.OooOO0.o0000ooO((String) it2.next()).toString(), new C6367DxDJysLV5r(function1, 0));
            }
        }
    }

    public final C3328DxDJysLV5r OooO0OO(Context context) {
        if (this.billingClient == null) {
            C3371eyd3OXAZgV eyd3oxazgv = new C3371eyd3OXAZgV(context);
            eyd3oxazgv.Wja3o2vx62();
            eyd3oxazgv.DxDJysLV5r(new C4784OyIbF7L6XB(8, this, context));
            this.billingClient = eyd3oxazgv.HISPj7KHQ7();
        }
        return this.billingClient;
    }

    public final ArrayList OooO0o() {
        return this.purchaseList;
    }

    public final ProductBillingClientListener OooO0o0() {
        return this.productBillingClientListener;
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooOOo0] */
    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.o00ooO0O.OooOOo, java.lang.Object] */
    public final void OooO0oO(Context context, String str, String str2, Function1 function1) {
        C3343OooOOoo oooOOoo = null;
        if (!(str == null || str2 == null)) {
            ? obj = new Object();
            obj.Wja3o2vx62(str2);
            obj.eyd3OXAZgV(str);
            oooOOoo = obj.HISPj7KHQ7();
        }
        List Oooo0o0 = C8368OooOo0o.Oooo0o0(oooOOoo);
        if (!Oooo0o0.isEmpty()) {
            ? obj2 = new Object();
            obj2.HISPj7KHQ7(Oooo0o0);
            OooOo00 oooOo00 = new OooOo00(obj2);
            C3328DxDJysLV5r OooO0OO = OooO0OO(context);
            if (OooO0OO != null) {
                OooO0OO.BsUTWEAMAI(oooOo00, new C4784OyIbF7L6XB(10, function1, this));
            }
        }
    }

    public final boolean OooO0oo() {
        return this.isAppAdFree;
    }

    public final void OooOO0(ProductPurchaseHandleListener productPurchaseHandleListener2) {
        this.productPurchaseHandleListener = productPurchaseHandleListener2;
    }

    public final void OooOO0O(Context context, Function0 function0) {
        C3328DxDJysLV5r OooO0OO = OooO0OO(context);
        if (OooO0OO == null) {
            return;
        }
        if (OooO0OO.eyd3OXAZgV() != 1) {
            OooO0OO.cWbN6pumKk(new C4022HISPj7KHQ7(5, function0, this));
        } else if (OooO0OO.eyd3OXAZgV() == 2) {
            function0.invoke();
        }
    }

    public final void OyIbF7L6XB() {
        ArrayList<PaywallModel> arrayList = this.purchaseList;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.purchaseList = new ArrayList<>();
    }
}
