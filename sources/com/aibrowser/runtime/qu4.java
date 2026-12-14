package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qu4 extends i91 implements e92 {
    public boolean o;
    public final boolean p;
    public final fq3 q;
    public final su4 r;
    public final boolean s;
    public final int t;
    public uf1 u;
    public e92 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(fq3 fq3Var, uf1 uf1Var, su4 su4Var, wn wnVar, cv3 cv3Var, boolean z, boolean z2, boolean z3, int i, qw5 qw5Var) {
        super(su4Var.q(), wnVar, cv3Var, qw5Var);
        if (fq3Var == null) {
            B(0);
            throw null;
        }
        if (uf1Var == null) {
            B(1);
            throw null;
        }
        if (wnVar == null) {
            B(3);
            throw null;
        }
        if (qw5Var == null) {
            B(5);
            throw null;
        }
        this.v = null;
        this.q = fq3Var;
        this.u = uf1Var;
        this.r = su4Var;
        this.o = z;
        this.p = z2;
        this.s = z3;
        this.t = i;
    }

    public static /* synthetic */ void B(int i) {
        String str;
        int i2;
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                i2 = 2;
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[1] = "getKind";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[1] = "substitute";
                break;
            case lo8.a /* 9 */:
                objArr[1] = "getTypeParameters";
                break;
            case lo8.b /* 10 */:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case lo8.c /* 12 */:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
                throw new IllegalStateException(str2);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.ak0
    public final boolean A() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.ak0
    public final Object G(kg1 kg1Var) {
        return null;
    }

    @Override // com.aibrowser.runtime.e92
    public final e92 O() {
        return this.v;
    }

    @Override // com.aibrowser.runtime.ck0
    public final ck0 P(f91 f91Var, fq3 fq3Var, uf1 uf1Var) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // com.aibrowser.runtime.ak0
    public final e73 Q() {
        return this.r.Q();
    }

    @Override // com.aibrowser.runtime.ak0
    public final e73 U() {
        return this.r.U();
    }

    @Override // com.aibrowser.runtime.ak0
    public final List a0() {
        List listA0 = this.r.a0();
        if (listA0 != null) {
            return listA0;
        }
        B(14);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean d0() {
        return false;
    }

    @Override // com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = this.u;
        if (uf1Var != null) {
            return uf1Var;
        }
        B(11);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    public final void e0(Collection collection) {
        if (collection != null) {
            return;
        }
        B(16);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92, com.aibrowser.runtime.q16
    public final e92 g(gk6 gk6Var) {
        if (gk6Var != null) {
            return this;
        }
        B(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        B(9);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    public final int h() {
        int i = this.t;
        if (i != 0) {
            return i;
        }
        B(6);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean h0() {
        return false;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean j() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean l() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.km3
    public final fq3 n() {
        fq3 fq3Var = this.q;
        if (fq3Var != null) {
            return fq3Var;
        }
        B(10);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean p() {
        return false;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean t() {
        return false;
    }

    public final ArrayList t0(boolean z) {
        ArrayList arrayList = new ArrayList(0);
        for (su4 su4Var : this.r.r()) {
            qu4 qu4VarB = z ? su4Var.b() : su4Var.c();
            if (qu4VarB != null) {
                arrayList.add(qu4VarB);
            }
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.q16
    public final /* bridge */ /* synthetic */ h91 g(gk6 gk6Var) {
        g(gk6Var);
        return this;
    }
}
