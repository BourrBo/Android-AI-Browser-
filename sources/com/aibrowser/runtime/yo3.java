package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yo3 {
    public static yo3 h;
    public final p53 a;
    public final jc6 b;
    public final zc1 c;
    public final g42 d;
    public final jc6 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public yo3(p53 p53Var, jc6 jc6Var, zc1 zc1Var, g42 g42Var) {
        this.a = p53Var;
        this.b = jc6Var;
        this.c = zc1Var;
        this.d = g42Var;
        this.e = ip2.H(jc6Var, p53Var);
    }

    public final long a(long j, int i) {
        int i2;
        float f = this.g;
        float f2 = this.f;
        int i3 = 1;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = zo3.a;
            jc6 jc6Var = this.e;
            lq1 lq1Var = lq1.k;
            g42 g42Var = this.d;
            zc1 zc1Var = this.c;
            bh bhVar = new bh(new fh(str, jc6Var, lq1Var, lq1Var, g42Var, zc1Var, false), 1, 1, uz0.b(0, 0, 0, 0, 15));
            i3 = 1;
            float f3 = new bh(new fh(zo3.b, jc6Var, lq1Var, lq1Var, this.d, zc1Var, true), 2, 1, uz0.b(0, 0, 0, 0, 15)).f;
            float f4 = bhVar.f;
            float f5 = f3 - f4;
            this.g = f4;
            this.f = f5;
            f2 = f5;
            f = f4;
        }
        if (i != i3) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            i2 = iRound >= 0 ? iRound : 0;
            int iG = tz0.g(j);
            if (i2 > iG) {
                i2 = iG;
            }
        } else {
            i2 = tz0.i(j);
        }
        return uz0.a(tz0.j(j), tz0.h(j), i2, tz0.g(j));
    }
}
