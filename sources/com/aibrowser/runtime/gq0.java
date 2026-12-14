package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gq0 implements gy2, pp0, j33 {
    public static final Map l;
    public final Class k;

    static {
        List listW = qp2.W(z72.class, k82.class, o82.class, p82.class, q82.class, r82.class, s82.class, t82.class, u82.class, v82.class, a82.class, b82.class, c82.class, d82.class, e82.class, f82.class, g82.class, h82.class, i82.class, j82.class, l82.class, m82.class, n82.class);
        ArrayList arrayList = new ArrayList(js0.p0(listW, 10));
        int i = 0;
        for (Object obj : listW) {
            int i2 = i + 1;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            arrayList.add(new gh4((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        l = il3.X(arrayList);
    }

    public gq0(Class cls) {
        cls.getClass();
        this.k = cls;
    }

    public static void f() {
        throw new h31();
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean B() {
        f();
        throw null;
    }

    @Override // com.aibrowser.runtime.gy2
    public final String C() {
        String strR0;
        Class cls = this.k;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strR1 = pj6.r0(cls.getName());
                return strR1 == null ? cls.getSimpleName() : strR1;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strR0 = pj6.r0(componentType.getName())) != null) {
                strConcat = strR0.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return j06.D0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iL0 = j06.l0(simpleName, '$', 0, 6);
            return iL0 == -1 ? simpleName : simpleName.substring(iL0 + 1, simpleName.length());
        }
        return j06.D0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean L(Object obj) {
        Class clsN = this.k;
        clsN.getClass();
        Map map = l;
        map.getClass();
        Integer num = (Integer) map.get(clsN);
        if (num != null) {
            return pj6.j0(num.intValue(), obj);
        }
        if (clsN.isPrimitive()) {
            clsN = hw2.n(f35.a.b(clsN));
        }
        return clsN.isInstance(obj);
    }

    @Override // com.aibrowser.runtime.gy2
    public final Collection N() {
        f();
        throw null;
    }

    @Override // com.aibrowser.runtime.pp0
    public final Class a() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.gy2
    public final List d() {
        f();
        throw null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gq0) && hw2.n(this).equals(hw2.n((gy2) obj));
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        f();
        throw null;
    }

    @Override // com.aibrowser.runtime.gy2
    public final List getTypeParameters() {
        f();
        throw null;
    }

    @Override // com.aibrowser.runtime.gy2
    public final int hashCode() {
        return hw2.n(this).hashCode();
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean o() {
        f();
        throw null;
    }

    @Override // com.aibrowser.runtime.gy2
    public final String q() {
        String strU;
        Class cls = this.k;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strU2 = pj6.U(cls.getName());
            return strU2 == null ? cls.getCanonicalName() : strU2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strU = pj6.U(componentType.getName())) != null) {
            strConcat = strU.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String toString() {
        return this.k.toString() + " (Kotlin reflection is not available)";
    }

    @Override // com.aibrowser.runtime.gy2
    public final Collection v() {
        f();
        throw null;
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return this.k;
    }
}
