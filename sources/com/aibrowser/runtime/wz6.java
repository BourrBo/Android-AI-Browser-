package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wz6 implements t10 {
    public final fo k;
    public final to l;
    public ci2 m = null;
    public Set n = null;
    public boolean o = false;
    public final /* synthetic */ nc2 p;

    public wz6(nc2 nc2Var, fo foVar, to toVar) {
        this.p = nc2Var;
        this.k = foVar;
        this.l = toVar;
    }

    public final void a(uy0 uy0Var) {
        uz6 uz6Var = (uz6) this.p.j.get(this.l);
        if (uz6Var != null) {
            uz6Var.p(uy0Var);
        }
    }

    @Override // com.aibrowser.runtime.t10
    public final void k(uy0 uy0Var) {
        this.p.m.post(new j4(this, uy0Var, (byte) 9));
    }
}
