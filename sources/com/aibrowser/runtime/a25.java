package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a25 extends e25 implements xq2, br2, ts2 {
    public final Class a;

    public a25(Class cls) {
        this.a = cls;
    }

    @Override // com.aibrowser.runtime.xq2
    public final q15 a(c62 c62Var) {
        c62Var.getClass();
        Annotation[] declaredAnnotations = this.a.getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return zm7.a(declaredAnnotations, c62Var);
        }
        return null;
    }

    public final List b() {
        Field[] declaredFields = this.a.getDeclaredFields();
        declaredFields.getClass();
        return hn5.Q(new eg6(new fz1(ix.r0(declaredFields), false, x15.r), y15.r));
    }

    public final c62 c() {
        return p15.a(this.a).a();
    }

    public final List d() {
        Method[] declaredMethods = this.a.getDeclaredMethods();
        declaredMethods.getClass();
        return hn5.Q(new eg6(new fz1(ix.r0(declaredMethods), true, new m(this, (byte) 26)), z15.r));
    }

    public final cv3 e() {
        Class cls = this.a;
        return cls.isAnonymousClass() ? cv3.e(j06.F0(cls.getName())) : cv3.e(cls.getSimpleName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a25) {
            return this.a.equals(((a25) obj).a);
        }
        return false;
    }

    public final ArrayList f() {
        o oVar = wl8.a;
        if (oVar == null) {
            try {
                oVar = new o(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), (byte) 14);
            } catch (NoSuchMethodException unused) {
                oVar = new o(null, null, null, null, (byte) 14);
            }
            wl8.a = oVar;
        }
        Method method = (Method) oVar.o;
        Object[] objArr = method != null ? (Object[]) method.invoke(this.a, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new m25(obj));
        }
        return arrayList;
    }

    public final boolean g() throws IllegalAccessException, InvocationTargetException {
        o oVar = wl8.a;
        Boolean bool = null;
        if (oVar == null) {
            try {
                oVar = new o(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), (byte) 14);
            } catch (NoSuchMethodException unused) {
                oVar = new o(null, null, null, null, (byte) 14);
            }
            wl8.a = oVar;
        }
        Method method = (Method) oVar.n;
        if (method != null) {
            Object objInvoke = method.invoke(this.a, null);
            objInvoke.getClass();
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations = this.a.getDeclaredAnnotations();
        return declaredAnnotations != null ? zm7.b(declaredAnnotations) : lq1.k;
    }

    @Override // com.aibrowser.runtime.ts2
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new o25(typeVariable));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a25.class.getName() + ": " + this.a;
    }
}
