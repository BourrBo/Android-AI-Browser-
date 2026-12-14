package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q26 {
    public static final zn1 a = new zn1(new ol3((byte) 21), (byte) 0);

    public static final void a(lq3 lq3Var, bq5 bq5Var, long j, long j2, float f, float f2, mv0 mv0Var, z92 z92Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            bq5Var = rl3.L;
        }
        bq5 bq5Var2 = bq5Var;
        if ((i2 & 4) != 0) {
            j = ((us0) z92Var.j(ws0.a)).p;
        }
        long j3 = j;
        long jB = (i2 & 8) != 0 ? ws0.b(j3, z92Var) : j2;
        float f3 = (i2 & 16) != 0 ? 0.0f : f;
        float f4 = (i2 & 32) != 0 ? 0.0f : f2;
        zn1 zn1Var = a;
        float f5 = ((vk1) z92Var.j(zn1Var)).k + f3;
        b91.g(new rx4[]{e01.a.a(new ps0(jB)), zn1Var.a(new vk1(f5))}, ds3.e0(421772006, new n26(lq3Var, bq5Var2, j3, f5, null, f4, mv0Var), z92Var), z92Var, 56);
    }

    public static final void b(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, long j, long j2, float f, n60 n60Var, gt3 gt3Var, mv0 mv0Var, z92 z92Var, int i, int i2) {
        gt3 gt3Var2;
        long jB = (i2 & 32) != 0 ? ws0.b(j, z92Var) : j2;
        if (gt3Var == null) {
            z92Var.W(-1701037204);
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            z92Var.p(false);
            gt3Var2 = (gt3) objK;
        } else {
            z92Var.W(2023337163);
            z92Var.p(false);
            gt3Var2 = gt3Var;
        }
        zn1 zn1Var = a;
        float f2 = 0.0f + ((vk1) z92Var.j(zn1Var)).k;
        b91.g(new rx4[]{e01.a.a(new ps0(jB)), zn1Var.a(new vk1(f2))}, ds3.e0(849208527, new o26(lq3Var, bq5Var, j, f2, n60Var, gt3Var2, z, z72Var, f, mv0Var), z92Var), z92Var, 56);
    }

    public static final lq3 c(lq3 lq3Var, bq5 bq5Var, long j, n60 n60Var, float f) {
        bq5 bq5Var2;
        lq3 lq3VarG;
        lq3 m60Var = iq3.k;
        if (f > 0.0f) {
            bq5Var2 = bq5Var;
            lq3VarG = y75.G(m60Var, 0.0f, 0.0f, 0.0f, f, bq5Var2, 124895);
        } else {
            bq5Var2 = bq5Var;
            lq3VarG = m60Var;
        }
        lq3 lq3VarY0 = lq3Var.y0(lq3VarG);
        if (n60Var != null) {
            m60Var = new m60(n60Var.a, n60Var.b, bq5Var2);
        }
        return he.o(y75.n(lq3VarY0.y0(m60Var), j, bq5Var2), bq5Var2);
    }

    public static final long d(long j, float f, z92 z92Var) {
        us0 us0Var = (us0) z92Var.j(ws0.a);
        boolean zBooleanValue = ((Boolean) z92Var.j(ws0.b)).booleanValue();
        long j2 = us0Var.p;
        int i = ps0.h;
        if (pl6.a(j, j2) && zBooleanValue) {
            return vk1.b(f, 0.0f) ? j2 : rl3.w(ps0.b(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, us0Var.t), j2);
        }
        return j;
    }
}
