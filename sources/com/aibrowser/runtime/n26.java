package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n26 implements o82 {
    public final /* synthetic */ lq3 k;
    public final /* synthetic */ bq5 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ float n;
    public final /* synthetic */ n60 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ mv0 q;

    public n26(lq3 lq3Var, bq5 bq5Var, long j, float f, n60 n60Var, float f2, mv0 mv0Var) {
        this.k = lq3Var;
        this.l = bq5Var;
        this.m = j;
        this.n = f;
        this.o = n60Var;
        this.p = f2;
        this.q = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean zN = z92Var.N(iIntValue & 1, (iIntValue & 3) != 2);
        nm6 nm6Var = nm6.a;
        if (!zN) {
            z92Var.Q();
            return nm6Var;
        }
        lq3 lq3VarC = q26.c(this.k, this.l, q26.d(this.m, this.n, z92Var), this.o, ((wc1) z92Var.j(ay0.h)).m0(this.p));
        Object objK = z92Var.K();
        wz7 wz7Var = dx0.a;
        if (objK == wz7Var) {
            objK = new so5((byte) 4);
            z92Var.g0(objK);
        }
        lq3 lq3VarA = jm5.a(lq3VarC, false, (k82) objK);
        Object objK2 = z92Var.K();
        if (objK2 == wz7Var) {
            objK2 = m26.a;
            z92Var.g0(objK2);
        }
        lq3 lq3VarA2 = z26.a(lq3VarA, nm6Var, (PointerInputEventHandler) objK2);
        am3 am3VarC = g70.c(lr0.l, true);
        int iB = y75.B(z92Var);
        zl4 zl4VarL = z92Var.l();
        lq3 lq3VarD0 = he.d0(z92Var, lq3VarA2);
        xw0.c.getClass();
        z92Var.Z();
        if (z92Var.S) {
            z92Var.k(i63.c0);
        } else {
            z92Var.j0();
        }
        qu2.M(wz7.p, z92Var, am3VarC);
        qu2.M(wz7.o, z92Var, zl4VarL);
        tv0 tv0Var = wz7.q;
        if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
            ps4.s(iB, z92Var, iB, tv0Var);
        }
        qu2.M(wz7.n, z92Var, lq3VarD0);
        this.q.invoke(z92Var, 0);
        z92Var.p(true);
        return nm6Var;
    }
}
