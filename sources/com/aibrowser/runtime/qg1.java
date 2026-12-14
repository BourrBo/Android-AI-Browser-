package com.aibrowser.runtime;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qg1 {
    public static final /* synthetic */ yz2[] j = {new xu4(qg1.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0), new xu4(qg1.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0)};
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final xh3 d;
    public final xh3 e;
    public final el1 f;
    public final ai3 g;
    public final ai3 h;
    public final /* synthetic */ rg1 i;

    public qg1(rg1 rg1Var, List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.i = rg1Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            cv3 cv3VarB = or8.b(rg1Var.b.b, ((zv4) ((d1) obj)).p);
            Object arrayList = linkedHashMap.get(cv3VarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cv3VarB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.a = a(linkedHashMap);
        rg1 rg1Var2 = this.i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : list2) {
            cv3 cv3VarB2 = or8.b(rg1Var2.b.b, ((gw4) ((d1) obj2)).p);
            Object arrayList2 = linkedHashMap2.get(cv3VarB2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(cv3VarB2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.b = a(linkedHashMap2);
        this.i.b.a.c.getClass();
        rg1 rg1Var3 = this.i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : list3) {
            cv3 cv3VarB3 = or8.b(rg1Var3.b.b, ((tw4) ((d1) obj3)).o);
            Object arrayList3 = linkedHashMap3.get(cv3VarB3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(cv3VarB3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.c = a(linkedHashMap3);
        this.d = this.i.b.a.a.b(new og1(this, (byte) 0));
        this.e = this.i.b.a.a.b(new og1(this, (byte) 1));
        this.f = this.i.b.a.a.c(new og1(this, (byte) 2));
        rg1 rg1Var4 = this.i;
        ci3 ci3Var = rg1Var4.b.a.a;
        pg1 pg1Var = new pg1(this, rg1Var4, (byte) 0);
        ci3Var.getClass();
        this.g = new ai3(ci3Var, pg1Var);
        rg1 rg1Var5 = this.i;
        ci3 ci3Var2 = rg1Var5.b.a.a;
        pg1 pg1Var2 = new pg1(this, rg1Var5, (byte) 1);
        ci3Var2.getClass();
        this.h = new ai3(ci3Var2, pg1Var2);
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap) throws IOException {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(il3.T(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<d1> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(js0.p0(iterable, 10));
            for (d1 d1Var : iterable) {
                int iB = d1Var.b();
                int i = uq.i(iB) + iB;
                if (i > 4096) {
                    i = 4096;
                }
                uq uqVarT = uq.t(byteArrayOutputStream, i);
                uqVarT.I(iB);
                d1Var.f(uqVarT);
                uqVarT.x();
                arrayList.add(nm6.a);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }
}
