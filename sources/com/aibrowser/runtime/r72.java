package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r72 {
    public static final r72 k;
    public static final r72 l;
    public static final r72 m;
    public static final r72 n;
    public static final r72 o;
    public static final /* synthetic */ r72[] p;

    static {
        r72 r72Var = new r72("ON_CONFIGURE", 0);
        k = r72Var;
        r72 r72Var2 = new r72("ON_CREATE", 1);
        l = r72Var2;
        r72 r72Var3 = new r72("ON_UPGRADE", 2);
        m = r72Var3;
        r72 r72Var4 = new r72("ON_DOWNGRADE", 3);
        n = r72Var4;
        r72 r72Var5 = new r72("ON_OPEN", 4);
        o = r72Var5;
        p = new r72[]{r72Var, r72Var2, r72Var3, r72Var4, r72Var5};
    }

    public static r72 valueOf(String str) {
        return (r72) Enum.valueOf(r72.class, str);
    }

    public static r72[] values() {
        return (r72[]) p.clone();
    }
}
