package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class uu4 extends xp6 implements su4 {
    public final boolean A;
    public final boolean B;
    public List C;
    public e73 D;
    public e73 E;
    public ArrayList F;
    public vu4 G;
    public zu4 H;
    public by1 I;
    public by1 J;
    public final boolean p;
    public zh3 q;
    public z72 r;
    public final fq3 s;
    public uf1 t;
    public Collection u;
    public final su4 v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu4(f91 f91Var, su4 su4Var, wn wnVar, fq3 fq3Var, uf1 uf1Var, boolean z, cv3 cv3Var, int i, qw5 qw5Var, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(f91Var, wnVar, cv3Var, null, qw5Var);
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
        if (i == 0) {
            B(5);
            throw null;
        }
        if (qw5Var == null) {
            B(6);
            throw null;
        }
        this.p = z;
        this.u = null;
        this.C = Collections.EMPTY_LIST;
        this.s = fq3Var;
        this.t = uf1Var;
        this.v = su4Var == null ? this : su4Var;
        this.w = i;
        this.x = z2;
        this.y = z3;
        this.z = z4;
        this.A = z5;
        this.B = z6;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public static /* synthetic */ void B(int i) {
        String str;
        int i2;
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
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
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case lo8.a /* 9 */:
                objArr[0] = "modality";
                break;
            case 3:
            case lo8.b /* 10 */:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case lo8.c /* 12 */:
            case 35:
                objArr[0] = "kind";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case xb8.e /* 15 */:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i == 38) {
            objArr[1] = "getOriginal";
        } else if (i == 39) {
            objArr[1] = "getKind";
        } else if (i == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 42) {
            switch (i) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case xb8.e /* 15 */:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 28 && i != 38 && i != 39 && i != 41 && i != 42) {
            switch (i) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static uu4 u0(f91 f91Var, fq3 fq3Var, uf1 uf1Var, boolean z, cv3 cv3Var, int i, qw5 qw5Var) {
        vn vnVar = pm8.m;
        if (f91Var == null) {
            B(7);
            throw null;
        }
        if (uf1Var == null) {
            B(10);
            throw null;
        }
        if (cv3Var == null) {
            B(11);
            throw null;
        }
        if (i == 0) {
            B(12);
            throw null;
        }
        if (qw5Var != null) {
            return new uu4(f91Var, null, vnVar, fq3Var, uf1Var, z, cv3Var, i, qw5Var, false, false, false, false, false);
        }
        B(13);
        throw null;
    }

    public static e92 w0(gk6 gk6Var, qu4 qu4Var) {
        if (qu4Var == null) {
            B(31);
            throw null;
        }
        e92 e92Var = qu4Var.v;
        if (e92Var != null) {
            return e92Var.g(gk6Var);
        }
        return null;
    }

    public final void A0(s43 s43Var, List list, e73 e73Var, e73 e73Var2, List list2) {
        if (s43Var == null) {
            B(17);
            throw null;
        }
        if (list == null) {
            B(18);
            throw null;
        }
        if (list2 == null) {
            B(19);
            throw null;
        }
        this.o = s43Var;
        this.F = new ArrayList(list);
        this.E = e73Var2;
        this.D = e73Var;
        this.C = list2;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return this.z;
    }

    @Override // com.aibrowser.runtime.su4
    public final boolean E() {
        return this.B;
    }

    public Object G(kg1 kg1Var) {
        return null;
    }

    @Override // com.aibrowser.runtime.wp6
    public final rz0 I() {
        zh3 zh3Var = this.q;
        if (zh3Var != null) {
            return (rz0) zh3Var.a();
        }
        return null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final e73 Q() {
        return this.D;
    }

    @Override // com.aibrowser.runtime.wp6
    public final boolean T() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.xp6, com.aibrowser.runtime.ak0
    public final e73 U() {
        return this.E;
    }

    @Override // com.aibrowser.runtime.su4
    public final by1 V() {
        return this.J;
    }

    @Override // com.aibrowser.runtime.su4
    public final by1 Y() {
        return this.I;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aibrowser.runtime.su4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // com.aibrowser.runtime.i91
    /* JADX INFO: renamed from: a */
    public final su4 s0() {
        su4 su4VarS0;
        su4 su4Var = this.v;
        ?? r1 = this;
        if (su4Var != this) {
            su4VarS0 = su4Var.s0();
        }
        if (r1 != 0) {
            r1 = su4VarS0;
            return r1;
        }
        r1 = su4VarS0;
        B(38);
        throw null;
    }

    @Override // com.aibrowser.runtime.xp6, com.aibrowser.runtime.ak0
    public final List a0() {
        List list = this.C;
        if (list != null) {
            return list;
        }
        B(22);
        throw null;
    }

    @Override // com.aibrowser.runtime.su4
    public final vu4 b() {
        return this.G;
    }

    @Override // com.aibrowser.runtime.wp6
    public final boolean b0() {
        return this.x;
    }

    @Override // com.aibrowser.runtime.su4
    public final zu4 c() {
        return this.H;
    }

    @Override // com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = this.t;
        if (uf1Var != null) {
            return uf1Var;
        }
        B(25);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    public final void e0(Collection collection) {
        if (collection != null) {
            this.u = collection;
        } else {
            B(40);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.q16
    public final su4 g(gk6 gk6Var) {
        if (gk6Var == null) {
            B(27);
            throw null;
        }
        ek6 ek6Var = gk6Var.a;
        if (ek6Var.e()) {
            return this;
        }
        tu4 tu4Var = new tu4(this);
        tu4Var.f = ek6Var;
        tu4Var.d = s0();
        return tu4Var.a();
    }

    @Override // com.aibrowser.runtime.xp6, com.aibrowser.runtime.ak0
    public final List getTypeParameters() {
        ArrayList arrayList = this.F;
        if (arrayList != null) {
            return arrayList;
        }
        lw.o("typeParameters == null for ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.ck0
    public final int h() {
        int i = this.w;
        if (i != 0) {
            return i;
        }
        B(39);
        throw null;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.xp6, com.aibrowser.runtime.ak0
    public final s43 k() {
        s43 type = getType();
        if (type != null) {
            return type;
        }
        B(23);
        throw null;
    }

    public boolean l() {
        return this.A;
    }

    @Override // com.aibrowser.runtime.km3
    public final fq3 n() {
        fq3 fq3Var = this.s;
        if (fq3Var != null) {
            return fq3Var;
        }
        B(24);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final Collection r() {
        Collection collection = this.u;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        B(41);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final uu4 P(f91 f91Var, fq3 fq3Var, uf1 uf1Var) {
        tu4 tu4Var = new tu4(this);
        tu4Var.a = f91Var;
        tu4Var.d = null;
        tu4Var.b = fq3Var;
        if (uf1Var != null) {
            tu4Var.c = uf1Var;
            tu4Var.e = 2;
            tu4Var.g = false;
            uu4 uu4VarA = tu4Var.a();
            if (uu4VarA != null) {
                return uu4VarA;
            }
            B(42);
            throw null;
        }
        Object[] objArr = new Object[3];
        switch (8) {
            case 1:
            case 2:
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "modality";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "visibility";
                break;
            case lo8.b /* 10 */:
                objArr[0] = "kind";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "typeParameters";
                break;
            case xb8.e /* 15 */:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        switch (8) {
            case 1:
            case 2:
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "setModality";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "setVisibility";
                break;
            case lo8.b /* 10 */:
                objArr[2] = "setKind";
                break;
            case lo8.c /* 12 */:
                objArr[2] = "setTypeParameters";
                break;
            case xb8.e /* 15 */:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // com.aibrowser.runtime.su4
    public final ArrayList u() {
        ArrayList arrayList = new ArrayList(2);
        vu4 vu4Var = this.G;
        if (vu4Var != null) {
            arrayList.add(vu4Var);
        }
        zu4 zu4Var = this.H;
        if (zu4Var != null) {
            arrayList.add(zu4Var);
        }
        return arrayList;
    }

    public uu4 v0(f91 f91Var, fq3 fq3Var, uf1 uf1Var, su4 su4Var, int i, cv3 cv3Var) {
        if (f91Var == null) {
            B(32);
            throw null;
        }
        if (fq3Var == null) {
            B(33);
            throw null;
        }
        if (uf1Var == null) {
            B(34);
            throw null;
        }
        if (i == 0) {
            B(35);
            throw null;
        }
        if (cv3Var == null) {
            B(36);
            throw null;
        }
        return new uu4(f91Var, su4Var, getAnnotations(), fq3Var, uf1Var, this.p, cv3Var, i, qw5.h, this.x, x(), this.z, l(), this.B);
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.j(this, obj);
    }

    public boolean x() {
        return this.y;
    }

    public final void x0(vu4 vu4Var, zu4 zu4Var, by1 by1Var, by1 by1Var2) {
        this.G = vu4Var;
        this.H = zu4Var;
        this.I = by1Var;
        this.J = by1Var2;
    }

    public final void y0(zh3 zh3Var, z72 z72Var) {
        if (z72Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.r = z72Var;
        if (zh3Var == null) {
            zh3Var = (zh3) z72Var.a();
        }
        this.q = zh3Var;
    }

    public void z0(s43 s43Var) {
    }
}
