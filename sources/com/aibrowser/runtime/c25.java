package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c25 extends n25 {
    public final Type a;
    public final br2 b;

    public c25(Type type) {
        br2 a25Var;
        type.getClass();
        this.a = type;
        if (type instanceof Class) {
            a25Var = new a25((Class) type);
        } else if (type instanceof TypeVariable) {
            a25Var = new o25((TypeVariable) type);
        } else {
            if (!(type instanceof ParameterizedType)) {
                bv1.x("Not a classifier type (", type.getClass(), "): ", type);
                throw null;
            }
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            a25Var = new a25((Class) rawType);
        }
        this.b = a25Var;
    }

    @Override // com.aibrowser.runtime.n25, com.aibrowser.runtime.xq2
    public final q15 a(c62 c62Var) {
        c62Var.getClass();
        return null;
    }

    @Override // com.aibrowser.runtime.n25
    public final Type b() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    public final ArrayList c() {
        xq2 u15Var;
        xq2 l25Var;
        List<Type> listC = p15.c(this.a);
        ArrayList arrayList = new ArrayList(js0.p0(listC, 10));
        for (Type type : listC) {
            type.getClass();
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    l25Var = new l25(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                        u15Var = new u15(type);
                    } else {
                        u15Var = type instanceof WildcardType ? new q25((WildcardType) type) : new c25(type);
                    }
                    l25Var = u15Var;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    u15Var = new u15(type);
                } else {
                    u15Var = new u15(type);
                }
                l25Var = u15Var;
            }
            arrayList.add(l25Var);
        }
        return arrayList;
    }

    public final boolean d() {
        Type type = this.a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            typeParameters.getClass();
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        return lq1.k;
    }
}
