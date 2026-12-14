package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q31 {
    public static final q31 k;
    public static final q31 l;
    public static final q31 m;
    public static final /* synthetic */ q31[] n;

    static {
        q31 q31Var = new q31("CROSSED", 0);
        k = q31Var;
        q31 q31Var2 = new q31("NOT_CROSSED", 1);
        l = q31Var2;
        q31 q31Var3 = new q31("COLLAPSED", 2);
        m = q31Var3;
        n = new q31[]{q31Var, q31Var2, q31Var3};
    }

    public static q31 valueOf(String str) {
        return (q31) Enum.valueOf(q31.class, str);
    }

    public static q31[] values() {
        return (q31[]) n.clone();
    }
}
