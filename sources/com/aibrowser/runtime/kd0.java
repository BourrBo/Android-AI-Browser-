package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kd0 {
    public static final kd0 k;
    public static final kd0 l;
    public static final kd0 m;
    public static final /* synthetic */ kd0[] n;

    static {
        kd0 kd0Var = new kd0("SUSPEND", 0);
        k = kd0Var;
        kd0 kd0Var2 = new kd0("DROP_OLDEST", 1);
        l = kd0Var2;
        kd0 kd0Var3 = new kd0("DROP_LATEST", 2);
        m = kd0Var3;
        n = new kd0[]{kd0Var, kd0Var2, kd0Var3};
    }

    public static kd0 valueOf(String str) {
        return (kd0) Enum.valueOf(kd0.class, str);
    }

    public static kd0[] values() {
        return (kd0[]) n.clone();
    }
}
