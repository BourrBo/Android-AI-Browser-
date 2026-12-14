package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ml4 {
    public final boolean a;
    public final String b;
    public final int c;
    public final Map d;
    public final String e;
    public final boolean f;
    public final List g;
    public final boolean h;
    public final boolean i;
    public final String j;

    public /* synthetic */ ml4(int i, String str) {
        this((i & 1) != 0, (i & 2) != 0 ? "PDF document" : str, 0, mq1.k, "", false, lq1.k, false, false, (i & 512) != 0 ? null : "The private document session expired.");
    }

    public static ml4 a(ml4 ml4Var, int i, Map map, String str, boolean z, List list, boolean z2, boolean z3, String str2, int i2) {
        boolean z4 = (i2 & 1) != 0 ? ml4Var.a : false;
        String str3 = ml4Var.b;
        if ((i2 & 4) != 0) {
            i = ml4Var.c;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            map = ml4Var.d;
        }
        Map map2 = map;
        String str4 = (i2 & 16) != 0 ? ml4Var.e : str;
        boolean z5 = (i2 & 32) != 0 ? ml4Var.f : z;
        List list2 = (i2 & 64) != 0 ? ml4Var.g : list;
        boolean z6 = (i2 & 128) != 0 ? ml4Var.h : z2;
        boolean z7 = (i2 & 256) != 0 ? ml4Var.i : z3;
        String str5 = (i2 & 512) != 0 ? ml4Var.j : str2;
        ml4Var.getClass();
        str3.getClass();
        map2.getClass();
        str4.getClass();
        list2.getClass();
        return new ml4(z4, str3, i3, map2, str4, z5, list2, z6, z7, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ml4)) {
            return false;
        }
        ml4 ml4Var = (ml4) obj;
        return this.a == ml4Var.a && qp2.o(this.b, ml4Var.b) && this.c == ml4Var.c && qp2.o(this.d, ml4Var.d) && qp2.o(this.e, ml4Var.e) && this.f == ml4Var.f && qp2.o(this.g, ml4Var.g) && this.h == ml4Var.h && this.i == ml4Var.i && qp2.o(this.j, ml4Var.j);
    }

    public final int hashCode() {
        int iF = gt2.f(gt2.f(gt2.e(gt2.f(ps4.c((this.d.hashCode() + ps4.b(this.c, ps4.c(Boolean.hashCode(this.a) * 31, this.b, 31), 31)) * 31, this.e, 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        String str = this.j;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PdfUiState(isLoading=" + this.a + ", title=" + this.b + ", pageCount=" + this.c + ", renderedPages=" + this.d + ", searchQuery=" + this.e + ", isSearching=" + this.f + ", searchMatches=" + this.g + ", isSharingWithAi=" + this.h + ", aiContextReady=" + this.i + ", errorMessage=" + this.j + ")";
    }

    public ml4(boolean z, String str, int i, Map map, String str2, boolean z2, List list, boolean z3, boolean z4, String str3) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = map;
        this.e = str2;
        this.f = z2;
        this.g = list;
        this.h = z3;
        this.i = z4;
        this.j = str3;
    }
}
