package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i91 extends g91 implements h91 {
    public final f91 m;
    public final qw5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(f91 f91Var, wn wnVar, cv3 cv3Var, qw5 qw5Var) {
        super(wnVar, cv3Var);
        if (f91Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (cv3Var == null) {
            B(2);
            throw null;
        }
        if (qw5Var == null) {
            B(3);
            throw null;
        }
        this.m = f91Var;
        this.n = qw5Var;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.h91
    public qw5 d() {
        qw5 qw5Var = this.n;
        if (qw5Var != null) {
            return qw5Var;
        }
        B(6);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public f91 q() {
        f91 f91Var = this.m;
        if (f91Var != null) {
            return f91Var;
        }
        B(5);
        throw null;
    }

    @Override // com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    public h91 s0() {
        return this;
    }
}
