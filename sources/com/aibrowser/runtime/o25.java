package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o25 extends e25 implements xq2, br2 {
    public final TypeVariable a;

    public o25(TypeVariable typeVariable) {
        typeVariable.getClass();
        this.a = typeVariable;
    }

    @Override // com.aibrowser.runtime.xq2
    public final q15 a(c62 c62Var) {
        Annotation[] declaredAnnotations;
        c62Var.getClass();
        TypeVariable typeVariable = this.a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return zm7.a(declaredAnnotations, c62Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o25) {
            return qp2.o(this.a, ((o25) obj).a);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? lq1.k : zm7.b(declaredAnnotations);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return o25.class.getName() + ": " + this.a;
    }
}
