package com.bykv.vk.openvk.preload.geckox.h;

import android.util.Pair;
import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.h;
import com.bykv.vk.openvk.preload.b.l;
import com.bykv.vk.openvk.preload.geckox.d.c;
import com.bykv.vk.openvk.preload.geckox.d.e;
import com.bykv.vk.openvk.preload.geckox.d.f;
import com.bykv.vk.openvk.preload.geckox.d.g;
import com.bykv.vk.openvk.preload.geckox.d.i;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class a {
    public static b<Object> a(com.bykv.vk.openvk.preload.geckox.e.a aVar, File file, com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.falconx.a.a aVar2, Map<String, Map<String, Object>> map, Map<String, List<CheckRequestBodyModel.TargetChannel>> map2, String str) {
        final com.bykv.vk.openvk.preload.geckox.e.a aVar3 = aVar;
        File file2 = file;
        final com.bykv.vk.openvk.preload.geckox.b bVar2 = bVar;
        com.bykv.vk.openvk.preload.falconx.a.a aVar4 = aVar2;
        ArrayList arrayList = new ArrayList();
        Class<e> cls = e.class;
        arrayList.add(h.a.a().a((Class<? extends d>) cls).a(file2, bVar.d()).a(aVar4.a((Class<? extends d<?, ?>>) cls)).b());
        Class<c> cls2 = c.class;
        arrayList.add(h.a.a().a((Class<? extends d>) cls2).a(bVar2, map, map2, aVar3, str).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar) {
                super.a(bVar, dVar);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onStart"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                Class<c> cls = c.class;
                bVar.a((Class<? extends d<I, ?>>) cls);
                HashMap hashMap = new HashMap();
                for (UpdatePackage updatePackage : (List) bVar.b(cls)) {
                    String accessKey = updatePackage.getAccessKey();
                    List list = (List) hashMap.get(accessKey);
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(updatePackage);
                    hashMap.put(accessKey, list);
                }
                try {
                    JSONObject f = bVar2.f();
                    f.put(dVar.getClass().getSimpleName() + "onEnd", "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                bVar.a((Class<? extends d<I, ?>>) c.class);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar, Throwable th) {
                super.b(bVar, dVar, th);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onChainException"), th.toString());
                } catch (Throwable unused) {
                }
            }
        }, aVar4.a((Class<? extends d<?, ?>>) cls2))).b());
        arrayList.add(h.a.a().a((Class<? extends d>) f.class).a(com.bykv.vk.openvk.preload.geckox.b.g()).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                if (aVar3 != null) {
                    ((UpdatePackage) bVar.b(f.class)).getChannel();
                }
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar, Throwable th) {
                super.b(bVar, dVar, th);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onChainException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void c(b<T> bVar, d dVar) {
                super.c(bVar, dVar);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onPipelineEnd"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onEnd"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void a(b<T> bVar, d dVar) {
                super.a(bVar, dVar);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onStart"), "");
                } catch (Throwable unused) {
                }
            }
        }).b());
        l.b bVar3 = new l.b();
        l.a a = bVar3.a("branch_zip");
        l.b bVar4 = new l.b();
        l.a a2 = bVar4.a("patch");
        ArrayList arrayList2 = new ArrayList();
        Class<com.bykv.vk.openvk.preload.geckox.d.h> cls3 = com.bykv.vk.openvk.preload.geckox.d.h.class;
        arrayList2.add(h.a.a().a((Class<? extends d>) cls3).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.b.c> cls4 = com.bykv.vk.openvk.preload.geckox.d.b.b.c.class;
        arrayList2.add(h.a.a().a((Class<? extends d>) cls4).a(bVar2, file2).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(b(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls4))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.b.b> cls5 = com.bykv.vk.openvk.preload.geckox.d.b.b.b.class;
        arrayList2.add(h.a.a().a((Class<? extends d>) cls5).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls5))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.b.d> cls6 = com.bykv.vk.openvk.preload.geckox.d.b.b.d.class;
        arrayList2.add(h.a.a().a((Class<? extends d>) cls6).a(bVar).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls6))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.b.a> cls7 = com.bykv.vk.openvk.preload.geckox.d.b.b.a.class;
        arrayList2.add(h.a.a().a((Class<? extends d>) cls7).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls7))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.b.f> cls8 = com.bykv.vk.openvk.preload.geckox.d.b.b.f.class;
        arrayList2.add(h.a.a().a((Class<? extends d>) cls8).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls8))).b());
        arrayList2.add(h.a.a().a((Class<? extends d>) com.bykv.vk.openvk.preload.geckox.d.b.b.e.class).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar))).b());
        a2.a((List<h>) arrayList2);
        l.a a3 = bVar4.a("full");
        ArrayList arrayList3 = new ArrayList();
        Class<g> cls9 = g.class;
        arrayList3.add(h.a.a().a((Class<? extends d>) cls9).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.a.b> cls10 = com.bykv.vk.openvk.preload.geckox.d.b.a.b.class;
        ArrayList arrayList4 = arrayList;
        Class<g> cls11 = cls9;
        arrayList3.add(h.a.a().a((Class<? extends d>) cls10).a(bVar2, file2).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(b(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls10))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.a.a> cls12 = com.bykv.vk.openvk.preload.geckox.d.b.a.a.class;
        arrayList3.add(h.a.a().a((Class<? extends d>) cls12).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls12))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.b.a.d> cls13 = com.bykv.vk.openvk.preload.geckox.d.b.a.d.class;
        arrayList3.add(h.a.a().a((Class<? extends d>) cls13).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls13))).b());
        arrayList3.add(h.a.a().a((Class<? extends d>) com.bykv.vk.openvk.preload.geckox.d.b.a.c.class).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar))).b());
        a3.a((List<h>) arrayList3);
        Class<com.bykv.vk.openvk.preload.geckox.d.b> cls14 = com.bykv.vk.openvk.preload.geckox.d.b.class;
        Class<com.bykv.vk.openvk.preload.b.f> cls15 = com.bykv.vk.openvk.preload.b.f.class;
        a.a(bVar4.a((Class<? extends l>) cls14)).a(h.a.a().a((Class<? extends d>) cls15).a(a(bVar)).b());
        l.a a4 = bVar3.a("branch_single_file");
        l.b bVar5 = new l.b();
        l.a a5 = bVar5.a("patch");
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(h.a.a().a((Class<? extends d>) cls3).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.b.c> cls16 = com.bykv.vk.openvk.preload.geckox.d.a.b.c.class;
        arrayList5.add(h.a.a().a((Class<? extends d>) cls16).a(bVar2, file2).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(b(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls16))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.b.b> cls17 = com.bykv.vk.openvk.preload.geckox.d.a.b.b.class;
        arrayList5.add(h.a.a().a((Class<? extends d>) cls17).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls17))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.b.d> cls18 = com.bykv.vk.openvk.preload.geckox.d.a.b.d.class;
        arrayList5.add(h.a.a().a((Class<? extends d>) cls18).a(bVar).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls18))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.b.a> cls19 = com.bykv.vk.openvk.preload.geckox.d.a.b.a.class;
        arrayList5.add(h.a.a().a((Class<? extends d>) cls19).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls19))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.b.e> cls20 = com.bykv.vk.openvk.preload.geckox.d.a.b.e.class;
        arrayList5.add(h.a.a().a((Class<? extends d>) cls20).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar), aVar4.a((Class<? extends d<?, ?>>) cls20))).b());
        a5.a((List<h>) arrayList5);
        l.a a6 = bVar5.a("full");
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(h.a.a().a((Class<? extends d>) cls11).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.a.b> cls21 = com.bykv.vk.openvk.preload.geckox.d.a.a.b.class;
        arrayList6.add(h.a.a().a((Class<? extends d>) cls21).a(bVar2, file2).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(b(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls21))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.a.a> cls22 = com.bykv.vk.openvk.preload.geckox.d.a.a.a.class;
        arrayList6.add(h.a.a().a((Class<? extends d>) cls22).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar3, bVar2), aVar4.a((Class<? extends d<?, ?>>) cls22))).b());
        Class<com.bykv.vk.openvk.preload.geckox.d.a.a.c> cls23 = com.bykv.vk.openvk.preload.geckox.d.a.a.c.class;
        arrayList6.add(h.a.a().a((Class<? extends d>) cls23).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.b(a(aVar), aVar4.a((Class<? extends d<?, ?>>) cls23))).b());
        a6.a((List<h>) arrayList6);
        a4.a(bVar5.a((Class<? extends l>) cls14)).a(h.a.a().a((Class<? extends d>) cls15).a(a(bVar)).b());
        l.a a7 = bVar3.a("branch_myarchive_file");
        l.b bVar6 = new l.b();
        bVar6.a("patch").a((List<h>) Collections.emptyList());
        bVar6.a("full").a((List<h>) Collections.emptyList());
        a7.a(bVar6.a((Class<? extends l>) cls14)).a(h.a.a().a((Class<? extends d>) cls15).a(a(bVar)).b());
        ArrayList arrayList7 = arrayList4;
        arrayList7.add(bVar3.a((Class<? extends l>) com.bykv.vk.openvk.preload.geckox.d.a.class));
        arrayList7.add(h.a.a().a((Class<? extends d>) i.class).a((com.bykv.vk.openvk.preload.b.b.a) new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar, Throwable th) {
                super.b(bVar, dVar, th);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onChainException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void c(b<T> bVar, d dVar) {
                super.c(bVar, dVar);
                Pair pair = (Pair) bVar.a((Class<? extends d<I, ?>>) i.class);
                if (aVar3 != null) {
                    Object obj = pair.first;
                    ((Long) pair.second).getClass();
                }
            }

            public final <T> void a(b<T> bVar, d dVar) {
                super.a(bVar, dVar);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onStart"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                try {
                    bVar2.f().put(dVar.getClass().getSimpleName().concat("onEnd"), "");
                } catch (Throwable unused) {
                }
            }
        }).b());
        return com.bykv.vk.openvk.preload.b.c.a(arrayList7, (com.bykv.vk.openvk.preload.b.e) null);
    }

    private static com.bykv.vk.openvk.preload.b.b.a b(final com.bykv.vk.openvk.preload.geckox.e.a aVar, final com.bykv.vk.openvk.preload.geckox.b bVar) {
        return new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar) {
                super.a(bVar, dVar);
                if (aVar != null) {
                    bVar.a((Class<? extends d<I, ?>>) com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onStart"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                if (aVar != null) {
                    bVar.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onEnd"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                if (aVar != null) {
                    bVar.a((Class<? extends d<I, ?>>) com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar, Throwable th) {
                super.b(bVar, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onChainException"), th.toString());
                } catch (Throwable unused) {
                }
            }
        };
    }

    private static com.bykv.vk.openvk.preload.b.b.a a(com.bykv.vk.openvk.preload.geckox.e.a aVar) {
        if (aVar == null) {
            return null;
        }
        return new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                bVar.a((Class<? extends d<I, ?>>) com.bykv.vk.openvk.preload.geckox.d.b.class);
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                bVar.b(com.bykv.vk.openvk.preload.geckox.d.b.class);
            }
        };
    }

    private static com.bykv.vk.openvk.preload.b.b.a a(final com.bykv.vk.openvk.preload.geckox.e.a aVar, final com.bykv.vk.openvk.preload.geckox.b bVar) {
        return new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                if (aVar != null) {
                    bVar.a((Class<? extends d<I, ?>>) com.bykv.vk.openvk.preload.geckox.d.b.class);
                }
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onEnd"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar, Throwable th) {
                super.b(bVar, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onChainException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void a(b<T> bVar, d dVar) {
                super.a(bVar, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onStart"), "");
                } catch (Throwable unused) {
                }
            }
        };
    }

    private static com.bykv.vk.openvk.preload.b.b.a a(final com.bykv.vk.openvk.preload.geckox.b bVar) {
        return new com.bykv.vk.openvk.preload.b.b.a() {
            public final <T> void a(b<T> bVar, d dVar, Throwable th) {
                super.a(bVar, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar, Throwable th) {
                super.b(bVar, dVar, th);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onChainException"), th.toString());
                } catch (Throwable unused) {
                }
            }

            public final <T> void a(b<T> bVar, d dVar) {
                super.a(bVar, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onStart"), "");
                } catch (Throwable unused) {
                }
            }

            public final <T> void b(b<T> bVar, d dVar) {
                super.b(bVar, dVar);
                try {
                    bVar.f().put(dVar.getClass().getSimpleName().concat("onEnd"), "");
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        throw new com.bykv.vk.openvk.preload.a.p((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        throw new com.bykv.vk.openvk.preload.a.j((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        throw new com.bykv.vk.openvk.preload.a.p((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        return com.bykv.vk.openvk.preload.a.k.a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0033, code lost:
        throw new com.bykv.vk.openvk.preload.a.p((java.lang.Throwable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        r2 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x000d A[ExcHandler: NumberFormatException (r2v6 'e' java.lang.NumberFormatException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x000f A[ExcHandler: IOException (r2v5 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0011 A[ExcHandler: d (r2v4 'e' com.bykv.vk.openvk.preload.a.d.d A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bykv.vk.openvk.preload.a.i a(com.bykv.vk.openvk.preload.a.d.a r2) throws com.bykv.vk.openvk.preload.a.m {
        /*
            r2.f()     // Catch:{ EOFException -> 0x0027, d -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            r0 = 0
            com.bykv.vk.openvk.preload.a.r<com.bykv.vk.openvk.preload.a.i> r1 = com.bykv.vk.openvk.preload.a.b.a.m.A     // Catch:{ EOFException -> 0x0013, d -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            java.lang.Object r2 = r1.a(r2)     // Catch:{ EOFException -> 0x0013, d -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            com.bykv.vk.openvk.preload.a.i r2 = (com.bykv.vk.openvk.preload.a.i) r2     // Catch:{ EOFException -> 0x0013, d -> 0x0011, IOException -> 0x000f, NumberFormatException -> 0x000d }
            return r2
        L_0x000d:
            r2 = move-exception
            goto L_0x0015
        L_0x000f:
            r2 = move-exception
            goto L_0x001b
        L_0x0011:
            r2 = move-exception
            goto L_0x0021
        L_0x0013:
            r2 = move-exception
            goto L_0x0029
        L_0x0015:
            com.bykv.vk.openvk.preload.a.p r0 = new com.bykv.vk.openvk.preload.a.p
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        L_0x001b:
            com.bykv.vk.openvk.preload.a.j r0 = new com.bykv.vk.openvk.preload.a.j
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        L_0x0021:
            com.bykv.vk.openvk.preload.a.p r0 = new com.bykv.vk.openvk.preload.a.p
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        L_0x0027:
            r2 = move-exception
            r0 = 1
        L_0x0029:
            if (r0 == 0) goto L_0x002e
            com.bykv.vk.openvk.preload.a.k r2 = com.bykv.vk.openvk.preload.a.k.a
            return r2
        L_0x002e:
            com.bykv.vk.openvk.preload.a.p r0 = new com.bykv.vk.openvk.preload.a.p
            r0.<init>((java.lang.Throwable) r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.h.a.a(com.bykv.vk.openvk.preload.a.d.a):com.bykv.vk.openvk.preload.a.i");
    }

    public static void a(com.bykv.vk.openvk.preload.a.i iVar, com.bykv.vk.openvk.preload.a.d.c cVar) throws IOException {
        m.A.a(cVar, iVar);
    }
}
