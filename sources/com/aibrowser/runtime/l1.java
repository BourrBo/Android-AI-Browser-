package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l1 implements n05, vm {
    public final Object k;

    public l1(wn wnVar) {
        if (wnVar != null) {
            this.k = wnVar;
        } else {
            R(0);
            throw null;
        }
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i == 1) {
            objArr[1] = "getType";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 1 && i != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void R(int i) {
        String str = i != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 1 ? 3 : 2];
        if (i != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public abstract double f0(long j, Object obj);

    @Override // com.aibrowser.runtime.vm
    public wn getAnnotations() {
        wn wnVar = (wn) this.k;
        if (wnVar != null) {
            return wnVar;
        }
        R(1);
        throw null;
    }

    @Override // com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public s43 getType() {
        s43 s43Var = (s43) this.k;
        if (s43Var != null) {
            return s43Var;
        }
        B(1);
        throw null;
    }

    public abstract float k0(long j, Object obj);

    public abstract void m0(Object obj, long j, boolean z);

    public abstract void n0(byte b, long j, Object obj);

    public abstract void o0(Object obj, long j, double d);

    public abstract void p0(Object obj, long j, float f);

    public abstract boolean q0(long j, Object obj);

    public l1(Unsafe unsafe) {
        this.k = unsafe;
    }

    public l1(s43 s43Var) {
        if (s43Var != null) {
            this.k = s43Var;
        } else {
            B(0);
            throw null;
        }
    }
}
