package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z82 extends t {
    public final /* synthetic */ a92 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z82(a92 a92Var) {
        super(a92Var.o);
        this.m = a92Var;
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return true;
    }

    @Override // com.aibrowser.runtime.g2
    public final Collection a() {
        List<aq0> listW;
        a92 a92Var = this.m;
        int i = a92Var.r;
        o92 o92Var = a92Var.q;
        k92 k92Var = k92.d;
        if (qp2.o(o92Var, k92Var)) {
            listW = qp2.V(a92.v);
        } else if (qp2.o(o92Var, l92.d)) {
            listW = qp2.W(a92.w, new aq0(ey5.k, k92Var.a(i)));
        } else {
            n92 n92Var = n92.d;
            if (qp2.o(o92Var, n92Var)) {
                listW = qp2.V(a92.v);
            } else {
                if (!qp2.o(o92Var, m92.d)) {
                    int i2 = d6.a;
                    lw.r("should not be called");
                    return null;
                }
                listW = qp2.W(a92.w, new aq0(ey5.f, n92Var.a(i)));
            }
        }
        xq3 xq3VarQ = ((je4) a92Var.p).q();
        ArrayList arrayList = new ArrayList(js0.p0(listW, 10));
        for (aq0 aq0Var : listW) {
            uq3 uq3VarA = yi8.a(xq3VarQ, aq0Var);
            if (uq3VarA == null) {
                throw new IllegalStateException(("Built-in class " + aq0Var + " not found").toString());
            }
            List listF1 = is0.f1(uq3VarA.m().g().size(), a92Var.u);
            ArrayList arrayList2 = new ArrayList(js0.p0(listF1, 10));
            Iterator it = listF1.iterator();
            while (it.hasNext()) {
                arrayList2.add(new jy5(((tj6) it.next()).Z()));
            }
            ui6.l.getClass();
            arrayList.add(yo8.b(ui6.m, uq3VarA, arrayList2));
        }
        return is0.j1(arrayList);
    }

    @Override // com.aibrowser.runtime.g2
    public final pc2 c() {
        return pc2.u;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        return this.m.u;
    }

    @Override // com.aibrowser.runtime.t
    /* JADX INFO: renamed from: k */
    public final uq3 A() {
        return this.m;
    }

    public final String toString() {
        return this.m.toString();
    }
}
