package com.facebook.appevents.cloudbridge;

import com.facebook.FacebookSdk;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.cloudbridge.AppEventType;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class AppEventsConversionsAPITransformer {
    @NotNull
    public static final AppEventsConversionsAPITransformer INSTANCE = new Object();
    @NotNull
    public static final String TAG = "AppEventsConversionsAPITransformer";
    @NotNull
    public static final Map<CustomEventField, SectionCustomEventFieldMapping> customEventTransformations;
    @NotNull
    public static final Map<String, ConversionsAPIEventName> standardEventTransformations = HISPj7KHQ7.SJowARcXwM(new Pair(AppEventsConstants.EVENT_NAME_UNLOCKED_ACHIEVEMENT, ConversionsAPIEventName.UNLOCKED_ACHIEVEMENT), new Pair(AppEventsConstants.EVENT_NAME_ACTIVATED_APP, ConversionsAPIEventName.ACTIVATED_APP), new Pair(AppEventsConstants.EVENT_NAME_ADDED_PAYMENT_INFO, ConversionsAPIEventName.ADDED_PAYMENT_INFO), new Pair(AppEventsConstants.EVENT_NAME_ADDED_TO_CART, ConversionsAPIEventName.ADDED_TO_CART), new Pair(AppEventsConstants.EVENT_NAME_ADDED_TO_WISHLIST, ConversionsAPIEventName.ADDED_TO_WISHLIST), new Pair(AppEventsConstants.EVENT_NAME_COMPLETED_REGISTRATION, ConversionsAPIEventName.COMPLETED_REGISTRATION), new Pair(AppEventsConstants.EVENT_NAME_VIEWED_CONTENT, ConversionsAPIEventName.VIEWED_CONTENT), new Pair(AppEventsConstants.EVENT_NAME_INITIATED_CHECKOUT, ConversionsAPIEventName.INITIATED_CHECKOUT), new Pair(AppEventsConstants.EVENT_NAME_ACHIEVED_LEVEL, ConversionsAPIEventName.ACHIEVED_LEVEL), new Pair(AppEventsConstants.EVENT_NAME_PURCHASED, ConversionsAPIEventName.PURCHASED), new Pair(AppEventsConstants.EVENT_NAME_RATED, ConversionsAPIEventName.RATED), new Pair(AppEventsConstants.EVENT_NAME_SEARCHED, ConversionsAPIEventName.SEARCHED), new Pair(AppEventsConstants.EVENT_NAME_SPENT_CREDITS, ConversionsAPIEventName.SPENT_CREDITS), new Pair(AppEventsConstants.EVENT_NAME_COMPLETED_TUTORIAL, ConversionsAPIEventName.COMPLETED_TUTORIAL));
    @NotNull
    private static final Map<AppEventUserAndAppDataField, SectionFieldMapping> topLevelTransformations;

    public enum DataProcessingParameterName {
        OPTIONS(FacebookSdk.DATA_PROCESSION_OPTIONS),
        COUNTRY(FacebookSdk.DATA_PROCESSION_OPTIONS_COUNTRY),
        STATE(FacebookSdk.DATA_PROCESSION_OPTIONS_STATE);
        
        @NotNull
        public static final Companion Companion = null;
        @NotNull
        private final String rawValue;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @Nullable
            public final DataProcessingParameterName invoke(@NotNull String str) {
                C8255OooO0o0.OooOOO0(str, "rawValue");
                for (DataProcessingParameterName dataProcessingParameterName : DataProcessingParameterName.values()) {
                    if (C8255OooO0o0.OooO0o(dataProcessingParameterName.getRawValue(), str)) {
                        return dataProcessingParameterName;
                    }
                }
                return null;
            }
        }

        static {
            Companion = new Companion((C8263OyIbF7L6XB) null);
        }

        private DataProcessingParameterName(String str) {
            this.rawValue = str;
        }

        @NotNull
        public final String getRawValue() {
            return this.rawValue;
        }
    }

    public static final class SectionCustomEventFieldMapping {
        @NotNull
        private ConversionsAPICustomEventField field;
        @Nullable
        private ConversionsAPISection section;

        public SectionCustomEventFieldMapping(@Nullable ConversionsAPISection conversionsAPISection, @NotNull ConversionsAPICustomEventField conversionsAPICustomEventField) {
            C8255OooO0o0.OooOOO0(conversionsAPICustomEventField, "field");
            this.section = conversionsAPISection;
            this.field = conversionsAPICustomEventField;
        }

        public static /* synthetic */ SectionCustomEventFieldMapping copy$default(SectionCustomEventFieldMapping sectionCustomEventFieldMapping, ConversionsAPISection conversionsAPISection, ConversionsAPICustomEventField conversionsAPICustomEventField, int i, Object obj) {
            if ((i & 1) != 0) {
                conversionsAPISection = sectionCustomEventFieldMapping.section;
            }
            if ((i & 2) != 0) {
                conversionsAPICustomEventField = sectionCustomEventFieldMapping.field;
            }
            return sectionCustomEventFieldMapping.copy(conversionsAPISection, conversionsAPICustomEventField);
        }

        @Nullable
        public final ConversionsAPISection component1() {
            return this.section;
        }

        @NotNull
        public final ConversionsAPICustomEventField component2() {
            return this.field;
        }

        @NotNull
        public final SectionCustomEventFieldMapping copy(@Nullable ConversionsAPISection conversionsAPISection, @NotNull ConversionsAPICustomEventField conversionsAPICustomEventField) {
            C8255OooO0o0.OooOOO0(conversionsAPICustomEventField, "field");
            return new SectionCustomEventFieldMapping(conversionsAPISection, conversionsAPICustomEventField);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SectionCustomEventFieldMapping)) {
                return false;
            }
            SectionCustomEventFieldMapping sectionCustomEventFieldMapping = (SectionCustomEventFieldMapping) obj;
            return this.section == sectionCustomEventFieldMapping.section && this.field == sectionCustomEventFieldMapping.field;
        }

        @NotNull
        public final ConversionsAPICustomEventField getField() {
            return this.field;
        }

        @Nullable
        public final ConversionsAPISection getSection() {
            return this.section;
        }

        public int hashCode() {
            ConversionsAPISection conversionsAPISection = this.section;
            return this.field.hashCode() + ((conversionsAPISection == null ? 0 : conversionsAPISection.hashCode()) * 31);
        }

        public final void setField(@NotNull ConversionsAPICustomEventField conversionsAPICustomEventField) {
            C8255OooO0o0.OooOOO0(conversionsAPICustomEventField, "<set-?>");
            this.field = conversionsAPICustomEventField;
        }

        public final void setSection(@Nullable ConversionsAPISection conversionsAPISection) {
            this.section = conversionsAPISection;
        }

        @NotNull
        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.section + ", field=" + this.field + ')';
        }
    }

    public static final class SectionFieldMapping {
        @Nullable
        private ConversionsAPIUserAndAppDataField field;
        @NotNull
        private ConversionsAPISection section;

        public SectionFieldMapping(@NotNull ConversionsAPISection conversionsAPISection, @Nullable ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField) {
            C8255OooO0o0.OooOOO0(conversionsAPISection, "section");
            this.section = conversionsAPISection;
            this.field = conversionsAPIUserAndAppDataField;
        }

        public static /* synthetic */ SectionFieldMapping copy$default(SectionFieldMapping sectionFieldMapping, ConversionsAPISection conversionsAPISection, ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField, int i, Object obj) {
            if ((i & 1) != 0) {
                conversionsAPISection = sectionFieldMapping.section;
            }
            if ((i & 2) != 0) {
                conversionsAPIUserAndAppDataField = sectionFieldMapping.field;
            }
            return sectionFieldMapping.copy(conversionsAPISection, conversionsAPIUserAndAppDataField);
        }

        @NotNull
        public final ConversionsAPISection component1() {
            return this.section;
        }

        @Nullable
        public final ConversionsAPIUserAndAppDataField component2() {
            return this.field;
        }

        @NotNull
        public final SectionFieldMapping copy(@NotNull ConversionsAPISection conversionsAPISection, @Nullable ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField) {
            C8255OooO0o0.OooOOO0(conversionsAPISection, "section");
            return new SectionFieldMapping(conversionsAPISection, conversionsAPIUserAndAppDataField);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SectionFieldMapping)) {
                return false;
            }
            SectionFieldMapping sectionFieldMapping = (SectionFieldMapping) obj;
            return this.section == sectionFieldMapping.section && this.field == sectionFieldMapping.field;
        }

        @Nullable
        public final ConversionsAPIUserAndAppDataField getField() {
            return this.field;
        }

        @NotNull
        public final ConversionsAPISection getSection() {
            return this.section;
        }

        public int hashCode() {
            int hashCode = this.section.hashCode() * 31;
            ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField = this.field;
            return hashCode + (conversionsAPIUserAndAppDataField == null ? 0 : conversionsAPIUserAndAppDataField.hashCode());
        }

        public final void setField(@Nullable ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField) {
            this.field = conversionsAPIUserAndAppDataField;
        }

        public final void setSection(@NotNull ConversionsAPISection conversionsAPISection) {
            C8255OooO0o0.OooOOO0(conversionsAPISection, "<set-?>");
            this.section = conversionsAPISection;
        }

        @NotNull
        public String toString() {
            return "SectionFieldMapping(section=" + this.section + ", field=" + this.field + ')';
        }
    }

    public enum ValueTransformationType {
        ARRAY,
        BOOL,
        INT;
        
        @NotNull
        public static final Companion Companion = null;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @Nullable
            public final ValueTransformationType invoke(@NotNull String str) {
                C8255OooO0o0.OooOOO0(str, "rawValue");
                if (str.equals(AppEventUserAndAppDataField.EXT_INFO.getRawValue())) {
                    return ValueTransformationType.ARRAY;
                }
                if (str.equals(AppEventUserAndAppDataField.URL_SCHEMES.getRawValue())) {
                    return ValueTransformationType.ARRAY;
                }
                if (str.equals(CustomEventField.CONTENT_IDS.getRawValue())) {
                    return ValueTransformationType.ARRAY;
                }
                if (str.equals(CustomEventField.CONTENTS.getRawValue())) {
                    return ValueTransformationType.ARRAY;
                }
                if (str.equals(DataProcessingParameterName.OPTIONS.getRawValue())) {
                    return ValueTransformationType.ARRAY;
                }
                if (str.equals(AppEventUserAndAppDataField.ADV_TE.getRawValue())) {
                    return ValueTransformationType.BOOL;
                }
                if (str.equals(AppEventUserAndAppDataField.APP_TE.getRawValue())) {
                    return ValueTransformationType.BOOL;
                }
                if (str.equals(CustomEventField.EVENT_TIME.getRawValue())) {
                    return ValueTransformationType.INT;
                }
                return null;
            }
        }

        static {
            Companion = new Companion((C8263OyIbF7L6XB) null);
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|5|6|(2:7|8)|9|11|12|13|14|15|17|18|19|20|21|23) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0019 */
        static {
            /*
                com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer$ValueTransformationType[] r0 = com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.ValueTransformationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer$ValueTransformationType r2 = com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.ValueTransformationType.ARRAY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer$ValueTransformationType r3 = com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.ValueTransformationType.BOOL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer$ValueTransformationType r3 = com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.ValueTransformationType.INT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r4 = 3
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                $EnumSwitchMapping$0 = r0
                com.facebook.appevents.cloudbridge.ConversionsAPISection[] r0 = com.facebook.appevents.cloudbridge.ConversionsAPISection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.appevents.cloudbridge.ConversionsAPISection r3 = com.facebook.appevents.cloudbridge.ConversionsAPISection.APP_DATA     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.facebook.appevents.cloudbridge.ConversionsAPISection r3 = com.facebook.appevents.cloudbridge.ConversionsAPISection.USER_DATA     // Catch:{ NoSuchFieldError -> 0x003b }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                $EnumSwitchMapping$1 = r0
                com.facebook.appevents.cloudbridge.AppEventType[] r0 = com.facebook.appevents.cloudbridge.AppEventType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.appevents.cloudbridge.AppEventType r3 = com.facebook.appevents.cloudbridge.AppEventType.MOBILE_APP_INSTALL     // Catch:{ NoSuchFieldError -> 0x004c }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x004c }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x004c }
            L_0x004c:
                com.facebook.appevents.cloudbridge.AppEventType r1 = com.facebook.appevents.cloudbridge.AppEventType.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                $EnumSwitchMapping$2 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.WhenMappings.<clinit>():void");
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer] */
    static {
        AppEventUserAndAppDataField appEventUserAndAppDataField = AppEventUserAndAppDataField.ANON_ID;
        ConversionsAPISection conversionsAPISection = ConversionsAPISection.USER_DATA;
        Pair pair = new Pair(appEventUserAndAppDataField, new SectionFieldMapping(conversionsAPISection, ConversionsAPIUserAndAppDataField.ANON_ID));
        Pair pair2 = new Pair(AppEventUserAndAppDataField.APP_USER_ID, new SectionFieldMapping(conversionsAPISection, ConversionsAPIUserAndAppDataField.FB_LOGIN_ID));
        Pair pair3 = new Pair(AppEventUserAndAppDataField.ADVERTISER_ID, new SectionFieldMapping(conversionsAPISection, ConversionsAPIUserAndAppDataField.MAD_ID));
        Pair pair4 = new Pair(AppEventUserAndAppDataField.PAGE_ID, new SectionFieldMapping(conversionsAPISection, ConversionsAPIUserAndAppDataField.PAGE_ID));
        Pair pair5 = new Pair(AppEventUserAndAppDataField.PAGE_SCOPED_USER_ID, new SectionFieldMapping(conversionsAPISection, ConversionsAPIUserAndAppDataField.PAGE_SCOPED_USER_ID));
        AppEventUserAndAppDataField appEventUserAndAppDataField2 = AppEventUserAndAppDataField.ADV_TE;
        ConversionsAPISection conversionsAPISection2 = ConversionsAPISection.APP_DATA;
        Pair pair6 = new Pair(appEventUserAndAppDataField2, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.ADV_TE));
        Pair pair7 = new Pair(AppEventUserAndAppDataField.APP_TE, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.APP_TE));
        Pair pair8 = new Pair(AppEventUserAndAppDataField.CONSIDER_VIEWS, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.CONSIDER_VIEWS));
        Pair pair9 = new Pair(AppEventUserAndAppDataField.DEVICE_TOKEN, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.DEVICE_TOKEN));
        Pair pair10 = new Pair(AppEventUserAndAppDataField.EXT_INFO, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.EXT_INFO));
        Pair pair11 = new Pair(AppEventUserAndAppDataField.INCLUDE_DWELL_DATA, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INCLUDE_DWELL_DATA));
        Pair pair12 = new Pair(AppEventUserAndAppDataField.INCLUDE_VIDEO_DATA, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INCLUDE_VIDEO_DATA));
        Pair pair13 = new Pair(AppEventUserAndAppDataField.INSTALL_REFERRER, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INSTALL_REFERRER));
        Pair pair14 = new Pair(AppEventUserAndAppDataField.INSTALLER_PACKAGE, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.INSTALLER_PACKAGE));
        Pair pair15 = pair12;
        Pair pair16 = pair13;
        Pair pair17 = pair14;
        topLevelTransformations = HISPj7KHQ7.SJowARcXwM(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair15, pair16, pair17, new Pair(AppEventUserAndAppDataField.RECEIPT_DATA, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.RECEIPT_DATA)), new Pair(AppEventUserAndAppDataField.URL_SCHEMES, new SectionFieldMapping(conversionsAPISection2, ConversionsAPIUserAndAppDataField.URL_SCHEMES)), new Pair(AppEventUserAndAppDataField.USER_DATA, new SectionFieldMapping(conversionsAPISection, (ConversionsAPIUserAndAppDataField) null)));
        Pair pair18 = new Pair(CustomEventField.EVENT_TIME, new SectionCustomEventFieldMapping((ConversionsAPISection) null, ConversionsAPICustomEventField.EVENT_TIME));
        Pair pair19 = new Pair(CustomEventField.EVENT_NAME, new SectionCustomEventFieldMapping((ConversionsAPISection) null, ConversionsAPICustomEventField.EVENT_NAME));
        CustomEventField customEventField = CustomEventField.VALUE_TO_SUM;
        ConversionsAPISection conversionsAPISection3 = ConversionsAPISection.CUSTOM_DATA;
        customEventTransformations = HISPj7KHQ7.SJowARcXwM(pair18, pair19, new Pair(customEventField, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.VALUE_TO_SUM)), new Pair(CustomEventField.CONTENT_IDS, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.CONTENT_IDS)), new Pair(CustomEventField.CONTENTS, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.CONTENTS)), new Pair(CustomEventField.CONTENT_TYPE, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.CONTENT_TYPE)), new Pair(CustomEventField.CURRENCY, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.CURRENCY)), new Pair(CustomEventField.DESCRIPTION, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.DESCRIPTION)), new Pair(CustomEventField.LEVEL, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.LEVEL)), new Pair(CustomEventField.MAX_RATING_VALUE, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.MAX_RATING_VALUE)), new Pair(CustomEventField.NUM_ITEMS, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.NUM_ITEMS)), new Pair(CustomEventField.PAYMENT_INFO_AVAILABLE, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.PAYMENT_INFO_AVAILABLE)), new Pair(CustomEventField.REGISTRATION_METHOD, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.REGISTRATION_METHOD)), new Pair(CustomEventField.SEARCH_STRING, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.SEARCH_STRING)), new Pair(CustomEventField.SUCCESS, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.SUCCESS)), new Pair(CustomEventField.ORDER_ID, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.ORDER_ID)), new Pair(CustomEventField.AD_TYPE, new SectionCustomEventFieldMapping(conversionsAPISection3, ConversionsAPICustomEventField.AD_TYPE)));
    }

    @Nullable
    public static final ArrayList<Map<String, Object>> transformEvents$facebook_core_release(@NotNull String str) {
        ConversionsAPIEventName conversionsAPIEventName;
        C8255OooO0o0.OooOOO0(str, "appEvents");
        ArrayList<Map> arrayList = new ArrayList<>();
        try {
            for (String jSONObject : Utility.convertJSONArrayToList(new JSONArray(str))) {
                arrayList.add(Utility.convertJSONObjectToHashMap(new JSONObject(jSONObject)));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList<Map<String, Object>> arrayList2 = new ArrayList<>();
            for (Map map : arrayList) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str2 : map.keySet()) {
                    CustomEventField invoke = CustomEventField.Companion.invoke(str2);
                    SectionCustomEventFieldMapping sectionCustomEventFieldMapping = customEventTransformations.get(invoke);
                    if (!(invoke == null || sectionCustomEventFieldMapping == null)) {
                        ConversionsAPISection section = sectionCustomEventFieldMapping.getSection();
                        if (section == null) {
                            try {
                                String rawValue = sectionCustomEventFieldMapping.getField().getRawValue();
                                if (invoke == CustomEventField.EVENT_NAME && ((String) map.get(str2)) != null) {
                                    AppEventsConversionsAPITransformer appEventsConversionsAPITransformer = INSTANCE;
                                    Object obj = map.get(str2);
                                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
                                    String str3 = (String) obj;
                                    appEventsConversionsAPITransformer.getClass();
                                    Map<String, ConversionsAPIEventName> map2 = standardEventTransformations;
                                    if (map2.containsKey(str3) && ((conversionsAPIEventName = map2.get(str3)) == null || (str3 = conversionsAPIEventName.getRawValue()) == null)) {
                                        str3 = "";
                                    }
                                    linkedHashMap2.put(rawValue, str3);
                                } else if (invoke == CustomEventField.EVENT_TIME && ((Integer) map.get(str2)) != null) {
                                    Object obj2 = map.get(str2);
                                    C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Any");
                                    Object transformValue$facebook_core_release = transformValue$facebook_core_release(str2, obj2);
                                    C8255OooO0o0.OooOO0O(transformValue$facebook_core_release, "null cannot be cast to non-null type kotlin.Any");
                                    linkedHashMap2.put(rawValue, transformValue$facebook_core_release);
                                }
                            } catch (ClassCastException e) {
                                Logger.Companion.log(LoggingBehavior.APP_EVENTS, TAG, "\n transformEvents ClassCastException: \n %s ", C6887OooO0oo.OoooOO0(e));
                            }
                        } else if (section == ConversionsAPISection.CUSTOM_DATA) {
                            String rawValue2 = sectionCustomEventFieldMapping.getField().getRawValue();
                            Object obj3 = map.get(str2);
                            C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type kotlin.Any");
                            Object transformValue$facebook_core_release2 = transformValue$facebook_core_release(str2, obj3);
                            C8255OooO0o0.OooOO0O(transformValue$facebook_core_release2, "null cannot be cast to non-null type kotlin.Any");
                            linkedHashMap.put(rawValue2, transformValue$facebook_core_release2);
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(ConversionsAPISection.CUSTOM_DATA.getRawValue(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e2) {
            Logger.Companion.log(LoggingBehavior.APP_EVENTS, TAG, "\n transformEvents JSONException: \n%s\n%s", str, e2);
            return null;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:29|30) */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:26|27|28|31|32|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007d, code lost:
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r1 = com.facebook.internal.Utility.convertJSONArrayToList(new org.json.JSONArray(r1));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x007d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0086 */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object transformValue$facebook_core_release(@org.jetbrains.annotations.NotNull java.lang.String r4, @org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            java.lang.String r0 = "field"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer$ValueTransformationType$Companion r0 = com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.ValueTransformationType.Companion
            com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer$ValueTransformationType r4 = r0.invoke(r4)
            boolean r0 = r5 instanceof java.lang.String
            r1 = 0
            if (r0 == 0) goto L_0x0019
            r0 = r5
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            if (r4 == 0) goto L_0x009f
            if (r0 != 0) goto L_0x0020
            goto L_0x009f
        L_0x0020:
            int[] r2 = com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r2[r4]
            r2 = 1
            if (r4 == r2) goto L_0x0053
            r3 = 2
            if (r4 == r3) goto L_0x0040
            r0 = 3
            if (r4 != r0) goto L_0x003a
            java.lang.String r4 = r5.toString()
            java.lang.Integer r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r4)
            return r4
        L_0x003a:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L_0x0040:
            java.lang.Integer r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r0)
            if (r4 == 0) goto L_0x0052
            int r4 = r4.intValue()
            if (r4 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r2 = 0
        L_0x004e:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
        L_0x0052:
            return r1
        L_0x0053:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ JSONException -> 0x008a }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x008a }
            java.util.List r4 = com.facebook.internal.Utility.convertJSONArrayToList(r4)     // Catch:{ JSONException -> 0x008a }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ JSONException -> 0x008a }
            r0.<init>()     // Catch:{ JSONException -> 0x008a }
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch:{ JSONException -> 0x008a }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ JSONException -> 0x008a }
        L_0x0067:
            boolean r1 = r4.hasNext()     // Catch:{ JSONException -> 0x008a }
            if (r1 == 0) goto L_0x008c
            java.lang.Object r1 = r4.next()     // Catch:{ JSONException -> 0x008a }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ JSONException -> 0x008a }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007d }
            r2.<init>(r1)     // Catch:{ JSONException -> 0x007d }
            java.util.Map r1 = com.facebook.internal.Utility.convertJSONObjectToHashMap(r2)     // Catch:{ JSONException -> 0x007d }
            goto L_0x0086
        L_0x007d:
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0086 }
            r2.<init>(r1)     // Catch:{ JSONException -> 0x0086 }
            java.util.List r1 = com.facebook.internal.Utility.convertJSONArrayToList(r2)     // Catch:{ JSONException -> 0x0086 }
        L_0x0086:
            r0.add(r1)     // Catch:{ JSONException -> 0x008a }
            goto L_0x0067
        L_0x008a:
            r4 = move-exception
            goto L_0x008d
        L_0x008c:
            return r0
        L_0x008d:
            com.facebook.internal.Logger$Companion r0 = com.facebook.internal.Logger.Companion
            com.facebook.LoggingBehavior r1 = com.facebook.LoggingBehavior.APP_EVENTS
            java.lang.String r2 = "\n transformEvents JSONException: \n%s\n%s"
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "AppEventsConversionsAPITransformer"
            r0.log((com.facebook.LoggingBehavior) r1, (java.lang.String) r5, (java.lang.String) r2, (java.lang.Object[]) r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x009f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformer.transformValue$facebook_core_release(java.lang.String, java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final List<Map<String, Object>> combineAllTransformedData$facebook_core_release(@NotNull AppEventType appEventType, @NotNull Map<String, Object> map, @NotNull Map<String, Object> map2, @NotNull Map<String, Object> map3, @NotNull List<? extends Map<String, ? extends Object>> list, @Nullable Object obj) {
        C8255OooO0o0.OooOOO0(appEventType, "eventType");
        C8255OooO0o0.OooOOO0(map, "userData");
        C8255OooO0o0.OooOOO0(map2, "appData");
        C8255OooO0o0.OooOOO0(map3, "restOfData");
        C8255OooO0o0.OooOOO0(list, "customEvents");
        Map<String, Object> combineCommonFields$facebook_core_release = combineCommonFields$facebook_core_release(map, map2, map3);
        int i = WhenMappings.$EnumSwitchMapping$2[appEventType.ordinal()];
        if (i != 1) {
            if (i != 2 || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Map putAll : list) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(combineCommonFields$facebook_core_release);
                linkedHashMap.putAll(putAll);
                arrayList.add(linkedHashMap);
            }
            return arrayList;
        } else if (obj == null) {
            return null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(combineCommonFields$facebook_core_release);
            linkedHashMap2.put(ConversionsAPICustomEventField.EVENT_NAME.getRawValue(), OtherEventConstants.MOBILE_APP_INSTALL.getRawValue());
            linkedHashMap2.put(ConversionsAPICustomEventField.EVENT_TIME.getRawValue(), obj);
            return C8368OooOo0o.Oooo0o0(linkedHashMap2);
        }
    }

    @NotNull
    public final Map<String, Object> combineCommonFields$facebook_core_release(@NotNull Map<String, ? extends Object> map, @NotNull Map<String, ? extends Object> map2, @NotNull Map<String, ? extends Object> map3) {
        C8255OooO0o0.OooOOO0(map, "userData");
        C8255OooO0o0.OooOOO0(map2, "appData");
        C8255OooO0o0.OooOOO0(map3, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(OtherEventConstants.ACTION_SOURCE.getRawValue(), OtherEventConstants.APP.getRawValue());
        linkedHashMap.put(ConversionsAPISection.USER_DATA.getRawValue(), map);
        linkedHashMap.put(ConversionsAPISection.APP_DATA.getRawValue(), map2);
        linkedHashMap.putAll(map3);
        return linkedHashMap;
    }

    @Nullable
    public final List<Map<String, Object>> conversionsAPICompatibleEvent$facebook_core_release(@NotNull Map<String, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(map, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Object obj = map.get(OtherEventConstants.EVENT.getRawValue());
        AppEventType.Companion companion = AppEventType.Companion;
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
        AppEventType invoke = companion.invoke((String) obj);
        if (invoke != AppEventType.OTHER) {
            for (Map.Entry next : map.entrySet()) {
                String str = (String) next.getKey();
                Object value = next.getValue();
                AppEventUserAndAppDataField invoke2 = AppEventUserAndAppDataField.Companion.invoke(str);
                if (invoke2 != null) {
                    INSTANCE.transformAndUpdateAppAndUserData$facebook_core_release(linkedHashMap, linkedHashMap2, invoke2, value);
                } else {
                    boolean OooO0o = C8255OooO0o0.OooO0o(str, ConversionsAPISection.CUSTOM_EVENTS.getRawValue());
                    boolean z = value instanceof String;
                    if (invoke == AppEventType.CUSTOM && OooO0o && z) {
                        C8255OooO0o0.OooOO0O(value, "null cannot be cast to non-null type kotlin.String");
                        ArrayList<Map<String, Object>> transformEvents$facebook_core_release = transformEvents$facebook_core_release((String) value);
                        if (transformEvents$facebook_core_release != null) {
                            arrayList.addAll(transformEvents$facebook_core_release);
                        }
                    } else if (DataProcessingParameterName.Companion.invoke(str) != null) {
                        linkedHashMap3.put(str, value);
                    }
                }
            }
        }
        if (invoke == AppEventType.OTHER) {
            return null;
        }
        return combineAllTransformedData$facebook_core_release(invoke, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, map.get(OtherEventConstants.INSTALL_EVENT_TIME.getRawValue()));
    }

    public final void transformAndUpdateAppAndUserData$facebook_core_release(@NotNull Map<String, Object> map, @NotNull Map<String, Object> map2, @NotNull AppEventUserAndAppDataField appEventUserAndAppDataField, @NotNull Object obj) {
        ConversionsAPISection section;
        ConversionsAPIUserAndAppDataField field;
        String rawValue;
        ConversionsAPIUserAndAppDataField field2;
        String rawValue2;
        C8255OooO0o0.OooOOO0(map, "userData");
        C8255OooO0o0.OooOOO0(map2, "appData");
        C8255OooO0o0.OooOOO0(appEventUserAndAppDataField, "field");
        C8255OooO0o0.OooOOO0(obj, "value");
        Map<AppEventUserAndAppDataField, SectionFieldMapping> map3 = topLevelTransformations;
        SectionFieldMapping sectionFieldMapping = map3.get(appEventUserAndAppDataField);
        if (sectionFieldMapping != null && (section = sectionFieldMapping.getSection()) != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[section.ordinal()];
            if (i == 1) {
                SectionFieldMapping sectionFieldMapping2 = map3.get(appEventUserAndAppDataField);
                if (sectionFieldMapping2 != null && (field = sectionFieldMapping2.getField()) != null && (rawValue = field.getRawValue()) != null) {
                    map2.put(rawValue, obj);
                }
            } else if (i == 2) {
                if (appEventUserAndAppDataField == AppEventUserAndAppDataField.USER_DATA) {
                    try {
                        map.putAll(Utility.convertJSONObjectToHashMap(new JSONObject((String) obj)));
                    } catch (JSONException e) {
                        Logger.Companion.log(LoggingBehavior.APP_EVENTS, TAG, "\n transformEvents JSONException: \n%s\n%s", obj, e);
                    }
                } else {
                    SectionFieldMapping sectionFieldMapping3 = map3.get(appEventUserAndAppDataField);
                    if (sectionFieldMapping3 != null && (field2 = sectionFieldMapping3.getField()) != null && (rawValue2 = field2.getRawValue()) != null) {
                        map.put(rawValue2, obj);
                    }
                }
            }
        }
    }
}
