package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lv3 {
    public final String a;
    public final String b;
    public final mf5 c;
    public final ji5 d;
    public final yg5 e;
    public final ob5 f;
    public final String g;
    public final List h;

    public lv3(String str, String str2, mf5 mf5Var, ji5 ji5Var, yg5 yg5Var, ob5 ob5Var, String str3, List list) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = mf5Var;
        this.d = ji5Var;
        this.e = yg5Var;
        this.f = ob5Var;
        this.g = str3;
        this.h = list;
    }

    public static lv3 a(lv3 lv3Var, String str, String str2, mf5 mf5Var, ji5 ji5Var, yg5 yg5Var, ob5 ob5Var, String str3, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            str = lv3Var.a;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = lv3Var.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            mf5Var = lv3Var.c;
        }
        mf5 mf5Var2 = mf5Var;
        if ((i & 8) != 0) {
            ji5Var = lv3Var.d;
        }
        ji5 ji5Var2 = ji5Var;
        if ((i & 16) != 0) {
            yg5Var = lv3Var.e;
        }
        yg5 yg5Var2 = yg5Var;
        if ((i & 32) != 0) {
            ob5Var = lv3Var.f;
        }
        ob5 ob5Var2 = ob5Var;
        String str6 = (i & 64) != 0 ? lv3Var.g : str3;
        List list = (i & 128) != 0 ? lv3Var.h : arrayList;
        lv3Var.getClass();
        str4.getClass();
        str5.getClass();
        mf5Var2.getClass();
        ji5Var2.getClass();
        yg5Var2.getClass();
        ob5Var2.getClass();
        list.getClass();
        return new lv3(str4, str5, mf5Var2, ji5Var2, yg5Var2, ob5Var2, str6, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv3)) {
            return false;
        }
        lv3 lv3Var = (lv3) obj;
        return qp2.o(this.a, lv3Var.a) && qp2.o(this.b, lv3Var.b) && this.c == lv3Var.c && this.d == lv3Var.d && this.e == lv3Var.e && this.f == lv3Var.f && qp2.o(this.g, lv3Var.g) && qp2.o(this.h, lv3Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.g;
        return this.h.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("NativeSearchRequest(endpoint=", this.a, ", query=", this.b, ", category=");
        sbR.append(this.c);
        sbR.append(", timeRange=");
        sbR.append(this.d);
        sbR.append(", language=");
        sbR.append(this.e);
        sbR.append(", safeSearch=");
        sbR.append(this.f);
        sbR.append(", domain=");
        sbR.append(this.g);
        sbR.append(", connectors=");
        sbR.append(this.h);
        sbR.append(")");
        return sbR.toString();
    }

    public /* synthetic */ lv3(String str, String str2, ob5 ob5Var, ArrayList arrayList) {
        this(str, str2, mf5.WEB, ji5.ANY, yg5.k, ob5Var, null, arrayList);
    }
}
