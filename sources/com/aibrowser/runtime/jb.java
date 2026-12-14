package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jb {
    public static final jb k;
    public static final /* synthetic */ jb[] l;

    /* JADX INFO: Fake field, exist only in values array */
    jb EF0;

    static {
        jb jbVar = new jb("AM", 0);
        jb jbVar2 = new jb("PM", 1);
        k = jbVar2;
        l = new jb[]{jbVar, jbVar2};
    }

    public static jb valueOf(String str) {
        return (jb) Enum.valueOf(jb.class, str);
    }

    public static jb[] values() {
        return (jb[]) l.clone();
    }
}
