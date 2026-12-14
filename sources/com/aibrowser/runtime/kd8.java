package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kd8 {
    public static final ty0 a(eh0 eh0Var, String str, int i) {
        str.getClass();
        return new ty0(eh0Var, str, i);
    }

    public static final ty0 b(eh0 eh0Var) {
        return new ty0(eh0Var);
    }

    public static int c(Object obj) {
        return (int) (((long) Integer.rotateLeft((int) (((long) (obj == null ? 0 : obj.hashCode())) * (-862048943)), 15)) * 461845907);
    }
}
