package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class up0 extends s {
    public final f91 o;
    public final qw5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up0(ci3 ci3Var, f91 f91Var, cv3 cv3Var, qw5 qw5Var) {
        super(ci3Var, cv3Var);
        if (ci3Var == null) {
            z0(0);
            throw null;
        }
        if (f91Var == null) {
            z0(1);
            throw null;
        }
        if (cv3Var == null) {
            z0(2);
            throw null;
        }
        this.o = f91Var;
        this.p = qw5Var;
    }

    public static /* synthetic */ void z0(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.h91
    public final qw5 d() {
        qw5 qw5Var = this.p;
        if (qw5Var != null) {
            return qw5Var;
        }
        z0(5);
        throw null;
    }

    public boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        f91 f91Var = this.o;
        if (f91Var != null) {
            return f91Var;
        }
        z0(4);
        throw null;
    }
}
