package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hr5 extends s64 {
    public final /* synthetic */ byte b;

    @Override // com.aibrowser.runtime.s64
    public final String b() {
        switch (this.b) {
            case 0:
                return "Tj";
            case 1:
                return "TJ";
            case 2:
                return "'";
            default:
                return "\"";
        }
    }

    @Override // com.aibrowser.runtime.s64
    public final void c(p64 p64Var, List list) throws IOException {
        float f;
        switch (this.b) {
            case 0:
                if (!list.isEmpty()) {
                    th0 th0Var = (th0) list.get(0);
                    if (th0Var instanceof li0) {
                        na4 na4Var = this.a;
                        if (na4Var.b != null) {
                            na4Var.s(((li0) th0Var).k);
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (!list.isEmpty()) {
                    th0 th0Var2 = (th0) list.get(0);
                    if (th0Var2 instanceof rh0) {
                        na4 na4Var2 = this.a;
                        if (na4Var2.b != null) {
                            rh0 rh0Var = (rh0) th0Var2;
                            sd4 sd4Var = na4Var2.g().s;
                            float f2 = sd4Var.p;
                            float f3 = sd4Var.m / 100.0f;
                            ya4 ya4Var = sd4Var.o;
                            boolean z = ya4Var != null ? ya4Var.z() : false;
                            for (th0 th0Var3 : rh0Var.k) {
                                if (th0Var3 instanceof ei0) {
                                    float fF0 = ((ei0) th0Var3).f0();
                                    float f4 = 0.0f;
                                    if (z) {
                                        f = ((-fF0) / 1000.0f) * f2;
                                    } else {
                                        f4 = ((-fF0) / 1000.0f) * f2 * f3;
                                        f = 0.0f;
                                    }
                                    sl3 sl3Var = na4Var2.b;
                                    sl3 sl3VarI = sl3.i(f4, f);
                                    sl3Var.getClass();
                                    sl3VarI.p(sl3Var, sl3Var);
                                } else if (th0Var3 instanceof li0) {
                                    na4Var2.s(((li0) th0Var3).k);
                                } else if (th0Var3 instanceof rh0) {
                                    Log.e("PdfBox-Android", "Nested arrays are not allowed in an array for TJ operation: " + th0Var3);
                                } else {
                                    Log.e("PdfBox-Android", "Unknown type " + th0Var3.getClass().getSimpleName() + " in array for TJ operation: " + th0Var3);
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 2:
                na4 na4Var3 = this.a;
                na4Var3.getClass();
                na4Var3.h(p64.a("T*"), null);
                na4 na4Var4 = this.a;
                na4Var4.getClass();
                na4Var4.h(p64.a("Tj"), list);
                break;
            default:
                if (list.size() >= 3) {
                    na4 na4Var5 = this.a;
                    List listSubList = list.subList(0, 1);
                    na4Var5.getClass();
                    na4Var5.h(p64.a("Tw"), listSubList);
                    na4 na4Var6 = this.a;
                    List listSubList2 = list.subList(1, 2);
                    na4Var6.getClass();
                    na4Var6.h(p64.a("Tc"), listSubList2);
                    na4 na4Var7 = this.a;
                    List listSubList3 = list.subList(2, 3);
                    na4Var7.getClass();
                    na4Var7.h(p64.a("'"), listSubList3);
                } else {
                    bv1.h(p64Var, list);
                }
                break;
        }
    }
}
