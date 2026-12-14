package com.aibrowser.runtime;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h00 {
    public final String a;
    public final byte[] b;
    public final ot4 c;

    public h00(String str, byte[] bArr, ot4 ot4Var) {
        this.a = str;
        this.b = bArr;
        this.c = ot4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h00) {
            h00 h00Var = (h00) obj;
            if (this.a.equals(h00Var.a) && Arrays.equals(this.b, h00Var.b) && this.c.equals(h00Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return ps4.n(sb, strEncodeToString, ")");
    }
}
