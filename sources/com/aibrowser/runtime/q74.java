package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q74 implements o82 {
    public final /* synthetic */ o82 A;
    public final /* synthetic */ o82 B;
    public final /* synthetic */ o82 C;
    public final /* synthetic */ bq5 D;
    public final /* synthetic */ lq3 k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ m76 n;
    public final /* synthetic */ String o;
    public final /* synthetic */ k82 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ jc6 r;
    public final /* synthetic */ x03 s;
    public final /* synthetic */ v03 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ int v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ st6 x;
    public final /* synthetic */ gt3 y;
    public final /* synthetic */ o82 z;

    /* JADX WARN: Multi-variable type inference failed */
    public q74(lq3 lq3Var, o82 o82Var, boolean z, m76 m76Var, String str, k82 k82Var, boolean z2, jc6 jc6Var, x03 x03Var, v03 v03Var, boolean z3, int i, int i2, st6 st6Var, gt3 gt3Var, o82 o82Var2, o82 o82Var3, o82 o82Var4, o82 o82Var5, bq5 bq5Var) {
        this.k = lq3Var;
        this.l = o82Var;
        this.m = z;
        this.n = m76Var;
        this.o = str;
        this.p = k82Var;
        this.q = z2;
        this.r = jc6Var;
        this.s = x03Var;
        this.t = v03Var;
        this.u = z3;
        this.v = i;
        this.w = i2;
        this.x = st6Var;
        this.y = gt3Var;
        this.z = o82Var2;
        this.A = o82Var3;
        this.B = o82Var4;
        this.C = o82Var5;
        this.D = bq5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            o82 o82Var = this.l;
            lq3 lq3VarZ = iq3.k;
            if (o82Var != null) {
                z92Var.W(-903490605);
                Object objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = new tc3((byte) 10);
                    z92Var.g0(objK);
                }
                lq3 lq3VarA = jm5.a(lq3VarZ, true, (k82) objK);
                long j = ((zk6) z92Var.j(bl6.a)).l.b.c;
                long j2 = ck6.l;
                if ((1095216660480L & j) != 4294967296L) {
                    j = j2;
                }
                lq3VarZ = ds3.Z(lq3VarA, 0.0f, ((wc1) z92Var.j(ay0.h)).E(j) / 2.0f, 0.0f, 0.0f, 13);
                z92Var.p(false);
            } else {
                z92Var.W(-903106918);
                z92Var.p(false);
            }
            lq3 lq3VarY0 = this.k.y0(lq3VarZ);
            String strS = ip2.s(R.string.default_error_message, z92Var);
            boolean z = this.m;
            if (z) {
                lq3VarY0 = jm5.a(lq3VarY0, false, new lm5(strS, (byte) 1));
            }
            lq3 lq3VarA2 = qt5.a(lq3VarY0, 280.0f, 56.0f);
            m76 m76Var = this.n;
            lw5 lw5Var = new lw5(z ? m76Var.j : m76Var.i);
            o82 o82Var2 = this.C;
            bq5 bq5Var = this.D;
            String str = this.o;
            boolean z2 = this.q;
            boolean z3 = this.u;
            st6 st6Var = this.x;
            gt3 gt3Var = this.y;
            z20.c(str, this.p, lq3VarA2, z2, this.r, this.s, this.t, z3, this.v, this.w, st6Var, null, gt3Var, lw5Var, ds3.e0(-1189274459, new p74(str, z2, z3, st6Var, gt3Var, this.m, this.l, this.z, this.A, this.B, o82Var2, m76Var, bq5Var), z92Var), z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
