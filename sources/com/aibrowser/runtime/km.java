package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class km {
    public static final km k;
    public static final km l;
    public static final /* synthetic */ km[] m;

    static {
        km kmVar = new km("BoundReached", 0);
        k = kmVar;
        km kmVar2 = new km("Finished", 1);
        l = kmVar2;
        m = new km[]{kmVar, kmVar2};
    }

    public static km valueOf(String str) {
        return (km) Enum.valueOf(km.class, str);
    }

    public static km[] values() {
        return (km[]) m.clone();
    }
}
