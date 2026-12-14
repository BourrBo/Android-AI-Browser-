package com.aibrowser.runtime;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a35 implements z72 {
    public static final pc2 m = new pc2(29);
    public final z72 k;
    public volatile SoftReference l;

    public a35(Object obj, z72 z72Var) {
        if (z72Var == null) {
            lw.n("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            throw null;
        }
        this.l = null;
        this.k = z72Var;
        if (obj != null) {
            this.l = new SoftReference(obj);
        }
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        Object obj;
        Object obj2 = m;
        SoftReference softReference = this.l;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objA = this.k.a();
        if (objA != null) {
            obj2 = objA;
        }
        this.l = new SoftReference(obj2);
        return objA;
    }
}
