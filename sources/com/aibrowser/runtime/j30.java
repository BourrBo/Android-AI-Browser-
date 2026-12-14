package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j30 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ ff6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j30(ff6 ff6Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = ff6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        ff6 ff6Var = this.m;
        switch (b) {
            case 0:
                return new j30(ff6Var, g11Var, (byte) 0);
            case 1:
                j30 j30Var = new j30(ff6Var, g11Var, (byte) 1);
                j30Var.l = ((Boolean) obj).booleanValue();
                return j30Var;
            default:
                return new j30(ff6Var, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((j30) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((j30) create(bool, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            default:
                return ((j30) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ff6 ff6Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    if (ff6Var.c(qu3.k, this) == e31Var) {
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
            case 1:
                et2.M(obj);
                if (!this.l) {
                    ff6Var.a();
                }
                return nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    if (ff6Var.c(qu3.l, this) == e31Var) {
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
