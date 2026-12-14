package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wa2 implements GenericArrayType, Type {
    public final Type k;

    public wa2(Type type) {
        type.getClass();
        this.k = type;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return qp2.o(this.k, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.k;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return yk6.d(this.k) + "[]";
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
