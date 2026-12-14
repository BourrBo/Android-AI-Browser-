package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yt {
    public static final yt k;
    public static final yt l;
    public static final yt m;
    public static final yt n;
    public static final /* synthetic */ yt[] o;

    static {
        yt ytVar = new yt("IDLE", 0);
        k = ytVar;
        yt ytVar2 = new yt("IN_PROGRESS", 1);
        l = ytVar2;
        yt ytVar3 = new yt("ACCEPTED", 2);
        m = ytVar3;
        yt ytVar4 = new yt("FAILED", 3);
        n = ytVar4;
        o = new yt[]{ytVar, ytVar2, ytVar3, ytVar4};
    }

    public static yt valueOf(String str) {
        return (yt) Enum.valueOf(yt.class, str);
    }

    public static yt[] values() {
        return (yt[]) o.clone();
    }
}
