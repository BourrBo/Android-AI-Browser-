package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cl0 implements l32 {
    public static final cl0 a = new cl0();
    public static Boolean b;

    public static boolean f() {
        return b != null;
    }

    public static void g() {
        b = null;
    }

    @Override // com.aibrowser.runtime.l32
    public final boolean b() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        rl2.c("canFocus is read before it is written");
        bv1.t();
        return false;
    }

    @Override // com.aibrowser.runtime.l32
    public final void d(boolean z) {
        b = Boolean.valueOf(z);
    }
}
