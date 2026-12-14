package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yq1 {
    public final cr1 a;
    public final byte[] b;

    public yq1(cr1 cr1Var, byte[] bArr) {
        if (cr1Var == null) {
            zu3.f("encoding is null");
            throw null;
        }
        if (bArr == null) {
            zu3.f("bytes is null");
            throw null;
        }
        this.a = cr1Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yq1)) {
            return false;
        }
        yq1 yq1Var = (yq1) obj;
        if (this.a.equals(yq1Var.a)) {
            return Arrays.equals(this.b, yq1Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
