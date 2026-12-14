package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class hs2 extends uu4 implements zq2 {
    public final boolean K;
    public final gh4 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs2(f91 f91Var, wn wnVar, fq3 fq3Var, uf1 uf1Var, boolean z, cv3 cv3Var, qw5 qw5Var, su4 su4Var, int i, boolean z2, gh4 gh4Var) {
        super(f91Var, su4Var, wnVar, fq3Var, uf1Var, z, cv3Var, i, qw5Var, false, false, false, false, false);
        if (f91Var == null) {
            B(0);
            throw null;
        }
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
        if (cv3Var == null) {
            B(4);
            throw null;
        }
        if (qw5Var == null) {
            B(5);
            throw null;
        }
        if (i == 0) {
            B(6);
            throw null;
        }
        this.K = z2;
        this.L = gh4Var;
    }

    public static /* synthetic */ void B(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 21 ? 3 : 2];
        switch (i) {
            case 1:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case lo8.a /* 9 */:
                objArr[0] = "modality";
                break;
            case 3:
            case lo8.b /* 10 */:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case lo8.c /* 12 */:
            case 18:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 16:
                objArr[0] = "kind";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case xb8.e /* 15 */:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static hs2 B0(f91 f91Var, k83 k83Var, uf1 uf1Var, boolean z, cv3 cv3Var, ta5 ta5Var, boolean z2) {
        if (f91Var == null) {
            B(7);
            throw null;
        }
        if (cv3Var != null) {
            return new hs2(f91Var, k83Var, fq3.l, uf1Var, z, cv3Var, ta5Var, null, 1, z2, null);
        }
        B(11);
        throw null;
    }

    @Override // com.aibrowser.runtime.xp6, com.aibrowser.runtime.ak0
    public final boolean A() {
        return false;
    }

    @Override // com.aibrowser.runtime.uu4, com.aibrowser.runtime.ak0
    public final Object G(kg1 kg1Var) {
        gh4 gh4Var = this.L;
        if (gh4Var == null || !((kg1) gh4Var.k).equals(kg1Var)) {
            return null;
        }
        return gh4Var.l;
    }

    @Override // com.aibrowser.runtime.zq2
    public final zq2 v(s43 s43Var, ArrayList arrayList, s43 s43Var2, gh4 gh4Var) {
        s43 s43Var3;
        vu4 vu4Var;
        zu4 zu4Var;
        su4 su4VarS0 = s0() == this ? null : s0();
        hs2 hs2Var = new hs2(q(), getAnnotations(), n(), e(), this.p, getName(), d(), su4VarS0, h(), this.K, gh4Var);
        vu4 vu4Var2 = this.G;
        if (vu4Var2 != null) {
            vu4 vu4Var3 = new vu4(hs2Var, vu4Var2.getAnnotations(), vu4Var2.n(), vu4Var2.e(), vu4Var2.o, vu4Var2.p, vu4Var2.s, h(), su4VarS0 == null ? null : su4VarS0.b(), vu4Var2.d());
            vu4Var3.v = vu4Var2.v;
            s43Var3 = s43Var2;
            vu4Var3.w = s43Var3;
            vu4Var = vu4Var3;
        } else {
            s43Var3 = s43Var2;
            vu4Var = null;
        }
        zu4 zu4Var2 = this.H;
        if (zu4Var2 != null) {
            zu4Var = new zu4(hs2Var, zu4Var2.getAnnotations(), zu4Var2.n(), zu4Var2.e(), zu4Var2.o, zu4Var2.p, zu4Var2.s, h(), su4VarS0 == null ? null : su4VarS0.c(), zu4Var2.d());
            zu4Var.v = zu4Var.v;
            up6 up6Var = (up6) zu4Var2.K().get(0);
            if (up6Var == null) {
                zu4.B(6);
                throw null;
            }
            zu4Var.w = up6Var;
        } else {
            zu4Var = null;
        }
        hs2Var.x0(vu4Var, zu4Var, this.I, this.J);
        z72 z72Var = this.r;
        if (z72Var != null) {
            hs2Var.y0(this.q, z72Var);
        }
        hs2Var.e0(r());
        hs2Var.A0(s43Var3, getTypeParameters(), this.D, s43Var != null ? lf8.h(this, s43Var, pm8.m) : null, lq1.k);
        return hs2Var;
    }

    @Override // com.aibrowser.runtime.uu4
    public final uu4 v0(f91 f91Var, fq3 fq3Var, uf1 uf1Var, su4 su4Var, int i, cv3 cv3Var) {
        if (f91Var == null) {
            B(13);
            throw null;
        }
        if (fq3Var == null) {
            B(14);
            throw null;
        }
        if (uf1Var == null) {
            B(15);
            throw null;
        }
        if (i == 0) {
            B(16);
            throw null;
        }
        if (cv3Var == null) {
            B(17);
            throw null;
        }
        return new hs2(f91Var, getAnnotations(), fq3Var, uf1Var, this.p, cv3Var, qw5.h, su4Var, i, this.K, this.L);
    }

    @Override // com.aibrowser.runtime.uu4, com.aibrowser.runtime.wp6
    public final boolean x() {
        s43 type = getType();
        if (!this.K) {
            return false;
        }
        type.getClass();
        if (((!y23.G(type) && !ln6.a(type)) || lk6.e(type)) && !y23.H(type)) {
            return false;
        }
        yn ynVar = ij6.a;
        c62 c62Var = sv2.q;
        c62Var.getClass();
        return !xc8.u(type, c62Var) || y23.H(type);
    }

    @Override // com.aibrowser.runtime.uu4
    public final void z0(s43 s43Var) {
    }
}
