package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class va implements o82 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ long n;
    public final /* synthetic */ long o;
    public final /* synthetic */ mv0 p;

    public va(o82 o82Var, o82 o82Var2, long j, long j2, long j3, long j4, mv0 mv0Var) {
        this.k = o82Var;
        this.l = o82Var2;
        this.m = j2;
        this.n = j3;
        this.o = j4;
        this.p = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        byte b = 1;
        byte b2 = 0;
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            lq3 lq3VarV = ds3.V(iq3.k, ya.a);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarV);
            xw0.c.getClass();
            z92Var.Z();
            boolean z = z92Var.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            tv0 tv0Var3 = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var3);
            }
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            z92Var.W(346092326);
            z92Var.p(false);
            o82 o82Var = this.k;
            if (o82Var == null) {
                z92Var.W(346396529);
            } else {
                z92Var.W(346396530);
                hq2.d(this.m, bl6.a(gm7.f, z92Var), ds3.e0(71284337, new ua(o82Var, b2), z92Var), z92Var, 384);
            }
            z92Var.p(false);
            o82 o82Var2 = this.l;
            if (o82Var2 == null) {
                z92Var.W(347174009);
            } else {
                z92Var.W(347174010);
                hq2.d(this.n, bl6.a(gm7.h, z92Var), ds3.e0(705583346, new ua(o82Var2, b), z92Var), z92Var, 384);
            }
            z92Var.p(false);
            dg2 dg2Var = new dg2(lr0.z);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB2 = y75.B(z92Var);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, dg2Var);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, am3VarC);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB2))) {
                ps4.s(iB2, z92Var, iB2, tv0Var3);
            }
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            hq2.d(this.o, bl6.a(gm7.b, z92Var), this.p, z92Var, 0);
            z92Var.p(true);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
