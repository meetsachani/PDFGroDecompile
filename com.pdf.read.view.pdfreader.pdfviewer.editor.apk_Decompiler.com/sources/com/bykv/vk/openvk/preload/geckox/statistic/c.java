package com.bykv.vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a.a;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.ironsource.fl;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

public final class c {
    public static void a(b bVar, a aVar) {
        IStatisticMonitor q = bVar.q();
        if (q != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("params_for_special", "gecko");
                jSONObject.put("device_id", bVar.r());
                jSONObject.put(ne.E, 0);
                jSONObject.put("app_version", bVar.o());
                jSONObject.put("api_version", "v3");
                jSONObject.put(fl.f4760b, bVar.k());
                jSONObject.put("x_tt_logid", aVar.e);
                jSONObject.put("http_status", aVar.g);
                jSONObject.put("err_msg", aVar.d);
                if (TextUtils.isEmpty(aVar.e)) {
                    jSONObject.put("deployments_info", aVar.f4036b);
                    jSONObject.put("local_info", aVar.a);
                    jSONObject.put("custom_info", aVar.c);
                } else {
                    jSONObject.put("deployments_info", "");
                    jSONObject.put("local_info", "");
                    jSONObject.put("custom_info", "");
                }
                StringBuilder sb = new StringBuilder();
                sb.append(Build.VERSION.SDK_INT);
                jSONObject.put("os_version", sb.toString());
                jSONObject.put("device_platform", "android");
                jSONObject.put("device_model", Build.MODEL);
                jSONObject.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, aVar.f);
                q.upload("geckosdk_query_pkgs", jSONObject);
            } catch (Throwable th) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar, List<StatisticModel.PackageStatisticModel> list) {
        if (!aVar.z || !aVar.A) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 1;
            packageStatisticModel.accessKey = aVar.a;
            packageStatisticModel.groupName = aVar.f4052b;
            packageStatisticModel.channel = aVar.c;
            packageStatisticModel.ac = aVar.n;
            packageStatisticModel.id = aVar.p;
            packageStatisticModel.downloadRetryTimes = a(aVar.u);
            packageStatisticModel.downloadUrl = aVar.t;
            packageStatisticModel.downloadFailRecords = b(aVar.u);
            if (!aVar.z) {
                packageStatisticModel.errCode = "300";
                List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = aVar.u;
                if (list2 != null && !list2.isEmpty()) {
                    packageStatisticModel.errMsg = aVar.u.get(0).reason;
                }
            } else if (!aVar.A) {
                packageStatisticModel.errCode = "450";
                packageStatisticModel.errMsg = aVar.C;
            }
        } else {
            StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel2);
            packageStatisticModel2.statsType = 0;
            packageStatisticModel2.accessKey = aVar.a;
            packageStatisticModel2.groupName = aVar.f4052b;
            packageStatisticModel2.channel = aVar.c;
            packageStatisticModel2.ac = aVar.n;
            packageStatisticModel2.id = aVar.p;
            packageStatisticModel2.downloadRetryTimes = a(aVar.u);
            packageStatisticModel2.downloadUrl = aVar.t;
            packageStatisticModel2.downloadFailRecords = b(aVar.u);
            packageStatisticModel2.downloadDuration = Long.valueOf(aVar.w - aVar.v);
            if (aVar.B) {
                StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                list.add(packageStatisticModel3);
                packageStatisticModel3.accessKey = aVar.a;
                packageStatisticModel3.groupName = aVar.f4052b;
                packageStatisticModel3.statsType = 2;
                packageStatisticModel3.id = aVar.p;
                packageStatisticModel3.channel = aVar.c;
                packageStatisticModel3.activeCheckDuration = Long.valueOf(aVar.x - aVar.w);
                packageStatisticModel3.applyDuration = Long.valueOf(aVar.y - aVar.x);
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel4);
            packageStatisticModel4.statsType = 3;
            packageStatisticModel4.accessKey = aVar.a;
            packageStatisticModel4.groupName = aVar.f4052b;
            packageStatisticModel4.errCode = "500";
            packageStatisticModel4.id = aVar.p;
            packageStatisticModel4.channel = aVar.c;
            packageStatisticModel4.errMsg = aVar.D;
        }
    }

    public static void a(final b bVar, a aVar) {
        StatisticModel statisticModel;
        ArrayList arrayList = new ArrayList();
        for (com.bykv.vk.openvk.preload.geckox.statistic.model.a next : aVar.a()) {
            if (!(next.d == null && next.f == 0)) {
                if (!next.h || !next.i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 101;
                    packageStatisticModel.accessKey = next.a;
                    packageStatisticModel.groupName = next.f4052b;
                    packageStatisticModel.channel = next.c;
                    packageStatisticModel.ac = next.n;
                    packageStatisticModel.patchId = next.o;
                    packageStatisticModel.id = next.p;
                    packageStatisticModel.downloadRetryTimes = a(next.e);
                    packageStatisticModel.downloadUrl = next.d;
                    packageStatisticModel.downloadFailRecords = b(next.e);
                    if (!next.h) {
                        packageStatisticModel.errCode = "301";
                        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list = next.e;
                        if (list != null && !list.isEmpty()) {
                            packageStatisticModel.errMsg = next.e.get(0).reason;
                        }
                    } else if (!next.i) {
                        packageStatisticModel.errCode = "402";
                        packageStatisticModel.errMsg = next.q;
                    }
                    a(next, (List<StatisticModel.PackageStatisticModel>) arrayList);
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel2);
                    packageStatisticModel2.statsType = 100;
                    packageStatisticModel2.groupName = next.f4052b;
                    packageStatisticModel2.accessKey = next.a;
                    packageStatisticModel2.channel = next.c;
                    packageStatisticModel2.ac = next.n;
                    packageStatisticModel2.id = next.p;
                    packageStatisticModel2.patchId = next.o;
                    packageStatisticModel2.downloadRetryTimes = a(next.e);
                    packageStatisticModel2.downloadUrl = next.d;
                    packageStatisticModel2.downloadFailRecords = b(next.e);
                    packageStatisticModel2.downloadDuration = Long.valueOf(next.g - next.f);
                    if (!next.j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.statsType = 100;
                        packageStatisticModel3.channel = next.c;
                        packageStatisticModel3.errCode = "403";
                        packageStatisticModel3.errMsg = next.r;
                        packageStatisticModel3.ac = next.n;
                        packageStatisticModel3.patchId = next.o;
                        packageStatisticModel3.id = next.p;
                        packageStatisticModel3.downloadRetryTimes = a(next.e);
                        packageStatisticModel3.downloadUrl = next.d;
                        packageStatisticModel3.downloadFailRecords = b(next.e);
                    } else if (next.k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = next.a;
                        packageStatisticModel4.groupName = next.f4052b;
                        packageStatisticModel4.statsType = 102;
                        packageStatisticModel4.patchId = next.o;
                        packageStatisticModel4.id = next.p;
                        packageStatisticModel4.channel = next.c;
                        packageStatisticModel4.activeCheckDuration = Long.valueOf(next.l - next.g);
                        packageStatisticModel4.applyDuration = Long.valueOf(next.m - next.l);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel5);
                        packageStatisticModel5.accessKey = next.a;
                        packageStatisticModel5.groupName = next.f4052b;
                        packageStatisticModel5.statsType = 103;
                        packageStatisticModel5.errCode = "501";
                        packageStatisticModel5.channel = next.c;
                        packageStatisticModel5.patchId = next.o;
                        packageStatisticModel5.id = next.p;
                        packageStatisticModel5.errMsg = next.s;
                        a(next, (List<StatisticModel.PackageStatisticModel>) arrayList);
                    }
                }
            }
            a(next, (List<StatisticModel.PackageStatisticModel>) arrayList);
        }
        Context a = bVar.a();
        arrayList.addAll(com.bykv.vk.openvk.preload.geckox.a.a.a(a));
        if (arrayList.isEmpty()) {
            statisticModel = null;
        } else {
            Common common = new Common(bVar.k(), bVar.o(), bVar.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(a), e.a(a), bVar.l(), bVar.m());
            StatisticModel statisticModel2 = new StatisticModel();
            statisticModel2.common = common;
            statisticModel2.packages = arrayList;
            String uuid = UUID.randomUUID().toString();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((StatisticModel.PackageStatisticModel) it2.next()).logId = uuid;
            }
            statisticModel = statisticModel2;
        }
        if (statisticModel != null && statisticModel.packages != null) {
            IStatisticMonitor q = bVar.q();
            if (q != null) {
                try {
                    for (StatisticModel.PackageStatisticModel next2 : statisticModel.packages) {
                        Common common2 = statisticModel.common;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("params_for_special", "gecko");
                        jSONObject.put(TtmlNode.TAG_REGION, common2.region);
                        jSONObject.put("err_code", next2.errCode);
                        jSONObject.put("err_msg", next2.errMsg);
                        jSONObject.put("sdk_version", common2.sdkVersion);
                        jSONObject.put("access_key", next2.accessKey);
                        jSONObject.put("stats_type", next2.statsType);
                        jSONObject.put("device_id", common2.deviceId);
                        Long l = next2.patchId;
                        jSONObject.put("patch_id", l == null ? 0 : l.longValue());
                        jSONObject.put("group_name", next2.groupName);
                        jSONObject.put(ne.E, common2.os);
                        jSONObject.put("app_version", common2.appVersion);
                        jSONObject.put("device_model", common2.deviceModel);
                        jSONObject.put("channel", next2.channel);
                        Long l2 = next2.id;
                        jSONObject.put("id", l2 == null ? 0 : l2.longValue());
                        jSONObject.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, common2.ac);
                        Integer num = next2.downloadRetryTimes;
                        jSONObject.put("download_retry_times", num == null ? 0 : num.intValue());
                        Object obj = next2.downloadUrl;
                        Object obj2 = "";
                        if (obj == null) {
                            obj = obj2;
                        }
                        jSONObject.put(DownloadModel.DOWNLOAD_URL, obj);
                        jSONObject.put("download_duration", next2.downloadDuration);
                        Object obj3 = next2.downloadFailRecords;
                        if (obj3 != null) {
                            obj2 = obj3;
                        }
                        jSONObject.put("download_fail_records", obj2);
                        jSONObject.put("log_id", next2.logId);
                        Long l3 = next2.activeCheckDuration;
                        jSONObject.put("active_check_duration", l3 == null ? 0 : l3.longValue());
                        Long l4 = next2.applyDuration;
                        jSONObject.put("apply_duration", l4 == null ? 0 : l4.longValue());
                        q.upload("geckosdk_update_stats", jSONObject);
                    }
                } catch (Throwable th) {
                    GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
                }
            }
            if (bVar.c()) {
                try {
                    final String a2 = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a((Object) statisticModel);
                    if (!TextUtils.isEmpty(a2)) {
                        final String str = "https://" + bVar.j() + "/gecko/server/packages/stats";
                        b.g().execute(new Runnable() {
                            public final void run() {
                                int i = 0;
                                while (i < 3) {
                                    try {
                                        Response doPost = bVar.i().doPost(str, a2);
                                        if (doPost.code != 200) {
                                            throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
                                        } else if (new JSONObject(doPost.body).getInt("status") != 0) {
                                            i++;
                                        } else {
                                            return;
                                        }
                                    } catch (Exception e) {
                                        GeckoLogger.w("gecko-debug-tag", "upload statistic:", e);
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
