package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v05 {
    public static final v05 k;
    public static final v05 l;
    public static final v05 m;
    public static final v05 n;
    public static final v05 o;
    public static final v05 p;
    public static final /* synthetic */ v05[] q;

    static {
        v05 v05Var = new v05("ShutDown", 0);
        k = v05Var;
        v05 v05Var2 = new v05("ShuttingDown", 1);
        l = v05Var2;
        v05 v05Var3 = new v05("Inactive", 2);
        m = v05Var3;
        v05 v05Var4 = new v05("InactivePendingWork", 3);
        n = v05Var4;
        v05 v05Var5 = new v05("Idle", 4);
        o = v05Var5;
        v05 v05Var6 = new v05("PendingWork", 5);
        p = v05Var6;
        q = new v05[]{v05Var, v05Var2, v05Var3, v05Var4, v05Var5, v05Var6};
    }

    public static v05 valueOf(String str) {
        return (v05) Enum.valueOf(v05.class, str);
    }

    public static v05[] values() {
        return (v05[]) q.clone();
    }
}
