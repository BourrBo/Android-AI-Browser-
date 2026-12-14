package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j45 {
    public static final i45 k;
    public static final h45 l;
    public static final /* synthetic */ j45[] m;

    static {
        i45 i45Var = new i45();
        k = i45Var;
        h45 h45Var = new h45();
        l = h45Var;
        m = new j45[]{i45Var, h45Var};
    }

    public static j45 valueOf(String str) {
        return (j45) Enum.valueOf(j45.class, str);
    }

    public static j45[] values() {
        return (j45[]) m.clone();
    }

    public String a(String str) {
        return q06.a0(q06.a0(str, "<", "&lt;"), ">", "&gt;");
    }
}
