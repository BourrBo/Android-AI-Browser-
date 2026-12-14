package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v61 extends x26 implements p82 {
    public boolean k;
    public /* synthetic */ f12 l;
    public /* synthetic */ Throwable m;

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        v61 v61Var = new v61(3, (g11) obj3);
        v61Var.l = (f12) obj;
        v61Var.m = (Throwable) obj2;
        return v61Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        f12 f12Var = this.l;
        Throwable th = this.m;
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            if (!(th instanceof IOException)) {
                throw th;
            }
            yt3 yt3Var = new yt3(true);
            this.l = null;
            this.m = null;
            this.k = true;
            Object objD = f12Var.d(yt3Var, this);
            e31 e31Var = e31.k;
            if (objD == e31Var) {
                return e31Var;
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }
}
