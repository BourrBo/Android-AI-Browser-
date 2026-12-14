package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yk5 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i76 b;

    public /* synthetic */ yk5(i76 i76Var, byte b) {
        this.a = b;
        this.b = i76Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(fp4 fp4Var, g11 g11Var) {
        byte b = this.a;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        i76 i76Var = this.b;
        switch (b) {
            case 0:
                Object objA = eq8.a(fp4Var, i76Var, g11Var);
                return objA == e31Var ? objA : nm6Var;
            default:
                Object objA2 = eq8.a(fp4Var, i76Var, g11Var);
                return objA2 == e31Var ? objA2 : nm6Var;
        }
    }
}
