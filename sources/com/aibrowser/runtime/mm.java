package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mm {
    public final ji6 a;
    public final Object b;
    public final long c;
    public final z72 d;
    public final hi4 e;
    public tm f;
    public long g;
    public long h = Long.MIN_VALUE;
    public final hi4 i = ip2.A(Boolean.TRUE);

    public mm(Object obj, ji6 ji6Var, tm tmVar, long j, Object obj2, long j2, z72 z72Var) {
        this.a = ji6Var;
        this.b = obj2;
        this.c = j2;
        this.d = z72Var;
        this.e = ip2.A(obj);
        this.f = rl3.z(tmVar);
        this.g = j;
    }

    public final void a() {
        this.i.setValue(Boolean.FALSE);
        this.d.a();
    }
}
