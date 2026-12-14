package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static final q k;
    public static final q l;
    public static final q m;
    public static final /* synthetic */ q[] n;

    static {
        q qVar = new q("PROPERTY", 0);
        k = qVar;
        q qVar2 = new q("BACKING_FIELD", 1);
        l = qVar2;
        q qVar3 = new q("DELEGATE_FIELD", 2);
        m = qVar3;
        n = new q[]{qVar, qVar2, qVar3};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) n.clone();
    }
}
