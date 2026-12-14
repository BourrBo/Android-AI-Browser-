package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zo1 {
    public static final fi6 a;
    public static final fi6 b;
    public static final fi6 c;

    static {
        y31 y31Var = new y31(0.4f, 0.0f, 0.6f, 1.0f);
        a = new fi6(120, 0, ho1.a);
        b = new fi6(150, 0, y31Var);
        c = new fi6(120, 0, y31Var);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
  0x0009: PHI (r1v1 com.aibrowser.runtime.fi6) = 
  (r1v0 com.aibrowser.runtime.fi6)
  (r1v0 com.aibrowser.runtime.fi6)
  (r1v0 com.aibrowser.runtime.fi6)
  (r1v2 com.aibrowser.runtime.fi6)
  (r1v2 com.aibrowser.runtime.fi6)
  (r1v2 com.aibrowser.runtime.fi6)
  (r1v2 com.aibrowser.runtime.fi6)
 binds: [B:18:0x0020, B:21:0x0025, B:27:0x0031, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(al alVar, float f, mo2 mo2Var, mo2 mo2Var2, x26 x26Var) {
        fi6 fi6Var;
        fi6 fi6Var2 = null;
        if (mo2Var2 != null) {
            boolean z = mo2Var2 instanceof at4;
            fi6Var = a;
            if (z || (mo2Var2 instanceof lm1) || (mo2Var2 instanceof rg2) || (mo2Var2 instanceof c32)) {
                fi6Var2 = fi6Var;
            }
        } else if (mo2Var != null) {
            boolean z2 = mo2Var instanceof at4;
            fi6Var = b;
            if (z2 || (mo2Var instanceof lm1)) {
                fi6Var2 = fi6Var;
            } else if (mo2Var instanceof rg2) {
                fi6Var2 = c;
            } else if (mo2Var instanceof c32) {
                fi6Var2 = fi6Var;
            }
        }
        e31 e31Var = e31.k;
        if (fi6Var2 != null) {
            Object objA = al.a(alVar, new vk1(f), fi6Var2, x26Var, 12);
            if (objA == e31Var) {
                return objA;
            }
        } else {
            Object objE = alVar.e(x26Var, new vk1(f));
            if (objE == e31Var) {
                return objE;
            }
        }
        return nm6.a;
    }
}
