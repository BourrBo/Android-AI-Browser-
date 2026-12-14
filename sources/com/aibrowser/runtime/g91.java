package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g91 extends l1 implements f91 {
    public final cv3 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(wn wnVar, cv3 cv3Var) {
        super(wnVar);
        if (wnVar == null) {
            B(0);
            throw null;
        }
        if (cv3Var == null) {
            B(1);
            throw null;
        }
        this.l = cv3Var;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                objArr[2] = "toString";
            } else if (i != 5 && i != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static String r0(f91 f91Var) {
        try {
            return mf1.e.n(f91Var) + "[" + f91Var.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(f91Var)) + "]";
        } catch (Throwable unused) {
            return f91Var.getClass().getSimpleName() + " " + f91Var.getName();
        }
    }

    @Override // com.aibrowser.runtime.f91
    public final cv3 getName() {
        cv3 cv3Var = this.l;
        if (cv3Var != null) {
            return cv3Var;
        }
        B(2);
        throw null;
    }

    public String toString() {
        return r0(this);
    }

    /* JADX INFO: renamed from: a */
    public f91 s0() {
        return this;
    }
}
