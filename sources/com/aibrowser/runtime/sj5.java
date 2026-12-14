package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sj5 extends x26 implements o82 {
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ wj5 o;
    public final /* synthetic */ pg6 p;
    public final /* synthetic */ float q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj5(Object obj, Object obj2, wj5 wj5Var, pg6 pg6Var, float f, g11 g11Var) {
        super(2, g11Var);
        this.m = obj;
        this.n = obj2;
        this.o = wj5Var;
        this.p = pg6Var;
        this.q = f;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        sj5 sj5Var = new sj5(this.m, this.n, this.o, this.p, this.q, g11Var);
        sj5Var.l = obj;
        return sj5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((sj5) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        nm6 nm6Var = nm6.a;
        wj5 wj5Var = this.o;
        if (!z) {
            et2.M(obj);
            d31 d31Var = (d31) this.l;
            Object obj2 = this.m;
            Object obj3 = this.n;
            if (qp2.o(obj2, obj3)) {
                wj5Var.o = null;
                if (qp2.o(wj5Var.c.getValue(), obj2)) {
                    return nm6Var;
                }
            } else {
                wj5Var.y();
            }
            boolean zO = qp2.o(obj2, obj3);
            float f = this.q;
            if (!zO) {
                pg6 pg6Var = this.p;
                pg6Var.q(obj2);
                pg6Var.n(0L);
                wj5Var.b.setValue(obj2);
                pg6Var.j(f);
            }
            wj5Var.D(f);
            if (wj5Var.n.j()) {
                qp2.U(d31Var, null, null, new sc((byte) 14, null, wj5Var), 3);
            } else {
                wj5Var.m = Long.MIN_VALUE;
            }
            this.k = true;
            Object objG = wj5Var.G(this);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        wj5Var.C();
        return nm6Var;
    }
}
