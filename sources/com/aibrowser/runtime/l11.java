package com.aibrowser.runtime;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l11 implements z72 {
    public final /* synthetic */ byte k;
    public final int l;
    public final Object m;

    public /* synthetic */ l11(Object obj, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        int i = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                v0 v0Var = (v0) ((z72) obj).a();
                b73 b73VarT = hw2.t(fc3.k, new d2(v0Var, (byte) 8));
                a35 a35Var = v0Var.k;
                Type type = a35Var != null ? (Type) a35Var.a() : null;
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    componentType.getClass();
                    return componentType;
                }
                if (type instanceof GenericArrayType) {
                    if (i != 0) {
                        bv1.y("Array type has been queried for a non-0th argument: ", v0Var);
                        return null;
                    }
                    Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                    genericComponentType.getClass();
                    return genericComponentType;
                }
                if (!(type instanceof ParameterizedType)) {
                    bv1.y("Non-generic type has been queried for arguments: ", v0Var);
                    return null;
                }
                Type type2 = (Type) ((List) b73VarT.getValue()).get(i);
                if (!(type2 instanceof WildcardType)) {
                    return type2;
                }
                WildcardType wildcardType = (WildcardType) type2;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                lowerBounds.getClass();
                Type type3 = (Type) ix.K0(lowerBounds);
                if (type3 == null) {
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    upperBounds.getClass();
                    type3 = (Type) ix.J0(upperBounds);
                }
                Type type4 = type3;
                type4.getClass();
                return type4;
            case 1:
                return (oh4) ((List) obj).get(i);
            default:
                Object obj2 = ((ck0) obj).K().get(i);
                obj2.getClass();
                return (oh4) obj2;
        }
    }
}
