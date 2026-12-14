package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g80 {
    public static final g80 k;
    public static final g80 l;
    public static final g80 m;
    public static final /* synthetic */ g80[] n;

    static {
        g80 g80Var = new g80("CHAT", 0);
        k = g80Var;
        g80 g80Var2 = new g80("SUMMARY", 1);
        l = g80Var2;
        g80 g80Var3 = new g80("TRANSLATE", 2);
        m = g80Var3;
        n = new g80[]{g80Var, g80Var2, g80Var3};
    }

    public static g80 valueOf(String str) {
        return (g80) Enum.valueOf(g80.class, str);
    }

    public static g80[] values() {
        return (g80[]) n.clone();
    }
}
