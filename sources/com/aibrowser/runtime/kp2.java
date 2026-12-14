package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kp2 {
    public static final kp2 k;
    public static final kp2 l;
    public static final /* synthetic */ kp2[] m;

    static {
        kp2 kp2Var = new kp2("Min", 0);
        k = kp2Var;
        kp2 kp2Var2 = new kp2("Max", 1);
        l = kp2Var2;
        m = new kp2[]{kp2Var, kp2Var2};
    }

    public static kp2 valueOf(String str) {
        return (kp2) Enum.valueOf(kp2.class, str);
    }

    public static kp2[] values() {
        return (kp2[]) m.clone();
    }
}
