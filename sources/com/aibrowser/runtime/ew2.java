package com.aibrowser.runtime;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ew2 implements le4 {
    public final ci3 a;
    public final yq3 b;
    public wf1 c;
    public final el1 d;

    public ew2(ci3 ci3Var, fr2 fr2Var, yq3 yq3Var) {
        this.a = ci3Var;
        this.b = yq3Var;
        this.d = ci3Var.c(new m(this, (byte) 2));
    }

    @Override // com.aibrowser.runtime.le4
    public final boolean a(c62 c62Var) {
        c62Var.getClass();
        el1 el1Var = this.d;
        Object obj = ((ConcurrentHashMap) el1Var.m).get(c62Var);
        return ((obj == null || obj == bi3.l) ? c(c62Var) : (ie4) el1Var.A(c62Var)) == null;
    }

    @Override // com.aibrowser.runtime.le4
    public final void b(c62 c62Var, ArrayList arrayList) throws Throwable {
        c62Var.getClass();
        Object objA = this.d.A(c62Var);
        if (objA != null) {
            arrayList.add(objA);
        }
    }

    public final oe0 c(c62 c62Var) {
        InputStream inputStreamU;
        c62Var.getClass();
        cv3 cv3Var = ey5.j;
        cv3Var.getClass();
        if (c62Var.a.h(cv3Var)) {
            ie0.m.getClass();
            inputStreamU = qe0.u(ie0.a(c62Var));
        } else {
            inputStreamU = null;
        }
        if (inputStreamU != null) {
            return na8.b(c62Var, this.a, this.b, inputStreamU);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.le4
    public final Collection s(c62 c62Var, k82 k82Var) {
        c62Var.getClass();
        return sq1.k;
    }
}
