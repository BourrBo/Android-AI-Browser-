package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sa8 {
    public static final long a(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static final String b(zi6 zi6Var) {
        StringBuilder sb = new StringBuilder("type: " + zi6Var);
        sb.append('\n');
        sb.append("hashCode: " + zi6Var.hashCode());
        sb.append('\n');
        sb.append("javaClass: " + zi6Var.getClass().getCanonicalName());
        sb.append('\n');
        for (f91 f91VarA = zi6Var.A(); f91VarA != null; f91VarA = f91VarA.q()) {
            sb.append("fqName: ".concat(mf1.c.n(f91VarA)));
            sb.append('\n');
            sb.append("javaClass: " + f91VarA.getClass().getCanonicalName());
            sb.append('\n');
        }
        return sb.toString();
    }
}
