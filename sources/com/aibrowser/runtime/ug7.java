package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum ug7 {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(vf7.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);

    public final Class k;

    static {
        uf7 uf7Var = vf7.l;
    }

    ug7(Class cls) {
        this.k = cls;
    }
}
