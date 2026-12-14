package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j2 extends i91 implements tj6 {
    public final yp6 o;
    public final boolean p;
    public final int q;
    public final ai3 r;
    public final ai3 s;
    public final ci3 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(int i, wn wnVar, f91 f91Var, ci3 ci3Var, cv3 cv3Var, yp6 yp6Var, boolean z) {
        super(f91Var, wnVar, cv3Var, qw5.h);
        byte b = 0;
        if (ci3Var == null) {
            B(0);
            throw null;
        }
        byte b2 = 1;
        if (f91Var == null) {
            B(1);
            throw null;
        }
        if (wnVar == null) {
            B(2);
            throw null;
        }
        if (cv3Var == null) {
            B(3);
            throw null;
        }
        if (yp6Var == null) {
            B(4);
            throw null;
        }
        this.o = yp6Var;
        this.p = z;
        this.q = i;
        this.r = new ai3(ci3Var, new h2(this, ci3Var, b));
        this.s = new ai3(ci3Var, new h2(this, cv3Var, b2));
        this.t = ci3Var;
    }

    public static /* synthetic */ void B(int i) {
        String str;
        int i2;
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case lo8.c /* 12 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "supertypeLoopChecker";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[1] = "getVariance";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[1] = "getUpperBounds";
                break;
            case lo8.a /* 9 */:
                objArr[1] = "getTypeConstructor";
                break;
            case lo8.b /* 10 */:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case lo8.c /* 12 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
                break;
            case lo8.c /* 12 */:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case lo8.c /* 12 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.tj6
    public final yp6 D() {
        yp6 yp6Var = this.o;
        if (yp6Var != null) {
            return yp6Var;
        }
        B(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.tj6
    public final ci3 S() {
        ci3 ci3Var = this.t;
        if (ci3Var != null) {
            return ci3Var;
        }
        B(14);
        throw null;
    }

    @Override // com.aibrowser.runtime.tj6
    public final boolean X() {
        return false;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zr5 Z() {
        zr5 zr5Var = (zr5) this.s.a();
        if (zr5Var != null) {
            return zr5Var;
        }
        B(10);
        throw null;
    }

    @Override // com.aibrowser.runtime.tj6
    public final int getIndex() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.tj6
    public final List getUpperBounds() {
        return ((i2) m()).d();
    }

    @Override // com.aibrowser.runtime.tj6, com.aibrowser.runtime.pq0
    public final zi6 m() {
        zi6 zi6Var = (zi6) this.r.a();
        if (zi6Var != null) {
            return zi6Var;
        }
        B(9);
        throw null;
    }

    public abstract List u0();

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.D(this, obj);
    }

    @Override // com.aibrowser.runtime.tj6
    public final boolean z() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final f91 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final tj6 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final pq0 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.i91
    public final h91 s0() {
        return this;
    }

    public List t0(List list) {
        return list;
    }
}
