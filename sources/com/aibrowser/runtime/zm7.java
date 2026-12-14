package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zm7 {
    public static final zs8 a = new zs8(23);

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[RETURN] */
    public static final q15 a(Annotation[] annotationArr, c62 c62Var) {
        annotationArr.getClass();
        c62Var.getClass();
        for (Annotation annotation : annotationArr) {
            if (qp2.o(p15.a(hw2.m(hw2.j(annotation))).a(), c62Var)) {
                if (annotation != null) {
                    return new q15(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new q15(annotation);
        }
        return null;
    }

    public static final ArrayList b(Annotation[] annotationArr) {
        annotationArr.getClass();
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new q15(annotation));
        }
        return arrayList;
    }
}
