package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lz0 {
    public static final lz0 k;
    public static final lz0 l;
    public static final lz0 m;
    public static final lz0 n;
    public static final lz0 o;
    public static final lz0 p;
    public static final /* synthetic */ lz0[] q;

    static {
        lz0 lz0Var = new lz0("IDLE", 0);
        k = lz0Var;
        lz0 lz0Var2 = new lz0("CHECKING", 1);
        l = lz0Var2;
        lz0 lz0Var3 = new lz0("INVALID", 2);
        m = lz0Var3;
        lz0 lz0Var4 = new lz0("INCOMPATIBLE", 3);
        n = lz0Var4;
        lz0 lz0Var5 = new lz0("DUPLICATE", 4);
        o = lz0Var5;
        lz0 lz0Var6 = new lz0("CREDENTIAL_MISSING", 5);
        p = lz0Var6;
        q = new lz0[]{lz0Var, lz0Var2, lz0Var3, lz0Var4, lz0Var5, lz0Var6};
    }

    public static lz0 valueOf(String str) {
        return (lz0) Enum.valueOf(lz0.class, str);
    }

    public static lz0[] values() {
        return (lz0[]) q.clone();
    }
}
