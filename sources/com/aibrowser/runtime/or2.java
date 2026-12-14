package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class or2 extends s25 {
    public final yy2 m;
    public final Member n;
    public final Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or2(yy2 yy2Var, Member member, Object obj, fy2 fy2Var) {
        super(fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        this.m = yy2Var;
        this.n = member;
        this.o = obj;
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.r25
    public final boolean Q() {
        int modifiers = this.n.getModifiers();
        c62 c62Var = uo6.a;
        return (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers)) ? false : true;
    }

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        int modifiers = this.n.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return k03.k;
        }
        if (Modifier.isPrivate(modifiers)) {
            return k03.n;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        Member memberB = s().b();
        AnnotatedElement annotatedElement = memberB instanceof AnnotatedElement ? (AnnotatedElement) memberB : null;
        if (annotatedElement == null) {
            return lq1.k;
        }
        Annotation[] annotations = annotatedElement.getAnnotations();
        annotations.getClass();
        return uo6.t(ix.d1(annotations));
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public eq3 n() {
        eq3 eq3Var = this.k.b;
        if (eq3Var != null) {
            return eq3Var;
        }
        Member member = this.n;
        if (Modifier.isFinal(member.getModifiers()) || vd8.e(member)) {
            return eq3.FINAL;
        }
        return Modifier.isAbstract(member.getModifiers()) ? eq3.ABSTRACT : eq3.OPEN;
    }
}
