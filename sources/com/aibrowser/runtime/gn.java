package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gn {
    public static final gn k;
    public static final gn l;
    public static final /* synthetic */ gn[] m;

    static {
        gn gnVar = new gn("JAVA", 0);
        k = gnVar;
        gn gnVar2 = new gn("KOTLIN", 1);
        l = gnVar2;
        m = new gn[]{gnVar, gnVar2};
    }

    public static gn valueOf(String str) {
        return (gn) Enum.valueOf(gn.class, str);
    }

    public static gn[] values() {
        return (gn[]) m.clone();
    }
}
