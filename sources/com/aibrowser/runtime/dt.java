package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dt implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ dt(ct ctVar, String str, o32 o32Var, String str2, boolean z, gr0 gr0Var, z72 z72Var, ku3 ku3Var) {
        this.n = ctVar;
        this.o = str;
        this.q = o32Var;
        this.p = str2;
        this.m = z;
        this.r = gr0Var;
        this.l = z72Var;
        this.s = ku3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        Object obj6 = this.p;
        Object obj7 = this.o;
        Object obj8 = this.n;
        switch (b) {
            case 0:
                ct ctVar = (ct) obj8;
                String str = (String) obj7;
                o32 o32Var = (o32) obj5;
                String str2 = (String) obj6;
                gr0 gr0Var = (gr0) obj4;
                ku3 ku3Var = (ku3) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    yt0 yt0Var = ctVar.a;
                    lq3 lq3VarL = qp2.L(he.n0(qt5.f(qt5.a, 56.0f, 2), str), o32Var);
                    Object objK = z92Var.K();
                    wz7 wz7Var = dx0.a;
                    if (objK == wz7Var) {
                        objK = new e8(ku3Var, (byte) 2);
                        z92Var.g0(objK);
                    }
                    lq3 lq3VarL2 = b91.L(lq3VarL, (k82) objK);
                    zn1 zn1Var = ws0.a;
                    lq3 lq3VarW = ds3.W(lq3VarL2.y0(new m60(1.0f, new lw5(((us0) z92Var.j(zn1Var)).A), ((gq5) z92Var.j(hq5.a)).b)), 12.0f);
                    boolean zF = z92Var.f(str2);
                    boolean z2 = this.m;
                    boolean zG = zF | z92Var.g(z2) | z92Var.f(o32Var) | z92Var.f(ctVar) | z92Var.h(gr0Var);
                    z72 z72Var = this.l;
                    boolean zF2 = z92Var.f(z72Var) | zG;
                    Object objK2 = z92Var.K();
                    if (zF2 || objK2 == wz7Var) {
                        z = z2;
                        ht htVar = new ht(str2, z, ku3Var, o32Var, ctVar, gr0Var, z72Var);
                        z92Var.g0(htVar);
                        objK2 = htVar;
                    } else {
                        z = z2;
                    }
                    AtomicInteger atomicInteger = jm5.a;
                    lq3 lq3VarY0 = lq3VarW.y0(new tq0((k82) objK2));
                    jc6 jc6VarA = jc6.a(((zk6) z92Var.j(bl6.a)).j, ((us0) z92Var.j(zn1Var)).q, 0L, null, null, 0L, 0L, null, 16777214);
                    x03 x03Var = new x03(7, 113);
                    boolean zG2 = z92Var.g(z) | z92Var.f(z72Var);
                    Object objK3 = z92Var.K();
                    if (zG2 || objK3 == wz7Var) {
                        objK3 = new jt(z, z72Var);
                        z92Var.g0(objK3);
                    }
                    g98.a(yt0Var, lq3VarY0, z, jc6VarA, x03Var, (jt) objK3, null, ((Boolean) ctVar.b.getValue()).booleanValue() ? 0 : 2, (char) 0, null, z92Var, 1572864);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                y75.b(this.l, (lq3) obj8, this.m, (bq5) obj7, (ye0) obj6, (df0) obj5, (se4) obj4, (mv0) obj3, (z92) obj, hw2.z(805306369));
                break;
            default:
                ((Integer) obj2).getClass();
                lp0.f(this.l, (mv0) obj8, (lq3) obj7, this.m, (bq5) obj6, (ap0) obj5, (bp0) obj4, (n60) obj3, (z92) obj, hw2.z(49));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ dt(z72 z72Var, mv0 mv0Var, lq3 lq3Var, boolean z, bq5 bq5Var, ap0 ap0Var, bp0 bp0Var, n60 n60Var, int i) {
        this.l = z72Var;
        this.n = mv0Var;
        this.o = lq3Var;
        this.m = z;
        this.p = bq5Var;
        this.q = ap0Var;
        this.r = bp0Var;
        this.s = n60Var;
    }

    public /* synthetic */ dt(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, ye0 ye0Var, df0 df0Var, se4 se4Var, mv0 mv0Var, int i) {
        this.l = z72Var;
        this.n = lq3Var;
        this.m = z;
        this.o = bq5Var;
        this.p = ye0Var;
        this.q = df0Var;
        this.r = se4Var;
        this.s = mv0Var;
    }
}
