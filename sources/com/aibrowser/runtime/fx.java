package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx {
    public static final int a;

    static {
        Object a65Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            a65Var = property != null ? q06.d0(property) : null;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Integer num = (Integer) (a65Var instanceof a65 ? null : a65Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
