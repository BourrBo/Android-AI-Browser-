package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v23 {
    public static final v23 k;
    public static final v23 l;
    public static final v23 m;
    public static final v23 n;
    public static final /* synthetic */ v23[] o;

    static {
        v23 v23Var = new v23("LANGUAGE_VERSION", 0);
        k = v23Var;
        v23 v23Var2 = new v23("COMPILER_VERSION", 1);
        l = v23Var2;
        v23 v23Var3 = new v23("API_VERSION", 2);
        m = v23Var3;
        v23 v23Var4 = new v23("UNKNOWN", 3);
        n = v23Var4;
        o = new v23[]{v23Var, v23Var2, v23Var3, v23Var4};
    }

    public static v23 valueOf(String str) {
        return (v23) Enum.valueOf(v23.class, str);
    }

    public static v23[] values() {
        return (v23[]) o.clone();
    }
}
