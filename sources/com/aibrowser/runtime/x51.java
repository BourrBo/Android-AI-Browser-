package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x51 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x51(o61 o61Var, g11 g11Var) {
        super(3, g11Var);
        this.k = (byte) 0;
        this.m = o61Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        int i = 3;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return new x51((o61) this.m, (g11) obj3).invokeSuspend(nm6Var);
            case 1:
                x51 x51Var = new x51(i, (g11) obj3, (byte) 1);
                x51Var.m = (f12) obj;
                return x51Var.invokeSuspend(nm6Var);
            default:
                ((Boolean) obj2).getClass();
                x51 x51Var2 = new x51(i, (g11) obj3, (byte) 2);
                x51Var2.m = (ny1) obj;
                return x51Var2.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws IOException {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        int i = 1;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    o61 o61Var = (o61) this.m;
                    this.l = true;
                    return o61Var.b(this) == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                f12 f12Var = (f12) this.m;
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                kj5 kj5Var = new kj5(i);
                this.m = null;
                this.l = true;
                return f12Var.d(kj5Var, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    ny1 ny1Var = (ny1) this.m;
                    this.l = true;
                    if (!ny1Var.b.get()) {
                        Object objM = b91.M(ny1Var.a, new my1(ny1Var, null), this);
                        return objM == e31Var ? e31Var : objM;
                    }
                    lw.r("This scope has already been closed.");
                } else {
                    if (z3) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x51(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }
}
