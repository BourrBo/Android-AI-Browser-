package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tk0 extends yk0 {
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public tk0(Field field, boolean z, boolean z2) {
        Type[] typeArr;
        Class cls = Void.TYPE;
        cls.getClass();
        if (z2) {
            Class<?> declaringClass = field.getDeclaringClass();
            declaringClass.getClass();
            Type genericType = field.getGenericType();
            genericType.getClass();
            typeArr = new Type[]{declaringClass, genericType};
        } else {
            Type genericType2 = field.getGenericType();
            genericType2.getClass();
            typeArr = new Type[]{genericType2};
        }
        super(field, cls, typeArr);
        this.e = z;
        this.f = z2;
    }

    @Override // com.aibrowser.runtime.jk0
    public Object d(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        f(objArr);
        ((Field) this.c).set(this.f ? ix.J0(objArr) : null, ix.T0(objArr));
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.yk0
    public void f(Object[] objArr) {
        objArr.getClass();
        e(objArr.length);
        if (this.e && ix.T0(objArr) == null) {
            lw.n("null is not allowed as a value for this property.");
        }
    }
}
