package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zc6 {
    public static final ThreadLocal a = new ThreadLocal();

    public static dv1 a() {
        ThreadLocal threadLocal = a;
        dv1 dv1Var = (dv1) threadLocal.get();
        if (dv1Var != null) {
            return dv1Var;
        }
        m50 m50Var = new m50(Thread.currentThread());
        threadLocal.set(m50Var);
        return m50Var;
    }
}
