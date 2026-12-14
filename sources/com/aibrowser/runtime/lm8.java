package com.aibrowser.runtime;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lm8 implements rl8 {
    public final c73 a;
    public final ol8 b;

    public lm8(Context context, ol8 ol8Var) {
        this.b = ol8Var;
        cg0 cg0Var = cg0.e;
        bh6.b(context);
        os5 os5VarC = bh6.a().c(cg0Var);
        if (cg0.d.contains(new cr1("json"))) {
            new c73(new zi8(os5VarC, (byte) 2));
        }
        this.a = new c73(new zi8(os5VarC, (byte) 3));
    }

    @Override // com.aibrowser.runtime.rl8
    public final void a(wx6 wx6Var) {
        ol8 ol8Var = this.b;
        ol8Var.getClass();
        ah6 ah6Var = (ah6) this.a.get();
        ol8Var.getClass();
        zs8 zs8Var = zs8.w;
        os5 os5Var = (os5) wx6Var.k;
        ((oe8) wx6Var.l).h = false;
        oe8 oe8Var = (oe8) wx6Var.l;
        oe8Var.f = Boolean.FALSE;
        os5Var.a = new nj8(oe8Var);
        try {
            pm8.L0();
            jc8 jc8Var = new jc8(os5Var);
            yq7 yq7Var = new yq7((byte) 1);
            zs8Var.l(yq7Var);
            HashMap map = new HashMap(yq7Var.b);
            HashMap map2 = new HashMap(yq7Var.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bk7 bk7Var = new bk7(byteArrayOutputStream, map, map2);
                r14 r14Var = (r14) map.get(jc8.class);
                if (r14Var == null) {
                    throw new er1("No encoder for ".concat(String.valueOf(jc8.class)));
                }
                r14Var.a(jc8Var, bk7Var);
                ah6Var.a(new wz(byteArrayOutputStream.toByteArray(), ot4.l));
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
