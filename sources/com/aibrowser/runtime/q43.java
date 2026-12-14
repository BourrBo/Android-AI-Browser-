package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q43 {
    public static final q43 k;
    public static final q43 l;
    public static final q43 m;
    public static final /* synthetic */ q43[] n;

    static {
        q43 q43Var = new q43("RUNTIME", 0);
        k = q43Var;
        q43 q43Var2 = new q43("BINARY", 1);
        l = q43Var2;
        q43 q43Var3 = new q43("SOURCE", 2);
        m = q43Var3;
        n = new q43[]{q43Var, q43Var2, q43Var3};
    }

    public static q43 valueOf(String str) {
        return (q43) Enum.valueOf(q43.class, str);
    }

    public static q43[] values() {
        return (q43[]) n.clone();
    }
}
