package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wg1 extends w0 {
    public final xf1 u;
    public final ww4 v;
    public final yf1 w;

    /* JADX WARN: Illegal instructions before constructor call */
    public wg1(xf1 xf1Var, ww4 ww4Var, int i) {
        yp6 yp6Var;
        ci3 ci3Var = xf1Var.a.a;
        f91 f91Var = xf1Var.c;
        vn vnVar = pm8.m;
        cv3 cv3VarB = or8.b(xf1Var.b, ww4Var.o);
        vw4 vw4Var = ww4Var.q;
        vw4Var.getClass();
        int iOrdinal = vw4Var.ordinal();
        if (iOrdinal == 0) {
            yp6Var = yp6.n;
        } else if (iOrdinal == 1) {
            yp6Var = yp6.o;
        } else {
            if (iOrdinal != 2) {
                bv1.p();
                throw null;
            }
            yp6Var = yp6.m;
        }
        yp6 yp6Var2 = yp6Var;
        boolean z = ww4Var.p;
        if (ci3Var == null) {
            w0.B(0);
            throw null;
        }
        if (f91Var == null) {
            w0.B(1);
            throw null;
        }
        super(i, vnVar, f91Var, ci3Var, cv3VarB, yp6Var2, z);
        this.u = xf1Var;
        this.v = ww4Var;
        this.w = new yf1(ci3Var, new d2(this, (byte) 19));
    }

    @Override // com.aibrowser.runtime.l1, com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return this.w;
    }

    @Override // com.aibrowser.runtime.j2
    public final List u0() {
        xf1 xf1Var = this.u;
        List listN = hm7.n(this.v, xf1Var.d);
        if (listN.isEmpty()) {
            return qp2.V(tf1.e(this).n());
        }
        zz zzVar = xf1Var.h;
        ArrayList arrayList = new ArrayList(js0.p0(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(zzVar.m((rw4) it.next()));
        }
        return arrayList;
    }
}
