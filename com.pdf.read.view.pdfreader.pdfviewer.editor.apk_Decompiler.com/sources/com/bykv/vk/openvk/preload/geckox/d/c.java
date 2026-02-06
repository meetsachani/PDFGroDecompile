package com.bykv.vk.openvk.preload.geckox.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import java.io.File;
import java.io.FileFilter;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class c extends d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {
    private com.bykv.vk.openvk.preload.geckox.b d;
    private Map<String, Map<String, Object>> e;
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> f;
    private com.bykv.vk.openvk.preload.geckox.e.a g;
    private String h;
    private com.bykv.vk.openvk.preload.geckox.buffer.a.a i = new com.bykv.vk.openvk.preload.geckox.buffer.a.a();

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static class b extends RuntimeException {
        public b(String str, Throwable th) {
            super(str, th);
        }
    }

    /* renamed from: com.bykv.vk.openvk.preload.geckox.d.c$c  reason: collision with other inner class name */
    public static class C0031c extends RuntimeException {
        public C0031c(String str, Throwable th) {
            super(str, th);
        }
    }

    private static void b(List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> list) {
        if (list != null) {
            for (Pair pair : list) {
                try {
                    ((com.bykv.vk.openvk.preload.geckox.g.a) pair.second).a();
                } catch (Exception e2) {
                    GeckoLogger.e("gecko-debug-tag", "releaseLock:", e2);
                }
            }
        }
    }

    private List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> c(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (UpdatePackage next : list) {
            try {
                File file = new File(new File(this.d.n(), next.getAccessKey()), next.getChannel());
                if (file.isFile()) {
                    com.bykv.vk.openvk.preload.geckox.utils.b.a(file);
                }
                if (!file.mkdirs()) {
                    if (!file.isDirectory()) {
                        GeckoLogger.d("gecko-debug-tag", "can not create channel dir：", file.getAbsolutePath());
                        throw new RuntimeException("can not create channel dir:" + file.getAbsolutePath());
                    }
                }
                com.bykv.vk.openvk.preload.geckox.g.a a2 = com.bykv.vk.openvk.preload.geckox.g.a.a(file.getAbsolutePath() + File.separator + "update.lock");
                if (a2 != null) {
                    arrayList.add(new Pair(next.getChannel(), a2));
                    arrayList2.add(next);
                } else {
                    com.bykv.vk.openvk.preload.geckox.e.a aVar = this.g;
                    next.getChannel();
                }
            } catch (Exception e2) {
                GeckoLogger.e("gecko-debug-tag", "filterChannel:", e2);
                next.getChannel();
                com.bykv.vk.openvk.preload.geckox.e.a aVar2 = this.g;
            }
        }
        list.clear();
        list.addAll(arrayList2);
        return arrayList;
    }

    public final void a(Object... objArr) {
        super.a(objArr);
        this.d = objArr[0];
        this.e = objArr[1];
        this.f = objArr[2];
        this.g = objArr[3];
        this.h = objArr[4];
    }

    private String b(Map<String, List<Pair<String, Long>>> map) {
        List list;
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        Context a2 = this.d.a();
        checkRequestBodyModel.setCommon(new Common(this.d.k(), this.d.o(), this.d.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(a2), e.a(a2), this.d.l(), this.d.m()));
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Pair pair : (List) next.getValue()) {
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long) pair.second;
                hashMap2.put(pair.first, localChannel);
            }
            hashMap.put(next.getKey(), hashMap2);
        }
        try {
            com.bykv.vk.openvk.preload.a.d b2 = com.bykv.vk.openvk.preload.geckox.c.b.a().b();
            this.i.a = b2.a((Object) hashMap);
            checkRequestBodyModel.setLocal(hashMap);
            HashMap hashMap3 = new HashMap();
            for (String next2 : this.d.e()) {
                CheckRequestBodyModel.Group group = new CheckRequestBodyModel.Group();
                group.groupName = this.h;
                Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = this.f;
                if (map2 != null && !map2.isEmpty() && (list = this.f.get(next2)) != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    group.targetChannels = arrayList;
                    arrayList.addAll(list);
                }
                hashMap3.put(next2, group);
            }
            this.i.f4036b = b2.a((Object) hashMap3);
            checkRequestBodyModel.setDeployments(hashMap3);
            Map<String, Map<String, Object>> map3 = this.e;
            if (map3 != null) {
                this.i.c = b2.a((Object) map3);
                checkRequestBodyModel.setCustom(this.e);
            }
            return b2.a((Object) checkRequestBodyModel);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* access modifiers changed from: private */
    public Object a(com.bykv.vk.openvk.preload.b.b<List<UpdatePackage>> bVar, Map<String, List<Pair<String, Long>>> map) throws Throwable {
        List<Pair<String, com.bykv.vk.openvk.preload.geckox.g.a>> list;
        Map<String, List<Pair<String, Long>>> map2 = map;
        GeckoLogger.d("gecko-debug-tag", "start get server channel version[v3]... local channel version:", map2);
        Map<String, List<UpdatePackage>> a2 = a(map2);
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.d, this.i);
        for (Map.Entry<String, List<UpdatePackage>> value : a2.entrySet()) {
            Iterator it2 = ((List) value.getValue()).iterator();
            while (it2.hasNext()) {
                UpdatePackage updatePackage = (UpdatePackage) it2.next();
                long localVersion = updatePackage.getLocalVersion();
                long version = updatePackage.getVersion();
                if (version < localVersion) {
                    GeckoLogger.d("gecko-debug-tag", updatePackage.getChannel(), "rollback：", Long.valueOf(localVersion), "->", Long.valueOf(version));
                    File[] listFiles = new File(this.d.n(), updatePackage.getAccessKey() + File.separator + updatePackage.getChannel()).listFiles(new FileFilter() {
                        public final boolean accept(File file) {
                            return file.isDirectory();
                        }
                    });
                    if (!(listFiles == null || listFiles.length == 0)) {
                        for (File file : listFiles) {
                            try {
                                int i2 = (Long.parseLong(file.getName()) > version ? 1 : (Long.parseLong(file.getName()) == version ? 0 : -1));
                                if (i2 > 0) {
                                    final File file2 = new File(file.getParent(), file.getName() + "--pending-delete");
                                    file.renameTo(file2);
                                    com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new Runnable() {
                                        public final void run() {
                                            com.bykv.vk.openvk.preload.geckox.utils.b.a(file2);
                                        }
                                    });
                                } else if (i2 == 0) {
                                    it2.remove();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<UpdatePackage>> value2 : a2.entrySet()) {
            arrayList.addAll((Collection) value2.getValue());
        }
        Object obj = null;
        try {
            list = c(arrayList);
            try {
                obj = bVar.a(arrayList);
                b(list);
                GeckoLogger.d("gecko-debug-tag", "all channel update finished");
            } catch (Throwable th) {
                th = th;
                try {
                    GeckoLogger.e("gecko-debug-tag", "filterChannel:", th);
                    a((List<UpdatePackage>) arrayList);
                    return obj;
                } finally {
                    b(list);
                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                }
            }
        } catch (Throwable th2) {
            th = th2;
            list = null;
            GeckoLogger.e("gecko-debug-tag", "filterChannel:", th);
            a((List<UpdatePackage>) arrayList);
            return obj;
        }
        a((List<UpdatePackage>) arrayList);
        return obj;
    }

    private void a(List<UpdatePackage> list) {
        if (!list.isEmpty()) {
            for (UpdatePackage next : list) {
                com.bykv.vk.openvk.preload.geckox.a.c.a(new File(new File(this.d.n(), next.getAccessKey()), next.getChannel()).getAbsolutePath());
            }
        }
    }

    private Map<String, List<UpdatePackage>> a(Map<String, List<Pair<String, Long>>> map) throws Exception {
        Object obj;
        String b2 = b(map);
        String str = "https://" + this.d.j() + "/gecko/server/v3/package";
        try {
            this.i.f = e.a(this.d.a());
            Response doPost = this.d.i().doPost(str, b2);
            com.bykv.vk.openvk.preload.geckox.buffer.a.a aVar = this.i;
            aVar.g = doPost.code;
            aVar.d = doPost.msg;
            Map<String, String> map2 = doPost.headers;
            String str2 = "";
            if (map2 != null) {
                if (!map2.isEmpty()) {
                    String str3 = map2.get("x-tt-logid");
                    if (TextUtils.isEmpty(str3)) {
                        str3 = map2.get("X-Tt-Logid");
                        if (TextUtils.isEmpty(str3)) {
                            String str4 = map2.get("X-TT-LOGID");
                            if (!TextUtils.isEmpty(str4)) {
                                str2 = str4;
                            }
                        }
                    }
                    str2 = str3;
                }
            }
            aVar.e = str2;
            if (doPost.code == 200) {
                String str5 = doPost.body;
                GeckoLogger.d("gecko-debug-tag", "response:", str5);
                try {
                    Type b3 = new com.bykv.vk.openvk.preload.a.c.a<com.bykv.vk.openvk.preload.geckox.model.Response<ComponentModel>>() {
                    }.b();
                    com.bykv.vk.openvk.preload.a.d b4 = com.bykv.vk.openvk.preload.geckox.c.b.a().b();
                    if (str5 == null) {
                        obj = null;
                    } else {
                        obj = b4.a((Reader) new StringReader(str5), b3);
                    }
                    com.bykv.vk.openvk.preload.geckox.model.Response response = (com.bykv.vk.openvk.preload.geckox.model.Response) obj;
                    int i2 = response.status;
                    if (i2 == 0) {
                        if (response.data != null) {
                            com.bykv.vk.openvk.preload.geckox.a.a.a(this.d.a(), ((ComponentModel) response.data).getUniversalStrategies(), this.d.n(), this.g);
                            Map<String, List<UpdatePackage>> packages = ((ComponentModel) response.data).getPackages();
                            if (packages == null || packages.isEmpty()) {
                                com.bykv.vk.openvk.preload.geckox.a.a.a(this.d);
                                return new HashMap();
                            }
                            for (String next : this.d.e()) {
                                List<UpdatePackage> list = packages.get(next);
                                if (list != null && !list.isEmpty()) {
                                    for (UpdatePackage updatePackage : list) {
                                        updatePackage.setAccessKey(next);
                                        updatePackage.setLocalVersion(a(map.get(next), updatePackage.getChannel()));
                                    }
                                }
                            }
                            return packages;
                        }
                        com.bykv.vk.openvk.preload.geckox.buffer.a.a aVar2 = this.i;
                        aVar2.d = "check update error：response.data==null";
                        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.d, aVar2);
                        throw new a("check update error：response.data==null");
                    } else if (i2 == 2000) {
                        com.bykv.vk.openvk.preload.geckox.a.a.a(this.d);
                        return new HashMap();
                    } else {
                        String str6 = "check update error，unknow status code，response.status：" + response.status;
                        com.bykv.vk.openvk.preload.geckox.buffer.a.a aVar3 = this.i;
                        aVar3.d = str6;
                        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.d, aVar3);
                        throw new a(str6);
                    }
                } catch (Throwable th) {
                    this.i.d = OooOOO0.OooO0o0(th, new StringBuilder("json parse failed："));
                    com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.d, this.i);
                    throw new b(OooOOO0.OooO0o0(th, C2371HISPj7KHQ7.OooOOO0("json parse failed：", str5, " caused by:")), th);
                }
            } else {
                throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
            }
        } catch (Exception e2) {
            com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.d, this.i);
            throw new C0031c(C3038OoooO.OooO0Oo(e2, C2371HISPj7KHQ7.OooOOO0("request failed：url:", str, ", caused by:")), e2);
        }
    }

    private static long a(List<Pair<String, Long>> list, String str) {
        for (Pair next : list) {
            if (((String) next.first).equals(str)) {
                return ((Long) next.second).longValue();
            }
        }
        return 0;
    }
}
