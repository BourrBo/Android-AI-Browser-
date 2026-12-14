package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vt3 extends z55 implements o82 {
    public wt3 l;
    public xt3 m;
    public long[] n;
    public int o;
    public boolean p;
    public /* synthetic */ Object q;
    public final /* synthetic */ xt3 r;
    public final /* synthetic */ wt3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt3(xt3 xt3Var, wt3 wt3Var, g11 g11Var) {
        super(2, g11Var);
        this.r = xt3Var;
        this.s = wt3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        vt3 vt3Var = new vt3(this.r, this.s, g11Var);
        vt3Var.q = obj;
        return vt3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((vt3) create((gn5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        gn5 gn5Var;
        xt3 xt3Var;
        long[] jArr;
        int i;
        wt3 wt3Var;
        boolean z = this.p;
        if (!z) {
            et2.M(obj);
            gn5Var = (gn5) this.q;
            xt3Var = this.r;
            ut3 ut3Var = xt3Var.l;
            jArr = ut3Var.c;
            i = ut3Var.e;
            wt3Var = this.s;
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.o;
            jArr = this.n;
            xt3Var = this.m;
            wt3Var = this.l;
            gn5Var = (gn5) this.q;
            et2.M(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return nm6.a;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        wt3Var.l = i;
        Object obj2 = xt3Var.l.b[i];
        this.q = gn5Var;
        this.l = wt3Var;
        this.m = xt3Var;
        this.n = jArr;
        this.o = i2;
        this.p = true;
        gn5Var.c(obj2, this);
        return e31.k;
    }
}
