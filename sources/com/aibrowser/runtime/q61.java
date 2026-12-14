package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q61 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ f12 m;
    public /* synthetic */ Throwable n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q61(byte b) {
        super(3, null);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        f12 f12Var = (f12) obj;
        Throwable th = (Throwable) obj2;
        g11 g11Var = (g11) obj3;
        switch (b) {
            case 0:
                q61 q61Var = new q61(3, g11Var, (byte) 0);
                q61Var.m = f12Var;
                q61Var.n = th;
                return q61Var.invokeSuspend(nm6Var);
            case 1:
                q61 q61Var2 = new q61(3, g11Var, (byte) 1);
                q61Var2.m = f12Var;
                q61Var2.n = th;
                return q61Var2.invokeSuspend(nm6Var);
            default:
                q61 q61Var3 = new q61(3, g11Var, (byte) 2);
                q61Var3.m = f12Var;
                q61Var3.n = th;
                return q61Var3.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                f12 f12Var = this.m;
                Throwable th = this.n;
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
                if (!(th instanceof IOException)) {
                    throw th;
                }
                yt3 yt3Var = new yt3(true);
                this.m = null;
                this.n = null;
                this.l = true;
                return f12Var.d(yt3Var, this) == e31Var ? e31Var : nm6Var;
            case 1:
                f12 f12Var2 = this.m;
                Throwable th2 = this.n;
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
                if (!(th2 instanceof IOException)) {
                    throw th2;
                }
                yt3 yt3Var2 = new yt3(true);
                this.m = null;
                this.n = null;
                this.l = true;
                return f12Var2.d(yt3Var2, this) == e31Var ? e31Var : nm6Var;
            default:
                f12 f12Var3 = this.m;
                Throwable th3 = this.n;
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                if (!(th3 instanceof IOException)) {
                    throw th3;
                }
                yt3 yt3Var3 = new yt3(true);
                this.m = null;
                this.n = null;
                this.l = true;
                return f12Var3.d(yt3Var3, this) == e31Var ? e31Var : nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q61(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }
}
