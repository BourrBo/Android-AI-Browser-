package com.aibrowser.runtime;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lh implements d31 {
    public final View k;
    public final hb6 l;
    public final d31 m;
    public final AtomicReference n = new AtomicReference(null);

    public lh(View view, hb6 hb6Var, d31 d31Var) {
        this.k = view;
        this.l = hb6Var;
        this.m = d31Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(jo4 jo4Var, h11 h11Var) {
        kh khVar;
        if (h11Var instanceof kh) {
            khVar = (kh) h11Var;
            int i = khVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                khVar.m = i - Integer.MIN_VALUE;
            } else {
                khVar = new kh(this, h11Var);
            }
        } else {
            khVar = new kh(this, h11Var);
        }
        Object obj = khVar.k;
        int i2 = khVar.m;
        if (i2 == 0) {
            et2.M(obj);
            v vVar = new v(jo4Var, this, (byte) 6);
            g11 g11Var = null;
            w wVar = new w((byte) 8, g11Var, (Object) this);
            khVar.m = 1;
            if (qp2.E(new im1((Object) vVar, (Object) this.n, (Object) wVar, g11Var, (byte) 6), khVar) == e31.k) {
                return;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            et2.M(obj);
        }
        lw.m();
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        return this.m.w();
    }
}
