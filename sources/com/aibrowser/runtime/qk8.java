package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qk8 {
    public static final boolean a(ft6 ft6Var, ft6 ft6Var2, ng3 ng3Var) {
        ft6Var.getClass();
        if (ft6Var2 == null) {
            return true;
        }
        if ((ft6Var2 instanceof et6) && (ft6Var instanceof dt6)) {
            return true;
        }
        if ((ft6Var instanceof et6) && (ft6Var2 instanceof dt6)) {
            return false;
        }
        return (ft6Var.c == ft6Var2.c && ft6Var.d == ft6Var2.d && ft6Var2.a(ng3Var) <= ft6Var.a(ng3Var)) ? false : true;
    }
}
