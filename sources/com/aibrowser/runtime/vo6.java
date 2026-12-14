package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vo6 implements GenericArrayType {
    public final Type k;

    public vo6(Type type) {
        this.k = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && mu7.b(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.k;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return mu7.o(this.k) + "[]";
    }
}
