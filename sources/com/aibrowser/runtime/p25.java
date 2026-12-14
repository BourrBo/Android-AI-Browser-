package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p25 extends e25 implements xq2 {
    public final n25 a;
    public final Annotation[] b;
    public final String c;
    public final boolean d;

    public p25(n25 n25Var, Annotation[] annotationArr, String str, boolean z) {
        annotationArr.getClass();
        this.a = n25Var;
        this.b = annotationArr;
        this.c = str;
        this.d = z;
    }

    @Override // com.aibrowser.runtime.xq2
    public final q15 a(c62 c62Var) {
        c62Var.getClass();
        return zm7.a(this.b, c62Var);
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        return zm7.b(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(p25.class.getName());
        sb.append(": ");
        sb.append(this.d ? "vararg " : "");
        String str = this.c;
        sb.append(str != null ? cv3.d(str) : null);
        sb.append(": ");
        sb.append(this.a);
        return sb.toString();
    }
}
