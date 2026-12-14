package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class db3 extends g83 {
    public final ab3 b;
    public final ca3 c;
    public final long d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ca3 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ab i;
    public final /* synthetic */ w30 j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;
    public final /* synthetic */ nb3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db3(long j, boolean z, ab3 ab3Var, ca3 ca3Var, int i, int i2, ab abVar, w30 w30Var, int i3, int i4, long j2, nb3 nb3Var) {
        super((byte) 1);
        this.e = z;
        this.f = ca3Var;
        this.g = i;
        this.h = i2;
        this.i = abVar;
        this.j = w30Var;
        this.k = i3;
        this.l = i4;
        this.m = j2;
        this.n = nb3Var;
        this.b = ab3Var;
        this.c = ca3Var;
        this.d = uz0.b(0, z ? tz0.h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : tz0.g(j), 5);
    }

    public final gb3 w(long j, int i) {
        ab3 ab3Var = this.b;
        Object objB = ab3Var.b(i);
        Object objR = ab3Var.b.r(i);
        return new gb3(i, j(this.c, i, j), this.e, this.i, this.j, this.f.l.getLayoutDirection(), this.k, this.l, i == this.g + (-1) ? 0 : this.h, this.m, objB, objR, this.n.o, j);
    }
}
