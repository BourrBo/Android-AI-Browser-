package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zl8 {
    public static boolean a(ak0 ak0Var, ak0 ak0Var2) {
        ak0Var.getClass();
        ak0Var2.getClass();
        if (!(ak0Var2 instanceof es2) || !(ak0Var instanceof e92)) {
            return false;
        }
        es2 es2Var = (es2) ak0Var2;
        es2Var.K().size();
        e92 e92Var = (e92) ak0Var;
        e92Var.K().size();
        List listK = es2Var.a().K();
        listK.getClass();
        List listK2 = e92Var.s0().K();
        listK2.getClass();
        for (gh4 gh4Var : is0.p1(listK, listK2)) {
            up6 up6Var = (up6) gh4Var.k;
            up6 up6Var2 = (up6) gh4Var.l;
            up6Var.getClass();
            boolean z = b((e92) ak0Var2, up6Var) instanceof yx2;
            up6Var2.getClass();
            if (z != (b(e92Var, up6Var2) instanceof yx2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:
    
        if (com.aibrowser.runtime.tf1.g(r1).equals(com.aibrowser.runtime.tf1.g(r2)) != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.aibrowser.runtime.zx2 b(com.aibrowser.runtime.e92 r6, com.aibrowser.runtime.up6 r7) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.zl8.b(com.aibrowser.runtime.e92, com.aibrowser.runtime.up6):com.aibrowser.runtime.zx2");
    }
}
