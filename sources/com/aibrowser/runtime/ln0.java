package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ln0 extends x26 implements o82 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ on0 n;
    public final /* synthetic */ f12 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln0(on0 on0Var, f12 f12Var, Object obj, g11 g11Var) {
        super(2, g11Var);
        this.n = on0Var;
        this.o = f12Var;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        f12 f12Var = this.o;
        on0 on0Var = this.n;
        switch (b) {
            case 0:
                return new ln0(on0Var, f12Var, this.m, g11Var);
            default:
                ln0 ln0Var = new ln0(on0Var, f12Var, g11Var);
                ln0Var.m = obj;
                return ln0Var;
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
        }
        return ((ln0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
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
                p82 p82Var = this.n.o;
                Object obj2 = this.m;
                this.l = true;
                return p82Var.f(this.o, obj2, this) == e31Var ? e31Var : nm6Var;
            default:
                d31 d31Var = (d31) this.m;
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
                m15 m15Var = new m15();
                on0 on0Var = this.n;
                e12 e12Var = on0Var.n;
                nn0 nn0Var = new nn0(m15Var, d31Var, on0Var, this.o, (byte) 0);
                this.m = null;
                this.l = true;
                return e12Var.f0(nn0Var, this) == e31Var ? e31Var : nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln0(on0 on0Var, f12 f12Var, g11 g11Var) {
        super(2, g11Var);
        this.n = on0Var;
        this.o = f12Var;
    }
}
