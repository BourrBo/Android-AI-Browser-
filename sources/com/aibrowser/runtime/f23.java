package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f23 {
    public static final f23 k;
    public static final f23 l;
    public static final f23 m;
    public static final f23 n;
    public static final /* synthetic */ f23[] o;

    static {
        f23 f23Var = new f23("RETURNS_CONSTANT", 0);
        k = f23Var;
        f23 f23Var2 = new f23("CALLS", 1);
        l = f23Var2;
        f23 f23Var3 = new f23("RETURNS_NOT_NULL", 2);
        m = f23Var3;
        f23 f23Var4 = new f23("RETURNS_RESULT_OF", 3);
        n = f23Var4;
        o = new f23[]{f23Var, f23Var2, f23Var3, f23Var4};
    }

    public static f23 valueOf(String str) {
        return (f23) Enum.valueOf(f23.class, str);
    }

    public static f23[] values() {
        return (f23[]) o.clone();
    }
}
