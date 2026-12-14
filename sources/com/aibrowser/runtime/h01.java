package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h01 extends x26 implements o82 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public final /* synthetic */ long m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h01(fo4 fo4Var, String str, long j, zb6 zb6Var, y96 y96Var, k34 k34Var, g11 g11Var) {
        super(2, g11Var);
        this.n = fo4Var;
        this.o = str;
        this.m = j;
        this.p = zb6Var;
        this.q = y96Var;
        this.r = k34Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        Object obj5 = this.o;
        switch (b) {
            case 0:
                h01 h01Var = new h01((rn6) obj5, (j01) obj4, (a80) obj3, this.m, (bt2) obj2, g11Var);
                h01Var.n = obj;
                return h01Var;
            default:
                return new h01((fo4) this.n, (String) obj5, this.m, (zb6) obj4, (y96) obj3, (k34) obj2, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((h01) create((ff5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((h01) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        Object obj2 = this.p;
        long j = this.m;
        e31 e31Var = e31.k;
        Object obj3 = this.q;
        Object obj4 = this.o;
        Object obj5 = this.r;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                a80 a80Var = (a80) obj3;
                j01 j01Var = (j01) obj2;
                rn6 rn6Var = (rn6) obj4;
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    ff5 ff5Var = (ff5) this.n;
                    rn6Var.e = j01Var.e1(a80Var, j);
                    p6 p6Var = new p6(j01Var, rn6Var, (bt2) obj5, ff5Var);
                    f30 f30Var = new f30(j01Var, rn6Var, a80Var, (byte) 6);
                    this.l = true;
                    if (rn6Var.a(p6Var, f30Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            default:
                k34 k34Var = (k34) obj5;
                String str = (String) obj4;
                y96 y96Var = (y96) obj3;
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    fo4 fo4Var = (fo4) this.n;
                    this.l = true;
                    obj = fo4Var.e(str, j, this);
                    if (obj == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                zb6 zb6Var = (zb6) obj;
                if (zb6Var != null) {
                    long j2 = zb6Var.a;
                    long jD = fo2.d(k34Var.e((int) (j2 >> 32)), k34Var.e((int) (j2 & 4294967295L)));
                    if (!zb6.b(jD, (zb6) obj2) && qp2.o(y96Var.l().a.l, str) && k34Var == y96Var.b) {
                        y96Var.c.A(y96.b(y96Var.l().a, jD));
                        y96Var.w = new zb6(jD);
                    }
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h01(rn6 rn6Var, j01 j01Var, a80 a80Var, long j, bt2 bt2Var, g11 g11Var) {
        super(2, g11Var);
        this.o = rn6Var;
        this.p = j01Var;
        this.q = a80Var;
        this.m = j;
        this.r = bt2Var;
    }
}
