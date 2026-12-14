package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hb2 extends vm3 {
    public static final /* synthetic */ yz2[] d = {new xu4(hb2.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0)};
    public final s b;
    public final ai3 c;

    public hb2(ci3 ci3Var, s sVar) {
        ci3Var.getClass();
        this.b = sVar;
        this.c = new ai3(ci3Var, new d2(this, (byte) 21));
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        if (!hf1Var.a(hf1.n.b)) {
            return lq1.k;
        }
        return (List) c48.a(this.c, d[0]);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection e(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        List list = (List) c48.a(this.c, d[0]);
        if (list.isEmpty()) {
            return lq1.k;
        }
        qu5 qu5Var = new qu5();
        for (Object obj : list) {
            if ((obj instanceof su4) && qp2.o(((su4) obj).getName(), cv3Var)) {
                qu5Var.add(obj);
            }
        }
        return qu5Var;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection g(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        List list = (List) c48.a(this.c, d[0]);
        if (list.isEmpty()) {
            return lq1.k;
        }
        qu5 qu5Var = new qu5();
        for (Object obj : list) {
            if ((obj instanceof ur5) && qp2.o(((ur5) obj).getName(), cv3Var)) {
                qu5Var.add(obj);
            }
        }
        return qu5Var;
    }

    public List h() {
        cv3 cv3Var = kr0.e;
        pw5 pw5Var = qw5.h;
        s sVar = this.b;
        ur5 ur5VarD0 = ur5.D0(sVar, cv3Var, 1, pw5Var);
        e73 e73VarP0 = sVar.p0();
        zr5 zr5VarE = tf1.e(sVar).e();
        fq3 fq3Var = fq3.n;
        uf1 uf1Var = vf1.c;
        lq1 lq1Var = lq1.k;
        ur5VarD0.x0(null, e73VarP0, lq1Var, lq1Var, lq1Var, zr5VarE, fq3Var, uf1Var);
        return qp2.V(ur5VarD0);
    }
}
