package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kn implements jn {
    public final s43 a;
    public final Map b;
    public final qw5 c;

    public kn(zr5 zr5Var, Map map, qw5 qw5Var) {
        if (zr5Var == null) {
            a(0);
            throw null;
        }
        this.a = zr5Var;
        this.b = map;
        this.c = qw5Var;
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 3 && i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.jn
    public final qw5 d() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.jn
    public final c62 e() {
        uq3 uq3VarD = tf1.d(this);
        if (uq3VarD != null) {
            if (xu1.f(uq3VarD)) {
                uq3VarD = null;
            }
            if (uq3VarD != null) {
                return tf1.c(uq3VarD);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.jn
    public final Map f() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.jn
    public final s43 getType() {
        s43 s43Var = this.a;
        if (s43Var != null) {
            return s43Var;
        }
        a(3);
        throw null;
    }

    public final String toString() {
        return mf1.c.o(this, null);
    }
}
