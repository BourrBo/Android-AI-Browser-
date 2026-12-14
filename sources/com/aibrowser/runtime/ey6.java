package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ey6 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ fy6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey6(fy6 fy6Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = fy6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        fy6 fy6Var = this.m;
        switch (b) {
            case 0:
                return new ey6(fy6Var, g11Var, (byte) 0);
            default:
                return new ey6(fy6Var, g11Var, (byte) 1);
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
        return ((ey6) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.k;
        fy6 fy6Var = this.m;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    sd sdVar = fy6Var.k;
                    this.l = true;
                    Object objG = sdVar.G.g(this);
                    if (objG != e31Var) {
                        objG = nm6Var;
                    }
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
                return nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    sd sdVar2 = fy6Var.k;
                    this.l = true;
                    Object objA = sdVar2.H.a(this);
                    if (objA != e31Var) {
                        objA = nm6Var;
                    }
                    if (objA == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
        }
    }
}
