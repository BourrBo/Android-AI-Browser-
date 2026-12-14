package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ys3 extends up0 {
    public final cq0 q;
    public fq3 r;
    public uf1 s;
    public iq0 t;
    public ArrayList u;
    public final ArrayList v;
    public final ci3 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys3(oq1 oq1Var, cv3 cv3Var, ci3 ci3Var) {
        super(ci3Var, oq1Var, cv3Var, qw5.h);
        if (ci3Var == null) {
            z0(4);
            throw null;
        }
        this.v = new ArrayList();
        this.w = ci3Var;
        this.q = cq0.l;
    }

    public static /* synthetic */ void z0(int i) {
        String str;
        int i2;
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case 14:
            case 16:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "modality";
                break;
            case lo8.a /* 9 */:
                objArr[0] = "visibility";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[1] = "getAnnotations";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[1] = "getModality";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[1] = "getKind";
                break;
            case lo8.b /* 10 */:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 17:
            case 18:
            case 19:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "setModality";
                break;
            case lo8.a /* 9 */:
                objArr[2] = "setVisibility";
                break;
            case lo8.c /* 12 */:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        z0(13);
        throw null;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = this.s;
        if (uf1Var != null) {
            return uf1Var;
        }
        z0(10);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        cq0 cq0Var = this.q;
        if (cq0Var != null) {
            return cq0Var;
        }
        z0(8);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return pm8.m;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.qq0
    public final List l0() {
        ArrayList arrayList = this.u;
        if (arrayList != null) {
            return arrayList;
        }
        z0(15);
        throw null;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        iq0 iq0Var = this.t;
        if (iq0Var != null) {
            return iq0Var;
        }
        z0(11);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        fq3 fq3Var = this.r;
        if (fq3Var != null) {
            return fq3Var;
        }
        z0(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 o0() {
        return tm3.b;
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return null;
    }

    public final String toString() {
        return g91.r0(this);
    }

    @Override // com.aibrowser.runtime.uq3
    public final lp6 u0() {
        return null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean v0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean w0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean x0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean y0() {
        return false;
    }
}
