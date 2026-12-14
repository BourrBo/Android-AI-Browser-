package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class om8 {
    public static final au2 a(t91 t91Var) {
        t91Var.getClass();
        au2 au2Var = t91Var instanceof au2 ? (au2) t91Var : null;
        if (au2Var != null) {
            return au2Var;
        }
        lw.r(gt2.i(f35.a, t91Var.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
        return null;
    }

    public static final void b(he heVar) {
        heVar.getClass();
        if ((heVar instanceof wz5 ? (wz5) heVar : null) != null) {
            return;
        }
        lw.r(gt2.i(f35.a, heVar.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }
}
