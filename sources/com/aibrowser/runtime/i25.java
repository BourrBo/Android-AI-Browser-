package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i25 extends e25 implements xq2, hr2 {
    @Override // com.aibrowser.runtime.xq2
    public final q15 a(c62 c62Var) {
        c62Var.getClass();
        Member memberB = b();
        memberB.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberB).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return zm7.a(declaredAnnotations, c62Var);
        }
        return null;
    }

    public abstract Member b();

    public final cv3 c() {
        String name = b().getName();
        return name != null ? cv3.e(name) : kx5.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    public final ArrayList d(Type[] typeArr, Annotation[][] annotationArr, boolean z) throws IllegalAccessException, InvocationTargetException {
        n25 u15Var;
        n25 l25Var;
        boolean z2;
        ArrayList arrayList = new ArrayList(typeArr.length);
        ArrayList arrayListK0 = zs8.p.K0(b());
        int size = arrayListK0 != null ? arrayListK0.size() - typeArr.length : 0;
        int length = typeArr.length;
        for (int i = 0; i < length; i++) {
            Type type = typeArr[i];
            type.getClass();
            boolean z3 = type instanceof Class;
            if (z3) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    l25Var = new l25(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z3 && ((Class) type).isArray())) {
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
            String str = null;
            if (arrayListK0 != null) {
                String str2 = (String) is0.G0(i + size, arrayListK0);
                if (str2 == null) {
                    bv1.e(i, size, c(), l25Var, this);
                    return null;
                }
                str = str2;
            }
            if (z) {
                z2 = true;
                if (i != typeArr.length - 1) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            arrayList.add(new p25(l25Var, annotationArr[i], str, z2));
        }
        return arrayList;
    }

    public final p4 e() {
        int modifiers = b().getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return nt6.n;
        }
        if (Modifier.isPrivate(modifiers)) {
            return kt6.n;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? at2.n : zs2.n;
        }
        return ys2.n;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i25) && qp2.o(b(), ((i25) obj).b());
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        Member memberB = b();
        memberB.getClass();
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberB).getDeclaredAnnotations();
        return declaredAnnotations != null ? zm7.b(declaredAnnotations) : lq1.k;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
