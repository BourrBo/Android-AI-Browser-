package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class po5 {
    public static final po5 k;
    public static final po5 l;
    public static final po5 m;
    public static final po5 n;
    public static final po5 o;
    public static final /* synthetic */ po5[] p;

    static {
        po5 po5Var = new po5("BROWSING_DATA_CLEARED", 0);
        k = po5Var;
        po5 po5Var2 = new po5("PRIVACY_FILTERS_UPDATED", 1);
        l = po5Var2;
        po5 po5Var3 = new po5("BACKUP_EXPORTED", 2);
        m = po5Var3;
        po5 po5Var4 = new po5("BACKUP_RESTORED", 3);
        n = po5Var4;
        po5 po5Var5 = new po5("OPERATION_FAILED", 4);
        o = po5Var5;
        p = new po5[]{po5Var, po5Var2, po5Var3, po5Var4, po5Var5};
    }

    public static po5 valueOf(String str) {
        return (po5) Enum.valueOf(po5.class, str);
    }

    public static po5[] values() {
        return (po5[]) p.clone();
    }
}
