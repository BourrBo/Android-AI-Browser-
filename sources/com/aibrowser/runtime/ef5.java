package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef5 extends x26 implements o82 {
    public hf5 k;
    public l15 l;
    public long m;
    public boolean n;
    public /* synthetic */ Object o;
    public final /* synthetic */ hf5 p;
    public final /* synthetic */ l15 q;
    public final /* synthetic */ long r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef5(hf5 hf5Var, l15 l15Var, long j, g11 g11Var) {
        super(2, g11Var);
        this.p = hf5Var;
        this.q = l15Var;
        this.r = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        ef5 ef5Var = new ef5(this.p, this.q, this.r, g11Var);
        ef5Var.o = obj;
        return ef5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ef5) create((ff5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        hf5 hf5Var;
        l15 l15Var;
        hf5 hf5Var2;
        long j;
        boolean z = this.n;
        c74 c74Var = c74.l;
        if (!z) {
            et2.M(obj);
            ff5 ff5Var = (ff5) this.o;
            hf5Var = this.p;
            ib3 ib3Var = new ib3(hf5Var, ff5Var, (byte) 1);
            la1 la1Var = hf5Var.c;
            l15Var = this.q;
            long j2 = l15Var.k;
            c74 c74Var2 = hf5Var.d;
            long j3 = this.r;
            float fE = hf5Var.e(c74Var2 == c74Var ? sq6.d(j3) : sq6.e(j3));
            this.o = hf5Var;
            this.k = hf5Var;
            this.l = l15Var;
            this.m = j2;
            this.n = true;
            la1Var.getClass();
            obj = qp2.o0(la1Var.b, new ka1(fE, la1Var, ib3Var, null), this);
            e31 e31Var = e31.k;
            if (obj == e31Var) {
                return e31Var;
            }
            hf5Var2 = hf5Var;
            j = j2;
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.m;
            l15Var = this.l;
            hf5Var = this.k;
            hf5Var2 = (hf5) this.o;
            et2.M(obj);
        }
        float fE2 = hf5Var2.e(((Number) obj).floatValue());
        l15Var.k = hf5Var.d == c74Var ? sq6.b(j, fE2, 0.0f, 2) : sq6.b(j, 0.0f, fE2, 1);
        return nm6.a;
    }
}
