package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m12 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ e12 n;
    public final /* synthetic */ p82 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m12(e12 e12Var, p82 p82Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = e12Var;
        this.o = p82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        p82 p82Var = this.o;
        e12 e12Var = this.n;
        switch (b) {
            case 0:
                m12 m12Var = new m12(e12Var, p82Var, g11Var, (byte) 0);
                m12Var.m = obj;
                return m12Var;
            default:
                m12 m12Var2 = new m12(e12Var, p82Var, g11Var, (byte) 1);
                m12Var2.m = obj;
                return m12Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((m12) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((m12) create((yr5) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        p82 p82Var = this.o;
        e12 e12Var = this.n;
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
                f12 f12Var = (f12) this.m;
                m15 m15Var = new m15();
                m15Var.k = tm7.a;
                rb rbVar = new rb(m15Var, p82Var, f12Var, (byte) 1);
                this.l = true;
                return e12Var.f0(rbVar, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    y yVar = new y(p82Var, new lg((yr5) this.m), null, (byte) 16);
                    this.l = true;
                    return ds3.G(e12Var, yVar, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
