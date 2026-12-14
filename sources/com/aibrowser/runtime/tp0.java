package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tp0 implements m91 {
    public final a25 a;
    public final k82 b;
    public final m c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public tp0(a25 a25Var, k82 k82Var) {
        a25Var.getClass();
        this.a = a25Var;
        this.b = k82Var;
        m mVar = new m(this, (byte) 11);
        this.c = mVar;
        fz1 fz1Var = new fz1(new os0(a25Var.d(), (byte) 0), true, mVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ez1 ez1Var = new ez1(fz1Var);
        while (ez1Var.hasNext()) {
            Object next = ez1Var.next();
            cv3 cv3VarC = ((j25) next).c();
            Object arrayList = linkedHashMap.get(cv3VarC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cv3VarC, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.d = linkedHashMap;
        fz1 fz1Var2 = new fz1(new os0(this.a.b(), (byte) 0), true, this.b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ez1 ez1Var2 = new ez1(fz1Var2);
        while (ez1Var2.hasNext()) {
            Object next2 = ez1Var2.next();
            linkedHashMap2.put(((g25) next2).c(), next2);
        }
        this.e = linkedHashMap2;
        ArrayList arrayListF = this.a.f();
        k82 k82Var2 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListF) {
            if (((Boolean) k82Var2.A(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iT = il3.T(js0.p0(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iT < 16 ? 16 : iT);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((m25) obj2).c(), obj2);
        }
        this.f = linkedHashMap3;
    }

    @Override // com.aibrowser.runtime.m91
    public final Set a() {
        fz1 fz1Var = new fz1(new os0(this.a.d(), (byte) 0), true, this.c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ez1 ez1Var = new ez1(fz1Var);
        while (ez1Var.hasNext()) {
            linkedHashSet.add(((j25) ez1Var.next()).c());
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.m91
    public final m25 b(cv3 cv3Var) {
        cv3Var.getClass();
        return (m25) this.f.get(cv3Var);
    }

    @Override // com.aibrowser.runtime.m91
    public final Set c() {
        return this.f.keySet();
    }

    @Override // com.aibrowser.runtime.m91
    public final Collection d(cv3 cv3Var) {
        List list = (List) this.d.get(cv3Var);
        return list != null ? list : lq1.k;
    }

    @Override // com.aibrowser.runtime.m91
    public final Set e() {
        fz1 fz1Var = new fz1(new os0(this.a.b(), (byte) 0), true, this.b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ez1 ez1Var = new ez1(fz1Var);
        while (ez1Var.hasNext()) {
            linkedHashSet.add(((g25) ez1Var.next()).c());
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.m91
    public final g25 f(cv3 cv3Var) {
        return (g25) this.e.get(cv3Var);
    }
}
