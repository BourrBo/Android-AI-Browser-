package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y8 {
    public final List a;
    public final String b;
    public final o9 c;
    public final m9 d;
    public final l9 e;
    public final y9 f;
    public final boolean g;
    public final String h;

    public y8(List list, String str, o9 o9Var, m9 m9Var, l9 l9Var, y9 y9Var, boolean z, String str2) {
        list.getClass();
        m9Var.getClass();
        l9Var.getClass();
        y9Var.getClass();
        this.a = list;
        this.b = str;
        this.c = o9Var;
        this.d = m9Var;
        this.e = l9Var;
        this.f = y9Var;
        this.g = z;
        this.h = str2;
    }

    public static y8 a(y8 y8Var, ArrayList arrayList, String str, o9 o9Var, m9 m9Var, y9 y9Var, boolean z, String str2, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = y8Var.a;
        }
        List list2 = list;
        if ((i & 2) != 0) {
            str = y8Var.b;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            o9Var = y8Var.c;
        }
        o9 o9Var2 = o9Var;
        if ((i & 8) != 0) {
            m9Var = y8Var.d;
        }
        m9 m9Var2 = m9Var;
        l9 l9Var = y8Var.e;
        if ((i & 32) != 0) {
            y9Var = y8Var.f;
        }
        y9 y9Var2 = y9Var;
        if ((i & 64) != 0) {
            z = y8Var.g;
        }
        boolean z2 = z;
        String str4 = (i & 128) != 0 ? y8Var.h : str2;
        y8Var.getClass();
        list2.getClass();
        m9Var2.getClass();
        l9Var.getClass();
        y9Var2.getClass();
        return new y8(list2, str3, o9Var2, m9Var2, l9Var, y9Var2, z2, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8)) {
            return false;
        }
        y8 y8Var = (y8) obj;
        return qp2.o(this.a, y8Var.a) && this.b.equals(y8Var.b) && qp2.o(this.c, y8Var.c) && this.d == y8Var.d && qp2.o(this.e, y8Var.e) && qp2.o(this.f, y8Var.f) && this.g == y8Var.g && qp2.o(this.h, y8Var.h);
    }

    public final int hashCode() {
        int iC = ps4.c(this.a.hashCode() * 31, this.b, 31);
        o9 o9Var = this.c;
        int iF = gt2.f((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iC + (o9Var == null ? 0 : o9Var.hashCode())) * 31)) * 31)) * 31)) * 31, 31, this.g);
        String str = this.h;
        return iF + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AiChatUiState(messages=" + this.a + ", input=" + this.b + ", context=" + this.c + ", operation=" + this.d + ", modelInfo=" + this.e + ", runtimeState=" + this.f + ", isStreaming=" + this.g + ", error=" + this.h + ")";
    }
}
