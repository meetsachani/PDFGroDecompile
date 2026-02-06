package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class a {
    public static void a(Context context, Map<String, ComponentModel.b> map, File file, com.bykv.vk.openvk.preload.geckox.e.a aVar) {
        final ArrayList arrayList;
        ComponentModel.b bVar;
        List<ComponentModel.a> list;
        if (map != null && !map.isEmpty()) {
            try {
                arrayList = new ArrayList();
                for (Map.Entry next : map.entrySet()) {
                    File file2 = new File(file, (String) next.getKey());
                    if (file2.isDirectory() && (bVar = (ComponentModel.b) next.getValue()) != null && (list = bVar.a) != null && !list.isEmpty()) {
                        List<ComponentModel.a> list2 = bVar.a;
                        HashSet hashSet = new HashSet();
                        for (ComponentModel.a aVar2 : list2) {
                            String str = aVar2.a;
                            if (!hashSet.contains(str)) {
                                hashSet.add(str);
                                new File(file2, str);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                arrayList = null;
            }
            if (arrayList != null) {
                c.a().execute(new Runnable() {
                    public final void run() {
                        try {
                            List list = arrayList;
                            if (list == null) {
                                return;
                            }
                            if (!list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                if (it2.hasNext()) {
                                    it2.next();
                                    throw null;
                                }
                            }
                        } catch (Exception e) {
                            GeckoLogger.w("clean-channel", "", e);
                        }
                    }
                });
            }
        }
    }

    public static List<StatisticModel.PackageStatisticModel> a(Context context) {
        return b.a(context).a();
    }

    public static void a(b bVar) {
        if (bVar.c()) {
            Common common = new Common(bVar.k(), bVar.o(), bVar.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(bVar.a()), e.a(bVar.a()), bVar.l(), bVar.m());
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(b.a(bVar.a()).a());
            if (!statisticModel.packages.isEmpty()) {
                String str = "https://" + bVar.j() + "/gecko/server/packages/stats";
                try {
                    Response doPost = bVar.i().doPost(str, com.bykv.vk.openvk.preload.geckox.c.b.a().b().a((Object) statisticModel));
                    if (doPost.code != 200) {
                        throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
                    } else if (new JSONObject(doPost.body).getInt("status") != 0) {
                        throw new RuntimeException("upload failed");
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
