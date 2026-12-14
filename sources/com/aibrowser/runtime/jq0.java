package com.aibrowser.runtime;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jq0 extends ClassValue {
    @Override // java.lang.ClassValue
    public final Object computeValue(Class cls) {
        cls.getClass();
        ju3 ju3Var = new ju3();
        ju3Var.a = new SoftReference(null);
        return ju3Var;
    }
}
