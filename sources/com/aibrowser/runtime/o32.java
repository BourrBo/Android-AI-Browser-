package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o32 {
    public static final o32 b = new o32();
    public static final o32 c = new o32();
    public static final o32 d = new o32();
    public final nu3 a = new nu3(0, new q32[16]);

    public static void a(o32 o32Var) {
        o32Var.getClass();
        if (o32Var == b) {
            lw.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (o32Var == c) {
            lw.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        nu3 nu3Var = o32Var.a;
        int i = nu3Var.m;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = nu3Var.k;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = (q32) objArr[i2];
            if (!((kq3) obj).k.x) {
                rl2.b("visitChildren called on an unattached node");
            }
            nu3 nu3Var2 = new nu3(0, new kq3[16]);
            kq3 kq3Var = ((kq3) obj).k;
            kq3 kq3Var2 = kq3Var.p;
            if (kq3Var2 == null) {
                t60.i(nu3Var2, kq3Var);
            } else {
                nu3Var2.b(kq3Var2);
            }
            while (true) {
                int i3 = nu3Var2.m;
                if (i3 == 0) {
                    break;
                }
                kq3 kq3VarM = (kq3) nu3Var2.k(i3 - 1);
                if ((kq3VarM.n & 1024) == 0) {
                    t60.i(nu3Var2, kq3VarM);
                } else {
                    while (kq3VarM != null) {
                        if ((kq3VarM.m & 1024) != 0) {
                            nu3 nu3Var3 = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof w32) {
                                    if (((w32) kq3VarM).l1(7)) {
                                        break;
                                    }
                                } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                    int i4 = 0;
                                    for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                        if ((kq3Var3.m & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                kq3VarM = kq3Var3;
                                            } else {
                                                if (nu3Var3 == null) {
                                                    nu3Var3 = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var3.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var3.b(kq3Var3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var3);
                            }
                            break;
                        }
                        kq3VarM = kq3VarM.p;
                    }
                }
            }
        }
    }
}
