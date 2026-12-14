package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fd1 {
    public static final fd1 k;
    public static final fd1 l;
    public static final fd1 m;
    public static final /* synthetic */ fd1[] n;

    static {
        fd1 fd1Var = new fd1("WARNING", 0);
        k = fd1Var;
        fd1 fd1Var2 = new fd1("ERROR", 1);
        l = fd1Var2;
        fd1 fd1Var3 = new fd1("HIDDEN", 2);
        m = fd1Var3;
        n = new fd1[]{fd1Var, fd1Var2, fd1Var3};
    }

    public static fd1 valueOf(String str) {
        return (fd1) Enum.valueOf(fd1.class, str);
    }

    public static fd1[] values() {
        return (fd1[]) n.clone();
    }
}
