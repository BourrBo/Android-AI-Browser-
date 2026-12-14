package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s extends uq3 {
    public final cv3 k;
    public final ai3 l;
    public final ai3 m;
    public final ai3 n;

    public s(ci3 ci3Var, cv3 cv3Var) {
        byte b = 0;
        if (ci3Var == null) {
            z0(0);
            throw null;
        }
        byte b2 = 1;
        if (cv3Var == null) {
            z0(1);
            throw null;
        }
        this.k = cv3Var;
        this.l = new ai3(ci3Var, new r(this, b));
        this.m = new ai3(ci3Var, new r(this, b2));
        this.n = new ai3(ci3Var, new r(this, (byte) 2));
    }

    public static /* synthetic */ void z0(int i) {
        String str = (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 9 || i == 12 || i == 14 || i == 16 || i == 17 || i == 19 || i == 20) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case lo8.b /* 10 */:
            case xb8.e /* 15 */:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i == 9 || i == 12 || i == 14 || i == 16) {
            objArr[1] = "getMemberScope";
        } else if (i == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i == 19) {
            objArr[1] = "substitute";
        } else if (i != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i) {
            case 2:
            case 3:
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case lo8.a /* 9 */:
            case lo8.c /* 12 */:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 9 && i != 12 && i != 14 && i != 16 && i != 17 && i != 19 && i != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.q16
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public uq3 g(gk6 gk6Var) {
        if (gk6Var != null) {
            return gk6Var.a.e() ? this : new ec3(this, gk6Var);
        }
        z0(18);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.pq0
    public final zr5 Z() {
        zr5 zr5Var = (zr5) this.l.a();
        if (zr5Var != null) {
            return zr5Var;
        }
        z0(20);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public final cv3 getName() {
        cv3 cv3Var = this.k;
        if (cv3Var != null) {
            return cv3Var;
        }
        z0(2);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 k0(ek6 ek6Var) {
        tf1.h(rf1.c(this));
        um3 um3VarM0 = m0(ek6Var, x43.a);
        if (um3VarM0 != null) {
            return um3VarM0;
        }
        z0(16);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final e73 p0() {
        e73 e73Var = (e73) this.n.a();
        if (e73Var != null) {
            return e73Var;
        }
        z0(5);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public um3 q0() {
        um3 um3Var = (um3) this.m.a();
        if (um3Var != null) {
            return um3Var;
        }
        z0(4);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.L(this, obj);
    }

    @Override // com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final f91 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final pq0 s0() {
        return this;
    }
}
