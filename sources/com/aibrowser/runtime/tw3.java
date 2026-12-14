package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw3 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public float m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tw3(Object obj, float f, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.m = f;
        this.o = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new tw3((wj5) this.n, this.m, (ku3) obj2, g11Var, (byte) 0);
            case 1:
                return new tw3((ti) this.n, this.m, (nm) obj2, g11Var, (byte) 1);
            default:
                tw3 tw3Var = new tw3((pg6) obj2, g11Var);
                tw3Var.n = obj;
                return tw3Var;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((tw3) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        final float fU;
        d31 d31Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                ku3 ku3Var = (ku3) obj2;
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                if (((List) ku3Var.getValue()).size() <= 1) {
                    return nm6Var;
                }
                pv3 pv3Var = (pv3) ((List) ku3Var.getValue()).get(((List) ku3Var.getValue()).size() - 2);
                wj5 wj5Var = (wj5) this.n;
                float f = this.m;
                this.l = true;
                return wj5Var.B(f, pv3Var, this) == e31Var ? e31Var : nm6Var;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    return al.a((al) ((ti) this.n).c, new Float(this.m), (nm) obj2, this, 12) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    d31 d31Var2 = (d31) this.n;
                    fU = hq2.u(d31Var2.w());
                    d31Var = d31Var2;
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fU = this.m;
                    d31Var = (d31) this.n;
                    et2.M(obj);
                }
                while (qp2.R(d31Var)) {
                    final pg6 pg6Var = (pg6) obj2;
                    k82 k82Var = new k82() { // from class: com.aibrowser.runtime.ng6
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj3) {
                            long jLongValue = ((Long) obj3).longValue();
                            pg6 pg6Var2 = pg6Var;
                            boolean zG = pg6Var2.g();
                            fi4 fi4Var = pg6Var2.h;
                            if (!zG) {
                                if (fi4Var.g() == Long.MIN_VALUE) {
                                    fi4Var.h(jLongValue);
                                    ((hi4) pg6Var2.a.a).setValue(Boolean.TRUE);
                                }
                                long jG = jLongValue - fi4Var.g();
                                float f2 = fU;
                                if (f2 != 0.0f) {
                                    jG = rl3.V(jG / ((double) f2));
                                }
                                pg6Var2.n(jG);
                                pg6Var2.h(jG, f2 == 0.0f);
                            }
                            return nm6.a;
                        }
                    };
                    this.n = d31Var;
                    this.m = fU;
                    this.l = true;
                    if (ip2.q(getContext()).c(this, k82Var) == e31Var) {
                        return e31Var;
                    }
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw3(pg6 pg6Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 2;
        this.o = pg6Var;
    }
}
