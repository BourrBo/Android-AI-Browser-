package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xy4 extends ek6 {
    public static final qs2 c;
    public static final qs2 d;
    public final d14 b = new d14(new sr8((byte) 28));

    static {
        ik6 ik6Var = ik6.l;
        c = qs2.a(nm8.a(ik6Var, false, null, 5), ss2.m, false, null, null, 61);
        d = qs2.a(nm8.a(ik6Var, false, null, 5), ss2.l, false, null, null, 61);
    }

    @Override // com.aibrowser.runtime.ek6
    public final zj6 d(s43 s43Var) {
        return new jy5(h(s43Var, new qs2(ik6.l, false, false, null, 62)));
    }

    public final gh4 g(zr5 zr5Var, uq3 uq3Var, qs2 qs2Var) {
        if (zr5Var.o0().g().isEmpty()) {
            return new gh4(zr5Var, Boolean.FALSE);
        }
        if (y23.z(zr5Var)) {
            zj6 zj6Var = (zj6) zr5Var.m0().get(0);
            yp6 yp6VarA = zj6Var.a();
            s43 s43VarB = zj6Var.b();
            s43VarB.getClass();
            return new gh4(yo8.c(zr5Var.n0(), zr5Var.o0(), qp2.V(new jy5(h(s43VarB, qs2Var), yp6VarA)), zr5Var.p0()), Boolean.FALSE);
        }
        if (zo8.a(zr5Var)) {
            return new gh4(xu1.c(vu1.x, zr5Var.o0().toString()), Boolean.FALSE);
        }
        um3 um3VarK0 = uq3Var.k0(this);
        um3VarK0.getClass();
        ui6 ui6VarN0 = zr5Var.n0();
        zi6 zi6VarM = uq3Var.m();
        zi6VarM.getClass();
        List<tj6> listG = uq3Var.m().g();
        listG.getClass();
        ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
        for (tj6 tj6Var : listG) {
            tj6Var.getClass();
            d14 d14Var = this.b;
            arrayList.add(sr8.h(tj6Var, qs2Var, d14Var, d14Var.L0(tj6Var, qs2Var)));
        }
        return new gh4(yo8.e(ui6VarN0, zi6VarM, arrayList, zr5Var.p0(), um3VarK0, new bf1(uq3Var, this, zr5Var, qs2Var)), Boolean.TRUE);
    }

    public final s43 h(s43 s43Var, qs2 qs2Var) {
        pq0 pq0VarA = s43Var.o0().A();
        if (pq0VarA instanceof tj6) {
            qs2Var.getClass();
            return h(this.b.L0((tj6) pq0VarA, qs2.a(qs2Var, null, true, null, null, 59)), qs2Var);
        }
        if (!(pq0VarA instanceof uq3)) {
            lw.i("Unexpected declaration kind: ", pq0VarA);
            return null;
        }
        pq0 pq0VarA2 = dj8.b(s43Var).o0().A();
        if (pq0VarA2 instanceof uq3) {
            gh4 gh4VarG = g(dj8.a(s43Var), (uq3) pq0VarA, c);
            zr5 zr5Var = (zr5) gh4VarG.k;
            boolean zBooleanValue = ((Boolean) gh4VarG.l).booleanValue();
            gh4 gh4VarG2 = g(dj8.b(s43Var), (uq3) pq0VarA2, d);
            zr5 zr5Var2 = (zr5) gh4VarG2.k;
            return (zBooleanValue || ((Boolean) gh4VarG2.l).booleanValue()) ? new yy4(zr5Var, zr5Var2) : yo8.a(zr5Var, zr5Var2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + pq0VarA2 + "\" while for lower it's \"" + pq0VarA + '\"').toString());
    }
}
