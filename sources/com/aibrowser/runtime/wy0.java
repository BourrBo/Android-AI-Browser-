package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wy0 {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Serializable d;

    public xy0 a() {
        return new xy0(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(op0... op0VarArr) {
        if (!this.a) {
            lw.n("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(op0VarArr.length);
        for (op0 op0Var : op0VarArr) {
            arrayList.add(op0Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.a) {
            lw.n("no cipher suites for cleartext connections");
        } else if (strArr2.length != 0) {
            this.c = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            lw.n("At least one cipher suite is required");
        }
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Serializable, java.lang.String[]] */
    public void c(ge6... ge6VarArr) {
        if (!this.a) {
            lw.n("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(ge6VarArr.length);
        for (ge6 ge6Var : ge6VarArr) {
            arrayList.add(ge6Var.k);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.a) {
            lw.n("no TLS versions for cleartext connections");
        } else if (strArr2.length != 0) {
            this.d = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            lw.n("At least one TLS version is required");
        }
    }
}
