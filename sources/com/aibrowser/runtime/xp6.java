package com.aibrowser.runtime;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xp6 extends i91 implements wp6 {
    public s43 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp6(f91 f91Var, wn wnVar, cv3 cv3Var, s43 s43Var, qw5 qw5Var) {
        super(f91Var, wnVar, cv3Var, qw5Var);
        if (f91Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (cv3Var == null) {
            B(2);
            throw null;
        }
        if (qw5Var == null) {
            B(3);
            throw null;
        }
        this.o = s43Var;
    }

    public static /* synthetic */ void B(int i) {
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
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getType";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[1] = "getOriginal";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[1] = "getValueParameters";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[1] = "getTypeParameters";
                break;
            case lo8.a /* 9 */:
                objArr[1] = "getContextReceiverParameters";
                break;
            case lo8.b /* 10 */:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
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
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public boolean A() {
        return false;
    }

    @Override // com.aibrowser.runtime.ak0
    public final List K() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        B(6);
        throw null;
    }

    public e73 U() {
        return null;
    }

    public List a0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        B(9);
        throw null;
    }

    @Override // com.aibrowser.runtime.l1, com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public final s43 getType() {
        s43 s43Var = this.o;
        if (s43Var != null) {
            return s43Var;
        }
        B(4);
        throw null;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        B(8);
        throw null;
    }

    public s43 k() {
        s43 type = getType();
        if (type != null) {
            return type;
        }
        B(10);
        throw null;
    }
}
