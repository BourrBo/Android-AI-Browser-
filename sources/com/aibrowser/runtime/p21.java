package com.aibrowser.runtime;

import android.view.autofill.AutofillValue;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p21 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ q21 l;

    public /* synthetic */ p21(q21 q21Var, um5 um5Var) {
        this.k = (byte) 3;
        this.l = q21Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws IOException {
        byte b = this.k;
        StringBuilder sb = null;
        boolean z = true;
        q21 q21Var = this.l;
        switch (b) {
            case 0:
                hi4 hi4Var = q21Var.C.t;
                Boolean bool = Boolean.TRUE;
                hi4Var.setValue(bool);
                q21Var.C.s.setValue(bool);
                uc3 uc3Var = q21Var.C;
                AutofillValue autofillValue = ((pf) obj).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                q21.h1(uc3Var, (String) textValue, q21Var.D);
                return bool;
            case 1:
                List list = (List) obj;
                if (q21Var.C.d() != null) {
                    qb6 qb6VarD = q21Var.C.d();
                    qb6VarD.getClass();
                    list.add(qb6VarD.a);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                q21.h1(q21Var.C, ((an) obj).l, q21Var.D);
                return Boolean.TRUE;
            default:
                an anVar = (an) obj;
                if (q21Var.D) {
                    kb6 kb6Var = q21Var.C.e;
                    if (kb6Var != null) {
                        List listW = qp2.W(new lz1(), new pt0(anVar, 1));
                        uc3 uc3Var2 = q21Var.C;
                        gm2 gm2Var = uc3Var2.d;
                        x11 x11Var = uc3Var2.v;
                        bb6 bb6VarF = gm2Var.f(listW);
                        kb6Var.c(null, bb6VarF);
                        x11Var.A(bb6VarF);
                    } else {
                        bb6 bb6Var = q21Var.B;
                        String str = bb6Var.a.l;
                        long j = bb6Var.b;
                        int i = zb6.c;
                        int i2 = (int) (j >> 32);
                        int i3 = (int) (j & 4294967295L);
                        str.getClass();
                        anVar.getClass();
                        if (i3 >= i2) {
                            sb = new StringBuilder();
                            sb.append((CharSequence) str, 0, i2);
                            sb.append((CharSequence) anVar);
                            sb.append((CharSequence) str, i3, str.length());
                        } else {
                            lw.f(ps4.j("End index (", i3, ") is less than start index (", i2, ")."));
                        }
                        String string = sb.toString();
                        int length = anVar.l.length() + ((int) (q21Var.B.b >> 32));
                        q21Var.C.v.A(new bb6(4, fo2.d(length, length), string));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ p21(q21 q21Var, byte b) {
        this.k = b;
        this.l = q21Var;
    }
}
