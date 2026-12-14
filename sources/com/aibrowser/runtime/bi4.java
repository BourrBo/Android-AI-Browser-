package com.aibrowser.runtime;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bi4 implements ParameterizedType, Type {
    public final Class k;
    public final Type l;
    public final Type[] m;

    public bi4(Class cls, Type type, ArrayList arrayList) {
        this.k = cls;
        this.l = type;
        this.m = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return this.k.equals(parameterizedType.getRawType()) && qp2.o(this.l, parameterizedType.getOwnerType()) && Arrays.equals(this.m, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.m;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.l;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.k;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb = new StringBuilder();
        Class cls = this.k;
        Type type = this.l;
        if (type != null) {
            sb.append(yk6.d(type));
            sb.append("$");
            sb.append(cls.getSimpleName());
        } else {
            sb.append(yk6.d(cls));
        }
        Type[] typeArr = this.m;
        if (typeArr.length != 0) {
            ix.Q0(typeArr, sb, ", ", "<", ">", "...", ai4.r);
        }
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode();
        Type type = this.l;
        return Arrays.hashCode(this.m) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
