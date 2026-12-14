package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class il1 {
    public static final il1 k;
    public static final il1 l;
    public static final il1 m;
    public static final /* synthetic */ il1[] n;

    static {
        il1 il1Var = new il1("Yes", 0);
        k = il1Var;
        il1 il1Var2 = new il1("No", 1);
        l = il1Var2;
        il1 il1Var3 = new il1("NotInitialized", 2);
        m = il1Var3;
        n = new il1[]{il1Var, il1Var2, il1Var3};
    }

    public static il1 valueOf(String str) {
        return (il1) Enum.valueOf(il1.class, str);
    }

    public static il1[] values() {
        return (il1[]) n.clone();
    }
}
