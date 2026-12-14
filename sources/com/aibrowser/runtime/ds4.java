package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ds4 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ o82 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds4(o82 o82Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = o82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        o82 o82Var = this.n;
        switch (b) {
            case 0:
                ds4 ds4Var = new ds4(o82Var, g11Var, (byte) 0);
                ds4Var.m = obj;
                return ds4Var;
            case 1:
                ds4 ds4Var2 = new ds4(o82Var, g11Var, (byte) 1);
                ds4Var2.m = obj;
                return ds4Var2;
            default:
                ds4 ds4Var3 = new ds4(o82Var, g11Var, (byte) 2);
                ds4Var3.m = obj;
                return ds4Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((ds4) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((ds4) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((ds4) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        o82 o82Var = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    yt3 yt3Var = (yt3) this.m;
                    this.l = true;
                    obj = o82Var.invoke(yt3Var, this);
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
                yt3 yt3Var2 = (yt3) obj;
                yt3Var2.getClass();
                ((AtomicBoolean) yt3Var2.b.l).set(true);
                return yt3Var2;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    yt3 yt3Var3 = new yt3(new LinkedHashMap(((yt3) this.m).a()), false);
                    this.m = yt3Var3;
                    this.l = true;
                    return o82Var.invoke(yt3Var3, this) == e31Var ? e31Var : yt3Var3;
                }
                if (!z2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yt3 yt3Var4 = (yt3) this.m;
                et2.M(obj);
                return yt3Var4;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    d31 d31Var = (d31) this.m;
                    this.l = true;
                    if (o82Var.invoke(d31Var, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6.a;
        }
    }
}
