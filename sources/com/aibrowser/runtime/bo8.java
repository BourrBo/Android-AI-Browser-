package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bo8 {
    public static final oy2 a(uq3 uq3Var) {
        Class clsQ = uo6.q(uq3Var);
        oy2 oy2Var = (oy2) (clsQ != null ? f35.a.b(clsQ) : null);
        if (oy2Var != null) {
            return oy2Var;
        }
        bv1.w("Type parameter container is not resolved: ", uq3Var.q());
        return null;
    }
}
