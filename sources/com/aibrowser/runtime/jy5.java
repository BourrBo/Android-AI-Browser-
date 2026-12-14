package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jy5 extends zj6 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    public jy5(tj6 tj6Var) {
        tj6Var.getClass();
        this.b = tj6Var;
        this.c = hw2.t(fc3.k, new nz2(this, (byte) 14));
    }

    public static /* synthetic */ void e(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i == 3) {
            objArr[2] = "replaceType";
        } else if (i != 4 && i != 5) {
            if (i != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.zj6
    public final yp6 a() {
        switch (this.a) {
            case 0:
                return yp6.o;
            default:
                yp6 yp6Var = (yp6) this.b;
                if (yp6Var != null) {
                    return yp6Var;
                }
                e(4);
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.zj6
    public final s43 b() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return (s43) ((b73) obj).getValue();
            default:
                s43 s43Var = (s43) obj;
                if (s43Var != null) {
                    return s43Var;
                }
                e(5);
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.zj6
    public final boolean c() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // com.aibrowser.runtime.zj6
    public final zj6 d(x43 x43Var) {
        switch (this.a) {
            case 0:
                return this;
            default:
                yp6 yp6Var = (yp6) this.b;
                s43 s43Var = (s43) this.c;
                s43Var.getClass();
                return new jy5(s43Var, yp6Var);
        }
    }

    public jy5(s43 s43Var, yp6 yp6Var) {
        if (yp6Var == null) {
            e(0);
            throw null;
        }
        if (s43Var != null) {
            this.b = yp6Var;
            this.c = s43Var;
        } else {
            e(1);
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jy5(s43 s43Var) {
        this(s43Var, yp6.m);
        if (s43Var != null) {
        } else {
            e(2);
            throw null;
        }
    }
}
