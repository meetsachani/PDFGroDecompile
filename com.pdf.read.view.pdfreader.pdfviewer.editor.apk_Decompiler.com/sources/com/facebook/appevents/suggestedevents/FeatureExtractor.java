package com.facebook.appevents.suggestedevents;

import android.util.Patterns;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.ironsource.jp;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class FeatureExtractor {
    @NotNull
    public static final FeatureExtractor INSTANCE = new Object();
    private static final int NUM_OF_FEATURES = 30;
    @NotNull
    private static final String REGEX_ADD_TO_CART_BUTTON_TEXT = "(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart";
    @NotNull
    private static final String REGEX_ADD_TO_CART_PAGE_TITLE = "(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy";
    @NotNull
    private static final String REGEX_CR_HAS_CONFIRM_PASSWORD_FIELD = "(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)";
    @NotNull
    private static final String REGEX_CR_HAS_LOG_IN_KEYWORDS = "(?i)(sign in)|login|signIn";
    @NotNull
    private static final String REGEX_CR_HAS_SIGN_ON_KEYWORDS = "(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)";
    @NotNull
    private static final String REGEX_CR_PASSWORD_FIELD = "password";
    private static Map<String, String> eventInfo;
    private static boolean initialized;
    private static Map<String, String> languageInfo;
    private static JSONObject rules;
    private static Map<String, String> textTypeInfo;

    @Nullable
    public static final float[] getDenseFeatures(@NotNull JSONObject jSONObject, @NotNull String str) {
        Class<FeatureExtractor> cls = FeatureExtractor.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(jSONObject, "viewHierarchy");
            C8255OooO0o0.OooOOO0(str, "appName");
            if (!initialized) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i = 0; i < 30; i++) {
                fArr[i] = 0.0f;
            }
            try {
                String lowerCase = str.toLowerCase();
                C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
                String optString = jSONObject.optString(ViewHierarchyConstants.SCREEN_NAME_KEY);
                JSONArray jSONArray = new JSONArray();
                FeatureExtractor featureExtractor = INSTANCE;
                featureExtractor.BsUTWEAMAI(jSONArray, jSONObject2);
                featureExtractor.SJowARcXwM(fArr, featureExtractor.DxDJysLV5r(jSONObject2));
                JSONObject HISPj7KHQ7 = featureExtractor.HISPj7KHQ7(jSONObject2);
                if (HISPj7KHQ7 == null) {
                    return null;
                }
                C8255OooO0o0.OooOO0o(optString, "screenName");
                String jSONObject3 = jSONObject2.toString();
                C8255OooO0o0.OooOO0o(jSONObject3, "viewTree.toString()");
                featureExtractor.SJowARcXwM(fArr, featureExtractor.eyd3OXAZgV(HISPj7KHQ7, jSONArray, optString, jSONObject3, lowerCase));
                return fArr;
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final String getTextFeature(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Class<FeatureExtractor> cls = FeatureExtractor.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "buttonText");
            C8255OooO0o0.OooOOO0(str2, "activityName");
            C8255OooO0o0.OooOOO0(str3, "appName");
            String lowerCase = (str3 + " | " + str2 + ", " + str).toLowerCase();
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void initialize(@Nullable File file) {
        Class<FeatureExtractor> cls = FeatureExtractor.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                rules = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                rules = new JSONObject(new String(bArr, eyd3OXAZgV.HISPj7KHQ7));
                try {
                    languageInfo = HISPj7KHQ7.SJowARcXwM(new Pair(ViewHierarchyConstants.ENGLISH, "1"), new Pair(ViewHierarchyConstants.GERMAN, "2"), new Pair(ViewHierarchyConstants.SPANISH, C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER), new Pair(ViewHierarchyConstants.JAPANESE, "4"));
                    eventInfo = HISPj7KHQ7.SJowARcXwM(new Pair(ViewHierarchyConstants.VIEW_CONTENT, "0"), new Pair(ViewHierarchyConstants.SEARCH, "1"), new Pair(ViewHierarchyConstants.ADD_TO_CART, "2"), new Pair(ViewHierarchyConstants.ADD_TO_WISHLIST, C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER), new Pair(ViewHierarchyConstants.INITIATE_CHECKOUT, "4"), new Pair(ViewHierarchyConstants.ADD_PAYMENT_INFO, CampaignEx.CLICKMODE_ON), new Pair(ViewHierarchyConstants.PURCHASE, "6"), new Pair(ViewHierarchyConstants.LEAD, jp.e), new Pair(ViewHierarchyConstants.COMPLETE_REGISTRATION, "8"));
                    textTypeInfo = HISPj7KHQ7.SJowARcXwM(new Pair(ViewHierarchyConstants.BUTTON_TEXT, "1"), new Pair(ViewHierarchyConstants.PAGE_TITLE, "2"), new Pair(ViewHierarchyConstants.RESOLVED_DOCUMENT_LINK, C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER), new Pair(ViewHierarchyConstants.BUTTON_ID, "4"));
                    initialized = true;
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, cls);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static final boolean isInitialized() {
        Class<FeatureExtractor> cls = FeatureExtractor.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            return initialized;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public final boolean BsUTWEAMAI(JSONArray jSONArray, JSONObject jSONObject) {
        boolean z;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean(ViewHierarchyConstants.IS_INTERACTED_KEY)) {
                return true;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
            int length = optJSONArray.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                } else if (optJSONArray.getJSONObject(i).optBoolean(ViewHierarchyConstants.IS_INTERACTED_KEY)) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            boolean z2 = z;
            JSONArray jSONArray2 = new JSONArray();
            if (z) {
                int length2 = optJSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    jSONArray.put(optJSONArray.getJSONObject(i2));
                }
            } else {
                int length3 = optJSONArray.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i3);
                    C8255OooO0o0.OooOO0o(jSONObject2, "child");
                    if (BsUTWEAMAI(jSONArray, jSONObject2)) {
                        jSONArray2.put(jSONObject2);
                        z2 = true;
                    }
                }
                jSONObject.put(ViewHierarchyConstants.CHILDREN_VIEW_KEY, jSONArray2);
            }
            return z2;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final float[] DxDJysLV5r(JSONObject jSONObject) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i = 0; i < 30; i++) {
                fArr[i] = 0.0f;
            }
            String optString = jSONObject.optString("text");
            C8255OooO0o0.OooOO0o(optString, "node.optString(TEXT_KEY)");
            String lowerCase = optString.toLowerCase();
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
            String optString2 = jSONObject.optString(ViewHierarchyConstants.HINT_KEY);
            C8255OooO0o0.OooOO0o(optString2, "node.optString(HINT_KEY)");
            String lowerCase2 = optString2.toLowerCase();
            C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase()");
            String optString3 = jSONObject.optString(ViewHierarchyConstants.CLASS_NAME_KEY);
            C8255OooO0o0.OooOO0o(optString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = optString3.toLowerCase();
            C8255OooO0o0.OooOO0o(lowerCase3, "this as java.lang.String).toLowerCase()");
            int optInt = jSONObject.optInt(ViewHierarchyConstants.INPUT_TYPE_KEY, -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (Wja3o2vx62(new String[]{"$", "amount", "price", d9.h.l}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (Wja3o2vx62(new String[]{REGEX_CR_PASSWORD_FIELD, "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (Wja3o2vx62(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (Wja3o2vx62(new String[]{"search"}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (optInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (optInt == 2 || optInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (optInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (OooOO0.o0Oo0oo(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (Wja3o2vx62(new String[]{CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (OooOO0.o0Oo0oo(lowerCase3, "radio", false) && OooOO0.o0Oo0oo(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
                int length = optJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    C8255OooO0o0.OooOO0o(jSONObject2, "childViews.getJSONObject(i)");
                    SJowARcXwM(fArr, DxDJysLV5r(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final JSONObject HISPj7KHQ7(JSONObject jSONObject) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean(ViewHierarchyConstants.IS_INTERACTED_KEY)) {
                return jSONObject;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
            if (optJSONArray == null) {
                return null;
            }
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                C8255OooO0o0.OooOO0o(jSONObject2, "children.getJSONObject(i)");
                JSONObject HISPj7KHQ7 = HISPj7KHQ7(jSONObject2);
                if (HISPj7KHQ7 != null) {
                    return HISPj7KHQ7;
                }
            }
            return null;
        } catch (JSONException unused) {
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    public final void OyIbF7L6XB(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                String optString = jSONObject.optString("text", "");
                C8255OooO0o0.OooOO0o(optString, "view.optString(TEXT_KEY, \"\")");
                String lowerCase = optString.toLowerCase();
                C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                String optString2 = jSONObject.optString(ViewHierarchyConstants.HINT_KEY, "");
                C8255OooO0o0.OooOO0o(optString2, "view.optString(HINT_KEY, \"\")");
                String lowerCase2 = optString2.toLowerCase();
                C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase()");
                if (lowerCase.length() > 0) {
                    sb.append(lowerCase);
                    sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                if (lowerCase2.length() > 0) {
                    sb2.append(lowerCase2);
                    sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                JSONArray optJSONArray = jSONObject.optJSONArray(ViewHierarchyConstants.CHILDREN_VIEW_KEY);
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        try {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                            C8255OooO0o0.OooOO0o(jSONObject2, "currentChildView");
                            OyIbF7L6XB(jSONObject2, sb, sb2);
                        } catch (JSONException unused) {
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean R7N8DF4OVS(String str, String str2) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final void SJowARcXwM(float[] fArr, float[] fArr2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                int length = fArr.length;
                for (int i = 0; i < length; i++) {
                    fArr[i] = fArr[i] + fArr2[i];
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean Wja3o2vx62(String[] strArr, String[] strArr2) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            for (String str : strArr) {
                for (String o0Oo0oo : strArr2) {
                    if (OooOO0.o0Oo0oo(o0Oo0oo, str, false)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final boolean cWbN6pumKk(String str, String str2, String str3) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = rules;
            String str4 = null;
            if (jSONObject != null) {
                JSONObject optJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
                if (optJSONObject3 != null) {
                    Map<String, String> map = languageInfo;
                    if (map != null) {
                        JSONObject optJSONObject4 = optJSONObject3.optJSONObject(map.get(ViewHierarchyConstants.ENGLISH));
                        if (!(optJSONObject4 == null || (optJSONObject = optJSONObject4.optJSONObject("rulesForEvent")) == null)) {
                            Map<String, String> map2 = eventInfo;
                            if (map2 != null) {
                                JSONObject optJSONObject5 = optJSONObject.optJSONObject(map2.get(str));
                                if (!(optJSONObject5 == null || (optJSONObject2 = optJSONObject5.optJSONObject("positiveRules")) == null)) {
                                    Map<String, String> map3 = textTypeInfo;
                                    if (map3 != null) {
                                        str4 = optJSONObject2.optString(map3.get(str2));
                                    } else {
                                        C8255OooO0o0.Ooooo00("textTypeInfo");
                                        throw null;
                                    }
                                }
                            } else {
                                C8255OooO0o0.Ooooo00("eventInfo");
                                throw null;
                            }
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("languageInfo");
                        throw null;
                    }
                }
                if (str4 == null) {
                    return false;
                }
                return R7N8DF4OVS(str4, str3);
            }
            C8255OooO0o0.Ooooo00("rules");
            throw null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final float[] eyd3OXAZgV(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        String str4 = str2;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i = 0; i < 30; i++) {
                fArr[i] = 0.0f;
            }
            int length = jSONArray.length();
            fArr[3] = length > 1 ? ((float) length) - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    C8255OooO0o0.OooOO0o(jSONObject2, "siblings.getJSONObject(i)");
                    if (!CrashShieldHandler.isObjectCrashing(this)) {
                        try {
                            if (((jSONObject2.optInt(ViewHierarchyConstants.CLASS_TYPE_BITMASK_KEY) & 1) << 5) > 0) {
                                fArr[9] = fArr[9] + 1.0f;
                            }
                        } catch (Throwable th) {
                            CrashShieldHandler.handleThrowable(th, this);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str5 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            OyIbF7L6XB(jSONObject, sb2, sb);
            String sb3 = sb.toString();
            C8255OooO0o0.OooOO0o(sb3, "hintSB.toString()");
            String sb4 = sb2.toString();
            C8255OooO0o0.OooOO0o(sb4, "textSB.toString()");
            fArr[15] = cWbN6pumKk(ViewHierarchyConstants.COMPLETE_REGISTRATION, ViewHierarchyConstants.BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr[16] = cWbN6pumKk(ViewHierarchyConstants.COMPLETE_REGISTRATION, ViewHierarchyConstants.PAGE_TITLE, str5) ? 1.0f : 0.0f;
            fArr[17] = cWbN6pumKk(ViewHierarchyConstants.COMPLETE_REGISTRATION, ViewHierarchyConstants.BUTTON_ID, sb3) ? 1.0f : 0.0f;
            fArr[18] = OooOO0.o0Oo0oo(str4, REGEX_CR_PASSWORD_FIELD, false) ? 1.0f : 0.0f;
            fArr[19] = R7N8DF4OVS(REGEX_CR_HAS_CONFIRM_PASSWORD_FIELD, str4) ? 1.0f : 0.0f;
            fArr[20] = R7N8DF4OVS(REGEX_CR_HAS_LOG_IN_KEYWORDS, str4) ? 1.0f : 0.0f;
            fArr[21] = R7N8DF4OVS(REGEX_CR_HAS_SIGN_ON_KEYWORDS, str4) ? 1.0f : 0.0f;
            fArr[22] = cWbN6pumKk(ViewHierarchyConstants.PURCHASE, ViewHierarchyConstants.BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr[24] = cWbN6pumKk(ViewHierarchyConstants.PURCHASE, ViewHierarchyConstants.PAGE_TITLE, str5) ? 1.0f : 0.0f;
            fArr[25] = R7N8DF4OVS(REGEX_ADD_TO_CART_BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr[27] = R7N8DF4OVS(REGEX_ADD_TO_CART_PAGE_TITLE, str5) ? 1.0f : 0.0f;
            fArr[28] = cWbN6pumKk(ViewHierarchyConstants.LEAD, ViewHierarchyConstants.BUTTON_TEXT, sb4) ? 1.0f : 0.0f;
            fArr[29] = cWbN6pumKk(ViewHierarchyConstants.LEAD, ViewHierarchyConstants.PAGE_TITLE, str5) ? 1.0f : 0.0f;
            return fArr;
        } catch (Throwable th2) {
            CrashShieldHandler.handleThrowable(th2, this);
            return null;
        }
    }
}
