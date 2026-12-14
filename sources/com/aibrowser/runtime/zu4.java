package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zu4 extends qu4 {
    public up6 w;
    public final zu4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu4(su4 su4Var, wn wnVar, fq3 fq3Var, uf1 uf1Var, boolean z, boolean z2, boolean z3, int i, zu4 zu4Var, qw5 qw5Var) {
        super(fq3Var, uf1Var, su4Var, wnVar, cv3.g("<set-" + su4Var.getName() + ">"), z, z2, z3, i, qw5Var);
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
        if (i == 0) {
            B(4);
            throw null;
        }
        if (qw5Var == null) {
            B(5);
            throw null;
        }
        this.x = zu4Var != null ? zu4Var : this;
    }

    public static /* synthetic */ void B(int i) {
        String str;
        int i2;
        switch (i) {
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case lo8.a /* 9 */:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "source";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "parameter";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "setterDescriptor";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "type";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i) {
            case lo8.b /* 10 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case lo8.c /* 12 */:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[2] = "initialize";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[2] = "createSetterParameter";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static up6 u0(zu4 zu4Var, s43 s43Var, wn wnVar) {
        if (s43Var == null) {
            B(8);
            throw null;
        }
        if (wnVar != null) {
            return new up6(zu4Var, null, 0, wnVar, kx5.g, s43Var, false, false, false, null, qw5.h);
        }
        B(9);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final List K() {
        up6 up6Var = this.w;
        if (up6Var == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(up6Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        B(11);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final s43 k() {
        return tf1.e(this).x();
    }

    @Override // com.aibrowser.runtime.ck0, com.aibrowser.runtime.ak0
    public final Collection r() {
        return t0(false);
    }

    @Override // com.aibrowser.runtime.i91
    /* JADX INFO: renamed from: v0 */
    public final zu4 s0() {
        zu4 zu4Var = this.x;
        if (zu4Var != null) {
            return zu4Var;
        }
        B(13);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.C(this, obj);
    }
}
