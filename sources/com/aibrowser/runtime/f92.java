package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f92 implements d92 {
    public boolean A;
    public List B;
    public wn C;
    public boolean D;
    public final LinkedHashMap E;
    public Boolean F;
    public boolean G;
    public final /* synthetic */ g92 H;
    public ek6 k;
    public f91 l;
    public fq3 m;
    public uf1 n;
    public e92 o;
    public int p;
    public List q;
    public final List r;
    public e73 s;
    public e73 t;
    public s43 u;
    public cv3 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public f92(g92 g92Var, ek6 ek6Var, f91 f91Var, fq3 fq3Var, uf1 uf1Var, int i, List list, List list2, e73 e73Var, s43 s43Var) {
        if (ek6Var == null) {
            a(0);
            throw null;
        }
        if (f91Var == null) {
            a(1);
            throw null;
        }
        if (fq3Var == null) {
            a(2);
            throw null;
        }
        if (uf1Var == null) {
            a(3);
            throw null;
        }
        if (i == 0) {
            a(4);
            throw null;
        }
        if (list == null) {
            a(5);
            throw null;
        }
        if (list2 == null) {
            a(6);
            throw null;
        }
        if (s43Var == null) {
            a(7);
            throw null;
        }
        this.H = g92Var;
        this.o = null;
        this.t = g92Var.t;
        this.w = true;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = g92Var.C;
        this.B = null;
        this.C = null;
        this.D = g92Var.D;
        this.E = new LinkedHashMap();
        this.F = null;
        this.G = false;
        this.k = ek6Var;
        this.l = f91Var;
        this.m = fq3Var;
        this.n = uf1Var;
        this.p = i;
        this.q = list;
        this.r = list2;
        this.s = e73Var;
        this.u = s43Var;
        this.v = null;
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i2 = 2;
                break;
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "newContextReceiverParameters";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "newReturnType";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "owner";
                break;
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case lo8.b /* 10 */:
                objArr[0] = "modality";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i) {
            case lo8.a /* 9 */:
                objArr[1] = "setOwner";
                break;
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i) {
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "setOwner";
                break;
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case lo8.b /* 10 */:
                objArr[2] = "setModality";
                break;
            case lo8.c /* 12 */:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case lo8.a /* 9 */:
            case 11:
            case 13:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(str2);
            case lo8.b /* 10 */:
            case lo8.c /* 12 */:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 A(e73 e73Var) {
        this.t = e73Var;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 E(cv3 cv3Var) {
        this.v = cv3Var;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 G() {
        this.B = lq1.k;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 H() {
        this.A = true;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 P() {
        this.x = true;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 b(List list) {
        this.q = list;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final e92 build() {
        return this.H.v0(this);
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 f(uf1 uf1Var) {
        if (uf1Var != null) {
            this.n = uf1Var;
            return this;
        }
        a(12);
        throw null;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 m(int i) {
        if (i != 0) {
            this.p = i;
            return this;
        }
        a(14);
        throw null;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 n(s43 s43Var) {
        if (s43Var != null) {
            this.u = s43Var;
            return this;
        }
        a(23);
        throw null;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 p(fq3 fq3Var) {
        if (fq3Var != null) {
            this.m = fq3Var;
            return this;
        }
        a(10);
        throw null;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 q() {
        this.y = true;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 r(wn wnVar) {
        if (wnVar != null) {
            this.C = wnVar;
            return this;
        }
        a(35);
        throw null;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 t() {
        this.E.put(es2.Q, Boolean.TRUE);
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 v() {
        this.D = true;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 y(f91 f91Var) {
        this.l = f91Var;
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public final d92 z() {
        this.w = false;
        return this;
    }
}
