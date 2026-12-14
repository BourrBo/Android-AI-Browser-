package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yr2 extends v25 {
    public final or2 l;
    public final String m;
    public final a03 n;
    public final int o;
    public final qz2 p;
    public final boolean q;

    public yr2(or2 or2Var, String str, a03 a03Var, int i, boolean z) {
        a03Var.getClass();
        this.l = or2Var;
        this.m = str;
        this.n = a03Var;
        this.o = i;
        this.p = qz2.n;
        this.q = z;
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean E() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean R() {
        return false;
    }

    @Override // com.aibrowser.runtime.v25
    public final r25 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.v25
    public final boolean f() {
        return false;
    }

    @Override // com.aibrowser.runtime.rz2
    public final int getIndex() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.rz2
    public final String getName() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.rz2
    public final a03 getType() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.rz2
    public final qz2 h() {
        return this.p;
    }
}
