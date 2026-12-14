package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tc0 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tc0(Object obj, byte b) {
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
                j15 j15Var = new j15();
                f0 f0Var = new f0(j15Var, (byte) 21);
                f8 f8Var = new f8(j15Var, (m8) obj, (byte) 17);
                sc0 sc0Var = new sc0(j15Var, (byte) 0);
                float f = cm1.a;
                Object objJ = he.j(fp4Var, new yl1(f0Var, sc0Var, f8Var, new t6((byte) 24), (g11) null, (byte) 1), g11Var);
                if (objJ != e31Var) {
                    objJ = nm6Var;
                }
                return objJ == e31Var ? objJ : nm6Var;
            case 1:
                Object objE = f56.e(fp4Var, new i8((z72) obj, (byte) 5), g11Var);
                return objE == e31Var ? objE : nm6Var;
            case 2:
                Object objI = et2.i(fp4Var, (sr3) ((rl5) obj).G.getValue(), null, g11Var);
                return objI == e31Var ? objI : nm6Var;
            case 3:
                xl5 xl5Var = (xl5) obj;
                Object objI2 = et2.i(fp4Var, xl5Var.F, xl5Var.E, g11Var);
                return objI2 == e31Var ? objI2 : nm6Var;
            default:
                Object objE2 = qp2.E(new q6((d86) obj, fp4Var, (g11) null, (byte) 11), g11Var);
                return objE2 == e31Var ? objE2 : nm6Var;
        }
    }
}
