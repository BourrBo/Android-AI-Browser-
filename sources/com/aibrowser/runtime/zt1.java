package com.aibrowser.runtime;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zt1 extends up0 {
    public final iq0 q;
    public final yt1 r;
    public final o04 s;
    public final wn t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(ci3 ci3Var, uq3 uq3Var, zr5 zr5Var, cv3 cv3Var, o04 o04Var, wn wnVar, qw5 qw5Var) {
        super(ci3Var, uq3Var, cv3Var, qw5Var);
        if (ci3Var == null) {
            z0(6);
            throw null;
        }
        if (uq3Var == null) {
            z0(7);
            throw null;
        }
        if (zr5Var == null) {
            z0(8);
            throw null;
        }
        if (o04Var == null) {
            z0(10);
            throw null;
        }
        this.t = wnVar;
        this.q = new iq0(this, Collections.EMPTY_LIST, Collections.singleton(zr5Var), ci3Var);
        this.r = new yt1(this, ci3Var);
        this.s = o04Var;
    }

    public static zt1 B0(ci3 ci3Var, uq3 uq3Var, cv3 cv3Var, ai3 ai3Var, wn wnVar, qw5 qw5Var) {
        if (ci3Var == null) {
            z0(0);
            throw null;
        }
        if (uq3Var == null) {
            z0(1);
            throw null;
        }
        if (ai3Var != null) {
            return new zt1(ci3Var, uq3Var, uq3Var.Z(), cv3Var, ai3Var, wnVar, qw5Var);
        }
        z0(3);
        throw null;
    }

    public static /* synthetic */ void z0(int i) {
        String str;
        int i2;
        switch (i) {
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case lo8.a /* 9 */:
                objArr[0] = "name";
                break;
            case 3:
            case lo8.b /* 10 */:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case lo8.c /* 12 */:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                objArr[0] = "storageManager";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "containingClass";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = vf1.e;
        if (uf1Var != null) {
            return uf1Var;
        }
        z0(20);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        wn wnVar = this.t;
        if (wnVar != null) {
            return wnVar;
        }
        z0(21);
        throw null;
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
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        z0(22);
        throw null;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        iq0 iq0Var = this.q;
        if (iq0Var != null) {
            return iq0Var;
        }
        z0(17);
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
    public final um3 s0(x43 x43Var) {
        yt1 yt1Var = this.r;
        if (yt1Var != null) {
            return yt1Var;
        }
        z0(14);
        throw null;
    }

    public final String toString() {
        return "enum entry " + getName();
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
