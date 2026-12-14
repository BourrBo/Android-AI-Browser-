package com.aibrowser.runtime;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nc0 implements dj1 {
    public final /* synthetic */ m15 a;
    public final /* synthetic */ ku3 b;
    public final /* synthetic */ ku3 c;
    public final /* synthetic */ uk d;

    public nc0(m15 m15Var, ku3 ku3Var, ku3 ku3Var2, uk ukVar, ej1 ej1Var) {
        this.a = m15Var;
        this.b = ku3Var;
        this.c = ku3Var2;
        this.d = ukVar;
    }

    @Override // com.aibrowser.runtime.dj1
    public final void a() {
        Object obj = this.a.k;
        if (obj == null) {
            qp2.m0("fileLaunchers");
            throw null;
        }
        j84 j84Var = ((w90) obj).d;
        i84 i84Var = j84Var.l;
        j84Var.l = null;
        if (i84Var != null) {
            j84.j(i84Var);
        }
        ku3 ku3Var = this.b;
        gh4 gh4Var = (gh4) ku3Var.getValue();
        if (gh4Var != null) {
            if (((uk) gh4Var.k) != this.d) {
                gh4Var = null;
            }
            if (gh4Var != null) {
                try {
                    ((uk) gh4Var.k).l(((v90) gh4Var.l).a, null);
                } catch (Throwable unused) {
                }
            }
        }
        ku3Var.setValue(null);
        ku3 ku3Var2 = this.c;
        File file = (File) ku3Var2.getValue();
        if (file != null) {
            file.delete();
        }
        ku3Var2.setValue(null);
    }
}
