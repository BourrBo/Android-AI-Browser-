package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j02 extends v0 {
    public final v0 l;
    public final v0 m;
    public final boolean n;

    public j02(v0 v0Var, v0 v0Var2, boolean z, z72 z72Var) {
        super(z72Var);
        this.l = v0Var;
        this.m = v0Var2;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean A() {
        return false;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean F() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.a03
    public final List I() {
        return this.l.I();
    }

    @Override // com.aibrowser.runtime.a03
    public final vy2 J() {
        return this.l.J();
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean K() {
        return false;
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 O() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 P(boolean z) {
        v0 v0VarP = this.l.P(z);
        v0 v0VarP2 = this.m.P(z);
        return v0VarP.equals(v0VarP2) ? v0VarP : new j02(v0VarP, v0VarP2, this.n, null);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 S(boolean z) {
        v0 v0VarS = this.l.S(z);
        v0 v0VarS2 = this.m.S(z);
        return v0VarS.equals(v0VarS2) ? v0VarS : new j02(v0VarS, v0VarS2, this.n, null);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 T() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.v0
    public final a03 a() {
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final gy2 f() {
        return this.l.f();
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return this.l.getAnnotations();
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean w() {
        return false;
    }

    @Override // com.aibrowser.runtime.a03
    public final boolean z() {
        return this.l.z();
    }
}
