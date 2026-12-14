package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j22 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public f12 l;
    public byte m;
    public /* synthetic */ f12 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ w82 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j22(byte b, g11 g11Var, w82 w82Var) {
        super(3, g11Var);
        this.k = b;
        this.p = w82Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        w82 w82Var = this.p;
        f12 f12Var = (f12) obj;
        switch (b) {
            case 0:
                j22 j22Var = new j22((byte) 0, (g11) obj3, (o82) w82Var);
                j22Var.n = f12Var;
                j22Var.o = obj2;
                return j22Var.invokeSuspend(nm6Var);
            default:
                j22 j22Var2 = new j22((byte) 1, (g11) obj3, (p82) w82Var);
                j22Var2.n = f12Var;
                j22Var2.o = (Object[]) obj2;
                return j22Var2.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        w82 w82Var = this.p;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                f12 f12Var = this.n;
                Object obj2 = this.o;
                byte b2 = this.m;
                if (b2 == 0) {
                    et2.M(obj);
                    this.n = null;
                    this.o = null;
                    this.l = f12Var;
                    this.m = (byte) 1;
                    obj = ((o82) w82Var).invoke(obj2, this);
                    if (obj != e31Var) {
                    }
                    return e31Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f12Var = this.l;
                et2.M(obj);
                this.n = null;
                this.o = null;
                this.l = null;
                this.m = (byte) 2;
                if (f12Var.d(obj, this) != e31Var) {
                    return nm6Var;
                }
                return e31Var;
            default:
                f12 f12Var2 = this.n;
                Object[] objArr = (Object[]) this.o;
                byte b3 = this.m;
                if (b3 == 0) {
                    et2.M(obj);
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    this.n = null;
                    this.o = null;
                    this.l = f12Var2;
                    this.m = (byte) 1;
                    obj = ((p82) w82Var).f(obj3, obj4, this);
                    if (obj != e31Var) {
                    }
                    return e31Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f12Var2 = this.l;
                et2.M(obj);
                this.n = null;
                this.o = null;
                this.l = null;
                this.m = (byte) 2;
                if (f12Var2.d(obj, this) != e31Var) {
                    return nm6Var;
                }
                return e31Var;
        }
    }
}
