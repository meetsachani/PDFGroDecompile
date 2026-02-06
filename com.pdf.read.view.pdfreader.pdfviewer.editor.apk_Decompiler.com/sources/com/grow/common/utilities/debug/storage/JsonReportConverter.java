package com.grow.common.utilities.debug.storage;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.ads.AdError;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.grow.common.utilities.debug.collector.AdDataCollector;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.grow.common.utilities.debug.model.DebugReport;
import com.grow.common.utilities.debug.model.DeviceInfo;
import com.grow.common.utilities.debug.model.InternetConnectivity;
import com.grow.common.utilities.debug.model.SessionInfo;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0oOOooO.C6333HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

@Keep
public final class JsonReportConverter {
    @NotNull
    public static final JsonReportConverter INSTANCE = new JsonReportConverter();
    @NotNull
    private static final SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    @NotNull
    private static final Gson gson;

    static {
        Gson create = new GsonBuilder().setPrettyPrinting().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
        C8255OooO0o0.OooOO0o(create, "create(...)");
        gson = create;
    }

    private JsonReportConverter() {
    }

    private final double convertLoadTimeToAppropriateUnit(double d) {
        return d >= 1000.0d ? Double.parseDouble(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d / 1000.0d)}, 1))) : Double.parseDouble(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
    }

    private final JsonArray createAdEventsJson(List<AdDebugInfo> list) {
        JsonArray jsonArray = new JsonArray();
        if (list.isEmpty()) {
            return jsonArray;
        }
        for (AdDebugInfo adDebugInfo : list) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("adType", adDebugInfo.getAdType());
            jsonObject.addProperty("adUnitId", adDebugInfo.getAdUnitId());
            jsonObject.addProperty("adUnitName", adDebugInfo.getAdUnitName());
            jsonObject.addProperty("status", adDebugInfo.getStatus());
            jsonObject.addProperty("loadingTime", (Number) Long.valueOf(adDebugInfo.getLoadingTime()));
            jsonObject.addProperty("timestamp", (Number) Long.valueOf(adDebugInfo.getTimestamp()));
            jsonObject.addProperty("activityName", adDebugInfo.getActivityName());
            jsonObject.addProperty("adPosition", (Number) Integer.valueOf(adDebugInfo.getAdPosition()));
            String errorMessage = adDebugInfo.getErrorMessage();
            String str = "";
            if (errorMessage == null) {
                errorMessage = str;
            }
            jsonObject.addProperty("errorMessage", errorMessage);
            String errorCode = adDebugInfo.getErrorCode();
            if (errorCode == null) {
                errorCode = str;
            }
            jsonObject.addProperty(IronSourceConstants.EVENTS_ERROR_CODE, errorCode);
            String adNetwork = adDebugInfo.getAdNetwork();
            if (adNetwork == null) {
                adNetwork = str;
            }
            jsonObject.addProperty("adNetwork", adNetwork);
            String impressionId = adDebugInfo.getImpressionId();
            if (impressionId == null) {
                impressionId = str;
            }
            jsonObject.addProperty("impressionId", impressionId);
            String adSize = adDebugInfo.getAdSize();
            if (adSize == null) {
                adSize = str;
            }
            jsonObject.addProperty(d9.h.O, adSize);
            jsonObject.addProperty("isPreloaded", Boolean.valueOf(adDebugInfo.isPreloaded()));
            jsonObject.addProperty("retryAttempt", (Number) Integer.valueOf(adDebugInfo.getRetryAttempt()));
            jsonObject.addProperty("sessionId", adDebugInfo.getSessionId());
            String userSegment = adDebugInfo.getUserSegment();
            if (userSegment == null) {
                userSegment = str;
            }
            jsonObject.addProperty("userSegment", userSegment);
            String opportunityMissReason = adDebugInfo.getOpportunityMissReason();
            if (opportunityMissReason != null) {
                str = opportunityMissReason;
            }
            jsonObject.addProperty("opportunityMissReason", str);
            InternetConnectivity internetConnectivity = adDebugInfo.getInternetConnectivity();
            if (internetConnectivity != null) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("isConnected", Boolean.valueOf(internetConnectivity.isConnected()));
                jsonObject2.addProperty(d9.i.t, internetConnectivity.getConnectionType());
                jsonObject2.addProperty("connectionSpeed", internetConnectivity.getConnectionSpeed());
                jsonObject2.addProperty("latency", (Number) Long.valueOf(internetConnectivity.getLatency()));
                jsonObject2.addProperty("signalStrength", (Number) Integer.valueOf(internetConnectivity.getSignalStrength()));
                jsonObject2.addProperty("timestamp", (Number) Long.valueOf(internetConnectivity.getTimestamp()));
                jsonObject.add("internetConnectivity", jsonObject2);
            }
            jsonArray.add((JsonElement) jsonObject);
        }
        return jsonArray;
    }

    private final JsonObject createDeviceInfoJson(DeviceInfo deviceInfo, String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("sessionId", str);
        jsonObject.addProperty("appName", deviceInfo.getAppName());
        jsonObject.addProperty("appVersion", deviceInfo.getAppVersion());
        jsonObject.addProperty("appVersionCode", (Number) Long.valueOf(deviceInfo.getAppVersionCode()));
        jsonObject.addProperty("buildType", deviceInfo.getBuildType());
        jsonObject.addProperty(d9.i.l, deviceInfo.getDeviceModel());
        jsonObject.addProperty("manufacturer", deviceInfo.getDeviceManufacturer());
        jsonObject.addProperty("androidVersion", deviceInfo.getAndroidVersion());
        jsonObject.addProperty("apiLevel", (Number) Integer.valueOf(deviceInfo.getApiLevel()));
        jsonObject.addProperty("availableMemory", (Number) Long.valueOf(deviceInfo.getAvailableMemory()));
        jsonObject.addProperty("totalMemory", (Number) Long.valueOf(deviceInfo.getTotalMemory()));
        jsonObject.addProperty("networkType", deviceInfo.getNetworkType());
        jsonObject.addProperty(d9.i.Y, (Number) Integer.valueOf(deviceInfo.getBatteryLevel()));
        jsonObject.addProperty("isEmulator", Boolean.valueOf(deviceInfo.isEmulator()));
        jsonObject.addProperty("deviceId", deviceInfo.getDeviceId());
        String installSource = deviceInfo.getInstallSource();
        if (installSource == null) {
            installSource = "";
        }
        jsonObject.addProperty("installSource", installSource);
        return jsonObject;
    }

    private final JsonObject createExecutiveSummaryJson(DebugReport debugReport, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        JsonObject jsonObject = new JsonObject();
        Iterable<AdDebugInfo> adEvents = debugReport.getAdEvents();
        boolean z = adEvents instanceof Collection;
        if (!z || !((Collection) adEvents).isEmpty()) {
            i = 0;
            for (AdDebugInfo status : adEvents) {
                if (C8255OooO0o0.OooO0o(status.getStatus(), AdDebugInfo.STATUS_LOADED) && (i = i + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        if (!z || !((Collection) adEvents).isEmpty()) {
            i2 = 0;
            for (AdDebugInfo status2 : adEvents) {
                if (C8255OooO0o0.OooO0o(status2.getStatus(), AdDebugInfo.STATUS_SHOWN) && (i2 = i2 + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i2 = 0;
        }
        if (!z || !((Collection) adEvents).isEmpty()) {
            i3 = 0;
            for (AdDebugInfo status3 : adEvents) {
                if (C8255OooO0o0.OooO0o(status3.getStatus(), AdDebugInfo.STATUS_CLICKED) && (i3 = i3 + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i3 = 0;
        }
        if (!z || !((Collection) adEvents).isEmpty()) {
            i4 = 0;
            for (AdDebugInfo status4 : adEvents) {
                if (C8255OooO0o0.OooO0o(status4.getStatus(), "Failed") && (i4 = i4 + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i4 = 0;
        }
        if (!z || !((Collection) adEvents).isEmpty()) {
            i5 = 0;
            for (AdDebugInfo status5 : adEvents) {
                if (C8255OooO0o0.OooO0o(status5.getStatus(), "OpportunityMissed") && (i5 = i5 + 1) < 0) {
                    OooOO0O.o00oO0o();
                    throw null;
                }
            }
        } else {
            i5 = 0;
        }
        int i9 = i + i4;
        double parseDouble = i9 > 0 ? Double.parseDouble(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf((((double) i) / ((double) i9)) * ((double) 100))}, 1))) : 0.0d;
        double parseDouble2 = i > 0 ? Double.parseDouble(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf((((double) i2) / ((double) i)) * ((double) 100))}, 1))) : 0.0d;
        if (i2 > 0) {
            i7 = i3;
            i6 = i4;
            d = Double.parseDouble(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf((((double) i3) / ((double) i2)) * ((double) 100))}, 1)));
        } else {
            i7 = i3;
            i6 = i4;
            d = 0.0d;
        }
        jsonObject.addProperty("sessionId", str);
        jsonObject.addProperty("loadSuccessRate", (Number) Double.valueOf(parseDouble));
        jsonObject.addProperty("showRate", (Number) Double.valueOf(parseDouble2));
        jsonObject.addProperty("clickThroughRate", (Number) Double.valueOf(d));
        jsonObject.addProperty("totalLoads", (Number) Integer.valueOf(i));
        jsonObject.addProperty("totalShows", (Number) Integer.valueOf(i2));
        jsonObject.addProperty("totalClicks", (Number) Integer.valueOf(i7));
        jsonObject.addProperty("totalFailures", (Number) Integer.valueOf(i6));
        jsonObject.addProperty("totalOpportunitiesMissed", (Number) Integer.valueOf(i5));
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(adEvents, 10));
        for (AdDebugInfo adUnitId : adEvents) {
            arrayList.add(adUnitId.getAdUnitId());
        }
        Iterable<String> o00000O = OooOO0.o00000O(arrayList);
        if (!(o00000O instanceof Collection) || !((Collection) o00000O).isEmpty()) {
            i8 = 0;
            for (String str2 : o00000O) {
                if (str2.length() > 0 && !C8255OooO0o0.OooO0o(str2, "null") && !C8255OooO0o0.OooO0o(str2, AdError.UNDEFINED_DOMAIN)) {
                    i8++;
                    if (i8 < 0) {
                        OooOO0O.o00oO0o();
                        throw null;
                    }
                }
            }
        } else {
            i8 = 0;
        }
        jsonObject.addProperty("uniqueAdUnits", (Number) Integer.valueOf(i8));
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(adEvents, 10));
        for (AdDebugInfo activityName : adEvents) {
            arrayList2.add(activityName.getActivityName());
        }
        jsonObject.addProperty("uniqueScreens", (Number) Integer.valueOf(OooOO0.o00000O(arrayList2).size()));
        return jsonObject;
    }

    private final JsonObject createInternetConnectivityAnalysisJson(DebugReport debugReport, String str) {
        String str2;
        double d;
        double d2;
        int i;
        Iterator it2;
        Integer num;
        String str3 = str;
        JsonObject jsonObject = new JsonObject();
        ArrayList arrayList = new ArrayList();
        for (Object next : debugReport.getAdEvents()) {
            if (((AdDebugInfo) next).getInternetConnectivity() != null) {
                arrayList.add(next);
            }
        }
        JsonArray jsonArray = new JsonArray();
        boolean z = true;
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                InternetConnectivity internetConnectivity = ((AdDebugInfo) next2).getInternetConnectivity();
                String connectionType = internetConnectivity != null ? internetConnectivity.getConnectionType() : null;
                Object obj = linkedHashMap.get(connectionType);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(connectionType, obj);
                }
                ((List) obj).add(next2);
            }
            Iterator it4 = linkedHashMap.entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry = (Map.Entry) it4.next();
                String str4 = (String) entry.getKey();
                List list = (List) entry.getValue();
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("sessionId", str3);
                if (str4 == null) {
                    str4 = "Unknown";
                }
                jsonObject2.addProperty(d9.i.t, str4);
                jsonObject2.addProperty("count", (Number) Integer.valueOf(list.size()));
                Iterable<AdDebugInfo> iterable = list;
                ArrayList arrayList2 = new ArrayList();
                for (AdDebugInfo internetConnectivity2 : iterable) {
                    InternetConnectivity internetConnectivity3 = internetConnectivity2.getInternetConnectivity();
                    Long valueOf = internetConnectivity3 != null ? Long.valueOf(internetConnectivity3.getLatency()) : null;
                    if (valueOf != null) {
                        arrayList2.add(valueOf);
                    }
                }
                double o000000O = arrayList2.isEmpty() ^ z ? OooOO0.o000000O(arrayList2) : 0.0d;
                JsonReportConverter jsonReportConverter = INSTANCE;
                double convertLoadTimeToAppropriateUnit = jsonReportConverter.convertLoadTimeToAppropriateUnit(o000000O);
                String loadTimeUnit = jsonReportConverter.getLoadTimeUnit(o000000O);
                ArrayList arrayList3 = new ArrayList();
                for (AdDebugInfo internetConnectivity4 : iterable) {
                    InternetConnectivity internetConnectivity5 = internetConnectivity4.getInternetConnectivity();
                    if (internetConnectivity5 != null) {
                        Integer valueOf2 = Integer.valueOf(internetConnectivity5.getSignalStrength());
                        it2 = it4;
                        num = valueOf2;
                    } else {
                        it2 = it4;
                        num = null;
                    }
                    if (num != null) {
                        arrayList3.add(num);
                    }
                    it4 = it2;
                }
                Iterator it5 = it4;
                int i2 = 0;
                if (!arrayList3.isEmpty()) {
                    Iterator it6 = arrayList3.iterator();
                    int i3 = 0;
                    double d3 = 0.0d;
                    while (it6.hasNext()) {
                        d3 += (double) ((Number) it6.next()).intValue();
                        i3++;
                        if (i3 >= 0) {
                            String str5 = str;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                    d = i3 == 0 ? Double.NaN : d3 / ((double) i3);
                } else {
                    d = 0.0d;
                }
                jsonObject2.addProperty("avgLatency", (Number) Double.valueOf(convertLoadTimeToAppropriateUnit));
                jsonObject2.addProperty("avgLatencyUnit", loadTimeUnit);
                jsonObject2.addProperty("avgSignalStrength", (Number) Double.valueOf(d));
                if (!list.isEmpty()) {
                    Locale locale = Locale.getDefault();
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        for (AdDebugInfo status : iterable) {
                            if (C8255OooO0o0.OooO0o(status.getStatus(), AdDebugInfo.STATUS_LOADED) && (i2 = i2 + 1) < 0) {
                                OooOO0O.o00oO0o();
                                throw null;
                            }
                        }
                        i = i2;
                    } else {
                        i = 0;
                    }
                    d2 = Double.parseDouble(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf((((double) i) / ((double) list.size())) * ((double) 100))}, 1)));
                } else {
                    d2 = 0.0d;
                }
                jsonObject2.addProperty("successRate", (Number) Double.valueOf(d2));
                jsonArray.add((JsonElement) jsonObject2);
                str3 = str;
                it4 = it5;
                z = true;
            }
        }
        jsonObject.add("connectionTypeStats", jsonArray);
        JsonArray jsonArray2 = new JsonArray();
        if (!arrayList.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                Object next3 = it7.next();
                AdDebugInfo adDebugInfo = (AdDebugInfo) next3;
                InternetConnectivity internetConnectivity6 = adDebugInfo.getInternetConnectivity();
                if (C8255OooO0o0.OooO0o(internetConnectivity6 != null ? internetConnectivity6.getConnectionSpeed() : null, "Slow") && C8255OooO0o0.OooO0o(adDebugInfo.getStatus(), "Failed")) {
                    arrayList4.add(next3);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it8 = arrayList.iterator();
            while (it8.hasNext()) {
                Object next4 = it8.next();
                InternetConnectivity internetConnectivity7 = ((AdDebugInfo) next4).getInternetConnectivity();
                if (internetConnectivity7 != null && !internetConnectivity7.isConnected()) {
                    arrayList5.add(next4);
                }
            }
            if (!arrayList4.isEmpty()) {
                JsonObject jsonObject3 = new JsonObject();
                str2 = str;
                jsonObject3.addProperty("sessionId", str2);
                jsonObject3.addProperty("issueType", "SlowInternet");
                jsonObject3.addProperty("count", (Number) Integer.valueOf(arrayList4.size()));
                ArrayList arrayList6 = new ArrayList();
                Iterator it9 = arrayList4.iterator();
                while (it9.hasNext()) {
                    InternetConnectivity internetConnectivity8 = ((AdDebugInfo) it9.next()).getInternetConnectivity();
                    Long valueOf3 = internetConnectivity8 != null ? Long.valueOf(internetConnectivity8.getLatency()) : null;
                    if (valueOf3 != null) {
                        arrayList6.add(valueOf3);
                    }
                }
                double o000000O2 = arrayList6.isEmpty() ^ true ? OooOO0.o000000O(arrayList6) : 0.0d;
                double convertLoadTimeToAppropriateUnit2 = convertLoadTimeToAppropriateUnit(o000000O2);
                String loadTimeUnit2 = getLoadTimeUnit(o000000O2);
                jsonObject3.addProperty("avgLatency", (Number) Double.valueOf(convertLoadTimeToAppropriateUnit2));
                jsonObject3.addProperty("avgLatencyUnit", loadTimeUnit2);
                jsonArray2.add((JsonElement) jsonObject3);
            } else {
                str2 = str;
            }
            if (!arrayList5.isEmpty()) {
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("sessionId", str2);
                jsonObject4.addProperty("issueType", "NoInternet");
                jsonObject4.addProperty("count", (Number) Integer.valueOf(arrayList5.size()));
                jsonArray2.add((JsonElement) jsonObject4);
            }
        }
        jsonObject.add("connectivityIssues", jsonArray2);
        return jsonObject;
    }

    private final JsonObject createOpportunityMissAnalysisJson(DebugReport debugReport, String str) {
        String str2 = str;
        JsonObject jsonObject = new JsonObject();
        ArrayList arrayList = new ArrayList();
        for (Object next : debugReport.getAdEvents()) {
            if (C8255OooO0o0.OooO0o(((AdDebugInfo) next).getStatus(), "OpportunityMissed")) {
                arrayList.add(next);
            }
        }
        jsonObject.addProperty("totalOpportunitiesMissed", (Number) Integer.valueOf(arrayList.size()));
        JsonObject jsonObject2 = new JsonObject();
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                String opportunityMissReason = ((AdDebugInfo) next2).getOpportunityMissReason();
                Object obj = linkedHashMap.get(opportunityMissReason);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(opportunityMissReason, obj);
                }
                ((List) obj).add(next2);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                List list = (List) entry.getValue();
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("sessionId", str2);
                jsonObject3.addProperty("count", (Number) Integer.valueOf(list.size()));
                jsonObject3.addProperty("percentage", (Number) Double.valueOf(arrayList.isEmpty() ^ true ? (((double) list.size()) / ((double) arrayList.size())) * ((double) 100) : 0.0d));
                Iterable<AdDebugInfo> iterable = list;
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                for (AdDebugInfo adType : iterable) {
                    arrayList2.add(adType.getAdType());
                }
                jsonObject3.addProperty("affectedAdTypes", OooOO0.o0000O0O(OooOO0.o00000O(arrayList2), ", ", (String) null, (String) null, (Function1) null, 62));
                ArrayList arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                for (AdDebugInfo activityName : iterable) {
                    arrayList3.add(activityName.getActivityName());
                }
                jsonObject3.addProperty("affectedScreens", OooOO0.o0000O0O(OooOO0.o00000O(arrayList3), ", ", (String) null, (String) null, (Function1) null, 62));
                if (str3 == null) {
                    str3 = "Unknown";
                }
                jsonObject2.add(str3, jsonObject3);
            }
        }
        jsonObject.add("reasonsBreakdown", jsonObject2);
        JsonObject jsonObject4 = new JsonObject();
        JsonObject jsonObject5 = new JsonObject();
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next3 = it3.next();
                String adType2 = ((AdDebugInfo) next3).getAdType();
                Object obj2 = linkedHashMap2.get(adType2);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(adType2, obj2);
                }
                ((List) obj2).add(next3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                JsonObject jsonObject6 = new JsonObject();
                jsonObject6.addProperty("sessionId", str2);
                jsonObject6.addProperty("missedCount", (Number) Integer.valueOf(((List) entry2.getValue()).size()));
                jsonObject5.add((String) entry2.getKey(), jsonObject6);
            }
        }
        jsonObject4.add("adTypeImpact", jsonObject5);
        JsonObject jsonObject7 = new JsonObject();
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                Object next4 = it4.next();
                String adUnitId = ((AdDebugInfo) next4).getAdUnitId();
                Object obj3 = linkedHashMap3.get(adUnitId);
                if (obj3 == null) {
                    obj3 = new ArrayList();
                    linkedHashMap3.put(adUnitId, obj3);
                }
                ((List) obj3).add(next4);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                String str4 = (String) entry3.getKey();
                if (str4.length() > 0 && !str4.equals("null") && !str4.equals(AdError.UNDEFINED_DOMAIN)) {
                    linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                }
            }
            for (Map.Entry entry4 : linkedHashMap4.entrySet()) {
                JsonObject jsonObject8 = new JsonObject();
                jsonObject8.addProperty("sessionId", str2);
                jsonObject8.addProperty("missedCount", (Number) Integer.valueOf(((List) entry4.getValue()).size()));
                jsonObject7.add((String) entry4.getKey(), jsonObject8);
            }
        }
        jsonObject4.add("adUnitImpact", jsonObject7);
        JsonObject jsonObject9 = new JsonObject();
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next5 = it5.next();
                String activityName2 = ((AdDebugInfo) next5).getActivityName();
                Object obj4 = linkedHashMap5.get(activityName2);
                if (obj4 == null) {
                    obj4 = new ArrayList();
                    linkedHashMap5.put(activityName2, obj4);
                }
                ((List) obj4).add(next5);
            }
            for (Map.Entry entry5 : linkedHashMap5.entrySet()) {
                JsonObject jsonObject10 = new JsonObject();
                jsonObject10.addProperty("sessionId", str2);
                jsonObject10.addProperty("missedCount", (Number) Integer.valueOf(((List) entry5.getValue()).size()));
                jsonObject9.add((String) entry5.getKey(), jsonObject10);
            }
        }
        jsonObject4.add("screenImpact", jsonObject9);
        jsonObject.add("impactAnalysis", jsonObject4);
        return jsonObject;
    }

    private final JsonObject createPerformanceAnalyticsJson(DebugReport debugReport, String str) {
        String str2;
        String str3;
        List<AdDebugInfo> list;
        String str4;
        String str5;
        JsonArray jsonArray;
        String str6;
        String str7;
        JsonObject jsonObject;
        JsonArray jsonArray2;
        String str8;
        JsonObject jsonObject2;
        JsonArray jsonArray3;
        String str9;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str10;
        String str11;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        double d;
        String str12;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        double d2;
        String str13;
        String str14 = str;
        JsonObject jsonObject3 = new JsonObject();
        List<AdDebugInfo> adEvents = debugReport.getAdEvents();
        JsonArray jsonArray4 = new JsonArray();
        Collection collection = adEvents;
        boolean z = !collection.isEmpty();
        String str15 = "adType";
        String str16 = "OpportunityMissed";
        String str17 = "Failed";
        Collection collection2 = collection;
        JsonObject jsonObject4 = jsonObject3;
        String str18 = AdDebugInfo.STATUS_LOADED;
        JsonArray jsonArray5 = jsonArray4;
        String str19 = "loads";
        String str20 = "avgLoadTimeUnit";
        String str21 = "avgLoadTime";
        if (z) {
            Iterable<AdDebugInfo> iterable = adEvents;
            list = adEvents;
            String str22 = "opportunitiesMissed";
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (AdDebugInfo adType : iterable) {
                arrayList.add(adType.getAdType());
            }
            Iterator it2 = OooOO0.o00000O(arrayList).iterator();
            while (it2.hasNext()) {
                String str23 = (String) it2.next();
                ArrayList arrayList2 = new ArrayList();
                for (Object next : iterable) {
                    Iterator it3 = it2;
                    Iterable iterable2 = iterable;
                    if (C8255OooO0o0.OooO0o(((AdDebugInfo) next).getAdType(), str23)) {
                        arrayList2.add(next);
                    }
                    it2 = it3;
                    iterable = iterable2;
                }
                Iterator it4 = it2;
                Iterable iterable3 = iterable;
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty(str15, str23);
                jsonObject5.addProperty("sessionId", str14);
                if (arrayList2.isEmpty()) {
                    i11 = 0;
                } else {
                    Iterator it5 = arrayList2.iterator();
                    i11 = 0;
                    while (it5.hasNext()) {
                        Iterator it6 = it5;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it5.next()).getStatus(), str18) || (i11 = i11 + 1) >= 0) {
                            it5 = it6;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject5.addProperty(str19, (Number) Integer.valueOf(i11));
                if (arrayList2.isEmpty()) {
                    i12 = 0;
                } else {
                    Iterator it7 = arrayList2.iterator();
                    i12 = 0;
                    while (it7.hasNext()) {
                        Iterator it8 = it7;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it7.next()).getStatus(), AdDebugInfo.STATUS_SHOWN) || (i12 = i12 + 1) >= 0) {
                            it7 = it8;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject5.addProperty("shows", (Number) Integer.valueOf(i12));
                if (arrayList2.isEmpty()) {
                    i13 = 0;
                } else {
                    Iterator it9 = arrayList2.iterator();
                    i13 = 0;
                    while (it9.hasNext()) {
                        Iterator it10 = it9;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it9.next()).getStatus(), AdDebugInfo.STATUS_CLICKED) || (i13 = i13 + 1) >= 0) {
                            it9 = it10;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject5.addProperty("clicks", (Number) Integer.valueOf(i13));
                if (arrayList2.isEmpty()) {
                    i14 = 0;
                } else {
                    Iterator it11 = arrayList2.iterator();
                    i14 = 0;
                    while (it11.hasNext()) {
                        Iterator it12 = it11;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it11.next()).getStatus(), str17) || (i14 = i14 + 1) >= 0) {
                            it11 = it12;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject5.addProperty("failures", (Number) Integer.valueOf(i14));
                if (arrayList2.isEmpty()) {
                    i15 = 0;
                } else {
                    Iterator it13 = arrayList2.iterator();
                    i15 = 0;
                    while (it13.hasNext()) {
                        Iterator it14 = it13;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it13.next()).getStatus(), str16) || (i15 = i15 + 1) >= 0) {
                            it13 = it14;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                Integer valueOf = Integer.valueOf(i15);
                String str24 = str22;
                jsonObject5.addProperty(str24, (Number) valueOf);
                ArrayList arrayList3 = new ArrayList();
                Iterator it15 = arrayList2.iterator();
                while (it15.hasNext()) {
                    String str25 = str15;
                    Object next2 = it15.next();
                    if (((AdDebugInfo) next2).getLoadingTime() > 0) {
                        arrayList3.add(next2);
                    }
                    str15 = str25;
                }
                String str26 = str15;
                String str27 = str24;
                ArrayList arrayList4 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList3, 10));
                Iterator it16 = arrayList3.iterator();
                while (it16.hasNext()) {
                    arrayList4.add(Long.valueOf(((AdDebugInfo) it16.next()).getLoadingTime()));
                }
                if (!arrayList4.isEmpty()) {
                    str13 = str16;
                    d2 = OooOO0.o000000O(arrayList4);
                } else {
                    str13 = str16;
                    d2 = 0.0d;
                }
                JsonReportConverter jsonReportConverter = INSTANCE;
                double convertLoadTimeToAppropriateUnit = jsonReportConverter.convertLoadTimeToAppropriateUnit(d2);
                String loadTimeUnit = jsonReportConverter.getLoadTimeUnit(d2);
                jsonObject5.addProperty(str21, (Number) Double.valueOf(convertLoadTimeToAppropriateUnit));
                jsonObject5.addProperty(str20, loadTimeUnit);
                jsonArray5.add((JsonElement) jsonObject5);
                str15 = str26;
                str22 = str27;
                it2 = it4;
                str16 = str13;
                iterable = iterable3;
            }
            str6 = str16;
            str5 = str20;
            str4 = str21;
            str2 = str22;
            str3 = str15;
            jsonArray = jsonArray5;
        } else {
            list = adEvents;
            str3 = str15;
            str6 = str16;
            str2 = "opportunitiesMissed";
            jsonArray = jsonArray5;
            str5 = str20;
            str4 = str21;
        }
        JsonObject jsonObject6 = jsonObject4;
        jsonObject6.add("adTypePerformance", jsonArray);
        JsonArray jsonArray6 = new JsonArray();
        if (!collection2.isEmpty()) {
            Iterable<AdDebugInfo> iterable4 = list;
            jsonObject = jsonObject6;
            JsonArray jsonArray7 = jsonArray6;
            String str28 = str5;
            ArrayList arrayList5 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable4, 10));
            for (AdDebugInfo activityName : iterable4) {
                arrayList5.add(activityName.getActivityName());
            }
            Iterator it17 = OooOO0.o00000O(arrayList5).iterator();
            while (it17.hasNext()) {
                String str29 = (String) it17.next();
                ArrayList arrayList6 = new ArrayList();
                for (Object next3 : iterable4) {
                    Iterator it18 = it17;
                    Iterable iterable5 = iterable4;
                    if (C8255OooO0o0.OooO0o(((AdDebugInfo) next3).getActivityName(), str29)) {
                        arrayList6.add(next3);
                    }
                    it17 = it18;
                    iterable4 = iterable5;
                }
                Iterator it19 = it17;
                Iterable iterable6 = iterable4;
                JsonObject jsonObject7 = new JsonObject();
                jsonObject7.addProperty("screenName", str29);
                jsonObject7.addProperty("sessionId", str14);
                if (arrayList6.isEmpty()) {
                    i6 = 0;
                } else {
                    Iterator it20 = arrayList6.iterator();
                    i6 = 0;
                    while (it20.hasNext()) {
                        Iterator it21 = it20;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it20.next()).getStatus(), str18) || (i6 = i6 + 1) >= 0) {
                            it20 = it21;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject7.addProperty(str19, (Number) Integer.valueOf(i6));
                if (arrayList6.isEmpty()) {
                    i7 = 0;
                } else {
                    Iterator it22 = arrayList6.iterator();
                    i7 = 0;
                    while (it22.hasNext()) {
                        Iterator it23 = it22;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it22.next()).getStatus(), AdDebugInfo.STATUS_SHOWN) || (i7 = i7 + 1) >= 0) {
                            it22 = it23;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject7.addProperty("shows", (Number) Integer.valueOf(i7));
                if (arrayList6.isEmpty()) {
                    i8 = 0;
                } else {
                    Iterator it24 = arrayList6.iterator();
                    i8 = 0;
                    while (it24.hasNext()) {
                        Iterator it25 = it24;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it24.next()).getStatus(), AdDebugInfo.STATUS_CLICKED) || (i8 = i8 + 1) >= 0) {
                            it24 = it25;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject7.addProperty("clicks", (Number) Integer.valueOf(i8));
                if (arrayList6.isEmpty()) {
                    i9 = 0;
                } else {
                    Iterator it26 = arrayList6.iterator();
                    i9 = 0;
                    while (it26.hasNext()) {
                        Iterator it27 = it26;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it26.next()).getStatus(), str17) || (i9 = i9 + 1) >= 0) {
                            it26 = it27;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject7.addProperty("failures", (Number) Integer.valueOf(i9));
                if (arrayList6.isEmpty()) {
                    i10 = 0;
                } else {
                    Iterator it28 = arrayList6.iterator();
                    i10 = 0;
                    while (it28.hasNext()) {
                        Iterator it29 = it28;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it28.next()).getStatus(), str6) || (i10 = i10 + 1) >= 0) {
                            it28 = it29;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                Integer valueOf2 = Integer.valueOf(i10);
                String str30 = str2;
                jsonObject7.addProperty(str30, (Number) valueOf2);
                ArrayList arrayList7 = new ArrayList();
                Iterator it30 = arrayList6.iterator();
                while (it30.hasNext()) {
                    String str31 = str30;
                    Object next4 = it30.next();
                    if (((AdDebugInfo) next4).getLoadingTime() > 0) {
                        arrayList7.add(next4);
                    }
                    str30 = str31;
                }
                str2 = str30;
                String str32 = str6;
                ArrayList arrayList8 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList7, 10));
                Iterator it31 = arrayList7.iterator();
                while (it31.hasNext()) {
                    arrayList8.add(Long.valueOf(((AdDebugInfo) it31.next()).getLoadingTime()));
                }
                if (!arrayList8.isEmpty()) {
                    str12 = str17;
                    d = OooOO0.o000000O(arrayList8);
                } else {
                    str12 = str17;
                    d = 0.0d;
                }
                JsonReportConverter jsonReportConverter2 = INSTANCE;
                double convertLoadTimeToAppropriateUnit2 = jsonReportConverter2.convertLoadTimeToAppropriateUnit(d);
                String loadTimeUnit2 = jsonReportConverter2.getLoadTimeUnit(d);
                jsonObject7.addProperty(str4, (Number) Double.valueOf(convertLoadTimeToAppropriateUnit2));
                jsonObject7.addProperty(str28, loadTimeUnit2);
                jsonArray7.add((JsonElement) jsonObject7);
                str17 = str12;
                str6 = str32;
                it17 = it19;
                iterable4 = iterable6;
            }
            str7 = str6;
            str8 = str17;
            jsonArray2 = jsonArray7;
            str5 = str28;
        } else {
            jsonArray2 = jsonArray6;
            str7 = str6;
            str8 = str17;
            jsonObject = jsonObject6;
        }
        JsonObject jsonObject8 = jsonObject;
        jsonObject8.add("screenPerformance", jsonArray2);
        JsonArray jsonArray8 = new JsonArray();
        if (!collection2.isEmpty()) {
            Iterable<AdDebugInfo> iterable7 = list;
            JsonArray jsonArray9 = jsonArray8;
            jsonObject2 = jsonObject8;
            ArrayList arrayList9 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable7, 10));
            for (AdDebugInfo adUnitId : iterable7) {
                arrayList9.add(adUnitId.getAdUnitId());
            }
            ArrayList arrayList10 = new ArrayList();
            Iterator it32 = OooOO0.o00000O(arrayList9).iterator();
            while (it32.hasNext()) {
                Object next5 = it32.next();
                Iterator it33 = it32;
                String str33 = (String) next5;
                if (str33.length() > 0) {
                    str11 = str5;
                    if (!str33.equals("null") && !str33.equals(AdError.UNDEFINED_DOMAIN)) {
                        arrayList10.add(next5);
                    }
                } else {
                    str11 = str5;
                }
                it32 = it33;
                str5 = str11;
            }
            String str34 = str5;
            Iterator it34 = arrayList10.iterator();
            while (it34.hasNext()) {
                String str35 = (String) it34.next();
                ArrayList arrayList11 = new ArrayList();
                for (Object next6 : iterable7) {
                    Iterator it35 = it34;
                    Iterable iterable8 = iterable7;
                    if (C8255OooO0o0.OooO0o(((AdDebugInfo) next6).getAdUnitId(), str35)) {
                        arrayList11.add(next6);
                    }
                    it34 = it35;
                    iterable7 = iterable8;
                }
                Iterator it36 = it34;
                Iterable iterable9 = iterable7;
                JsonObject jsonObject9 = new JsonObject();
                jsonObject9.addProperty("adUnit", str35);
                jsonObject9.addProperty("sessionId", str14);
                AdDebugInfo adDebugInfo = (AdDebugInfo) OooOO0.o0000(arrayList11);
                if (adDebugInfo == null || (str9 = adDebugInfo.getAdType()) == null) {
                    str9 = "";
                }
                String str36 = str3;
                jsonObject9.addProperty(str36, str9);
                if (arrayList11.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it37 = arrayList11.iterator();
                    i = 0;
                    while (it37.hasNext()) {
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it37.next()).getStatus(), str18) || (i = i + 1) >= 0) {
                            String str37 = str;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject9.addProperty(str19, (Number) Integer.valueOf(i));
                if (arrayList11.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it38 = arrayList11.iterator();
                    i2 = 0;
                    while (it38.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((AdDebugInfo) it38.next()).getStatus(), AdDebugInfo.STATUS_SHOWN) && (i2 = i2 + 1) < 0) {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject9.addProperty("shows", (Number) Integer.valueOf(i2));
                if (arrayList11.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it39 = arrayList11.iterator();
                    i3 = 0;
                    while (it39.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((AdDebugInfo) it39.next()).getStatus(), AdDebugInfo.STATUS_CLICKED) && (i3 = i3 + 1) < 0) {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject9.addProperty("clicks", (Number) Integer.valueOf(i3));
                if (arrayList11.isEmpty()) {
                    i4 = 0;
                } else {
                    Iterator it40 = arrayList11.iterator();
                    i4 = 0;
                    while (it40.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((AdDebugInfo) it40.next()).getStatus(), str8) && (i4 = i4 + 1) < 0) {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                }
                jsonObject9.addProperty("failures", (Number) Integer.valueOf(i4));
                if (arrayList11.isEmpty()) {
                    str10 = str7;
                    i5 = 0;
                } else {
                    Iterator it41 = arrayList11.iterator();
                    i5 = 0;
                    while (it41.hasNext()) {
                        Iterator it42 = it41;
                        String str38 = str7;
                        if (!C8255OooO0o0.OooO0o(((AdDebugInfo) it41.next()).getStatus(), str38) || (i5 = i5 + 1) >= 0) {
                            str7 = str38;
                            it41 = it42;
                        } else {
                            OooOO0O.o00oO0o();
                            throw null;
                        }
                    }
                    str10 = str7;
                }
                String str39 = str2;
                jsonObject9.addProperty(str39, (Number) Integer.valueOf(i5));
                ArrayList arrayList12 = new ArrayList();
                Iterator it43 = arrayList11.iterator();
                while (it43.hasNext()) {
                    String str40 = str10;
                    Object next7 = it43.next();
                    if (((AdDebugInfo) next7).getLoadingTime() > 0) {
                        arrayList12.add(next7);
                    }
                    str10 = str40;
                }
                String str41 = str10;
                String str42 = str18;
                String str43 = str19;
                ArrayList arrayList13 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList12, 10));
                Iterator it44 = arrayList12.iterator();
                while (it44.hasNext()) {
                    arrayList13.add(Long.valueOf(((AdDebugInfo) it44.next()).getLoadingTime()));
                }
                double o000000O = arrayList13.isEmpty() ^ true ? OooOO0.o000000O(arrayList13) : 0.0d;
                JsonReportConverter jsonReportConverter3 = INSTANCE;
                double convertLoadTimeToAppropriateUnit3 = jsonReportConverter3.convertLoadTimeToAppropriateUnit(o000000O);
                String loadTimeUnit3 = jsonReportConverter3.getLoadTimeUnit(o000000O);
                jsonObject9.addProperty(str4, (Number) Double.valueOf(convertLoadTimeToAppropriateUnit3));
                String str44 = str34;
                jsonObject9.addProperty(str44, loadTimeUnit3);
                ArrayList arrayList14 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList11, 10));
                Iterator it45 = arrayList11.iterator();
                while (it45.hasNext()) {
                    arrayList14.add(((AdDebugInfo) it45.next()).getActivityName());
                }
                jsonObject9.addProperty("screensUsed", (Number) Integer.valueOf(OooOO0.o00000O(arrayList14).size()));
                jsonArray9.add((JsonElement) jsonObject9);
                str34 = str44;
                str2 = str39;
                it34 = it36;
                str18 = str42;
                str7 = str41;
                str19 = str43;
                iterable7 = iterable9;
                str14 = str;
                str3 = str36;
            }
            jsonArray3 = jsonArray9;
        } else {
            jsonArray3 = jsonArray8;
            jsonObject2 = jsonObject8;
        }
        JsonObject jsonObject10 = jsonObject2;
        jsonObject10.add("adUnitPerformance", jsonArray3);
        return jsonObject10;
    }

    private final JsonObject createSessionInfoJson(SessionInfo sessionInfo, String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("sessionId", str);
        jsonObject.addProperty("sessionStartTime", (Number) Long.valueOf(sessionInfo.getSessionStartTime()));
        jsonObject.addProperty("sessionDuration", (Number) Long.valueOf(sessionInfo.getSessionDuration()));
        jsonObject.addProperty("totalScreenTime", (Number) Long.valueOf(sessionInfo.getTotalScreenTime()));
        jsonObject.addProperty("appLaunches", (Number) Long.valueOf(sessionInfo.getAppLaunches()));
        jsonObject.addProperty("crashCount", (Number) Integer.valueOf(sessionInfo.getCrashCount()));
        jsonObject.addProperty("backgroundTime", (Number) Long.valueOf(sessionInfo.getBackgroundTime()));
        jsonObject.addProperty("memoryUsage", (Number) Long.valueOf(sessionInfo.getMemoryUsage()));
        jsonObject.addProperty("isAdFree", Boolean.valueOf(sessionInfo.isAdFree()));
        return jsonObject;
    }

    private final String getLoadTimeUnit(double d) {
        return d >= 1000.0d ? "seconds" : "milliseconds";
    }

    @NotNull
    public final String convertToJson(@NotNull DebugReport debugReport) {
        C8255OooO0o0.OooOOO0(debugReport, "report");
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        AdDataCollector.Companion.getClass();
        String sessionId = C6333HISPj7KHQ7.HISPj7KHQ7().getSessionId();
        jsonObject2.addProperty("generatedAt", dateFormatter.format(new Date(debugReport.getGeneratedAt())));
        jsonObject2.addProperty("timestamp", (Number) Long.valueOf(debugReport.getGeneratedAt()));
        jsonObject2.addProperty("sessionId", sessionId);
        jsonObject2.add("executiveSummary", createExecutiveSummaryJson(debugReport, sessionId));
        jsonObject2.add("deviceInfo", createDeviceInfoJson(debugReport.getDeviceInfo(), sessionId));
        jsonObject2.add("sessionInfo", createSessionInfoJson(debugReport.getSessionInfo(), sessionId));
        jsonObject2.add("adEvents", createAdEventsJson(debugReport.getAdEvents()));
        jsonObject2.add("performanceAnalytics", createPerformanceAnalyticsJson(debugReport, sessionId));
        jsonObject2.add("internetConnectivityAnalysis", createInternetConnectivityAnalysisJson(debugReport, sessionId));
        jsonObject2.add("opportunityMissAnalysis", createOpportunityMissAnalysisJson(debugReport, sessionId));
        jsonObject.add("ads_data", jsonObject2);
        String json = gson.toJson((JsonElement) jsonObject);
        C8255OooO0o0.OooOO0o(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final File saveJsonReport(@NotNull Context context, @NotNull DebugReport debugReport) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(debugReport, "report");
        String convertToJson = convertToJson(debugReport);
        File file = new File(context.getExternalFilesDir("debug_reports"), C0810OooO0o.OooO0oO("AdDebugReport_", ".json", System.currentTimeMillis()));
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        OyIbF7L6XB.Oooo0o0(file, convertToJson, eyd3OXAZgV.HISPj7KHQ7);
        return file;
    }
}
