package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kd2 {
    public static final kd2 k;
    public static final kd2 l;
    public static final kd2 m;
    public static final /* synthetic */ kd2[] n;

    static {
        kd2 kd2Var = new kd2("Cursor", 0);
        k = kd2Var;
        kd2 kd2Var2 = new kd2("SelectionStart", 1);
        l = kd2Var2;
        kd2 kd2Var3 = new kd2("SelectionEnd", 2);
        m = kd2Var3;
        n = new kd2[]{kd2Var, kd2Var2, kd2Var3};
    }

    public static kd2 valueOf(String str) {
        return (kd2) Enum.valueOf(kd2.class, str);
    }

    public static kd2[] values() {
        return (kd2[]) n.clone();
    }
}
