package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rg1 extends vm3 {
    public static final /* synthetic */ yz2[] f = {new xu4(rg1.class, "classNames", "getClassNames$org_jetbrains_kotlin_deserialization()Ljava/util/Set;", 0), new xu4(rg1.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0)};
    public final xf1 b;
    public final qg1 c;
    public final ai3 d;
    public final zh3 e;

    public rg1(xf1 xf1Var, List list, List list2, List list3, z72 z72Var) {
        xf1Var.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.b = xf1Var;
        wf1 wf1Var = xf1Var.a;
        wf1Var.c.getClass();
        this.c = new qg1(this, list, list2, list3);
        ci3 ci3Var = wf1Var.a;
        ng1 ng1Var = new ng1(z72Var, (byte) 0);
        ci3Var.getClass();
        this.d = new ai3(ci3Var, ng1Var);
        d2 d2Var = new d2(this, (byte) 17);
        ci3Var.getClass();
        this.e = new zh3(ci3Var, d2Var);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set a() {
        return (Set) c48.a(this.c.g, qg1.j[0]);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        if (q(cv3Var)) {
            wf1 wf1Var = this.b.a;
            aq0 aq0VarL = l(cv3Var);
            yp0 yp0Var = wf1Var.t;
            Set set = yp0.c;
            return yp0Var.a(aq0VarL, null);
        }
        qg1 qg1Var = this.c;
        if (!qg1Var.c.keySet().contains(cv3Var)) {
            return null;
        }
        qg1Var.getClass();
        return (vg1) qg1Var.f.A(cv3Var);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set d() {
        yz2 yz2Var = f[1];
        zh3 zh3Var = this.e;
        zh3Var.getClass();
        yz2Var.getClass();
        return (Set) zh3Var.a();
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        qg1 qg1Var = this.c;
        qg1Var.getClass();
        return !((Set) c48.a(qg1Var.h, qg1.j[1])).contains(cv3Var) ? lq1.k : (Collection) qg1Var.e.A(cv3Var);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set f() {
        return (Set) c48.a(this.c.h, qg1.j[1]);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        qg1 qg1Var = this.c;
        qg1Var.getClass();
        return !((Set) c48.a(qg1Var.g, qg1.j[0])).contains(cv3Var) ? lq1.k : (Collection) qg1Var.d.A(cv3Var);
    }

    public final List i(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        ArrayList arrayList = new ArrayList(0);
        if (hf1Var.a(hf1.f)) {
            h(arrayList, k82Var);
        }
        qg1 qg1Var = this.c;
        qg1Var.getClass();
        ai3 ai3Var = qg1Var.g;
        ai3 ai3Var2 = qg1Var.h;
        j31 j31Var = j31.e;
        boolean zA = hf1Var.a(hf1.j);
        lq1 lq1Var = lq1.k;
        if (zA) {
            Set<cv3> set = (Set) c48.a(ai3Var2, qg1.j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (cv3 cv3Var : set) {
                if (((Boolean) k82Var.A(cv3Var)).booleanValue()) {
                    cv3Var.getClass();
                    arrayList2.addAll(!((Set) c48.a(ai3Var2, qg1.j[1])).contains(cv3Var) ? lq1Var : (Collection) qg1Var.e.A(cv3Var));
                }
            }
            ms0.r0(arrayList2, j31Var);
            arrayList.addAll(arrayList2);
        }
        if (hf1Var.a(hf1.i)) {
            Set<cv3> set2 = (Set) c48.a(ai3Var, qg1.j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (cv3 cv3Var2 : set2) {
                if (((Boolean) k82Var.A(cv3Var2)).booleanValue()) {
                    cv3Var2.getClass();
                    arrayList3.addAll(!((Set) c48.a(ai3Var, qg1.j[0])).contains(cv3Var2) ? lq1Var : (Collection) qg1Var.d.A(cv3Var2));
                }
            }
            ms0.r0(arrayList3, j31Var);
            arrayList.addAll(arrayList3);
        }
        if (hf1Var.a(hf1.l)) {
            for (cv3 cv3Var3 : m()) {
                if (((Boolean) k82Var.A(cv3Var3)).booleanValue()) {
                    wf1 wf1Var = this.b.a;
                    aq0 aq0VarL = l(cv3Var3);
                    yp0 yp0Var = wf1Var.t;
                    Set set3 = yp0.c;
                    uq3 uq3VarA = yp0Var.a(aq0VarL, null);
                    if (uq3VarA != null) {
                        arrayList.add(uq3VarA);
                    }
                }
            }
        }
        if (hf1Var.a(hf1.g)) {
            for (cv3 cv3Var4 : qg1Var.c.keySet()) {
                if (((Boolean) k82Var.A(cv3Var4)).booleanValue()) {
                    qg1Var.getClass();
                    cv3Var4.getClass();
                    vg1 vg1Var = (vg1) qg1Var.f.A(cv3Var4);
                    if (vg1Var != null) {
                        arrayList.add(vg1Var);
                    }
                }
            }
        }
        return ed8.a(arrayList);
    }

    public abstract aq0 l(cv3 cv3Var);

    public final Set m() {
        return (Set) c48.a(this.d, f[0]);
    }

    public Set n() {
        return sq1.k;
    }

    public Set o() {
        return sq1.k;
    }

    public Set p() {
        return sq1.k;
    }

    public boolean q(cv3 cv3Var) {
        cv3Var.getClass();
        return m().contains(cv3Var);
    }

    public boolean r(ug1 ug1Var) {
        return true;
    }

    public void h(ArrayList arrayList, k82 k82Var) {
    }

    public void j(cv3 cv3Var, ArrayList arrayList) {
    }

    public void k(cv3 cv3Var, ArrayList arrayList) {
    }
}
