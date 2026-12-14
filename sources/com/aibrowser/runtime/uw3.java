package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uw3 extends x26 implements o82 {
    public byte k;
    public final /* synthetic */ float l;
    public final /* synthetic */ wj5 m;
    public final /* synthetic */ pv3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(float f, wj5 wj5Var, pv3 pv3Var, g11 g11Var) {
        super(2, g11Var);
        this.l = f;
        this.m = wj5Var;
        this.n = pv3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new uw3(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((uw3) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objA;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        wj5 wj5Var = this.m;
        float f = this.l;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            if (f > 0.0f) {
                this.k = (byte) 1;
                if (wj5Var.B(f, wj5Var.b.getValue(), this) != e31Var) {
                }
            }
            return e31Var;
        }
        if (b != 1) {
            if (b == 2) {
                et2.M(obj);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        if (f == 0.0f) {
            this.k = (byte) 2;
            pg6 pg6Var = wj5Var.e;
            if (pg6Var == null) {
                objA = nm6Var;
            } else {
                Object value = wj5Var.c.getValue();
                pv3 pv3Var = this.n;
                if ((qp2.o(value, pv3Var) && qp2.o(wj5Var.b.getValue(), pv3Var)) || (objA = xu3.a(wj5Var.l, new wb(wj5Var, pv3Var, pg6Var, null, (byte) 2), this)) != e31Var) {
                    objA = nm6Var;
                }
            }
            if (objA == e31Var) {
                return e31Var;
            }
        }
        return nm6Var;
    }
}
