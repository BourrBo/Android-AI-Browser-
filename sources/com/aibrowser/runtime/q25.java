package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q25 extends n25 {
    public final WildcardType a;

    public q25(WildcardType wildcardType) {
        this.a = wildcardType;
    }

    @Override // com.aibrowser.runtime.n25
    public final Type b() {
        return this.a;
    }

    public final n25 c() {
        WildcardType wildcardType = this.a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            b35.g("Wildcard types with many bounds are not yet supported: ", wildcardType);
            return null;
        }
        if (lowerBounds.length == 1) {
            Object objX0 = ix.X0(lowerBounds);
            objX0.getClass();
            Type type = (Type) objX0;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new l25(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                return new u15(type);
            }
            return type instanceof WildcardType ? new q25((WildcardType) type) : new c25(type);
        }
        if (upperBounds.length == 1) {
            Type type2 = (Type) ix.X0(upperBounds);
            if (!qp2.o(type2, Object.class)) {
                type2.getClass();
                boolean z2 = type2 instanceof Class;
                if (z2) {
                    Class cls2 = (Class) type2;
                    if (cls2.isPrimitive()) {
                        return new l25(cls2);
                    }
                }
                if ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) {
                    return new u15(type2);
                }
                return type2 instanceof WildcardType ? new q25((WildcardType) type2) : new c25(type2);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        return lq1.k;
    }
}
