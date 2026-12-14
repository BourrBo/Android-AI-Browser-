package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m21 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(fp4 fp4Var, g11 g11Var) {
        byte b = this.a;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object objE = qp2.E(new l21(fp4Var, (i76) obj2, (y96) obj, null, (byte) 0), g11Var);
                return objE == e31Var ? objE : nm6Var;
            default:
                Object objJ = he.j(fp4Var, new xi3((rl5) obj2, (uk5) obj, null, (byte) 1), g11Var);
                return objJ == e31Var ? objJ : nm6Var;
        }
    }
}
