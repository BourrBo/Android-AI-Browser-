package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ic3 extends s43 {
    public final ci3 l;
    public final z72 m;
    public final ai3 n;

    public ic3(ci3 ci3Var, z72 z72Var) {
        this.l = ci3Var;
        this.m = z72Var;
        this.n = new ai3(ci3Var, z72Var);
    }

    @Override // com.aibrowser.runtime.s43
    public final um3 J() {
        return s0().J();
    }

    @Override // com.aibrowser.runtime.s43
    public final List m0() {
        return s0().m0();
    }

    @Override // com.aibrowser.runtime.s43
    public final ui6 n0() {
        return s0().n0();
    }

    @Override // com.aibrowser.runtime.s43
    public final zi6 o0() {
        return s0().o0();
    }

    @Override // com.aibrowser.runtime.s43
    public final boolean p0() {
        return s0().p0();
    }

    @Override // com.aibrowser.runtime.s43
    public final s43 q0(x43 x43Var) {
        return new ic3(this.l, new nz2(x43Var, this, (byte) 9));
    }

    @Override // com.aibrowser.runtime.s43
    public final pn6 r0() {
        s43 s43VarS0 = s0();
        while (s43VarS0 instanceof ic3) {
            s43VarS0 = ((ic3) s43VarS0).s0();
        }
        s43VarS0.getClass();
        return (pn6) s43VarS0;
    }

    public final s43 s0() {
        return (s43) this.n.a();
    }

    public final String toString() {
        ai3 ai3Var = this.n;
        return (ai3Var.m == bi3.k || ai3Var.m == bi3.l) ? "<Not computed yet>" : s0().toString();
    }
}
