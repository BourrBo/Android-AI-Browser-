package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ys5 {
    public static final ys5 k;
    public static final ys5 l;
    public static final ys5 m;
    public static final /* synthetic */ ys5[] n;

    static {
        ys5 ys5Var = new ys5("CAMERA", 0);
        k = ys5Var;
        ys5 ys5Var2 = new ys5("MICROPHONE", 1);
        l = ys5Var2;
        ys5 ys5Var3 = new ys5("LOCATION", 2);
        m = ys5Var3;
        n = new ys5[]{ys5Var, ys5Var2, ys5Var3};
    }

    public static ys5 valueOf(String str) {
        return (ys5) Enum.valueOf(ys5.class, str);
    }

    public static ys5[] values() {
        return (ys5[]) n.clone();
    }
}
