package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ik0 extends hn0 {
    public final o82 n;
    public final o82 o;

    public ik0(o82 o82Var, u21 u21Var, int i, kd0 kd0Var) {
        super(u21Var, i, kd0Var);
        this.n = o82Var;
        this.o = o82Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.hn0
    public final Object b(du4 du4Var, g11 g11Var) {
        hk0 hk0Var;
        if (g11Var instanceof hk0) {
            hk0Var = (hk0) g11Var;
            int i = hk0Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                hk0Var.n = i - Integer.MIN_VALUE;
            } else {
                hk0Var = new hk0(this, (h11) g11Var);
            }
        } else {
            hk0Var = new hk0(this, (h11) g11Var);
        }
        Object obj = hk0Var.l;
        int i2 = hk0Var.n;
        nm6 nm6Var = nm6.a;
        if (i2 == 0) {
            et2.M(obj);
            hk0Var.k = du4Var;
            hk0Var.n = 1;
            Object objInvoke = this.n.invoke(du4Var, hk0Var);
            e31 e31Var = e31.k;
            if (objInvoke != e31Var) {
                objInvoke = nm6Var;
            }
            if (objInvoke == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            du4Var = hk0Var.k;
            et2.M(obj);
        }
        if (((cu4) du4Var).o.z()) {
            return nm6Var;
        }
        lw.r("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // com.aibrowser.runtime.hn0
    public final hn0 c(u21 u21Var, int i, kd0 kd0Var) {
        return new ik0(this.o, u21Var, i, kd0Var);
    }

    @Override // com.aibrowser.runtime.hn0
    public final String toString() {
        return "block[" + this.n + "] -> " + super.toString();
    }
}
