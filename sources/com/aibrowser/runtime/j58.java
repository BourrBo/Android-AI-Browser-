package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j58 {
    public static String c(int i) {
        if (i != -1) {
            return i != 0 ? String.valueOf(i) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    public Object a(gy2 gy2Var) {
        return null;
    }

    public j58 b(gy2 gy2Var, Object obj) {
        return obj != null ? new we3(gy2Var, obj, this) : this;
    }
}
