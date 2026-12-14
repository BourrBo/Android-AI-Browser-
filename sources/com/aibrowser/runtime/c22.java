package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c22 implements f12 {
    public final /* synthetic */ k15 k;
    public final /* synthetic */ int l;
    public final /* synthetic */ f12 m;

    public c22(k15 k15Var, int i, f12 f12Var) {
        this.k = k15Var;
        this.l = i;
        this.m = f12Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        b22 b22Var;
        if (g11Var instanceof b22) {
            b22Var = (b22) g11Var;
            int i = b22Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                b22Var.m = i - Integer.MIN_VALUE;
            } else {
                b22Var = new b22(this, g11Var);
            }
        } else {
            b22Var = new b22(this, g11Var);
        }
        Object obj2 = b22Var.k;
        int i2 = b22Var.m;
        nm6 nm6Var = nm6.a;
        if (i2 != 0) {
            if (i2 == 1) {
                et2.M(obj2);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj2);
        k15 k15Var = this.k;
        int i3 = k15Var.k;
        if (i3 < this.l) {
            k15Var.k = i3 + 1;
            return nm6Var;
        }
        b22Var.m = 1;
        Object objD = this.m.d(obj, b22Var);
        e31 e31Var = e31.k;
        return objD == e31Var ? e31Var : nm6Var;
    }
}
