package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hu6 {
    public static final hu6 k;
    public static final hu6 l;
    public static final /* synthetic */ hu6[] m;

    static {
        hu6 hu6Var = new hu6("INSTALLED", 0);
        k = hu6Var;
        hu6 hu6Var2 = new hu6("INSTALL_FAILED", 1);
        l = hu6Var2;
        m = new hu6[]{hu6Var, hu6Var2};
    }

    public static hu6 valueOf(String str) {
        return (hu6) Enum.valueOf(hu6.class, str);
    }

    public static hu6[] values() {
        return (hu6[]) m.clone();
    }
}
