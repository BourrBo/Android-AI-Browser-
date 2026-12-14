package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class te0 {
    public static final Map a;
    public static final LinkedHashMap b;
    public static final Set c;
    public static final Set d;

    static {
        d62 d62Var = dy5.j;
        gh4 gh4Var = new gh4(d62Var.a(cv3.e("name")).i(), ey5.d);
        gh4 gh4Var2 = new gh4(d62Var.a(cv3.e("ordinal")).i(), cv3.e("ordinal"));
        gh4 gh4Var3 = new gh4(qa8.a(dy5.C, "size"), cv3.e("size"));
        c62 c62Var = dy5.G;
        Map mapU = il3.U(gh4Var, gh4Var2, gh4Var3, new gh4(qa8.a(c62Var, "size"), cv3.e("size")), new gh4(dy5.e.a(cv3.e("length")).i(), cv3.e("length")), new gh4(qa8.a(c62Var, "keys"), cv3.e("keySet")), new gh4(qa8.a(c62Var, "values"), cv3.e("values")), new gh4(qa8.a(c62Var, "entries"), cv3.e("entrySet")), new gh4(qa8.a(dy5.a0, "size"), cv3.e("length")), new gh4(qa8.a(dy5.b0, "size"), cv3.e("length")), new gh4(qa8.a(dy5.c0, "size"), cv3.e("length")));
        a = mapU;
        Set<Map.Entry> setEntrySet = mapU.entrySet();
        ArrayList<gh4> arrayList = new ArrayList(js0.p0(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new gh4(((c62) entry.getKey()).a.g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (gh4 gh4Var4 : arrayList) {
            cv3 cv3Var = (cv3) gh4Var4.l;
            Object arrayList2 = linkedHashMap.get(cv3Var);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(cv3Var, arrayList2);
            }
            ((List) arrayList2).add((cv3) gh4Var4.k);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(il3.T(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), is0.z0((Iterable) entry2.getValue()));
        }
        b = linkedHashMap2;
        Map map = a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            String str = os2.a;
            aq0 aq0VarH = os2.h(((c62) entry3.getKey()).b().a);
            aq0VarH.getClass();
            linkedHashSet.add(aq0VarH.a().a((cv3) entry3.getValue()));
        }
        Set setKeySet = a.keySet();
        c = setKeySet;
        Set set = setKeySet;
        ArrayList arrayList3 = new ArrayList(js0.p0(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(((c62) it.next()).a.g());
        }
        d = is0.n1(arrayList3);
    }
}
