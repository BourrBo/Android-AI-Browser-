package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u15 extends n25 {
    public final Type a;
    public final n25 b;

    /* JADX WARN: Multi-variable type inference failed */
    public u15(Type type) {
        n25 l25Var;
        n25 l25Var2;
        this.a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    componentType.getClass();
                    l25Var = componentType.isPrimitive() ? new l25(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new u15(componentType) : componentType instanceof WildcardType ? new q25((WildcardType) componentType) : new c25(componentType);
                }
            }
            zu3.i("Not an array type (", type.getClass(), "): ", type);
            throw null;
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        genericComponentType.getClass();
        boolean z = genericComponentType instanceof Class;
        if (z) {
            Class cls2 = (Class) genericComponentType;
            l25Var2 = cls2.isPrimitive() ? new l25(cls2) : l25Var2;
            this.b = l25Var2;
        }
        l25Var = ((genericComponentType instanceof GenericArrayType) || (z && ((Class) genericComponentType).isArray())) ? new u15(genericComponentType) : genericComponentType instanceof WildcardType ? new q25((WildcardType) genericComponentType) : new c25(genericComponentType);
        l25Var2 = l25Var;
        this.b = l25Var2;
    }

    @Override // com.aibrowser.runtime.n25
    public final Type b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        return lq1.k;
    }
}
