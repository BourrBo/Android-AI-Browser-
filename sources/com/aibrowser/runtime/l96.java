package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l96 implements PointerInputEventHandler {
    public final /* synthetic */ d31 a;
    public final /* synthetic */ ku3 b;
    public final /* synthetic */ gt3 c;
    public final /* synthetic */ ku3 d;

    public l96(d31 d31Var, ku3 ku3Var, gt3 gt3Var, ku3 ku3Var2) {
        this.a = d31Var;
        this.b = ku3Var;
        this.c = gt3Var;
        this.d = ku3Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(fp4 fp4Var, g11 g11Var) {
        k96 k96Var = new k96(this.a, this.b, this.c, null);
        e8 e8Var = new e8(this.d, (byte) 24);
        oj0 oj0Var = f56.a;
        Object objE = qp2.E(new z6(fp4Var, k96Var, e8Var, new ys4(fp4Var), null, (byte) 10), g11Var);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objE != e31Var) {
            objE = nm6Var;
        }
        return objE == e31Var ? objE : nm6Var;
    }
}
