package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class wp0 extends up0 {
    public final fq3 q;
    public final cq0 r;
    public final iq0 s;
    public um3 t;
    public Set u;
    public qp0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp0(f91 f91Var, cv3 cv3Var, fq3 fq3Var, cq0 cq0Var, Collection collection, ci3 ci3Var) {
        super(ci3Var, f91Var, cv3Var, qw5.h);
        if (f91Var == null) {
            z0(0);
            throw null;
        }
        if (cv3Var == null) {
            z0(1);
            throw null;
        }
        if (ci3Var == null) {
            z0(6);
            throw null;
        }
        this.q = fq3Var;
        this.r = cq0Var;
        this.s = new iq0(this, Collections.EMPTY_LIST, collection, ci3Var);
    }

    public static /* synthetic */ void z0(int i) {
        String str;
        int i2;
        switch (i) {
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case lo8.c /* 12 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                i2 = 2;
                break;
            case lo8.c /* 12 */:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "storageManager";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "constructors";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case lo8.a /* 9 */:
                objArr[1] = "getAnnotations";
                break;
            case lo8.b /* 10 */:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case lo8.c /* 12 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "initialize";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case lo8.c /* 12 */:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case lo8.c /* 12 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        Set set = this.u;
        if (set != null) {
            return set;
        }
        z0(11);
        throw null;
    }

    public final void B0(um3 um3Var, Set set, qp0 qp0Var) {
        this.t = um3Var;
        this.u = set;
        this.v = qp0Var;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        cq0 cq0Var = this.r;
        if (cq0Var != null) {
            return cq0Var;
        }
        z0(15);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return pm8.m;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        iq0 iq0Var = this.s;
        if (iq0Var != null) {
            return iq0Var;
        }
        z0(10);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        fq3 fq3Var = this.q;
        if (fq3Var != null) {
            return fq3Var;
        }
        z0(16);
        throw null;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 s0(x43 x43Var) {
        um3 um3Var = this.t;
        if (um3Var != null) {
            return um3Var;
        }
        z0(13);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return this.v;
    }

    public String toString() {
        return "class " + getName();
    }
}
