package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e93 extends f93 {
    public static final /* synthetic */ int p = 0;
    public final a25 n;
    public final m83 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e93(o oVar, a25 a25Var, m83 m83Var) {
        super(oVar, null);
        a25Var.getClass();
        this.n = a25Var;
        this.o = m83Var;
    }

    public static su4 v(su4 su4Var) {
        if (su4Var.h() != 2) {
            return su4Var;
        }
        Collection collectionR = su4Var.r();
        collectionR.getClass();
        Collection<su4> collection = collectionR;
        ArrayList arrayList = new ArrayList(js0.p0(collection, 10));
        for (su4 su4Var2 : collection) {
            su4Var2.getClass();
            arrayList.add(v(su4Var2));
        }
        return (su4) is0.Z0(is0.j1(is0.m1(arrayList)));
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return null;
    }

    @Override // com.aibrowser.runtime.c93
    public final Set i(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        Set setM1 = is0.m1(((m91) this.e.a()).a());
        m83 m83Var = this.o;
        e93 e93VarB = ja8.b(m83Var);
        Set setA = e93VarB != null ? e93VarB.a() : null;
        if (setA == null) {
            setA = sq1.k;
        }
        setM1.addAll(setA);
        if (this.n.a.isEnum()) {
            setM1.addAll(qp2.W(ey5.c, ey5.a));
        }
        o oVar = this.b;
        m83Var.getClass();
        oVar.getClass();
        setM1.addAll(new ArrayList());
        return setM1;
    }

    @Override // com.aibrowser.runtime.c93
    public final void j(cv3 cv3Var, ArrayList arrayList) {
        o oVar = this.b;
        this.o.getClass();
        oVar.getClass();
    }

    @Override // com.aibrowser.runtime.c93
    public final m91 k() {
        return new tp0(this.n, lf1.M);
    }

    @Override // com.aibrowser.runtime.c93
    public final void m(LinkedHashSet linkedHashSet, cv3 cv3Var) {
        m83 m83Var = this.o;
        e93 e93VarB = ja8.b(m83Var);
        linkedHashSet.addAll(of8.e(cv3Var, e93VarB == null ? sq1.k : is0.n1(e93VarB.g(cv3Var, ez3.o)), linkedHashSet, m83Var, ((bz3) ((is2) this.b.l).l).d));
        if (this.n.a.isEnum()) {
            if (cv3Var.equals(ey5.c)) {
                linkedHashSet.add(lf8.f(m83Var));
            } else if (cv3Var.equals(ey5.a)) {
                linkedHashSet.add(lf8.g(m83Var));
            }
        }
    }

    @Override // com.aibrowser.runtime.c93
    public final void n(cv3 cv3Var, ArrayList arrayList) {
        uu4 uu4VarE;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m mVar = new m(cv3Var, (byte) 21);
        m83 m83Var = this.o;
        qe8.a(qp2.V(m83Var), pc2.r, new d93(m83Var, linkedHashSet, mVar));
        boolean zIsEmpty = arrayList.isEmpty();
        o oVar = this.b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                su4 su4VarV = v((su4) obj);
                Object arrayList2 = linkedHashMap.get(su4VarV);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(su4VarV, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ns0.s0(arrayList3, of8.e(cv3Var, (Collection) ((Map.Entry) it.next()).getValue(), arrayList, m83Var, ((bz3) ((is2) oVar.l).l).d));
            }
            arrayList.addAll(arrayList3);
        } else {
            arrayList.addAll(of8.e(cv3Var, linkedHashSet, arrayList, m83Var, ((bz3) ((is2) oVar.l).l).d));
        }
        if (this.n.a.isEnum() && cv3Var.equals(ey5.b) && (uu4VarE = lf8.e(m83Var)) != null) {
            arrayList.add(uu4VarE);
        }
    }

    @Override // com.aibrowser.runtime.c93
    public final Set o(hf1 hf1Var) {
        hf1Var.getClass();
        Set setM1 = is0.m1(((m91) this.e.a()).e());
        lf1 lf1Var = lf1.N;
        m83 m83Var = this.o;
        qe8.a(qp2.V(m83Var), pc2.r, new d93(m83Var, setM1, lf1Var));
        if (this.n.a.isEnum()) {
            setM1.add(ey5.b);
        }
        return setM1;
    }

    @Override // com.aibrowser.runtime.c93
    public final f91 q() {
        return this.o;
    }
}
