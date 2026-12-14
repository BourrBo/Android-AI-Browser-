package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vi0 implements dj0 {
    public final n8 b = new n8(0, hr0.k, hr0.class, "now", "now()Lkotlin/time/Instant;", 0, (byte) 18);

    @Override // com.aibrowser.runtime.dj0
    public final Object a(uy3 uy3Var, ty3 ty3Var, uy3 uy3Var2, a74 a74Var, py3 py3Var) {
        return (wa8.e(uy3Var2.d).b || wa8.e(ty3Var.c).b) ? cj0.b : dj0.a.a(uy3Var, ty3Var, uy3Var2, a74Var, py3Var);
    }

    @Override // com.aibrowser.runtime.dj0
    public final bj0 b(uy3 uy3Var, ty3 ty3Var) {
        long j;
        long jA;
        String str;
        int i;
        en2 en2Var = (en2) this.b.a();
        ui0 ui0Var = new ui0(uy3Var, ty3Var, en2Var);
        ti0 ti0Var = ui0Var.b;
        boolean z = ti0Var.b;
        int i2 = ti0Var.c;
        if (!z) {
            ti0 ti0Var2 = ui0Var.c;
            if (!ti0Var2.b) {
                if (!ti0Var2.a) {
                    sy3 sy3Var = ty3Var.c;
                    if (sy3Var.a("If-Modified-Since") == null && sy3Var.a("If-None-Match") == null) {
                        en2 en2VarB = ui0Var.b();
                        long j2 = ui0Var.k;
                        long jMax = en2VarB != null ? Math.max(0L, j2 - en2VarB.a()) : 0L;
                        int i3 = ui0Var.m;
                        if (i3 != -1) {
                            jMax = Math.max(jMax, ((long) i3) * 1000);
                        }
                        long jMax2 = jMax + Math.max(0L, j2 - ui0Var.j) + Math.max(0L, en2Var.a() - j2);
                        if (i2 != -1) {
                            jA = ((long) i2) * 1000;
                            j = 0;
                        } else {
                            en2 en2VarA = ui0Var.a();
                            if (en2VarA != null) {
                                en2 en2VarB2 = ui0Var.b();
                                jA = en2VarA.a() - (en2VarB2 != null ? en2VarB2.a() : j2);
                                j = 0;
                                if (jA <= 0) {
                                }
                            } else {
                                j = 0;
                            }
                            jA = j;
                        }
                        int i4 = ti0Var2.c;
                        if (i4 != -1) {
                            jA = Math.min(jA, ((long) i4) * 1000);
                        }
                        int i5 = ti0Var2.f;
                        long j3 = i5 != -1 ? ((long) i5) * 1000 : j;
                        if (!ti0Var.d && (i = ti0Var2.e) != -1) {
                            j = ((long) i) * 1000;
                        }
                        if (!ti0Var.a) {
                            long j4 = jMax2 + j3;
                            if (j4 < jA + j) {
                                sy3 sy3Var2 = uy3Var.d;
                                sy3Var2.getClass();
                                Map map = sy3Var2.a;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : map.entrySet()) {
                                    linkedHashMap.put(entry.getKey(), is0.k1((Collection) entry.getValue()));
                                }
                                if (j4 >= jA) {
                                    String lowerCase = "Warning".toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    Object arrayList = linkedHashMap.get(lowerCase);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        linkedHashMap.put(lowerCase, arrayList);
                                    }
                                    ((List) arrayList).add("110 HttpURLConnection \"Response is stale\"");
                                }
                                if (jMax2 > 86400000 && i2 == -1 && ui0Var.a() == null) {
                                    String lowerCase2 = "Warning".toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    Object arrayList2 = linkedHashMap.get(lowerCase2);
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                        linkedHashMap.put(lowerCase2, arrayList2);
                                    }
                                    ((List) arrayList2).add("113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                return new bj0(uy3.a(ui0Var.a, new sy3(il3.Y(linkedHashMap)), 55));
                            }
                        }
                        String str2 = ui0Var.l;
                        if (str2 != null) {
                            str = "If-None-Match";
                        } else {
                            en2 en2VarA2 = ui0Var.g;
                            String str3 = ui0Var.f;
                            if (en2VarA2 == null) {
                                if (str3 != null) {
                                    en2 en2Var2 = en2.m;
                                    en2VarA2 = pl8.a(str3, bp6.a);
                                    ui0Var.g = en2VarA2;
                                } else {
                                    en2VarA2 = null;
                                }
                            }
                            if (en2VarA2 != null) {
                                str = "If-Modified-Since";
                                str2 = str3;
                            } else {
                                if (ui0Var.b() == null) {
                                    return new bj0(ty3Var);
                                }
                                str2 = ui0Var.d;
                                str = r8;
                            }
                        }
                        Map map2 = sy3Var.a;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            linkedHashMap2.put(entry2.getKey(), is0.k1((Collection) entry2.getValue()));
                        }
                        str2.getClass();
                        String lowerCase3 = str.toLowerCase(Locale.ROOT);
                        lowerCase3.getClass();
                        Object arrayList3 = linkedHashMap2.get(lowerCase3);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            linkedHashMap2.put(lowerCase3, arrayList3);
                        }
                        ((List) arrayList3).add(str2);
                        return new bj0(new ty3(ty3Var.a, ty3Var.b, new sy3(il3.Y(linkedHashMap2)), ty3Var.d));
                    }
                }
                return new bj0(ty3Var);
            }
        }
        return new bj0(ty3Var);
    }
}
