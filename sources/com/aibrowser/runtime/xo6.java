package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xo6 implements WildcardType {
    public final Type k;
    public final Type l;

    public xo6(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            zu3.m();
            throw null;
        }
        if (typeArr.length != 1) {
            zu3.m();
            throw null;
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            mu7.a(typeArr[0]);
            this.l = null;
            this.k = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        mu7.a(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            zu3.m();
            throw null;
        }
        this.l = typeArr2[0];
        this.k = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && mu7.b(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.l;
        return type != null ? new Type[]{type} : mu7.a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.k};
    }

    public final int hashCode() {
        Type type = this.l;
        return (this.k.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.l;
        if (type != null) {
            return "? super " + mu7.o(type);
        }
        Type type2 = this.k;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + mu7.o(type2);
    }
}
