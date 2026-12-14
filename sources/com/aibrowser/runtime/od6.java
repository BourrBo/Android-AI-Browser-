package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class od6 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ pd6 m;
    public final /* synthetic */ float n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od6(pd6 pd6Var, float f, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = pd6Var;
        this.n = f;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        float f = this.n;
        pd6 pd6Var = this.m;
        switch (b) {
            case 0:
                return new od6(pd6Var, f, g11Var, (byte) 0);
            default:
                return new od6(pd6Var, f, g11Var, (byte) 1);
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
        return ((od6) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        float f = this.n;
        e31 e31Var = e31.k;
        pd6 pd6Var = this.m;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    al alVar = pd6Var.D;
                    if (alVar == null) {
                        return nm6Var;
                    }
                    Float f2 = new Float(f);
                    nm nmVar = pd6Var.B ? j36.f : pd6Var.A;
                    this.l = true;
                    obj = al.a(alVar, f2, nmVar, this, 12);
                    if (obj == e31Var) {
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
                    al alVar2 = pd6Var.C;
                    if (alVar2 == null) {
                        return nm6Var;
                    }
                    Float f3 = new Float(f);
                    nm nmVar2 = pd6Var.B ? j36.f : pd6Var.A;
                    this.l = true;
                    obj = al.a(alVar2, f3, nmVar2, this, 12);
                    if (obj == e31Var) {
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
