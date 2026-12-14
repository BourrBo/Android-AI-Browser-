package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sg1 extends rg1 {
    public final ie4 g;
    public final dw4 h;
    public final String i;
    public final c62 j;

    public sg1(ie4 ie4Var, dw4 dw4Var, ev3 ev3Var, y30 y30Var, ax2 ax2Var, wf1 wf1Var, String str, z72 z72Var) {
        dw4Var.getClass();
        ev3Var.getClass();
        y30Var.getClass();
        wf1Var.getClass();
        xw4 xw4Var = dw4Var.q;
        xw4Var.getClass();
        ri1 ri1Var = new ri1(xw4Var);
        cr6 cr6Var = cr6.b;
        ex4 ex4Var = dw4Var.r;
        ex4Var.getClass();
        xf1 xf1Var = new xf1(wf1Var, ev3Var, ie4Var, ri1Var, cb8.b(ex4Var), y30Var, ax2Var, null, lq1.k);
        List list = dw4Var.n;
        list.getClass();
        List list2 = dw4Var.o;
        list2.getClass();
        List list3 = dw4Var.p;
        list3.getClass();
        super(xf1Var, list, list2, list3, z72Var);
        this.g = ie4Var;
        this.h = dw4Var;
        this.i = str;
        this.j = ((je4) ie4Var).o;
    }

    @Override // com.aibrowser.runtime.rg1, com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        this.b.a.i.getClass();
        ez3Var.getClass();
        ie4 ie4Var = this.g;
        ie4Var.getClass();
        cv3Var.getClass();
        String str = ((je4) ie4Var).o.a.a;
        cv3Var.b().getClass();
        str.getClass();
        return super.b(cv3Var, ez3Var);
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        List listI = i(hf1Var, k82Var);
        Iterable iterable = this.b.a.k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ns0.s0(arrayList, ((vp0) it.next()).b(this.j));
        }
        return is0.T0(listI, arrayList);
    }

    @Override // com.aibrowser.runtime.rg1
    public final aq0 l(cv3 cv3Var) {
        cv3Var.getClass();
        return new aq0(this.j, cv3Var);
    }

    @Override // com.aibrowser.runtime.rg1
    public final boolean q(cv3 cv3Var) {
        cv3Var.getClass();
        if (m().contains(cv3Var)) {
            return true;
        }
        Iterable iterable = this.b.a.k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((vp0) it.next()).a(this.j, cv3Var)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.i;
    }
}
