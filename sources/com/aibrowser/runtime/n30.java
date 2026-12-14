package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n30 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff6 b;

    public /* synthetic */ n30(ff6 ff6Var, byte b) {
        this.a = b;
        this.b = ff6Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(fp4 fp4Var, g11 g11Var) {
        byte b = this.a;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        ff6 ff6Var = this.b;
        switch (b) {
            case 0:
                Object objE = qp2.E(new m30(fp4Var, ff6Var, null, (byte) 0), g11Var);
                return objE == e31Var ? objE : nm6Var;
            default:
                Object objE2 = qp2.E(new m30(fp4Var, ff6Var, null, (byte) 1), g11Var);
                return objE2 == e31Var ? objE2 : nm6Var;
        }
    }
}
