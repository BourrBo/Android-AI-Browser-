package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fg1 extends rg1 {
    public final x43 g;
    public final ai3 h;
    public final ai3 i;
    public final /* synthetic */ hg1 j;

    public fg1(hg1 hg1Var, x43 x43Var) {
        this.j = hg1Var;
        xf1 xf1Var = hg1Var.v;
        jv4 jv4Var = hg1Var.o;
        List list = jv4Var.A;
        list.getClass();
        List list2 = jv4Var.B;
        list2.getClass();
        List list3 = jv4Var.C;
        list3.getClass();
        List list4 = jv4Var.u;
        list4.getClass();
        ev3 ev3Var = hg1Var.v.b;
        ArrayList arrayList = new ArrayList(js0.p0(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(or8.b(ev3Var, ((Number) it.next()).intValue()));
        }
        super(xf1Var, list, list2, list3, new cg1(arrayList, (byte) 0));
        wf1 wf1Var = xf1Var.a;
        this.g = x43Var;
        ci3 ci3Var = wf1Var.a;
        dg1 dg1Var = new dg1(this, (byte) 0);
        ci3Var.getClass();
        this.h = new ai3(ci3Var, dg1Var);
        ci3 ci3Var2 = wf1Var.a;
        dg1 dg1Var2 = new dg1(this, (byte) 1);
        ci3Var2.getClass();
        this.i = new ai3(ci3Var2, dg1Var2);
    }

    @Override // com.aibrowser.runtime.rg1, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        uq3 uq3Var;
        cv3Var.getClass();
        ez3Var.getClass();
        s(cv3Var, ez3Var);
        o oVar = this.j.z;
        return (oVar == null || (uq3Var = (uq3) ((el1) oVar.m).A(cv3Var)) == null) ? super.b(cv3Var, ez3Var) : uq3Var;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return (Collection) this.h.a();
    }

    @Override // com.aibrowser.runtime.rg1, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        s(cv3Var, ez3Var);
        return super.e(cv3Var, ez3Var);
    }

    @Override // com.aibrowser.runtime.rg1, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        s(cv3Var, ez3Var);
        return super.g(cv3Var, ez3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aibrowser.runtime.lq1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // com.aibrowser.runtime.rg1
    public final void h(ArrayList arrayList, k82 k82Var) {
        ?? arrayList2;
        o oVar = this.j.z;
        if (oVar != null) {
            Set<cv3> setKeySet = ((LinkedHashMap) oVar.l).keySet();
            arrayList2 = new ArrayList();
            for (cv3 cv3Var : setKeySet) {
                cv3Var.getClass();
                uq3 uq3Var = (uq3) ((el1) oVar.m).A(cv3Var);
                if (uq3Var != null) {
                    arrayList2.add(uq3Var);
                }
            }
        } else {
            arrayList2 = 0;
        }
        if (arrayList2 == 0) {
            arrayList2 = lq1.k;
        }
        arrayList.addAll(arrayList2);
    }

    @Override // com.aibrowser.runtime.rg1
    public final void j(cv3 cv3Var, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.a()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((s43) it.next()).J().g(cv3Var, ez3.m));
        }
        xf1 xf1Var = this.b;
        arrayList.addAll(xf1Var.a.n.j(cv3Var, this.j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((bz3) xf1Var.a.q).d.h(cv3Var, arrayList2, arrayList3, this.j, new eg1(arrayList, (byte) 0));
    }

    @Override // com.aibrowser.runtime.rg1
    public final void k(cv3 cv3Var, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.a()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((s43) it.next()).J().e(cv3Var, ez3.m));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((bz3) this.b.a.q).d.h(cv3Var, arrayList2, arrayList3, this.j, new eg1(arrayList, (byte) 0));
    }

    @Override // com.aibrowser.runtime.rg1
    public final aq0 l(cv3 cv3Var) {
        cv3Var.getClass();
        return this.j.r.d(cv3Var);
    }

    @Override // com.aibrowser.runtime.rg1
    public final Set n() {
        List listD = this.j.x.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            Set setD = ((s43) it.next()).J().d();
            if (setD == null) {
                return null;
            }
            ns0.s0(linkedHashSet, setD);
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.rg1
    public final Set o() {
        hg1 hg1Var = this.j;
        List listD = hg1Var.x.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            ns0.s0(linkedHashSet, ((s43) it.next()).J().a());
        }
        linkedHashSet.addAll(this.b.a.n.f(hg1Var));
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.rg1
    public final Set p() {
        List listD = this.j.x.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            ns0.s0(linkedHashSet, ((s43) it.next()).J().f());
        }
        return linkedHashSet;
    }

    @Override // com.aibrowser.runtime.rg1
    public final boolean r(ug1 ug1Var) {
        return this.b.a.o.x(this.j, ug1Var);
    }

    public final void s(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        this.b.a.i.getClass();
        this.j.getClass();
    }
}
