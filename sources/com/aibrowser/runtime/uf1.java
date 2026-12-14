package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uf1 {
    public final p4 a;
    public final /* synthetic */ byte b;

    public uf1(p4 p4Var, byte b) {
        this.b = b;
        p4Var.getClass();
        this.a = p4Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0175 A[LOOP:1: B:97:0x0145->B:109:0x0175, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0145 A[ADDED_TO_REGION, LOOP:1: B:97:0x0145->B:109:0x0175, LOOP_START, PHI: r8
  0x0145: PHI (r8v1 com.aibrowser.runtime.f91) = (r8v0 com.aibrowser.runtime.f91), (r8v2 com.aibrowser.runtime.f91) binds: [B:95:0x0142, B:109:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.aibrowser.runtime.f91] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aibrowser.runtime.f91, com.aibrowser.runtime.k91] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.aibrowser.runtime.f91] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.aibrowser.runtime.f91] */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.aibrowser.runtime.f91] */
    public final boolean a(n05 n05Var, k91 k91Var, f91 f91Var) {
        f91 f91VarH;
        uq3 uq3Var;
        switch (this.b) {
            case 0:
                if (rf1.q(k91Var) && rf1.e(f91Var) != qe0.t) {
                    return vf1.d(k91Var, f91Var);
                }
                if (k91Var instanceof xz0) {
                    ((xz0) k91Var).q();
                }
                while (k91Var != 0) {
                    k91Var = k91Var.q();
                    if (((k91Var instanceof uq3) && !rf1.k(k91Var)) || (k91Var instanceof ie4)) {
                        if (k91Var != 0) {
                            while (f91Var != null) {
                                if (k91Var == f91Var) {
                                    return true;
                                }
                                if (f91Var instanceof ie4) {
                                    f91Var = f91Var.q();
                                } else if ((k91Var instanceof ie4) && ((je4) ((ie4) k91Var)).o.equals(((je4) ((ie4) f91Var)).o) && rf1.c(f91Var).equals(rf1.c(k91Var))) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                }
                if (k91Var != 0) {
                    while (f91Var != null) {
                        if (k91Var == f91Var) {
                            return true;
                        }
                        if (f91Var instanceof ie4) {
                            f91Var = f91Var.q();
                        } else if (k91Var instanceof ie4) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                if (vf1.a.a(n05Var, k91Var, f91Var)) {
                    if (n05Var == vf1.l) {
                        return true;
                    }
                    if (n05Var != vf1.k && (f91VarH = rf1.h(k91Var, uq3.class, true)) != null && (n05Var instanceof uj2)) {
                        return ((uj2) n05Var).k.n0().equals(f91VarH.s0());
                    }
                }
                return false;
            case 2:
                if (f91Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
                }
                uq3 uq3Var2 = (uq3) rf1.h(k91Var, uq3.class, true);
                uq3 uq3Var3 = (uq3) rf1.h(f91Var, uq3.class, false);
                if (uq3Var3 != null) {
                    if (uq3Var2 != null && rf1.k(uq3Var2) && (uq3Var = (uq3) rf1.h(uq3Var2, uq3.class, true)) != null && rf1.p(uq3Var3.Z(), uq3Var.n0())) {
                        return true;
                    }
                    ?? R = k91Var instanceof ck0 ? rf1.r((ck0) k91Var) : k91Var;
                    uq3 uq3Var4 = (uq3) rf1.h(R, uq3.class, true);
                    if (uq3Var4 != null) {
                        if (rf1.p(uq3Var3.Z(), uq3Var4.n0()) && n05Var != vf1.m) {
                            if (!(R instanceof ck0) || (R instanceof xz0) || n05Var == vf1.l) {
                                return true;
                            }
                            if (n05Var != vf1.k && n05Var != null) {
                                s43 type = n05Var.getType();
                                if (rf1.p(type, uq3Var3)) {
                                    return true;
                                }
                                type.r0();
                            }
                        }
                        return a(n05Var, k91Var, uq3Var3.q());
                    }
                }
                return false;
            case 3:
                if (!rf1.c(f91Var).g0(rf1.c(k91Var))) {
                    return false;
                }
                vf1.n.getClass();
                return true;
            case 4:
                return true;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                throw new IllegalStateException("Visibility is unknown yet");
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return false;
            case lo8.a /* 9 */:
                return gr2.a(k91Var, f91Var);
            case lo8.b /* 10 */:
                return gr2.b(n05Var, k91Var, f91Var);
            default:
                return gr2.b(n05Var, k91Var, f91Var);
        }
    }

    public final String toString() {
        return this.a.d();
    }
}
