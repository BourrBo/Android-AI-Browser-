package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj0 implements f12 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ f12 l;
    public final /* synthetic */ k15 m;

    public jj0(f12 f12Var, k15 k15Var) {
        this.l = f12Var;
        this.m = k15Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(jk2 jk2Var, g11 g11Var) {
        ij0 ij0Var;
        if (g11Var instanceof ij0) {
            ij0Var = (ij0) g11Var;
            int i = ij0Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ij0Var.n = i - Integer.MIN_VALUE;
            } else {
                ij0Var = new ij0(this, g11Var);
            }
        } else {
            ij0Var = new ij0(this, g11Var);
        }
        Object obj = ij0Var.l;
        int i2 = ij0Var.n;
        k15 k15Var = this.m;
        if (i2 == 0) {
            et2.M(obj);
            jk2Var.getClass();
            if (jk2Var.a > k15Var.k) {
                Object obj2 = jk2Var.b;
                ij0Var.k = jk2Var;
                ij0Var.n = 1;
                Object objD = this.l.d(obj2, ij0Var);
                e31 e31Var = e31.k;
                if (objD == e31Var) {
                    return e31Var;
                }
            }
            return nm6.a;
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jk2Var = ij0Var.k;
        et2.M(obj);
        k15Var.k = jk2Var.a;
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        s22 s22Var;
        switch (this.k) {
            case 0:
                return a((jk2) obj, g11Var);
            default:
                if (g11Var instanceof s22) {
                    s22Var = (s22) g11Var;
                    int i = s22Var.m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        s22Var.m = i - Integer.MIN_VALUE;
                    } else {
                        s22Var = new s22(this, g11Var);
                    }
                } else {
                    s22Var = new s22(this, g11Var);
                }
                Object obj2 = s22Var.k;
                int i2 = s22Var.m;
                if (i2 == 0) {
                    et2.M(obj2);
                    k15 k15Var = this.m;
                    int i3 = k15Var.k;
                    k15Var.k = i3 + 1;
                    if (i3 < 0) {
                        throw new ArithmeticException("Index overflow has happened");
                    }
                    jk2 jk2Var = new jk2(i3, obj);
                    s22Var.m = 1;
                    Object objD = this.l.d(jk2Var, s22Var);
                    e31 e31Var = e31.k;
                    if (objD == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i2 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj2);
                }
                return nm6.a;
        }
    }

    public jj0(k15 k15Var, f12 f12Var) {
        this.m = k15Var;
        this.l = f12Var;
    }
}
