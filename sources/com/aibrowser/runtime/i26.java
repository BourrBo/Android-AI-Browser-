package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i26 {
    public static final i26 k;
    public static final i26 l;
    public static final i26 m;
    public static final i26 n;
    public static final i26 o;
    public static final /* synthetic */ i26[] p;

    static {
        i26 i26Var = new i26("END", 0);
        k = i26Var;
        i26 i26Var2 = new i26("ROLLBACK", 1);
        l = i26Var2;
        i26 i26Var3 = new i26("BEGIN_EXCLUSIVE", 2);
        m = i26Var3;
        i26 i26Var4 = new i26("BEGIN_IMMEDIATE", 3);
        n = i26Var4;
        i26 i26Var5 = new i26("BEGIN_DEFERRED", 4);
        o = i26Var5;
        p = new i26[]{i26Var, i26Var2, i26Var3, i26Var4, i26Var5};
    }

    public static i26 valueOf(String str) {
        return (i26) Enum.valueOf(i26.class, str);
    }

    public static i26[] values() {
        return (i26[]) p.clone();
    }
}
