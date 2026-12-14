package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ri0 {
    public static final /* synthetic */ int a = 0;

    static {
        Object a65Var;
        try {
            a65Var = Class.forName("java.lang.ClassValue");
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (!(a65Var instanceof a65)) {
            a65Var = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (a65Var instanceof a65) {
            a65Var = obj;
        }
    }
}
