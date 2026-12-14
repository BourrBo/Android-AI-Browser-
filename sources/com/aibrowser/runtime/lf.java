package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lf implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(fp4 fp4Var, g11 g11Var) {
        byte b = this.a;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        Object obj = this.b;
        switch (b) {
            case 0:
                Object objJ = he.j(fp4Var, new kf((mf) obj, null), g11Var);
                return objJ == e31Var ? objJ : nm6Var;
            case 1:
                Object objE1 = ((f36) fp4Var).e1(new k30((byte) 1, null, (k82) obj), g11Var);
                return objE1 == e31Var ? objE1 : nm6Var;
            case 2:
                Object objJ2 = he.j(fp4Var, new vs4((u06) obj, null), g11Var);
                return objJ2 == e31Var ? objJ2 : nm6Var;
            case 3:
                Object objD = nn7.d(fp4Var, new fi5((s66) obj), g11Var);
                return objD == e31Var ? objD : nm6Var;
            default:
                y96 y96Var = (y96) obj;
                Object objI = et2.i(fp4Var, y96Var.A, y96Var.z, g11Var);
                return objI == e31Var ? objI : nm6Var;
        }
    }
}
