package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t15 extends r15 {
    public final Object[] b;

    public t15(cv3 cv3Var, Object[] objArr) {
        super(cv3Var);
        this.b = objArr;
    }

    public final ArrayList a() {
        Object b25Var;
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            obj.getClass();
            Class<?> cls = obj.getClass();
            List list = p15.a;
            if (Enum.class.isAssignableFrom(cls)) {
                b25Var = new f25(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                b25Var = new s15(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                b25Var = new t15(null, (Object[]) obj);
            } else {
                b25Var = obj instanceof Class ? new b25(null, (Class) obj) : new h25(null, obj);
            }
            arrayList.add(b25Var);
        }
        return arrayList;
    }
}
