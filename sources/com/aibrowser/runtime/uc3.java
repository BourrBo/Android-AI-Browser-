package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class uc3 {
    public final hi4 A;
    public final hi4 B;
    public f76 a;
    public final s05 b;
    public final iw5 c;
    public final gm2 d;
    public kb6 e;
    public final hi4 f;
    public final hi4 g;
    public o53 h;
    public final hi4 i;
    public an j;
    public final hi4 k;
    public final hi4 l;
    public final hi4 m;
    public final hi4 n;
    public final hi4 o;
    public boolean p;
    public final hi4 q;
    public final u03 r;
    public final hi4 s;
    public final hi4 t;
    public k82 u;
    public final x11 v;
    public final x11 w;
    public final x11 x;
    public final zg y;
    public long z;

    public uc3(f76 f76Var, s05 s05Var, iw5 iw5Var) {
        this.a = f76Var;
        this.b = s05Var;
        this.c = iw5Var;
        gm2 gm2Var = new gm2();
        an anVar = bn.a;
        long j = zb6.b;
        bb6 bb6Var = new bb6(anVar, j, (zb6) null);
        gm2Var.k = bb6Var;
        gm2Var.l = new wo1(anVar, bb6Var.b);
        this.d = gm2Var;
        Boolean bool = Boolean.FALSE;
        this.f = ip2.A(bool);
        this.g = ip2.A(new vk1(0.0f));
        this.i = ip2.A(null);
        this.k = ip2.A(md2.k);
        this.l = ip2.A(bool);
        this.m = ip2.A(bool);
        this.n = ip2.A(bool);
        this.o = ip2.A(bool);
        this.p = true;
        this.q = ip2.A(Boolean.TRUE);
        this.r = new u03(iw5Var);
        this.s = ip2.A(bool);
        this.t = ip2.A(bool);
        this.u = new tc3((byte) 0);
        this.v = new x11(this, (byte) 1);
        this.w = new x11(this, (byte) 2);
        this.x = new x11(this, (byte) 3);
        this.y = pj6.K();
        this.z = ps0.g;
        this.A = ip2.A(new zb6(j));
        this.B = ip2.A(new zb6(j));
    }

    public final md2 a() {
        return (md2) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final o53 c() {
        o53 o53Var = this.h;
        if (o53Var == null || !o53Var.s()) {
            return null;
        }
        return o53Var;
    }

    public final qb6 d() {
        return (qb6) this.i.getValue();
    }

    public final void e(long j) {
        this.B.setValue(new zb6(j));
    }

    public final void f(long j) {
        this.A.setValue(new zb6(j));
    }
}
