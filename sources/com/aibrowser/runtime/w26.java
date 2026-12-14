package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w26 {
    public static final ys3 a;

    static {
        xu1 xu1Var = xu1.a;
        oq1 oq1Var = new oq1(xu1.b, ey5.f, (byte) 0);
        cv3 cv3VarG = ey5.g.a.g();
        uh3 uh3Var = ci3.e;
        ys3 ys3Var = new ys3(oq1Var, cv3VarG, uh3Var);
        ys3Var.r = fq3.o;
        uf1 uf1Var = vf1.e;
        if (uf1Var == null) {
            ys3.z0(9);
            throw null;
        }
        ys3Var.s = uf1Var;
        List listV = qp2.V(uj6.w0(ys3Var, yp6.n, cv3.e("T"), 0, uh3Var));
        if (ys3Var.u != null) {
            lw.s("Type parameters are already set for ", ys3Var.getName());
            return;
        }
        ArrayList arrayList = new ArrayList(listV);
        ys3Var.u = arrayList;
        ys3Var.t = new iq0(ys3Var, arrayList, ys3Var.v, ys3Var.w);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            ys3.z0(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((qp0) ((e92) it.next())).q = ys3Var.Z();
        }
        a = ys3Var;
    }
}
