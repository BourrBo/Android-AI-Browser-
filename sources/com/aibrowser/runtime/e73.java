package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e73 extends g91 implements oh4 {
    public final /* synthetic */ byte m = 1;
    public final f91 n;
    public final n05 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e73(f91 f91Var, l1 l1Var, wn wnVar, cv3 cv3Var) {
        super(wnVar, cv3Var);
        if (f91Var == null) {
            B(3);
            throw null;
        }
        if (wnVar == null) {
            B(5);
            throw null;
        }
        if (cv3Var == null) {
            B(6);
            throw null;
        }
        this.n = f91Var;
        this.o = l1Var;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "name";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case lo8.a /* 9 */:
                objArr[0] = "newOwner";
                break;
            case lo8.b /* 10 */:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case lo8.a /* 9 */:
                objArr[2] = "copy";
                break;
            case lo8.b /* 10 */:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void s0(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[1] = "getTypeParameters";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[1] = "getType";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[1] = "getValueParameters";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case lo8.a /* 9 */:
                objArr[1] = "getVisibility";
                break;
            case lo8.b /* 10 */:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.ak0
    public final boolean A() {
        return false;
    }

    @Override // com.aibrowser.runtime.ak0
    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        s0(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final e73 U() {
        return null;
    }

    @Override // com.aibrowser.runtime.h91
    public final qw5 d() {
        return qw5.h;
    }

    @Override // com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = vf1.f;
        if (uf1Var != null) {
            return uf1Var;
        }
        s0(9);
        throw null;
    }

    @Override // com.aibrowser.runtime.l1, com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public final s43 getType() {
        s43 type = t0().getType();
        if (type != null) {
            return type;
        }
        s0(6);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        s0(5);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final s43 k() {
        return getType();
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        byte b = this.m;
        f91 f91Var = this.n;
        switch (b) {
            case 0:
                return (uq3) f91Var;
            default:
                if (f91Var != null) {
                    return f91Var;
                }
                B(8);
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ak0
    public final Collection r() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        s0(8);
        throw null;
    }

    public final n05 t0() {
        byte b = this.m;
        n05 n05Var = this.o;
        switch (b) {
            case 0:
                return (uj2) n05Var;
            default:
                l1 l1Var = (l1) n05Var;
                if (l1Var != null) {
                    return l1Var;
                }
                B(7);
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.g91
    public String toString() {
        switch (this.m) {
            case 0:
                return "class " + ((uq3) this.n).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.q16
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final e73 g(gk6 gk6Var) {
        if (gk6Var == null) {
            s0(3);
            throw null;
        }
        if (!gk6Var.a.e()) {
            s43 s43VarH = q() instanceof uq3 ? gk6Var.h(getType(), yp6.o) : gk6Var.h(getType(), yp6.m);
            if (s43VarH == null) {
                return null;
            }
            if (s43VarH != getType()) {
                return new e73(q(), new fg6(s43VarH), getAnnotations());
            }
        }
        return this;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.K(this, obj);
    }

    @Override // com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final f91 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final ak0 s0() {
        return this;
    }

    public e73(uq3 uq3Var) {
        super(pm8.m, kx5.d);
        this.n = uq3Var;
        this.o = new uj2(uq3Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e73(f91 f91Var, l1 l1Var, wn wnVar) {
        this(f91Var, l1Var, wnVar, kx5.d);
        if (f91Var == null) {
            B(0);
            throw null;
        }
        if (wnVar != null) {
        } else {
            B(2);
            throw null;
        }
    }
}
