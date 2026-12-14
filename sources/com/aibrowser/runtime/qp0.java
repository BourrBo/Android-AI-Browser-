package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class qp0 extends g92 implements xz0 {
    public final boolean N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp0(uq3 uq3Var, xz0 xz0Var, wn wnVar, boolean z, int i, qw5 qw5Var) {
        super(i, wnVar, uq3Var, xz0Var, kx5.e, qw5Var);
        if (uq3Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (i == 0) {
            B(2);
            throw null;
        }
        if (qw5Var == null) {
            B(3);
            throw null;
        }
        this.N = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void B(int i) {
        String str;
        int i2;
        if (i != 21 && i != 27) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 21 && i != 27) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                case 17:
                case 18:
                case 19:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case lo8.b /* 10 */:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "typeParameterDescriptors";
                break;
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 27) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "create";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[2] = "createSynthesized";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 21 && i != 27) {
            switch (i) {
                case xb8.e /* 15 */:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.g92
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public qp0 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        if (f91Var == null) {
            B(23);
            throw null;
        }
        if (i == 0) {
            B(24);
            throw null;
        }
        if (wnVar == null) {
            B(25);
            throw null;
        }
        if (i == 1 || i == 4) {
            return new qp0((uq3) f91Var, this, wnVar, this.N, 1, qw5Var);
        }
        StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
        sb.append(this);
        sb.append("\nnewOwner: ");
        sb.append(f91Var);
        String strY = l8.y(i);
        sb.append("\nkind: ");
        sb.append(strY);
        throw new IllegalStateException(sb.toString());
    }

    public final uq3 D0() {
        uq3 uq3VarQ = q();
        if (uq3VarQ != null) {
            return uq3VarQ;
        }
        B(18);
        throw null;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final uq3 q() {
        uq3 uq3Var = (uq3) super.q();
        if (uq3Var != null) {
            return uq3Var;
        }
        B(17);
        throw null;
    }

    @Override // com.aibrowser.runtime.i91
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final qp0 s0() {
        qp0 qp0Var = (qp0) super.s0();
        if (qp0Var != null) {
            return qp0Var;
        }
        B(19);
        throw null;
    }

    public final void G0(List list, uf1 uf1Var) {
        if (list == null) {
            B(13);
            throw null;
        }
        if (uf1Var != null) {
            H0(list, uf1Var, q().l0());
        } else {
            B(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void H0(List list, uf1 uf1Var, List list2) {
        e73 e73VarP0;
        List listR;
        if (list == null) {
            B(10);
            throw null;
        }
        if (uf1Var == null) {
            B(11);
            throw null;
        }
        if (list2 == null) {
            B(12);
            throw null;
        }
        uq3 uq3VarQ = q();
        if (uq3VarQ.o()) {
            f91 f91VarQ = uq3VarQ.q();
            if (f91VarQ instanceof uq3) {
                e73VarP0 = ((uq3) f91VarQ).p0();
            } else {
                e73VarP0 = null;
            }
        } else {
            e73VarP0 = null;
        }
        uq3 uq3VarQ2 = q();
        if (uq3VarQ2.R().isEmpty()) {
            listR = Collections.EMPTY_LIST;
            if (listR == null) {
                B(16);
                throw null;
            }
        } else {
            listR = uq3VarQ2.R();
            if (listR == null) {
                B(15);
                throw null;
            }
        }
        x0(null, e73VarP0, listR, list2, list, null, fq3.l, uf1Var);
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.q16
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final qp0 g(gk6 gk6Var) {
        if (gk6Var != null) {
            return (qp0) super.g(gk6Var);
        }
        B(20);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    public final ck0 P(f91 f91Var, fq3 fq3Var, uf1 uf1Var) {
        return (qp0) t0(f91Var, fq3Var, uf1Var);
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.ck0
    public final void e0(Collection collection) {
        if (collection != null) {
            return;
        }
        B(22);
        throw null;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.ck0, com.aibrowser.runtime.ak0
    public final Collection r() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        B(21);
        throw null;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.d(this, obj);
    }
}
