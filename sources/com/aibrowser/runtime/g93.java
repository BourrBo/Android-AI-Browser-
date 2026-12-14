package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g93 extends w0 {
    public final o u;
    public final o25 v;

    public g93(o oVar, o25 o25Var, int i, f91 f91Var) {
        super(i, new k83(oVar, o25Var, false), f91Var, ((is2) oVar.l).a, cv3.e(o25Var.a.getName()), yp6.m, false);
        this.u = oVar;
        this.v = o25Var;
    }

    @Override // com.aibrowser.runtime.j2
    public final List t0(List list) {
        g93 g93Var;
        nr5 nr5Var;
        s43 s43Var;
        s43 s43VarE;
        o oVar = this.u;
        nr5 nr5Var2 = ((is2) oVar.l).k;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s43 s43Var2 = (s43) it.next();
            hb3 hb3Var = hb3.K;
            s43Var2.getClass();
            if (lk6.c(s43Var2, hb3Var, null)) {
                g93Var = this;
                nr5Var = nr5Var2;
                s43Var = s43Var2;
            } else {
                g93Var = this;
                nr5Var = nr5Var2;
                s43Var = s43Var2;
                s43VarE = nr5Var.e(new qr5(g93Var, false, oVar, on.TYPE_PARAMETER_BOUNDS, false), s43Var, lq1.k, null, false);
                if (s43VarE == null) {
                }
                arrayList.add(s43VarE);
                this = g93Var;
                nr5Var2 = nr5Var;
            }
            s43VarE = s43Var;
            arrayList.add(s43VarE);
            this = g93Var;
            nr5Var2 = nr5Var;
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.j2
    public final List u0() {
        Type[] bounds = this.v.a.getBounds();
        bounds.getClass();
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new c25(type));
        }
        c25 c25Var = (c25) is0.b1(arrayList);
        Collection collection = arrayList;
        if (qp2.o(c25Var != null ? c25Var.a : null, Object.class)) {
            collection = lq1.k;
        }
        boolean zIsEmpty = collection.isEmpty();
        o oVar = this.u;
        if (zIsEmpty) {
            return qp2.V(yo8.a(((is2) oVar.l).h.n.e(), ((is2) oVar.l).h.n.p()));
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((oz5) oVar.o).O((c25) it.next(), nm8.a(ik6.l, false, this, 3)));
        }
        return arrayList2;
    }
}
