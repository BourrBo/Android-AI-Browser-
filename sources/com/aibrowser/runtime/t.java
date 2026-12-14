package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends g2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ci3 ci3Var) {
        super(ci3Var);
        if (ci3Var != null) {
        } else {
            j(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public static /* synthetic */ void j(int i) {
        String str = (i == 1 || i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i == 2) {
            objArr[0] = "classifier";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i == 3 || i == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i != 1) {
            if (i == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i != 3 && i != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // com.aibrowser.runtime.g2
    public final s43 b() {
        uq3 uq3VarK = k();
        if (uq3VarK == null) {
            y23.a(107);
            throw null;
        }
        cv3 cv3Var = y23.e;
        if (y23.b(uq3VarK, dy5.a) || y23.b(uq3VarK, dy5.b)) {
            return null;
        }
        return f().e();
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        y23 y23VarE = tf1.e(k());
        if (y23VarE != null) {
            return y23VarE;
        }
        j(1);
        throw null;
    }

    @Override // com.aibrowser.runtime.g2
    public final boolean h(pq0 pq0Var) {
        boolean z;
        if (pq0Var instanceof uq3) {
            uq3 uq3VarK = k();
            uq3VarK.getClass();
            if (!qp2.o(uq3VarK.getName(), pq0Var.getName())) {
                z = false;
                break;
            }
            f91 f91VarQ = uq3VarK.q();
            f91 f91VarQ2 = pq0Var.q();
            while (true) {
                if (f91VarQ != null && f91VarQ2 != null) {
                    if (!(f91VarQ instanceof xq3)) {
                        if (!(f91VarQ2 instanceof xq3)) {
                            if (f91VarQ instanceof ie4) {
                                if (!(f91VarQ2 instanceof ie4) || !qp2.o(((je4) ((ie4) f91VarQ)).o, ((je4) ((ie4) f91VarQ2)).o)) {
                                    break;
                                }
                            } else if (!(f91VarQ2 instanceof ie4) && qp2.o(f91VarQ.getName(), f91VarQ2.getName())) {
                                f91VarQ = f91VarQ.q();
                                f91VarQ2 = f91VarQ2.q();
                            }
                        }
                        z = false;
                        break;
                    }
                    z = f91VarQ2 instanceof xq3;
                    break;
                }
                z = true;
                break;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public abstract uq3 k();
}
