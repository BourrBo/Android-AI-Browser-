package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hp0 implements o82 {
    public final /* synthetic */ float k;
    public final /* synthetic */ se4 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ mv0 n;
    public final /* synthetic */ long o;

    public hp0(float f, se4 se4Var, long j, mv0 mv0Var, long j2) {
        this.k = f;
        this.l = se4Var;
        this.m = j;
        this.n = mv0Var;
        this.o = j2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            qx5 qx5VarA = vp2.A(qr3.o, z92Var);
            qx5 qx5VarA2 = vp2.A(qr3.n, z92Var);
            qx5 qx5VarA3 = vp2.A(qr3.l, z92Var);
            qx5 qx5VarA4 = vp2.A(qr3.m, z92Var);
            lq3 lq3VarV = ds3.V(qt5.b(0.0f, this.k, 1), this.l);
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new np0();
                z92Var.g0(objK);
            }
            np0 np0Var = (np0) objK;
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
            qu2.M(tv0Var, z92Var, np0Var);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            tv0 tv0Var3 = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var3);
            }
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            iq3 iq3Var = iq3.k;
            lq3 lq3VarT = ds3.T(iq3Var, "leadingIcon");
            v30 v30Var = lr0.x;
            qp2.c(false, lq3VarT, jt1.b(qx5VarA3, v30Var).a(jt1.d(qx5VarA, 2)), jt1.f(qx5VarA4, v30Var).a(jt1.e(qx5VarA2, 2)), null, ds3.e0(687705959, new bw0(this.m, (byte) 1), z92Var), z92Var, 196656);
            lq3 lq3VarT2 = ds3.T(iq3Var, "label");
            ue4 ue4Var = lp0.a;
            lq3 lq3VarY = ds3.Y(lq3VarT2, 8.0f, 0.0f, 2);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 54);
            int iB2 = y75.B(z92Var);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, lq3VarY);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, la5VarA);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB2))) {
                ps4.s(iB2, z92Var, iB2, tv0Var3);
            }
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            this.n.invoke(z92Var, 0);
            z92Var.p(true);
            lq3 lq3VarT3 = ds3.T(iq3Var, "trailingIcon");
            v30 v30Var2 = lr0.z;
            qp2.c(false, lq3VarT3, jt1.b(qx5VarA3, v30Var2).a(jt1.d(qx5VarA, 2)), jt1.f(qx5VarA4, v30Var2).a(jt1.e(qx5VarA2, 2)), null, ds3.e0(1905252304, new bw0(this.o, (byte) 2), z92Var), z92Var, 196656);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
