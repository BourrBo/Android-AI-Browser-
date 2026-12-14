package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vu4 extends qu4 {
    public s43 w;
    public final vu4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu4(su4 su4Var, wn wnVar, fq3 fq3Var, uf1 uf1Var, boolean z, boolean z2, boolean z3, int i, vu4 vu4Var, qw5 qw5Var) {
        super(fq3Var, uf1Var, su4Var, wnVar, cv3.g("<get-" + su4Var.getName() + ">"), z, z2, z3, i, qw5Var);
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (fq3Var == null) {
            B(2);
            throw null;
        }
        if (uf1Var == null) {
            B(3);
            throw null;
        }
        if (i == 0) {
            B(4);
            throw null;
        }
        if (qw5Var == null) {
            B(5);
            throw null;
        }
        this.x = vu4Var != null ? vu4Var : this;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 6 || i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 6 || i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i == 7) {
            objArr[1] = "getValueParameters";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 6 && i != 7 && i != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 6 && i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.ak0
    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        B(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final s43 k() {
        return this.w;
    }

    @Override // com.aibrowser.runtime.ck0, com.aibrowser.runtime.ak0
    public final Collection r() {
        return t0(true);
    }

    @Override // com.aibrowser.runtime.i91
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final vu4 s0() {
        vu4 vu4Var = this.x;
        if (vu4Var != null) {
            return vu4Var;
        }
        B(8);
        throw null;
    }

    public final void v0(s43 s43Var) {
        if (s43Var == null) {
            s43Var = this.r.getType();
        }
        this.w = s43Var;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.J(this, obj);
    }
}
