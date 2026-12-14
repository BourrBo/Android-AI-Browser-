package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y20 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra6 b;

    public /* synthetic */ y20(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(fp4 fp4Var, g11 g11Var) {
        byte b = this.a;
        e31 e31Var = e31.k;
        ra6 ra6Var = this.b;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                Object objE = qp2.E(new q6(ra6Var, fp4Var, (g11) null, (byte) 12), g11Var);
                if (objE != e31Var) {
                    objE = nm6Var;
                }
                return objE == e31Var ? objE : nm6Var;
            case 1:
                Object objE2 = qp2.E(new oa5(ra6Var, fp4Var, true, (g11) null), g11Var);
                if (objE2 != e31Var) {
                    objE2 = nm6Var;
                }
                return objE2 == e31Var ? objE2 : nm6Var;
            default:
                Object objE3 = qp2.E(new oa5(ra6Var, fp4Var, false, (g11) null), g11Var);
                if (objE3 != e31Var) {
                    objE3 = nm6Var;
                }
                return objE3 == e31Var ? objE3 : nm6Var;
        }
    }
}
