package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ja1 {
    public static final fc1 a;

    static {
        String property;
        od2 od2Var;
        fc1 fc1Var;
        int i = w36.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            za1 za1Var = ui1.a;
            od2Var = mk3.a;
            od2 od2Var2 = od2Var.p;
            if (od2Var == null) {
                fc1Var = od2Var;
                fc1Var = ia1.u;
            }
        } else {
            fc1Var = ia1.u;
        }
        fc1Var = od2Var;
        a = fc1Var;
    }
}
