package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l16 implements f12 {
    public final f12 k;
    public final b0 l;

    public l16(f12 f12Var, b0 b0Var) {
        this.k = f12Var;
        this.l = b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(h11 h11Var) throws Throwable {
        k16 k16Var;
        Throwable th;
        bb5 bb5Var;
        if (h11Var instanceof k16) {
            k16Var = (k16) h11Var;
            int i = k16Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                k16Var.n = i - Integer.MIN_VALUE;
            } else {
                k16Var = new k16(this, h11Var);
            }
        } else {
            k16Var = new k16(this, h11Var);
        }
        Object obj = k16Var.l;
        int i2 = k16Var.n;
        nm6 nm6Var = nm6.a;
        f12 f12Var = this.k;
        e31 e31Var = e31.k;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bb5Var = k16Var.k;
            try {
                et2.M(obj);
                bb5Var.releaseIntercepted();
                if (f12Var instanceof l16) {
                    k16Var.k = null;
                    k16Var.n = 2;
                    if (((l16) f12Var).a(k16Var) == e31Var) {
                    }
                }
                return nm6Var;
            } catch (Throwable th2) {
                th = th2;
                bb5Var.releaseIntercepted();
                throw th;
            }
        }
        et2.M(obj);
        bb5 bb5Var2 = new bb5(f12Var, k16Var.getContext());
        try {
            b0 b0Var = this.l;
            k16Var.k = bb5Var2;
            k16Var.n = 1;
            if (b0Var.invoke(bb5Var2, k16Var) != e31Var) {
                bb5Var = bb5Var2;
                bb5Var.releaseIntercepted();
                if (f12Var instanceof l16) {
                    k16Var.k = null;
                    k16Var.n = 2;
                    if (((l16) f12Var).a(k16Var) == e31Var) {
                    }
                }
                return nm6Var;
            }
        } catch (Throwable th3) {
            th = th3;
            bb5Var = bb5Var2;
            bb5Var.releaseIntercepted();
            throw th;
        }
        return e31Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        return this.k.d(obj, g11Var);
    }
}
