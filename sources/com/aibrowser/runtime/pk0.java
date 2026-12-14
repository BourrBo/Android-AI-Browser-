package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pk0 extends yk0 {
    public final boolean e;

    public pk0(Method method, boolean z, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        genericReturnType.getClass();
        if (z) {
            fe2 fe2Var = new fe2(2);
            Class<?> declaringClass = method.getDeclaringClass();
            declaringClass.getClass();
            fe2Var.a(declaringClass);
            fe2Var.d(typeArr);
            ArrayList arrayList = fe2Var.a;
            typeArr = (Type[]) arrayList.toArray(new Type[arrayList.size()]);
        }
        super(method, genericReturnType, typeArr);
        this.e = genericReturnType.equals(Void.TYPE);
    }

    @Override // com.aibrowser.runtime.jk0
    public Object d(Object[] objArr) {
        objArr.getClass();
        f(objArr);
        return ((Field) this.c).get(this.e ? ix.J0(objArr) : null);
    }

    public Object h(Object obj, Object[] objArr) {
        objArr.getClass();
        return this.e ? nm6.a : ((Method) this.c).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ pk0(Method method, boolean z, int i) {
        z = (i & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        this(method, z, genericParameterTypes);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public pk0(Field field, boolean z) {
        Type[] typeArr;
        Type genericType = field.getGenericType();
        genericType.getClass();
        if (z) {
            Class<?> declaringClass = field.getDeclaringClass();
            declaringClass.getClass();
            typeArr = new Type[]{declaringClass};
        } else {
            typeArr = new Type[0];
        }
        super(field, genericType, typeArr);
        this.e = z;
    }
}
