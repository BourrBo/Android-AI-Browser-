package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class om3 implements z72 {
    public final /* synthetic */ byte k;
    public final pm3 l;
    public final ix4 m;
    public final d1 n;
    public final int o;
    public final int p;
    public final zw4 q;

    public /* synthetic */ om3(pm3 pm3Var, ix4 ix4Var, d1 d1Var, int i, int i2, zw4 zw4Var, byte b) {
        this.k = b;
        this.l = pm3Var;
        this.m = ix4Var;
        this.n = d1Var;
        this.o = i;
        this.p = i2;
        this.q = zw4Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        pm3 pm3Var = this.l;
        switch (b) {
            case 0:
                return is0.j1(pm3Var.a.a.e.g(this.m, this.n, this.o, this.p, this.q));
            default:
                return is0.j1(pm3Var.a.a.e.k(this.m, this.n, this.o, this.p, this.q));
        }
    }
}
