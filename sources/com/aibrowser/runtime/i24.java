package com.aibrowser.runtime;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i24 {
    public final Uri a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String e;

    public /* synthetic */ i24(Uri uri, int i) {
        this((i & 1) != 0 ? null : uri, "", (i & 4) == 0, false, null);
    }

    public static i24 a(i24 i24Var, String str, boolean z, String str2, int i) {
        Uri uri = i24Var.a;
        if ((i & 2) != 0) {
            str = i24Var.b;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            z = i24Var.d;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str2 = i24Var.e;
        }
        i24Var.getClass();
        str3.getClass();
        return new i24(uri, str3, false, z2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i24)) {
            return false;
        }
        i24 i24Var = (i24) obj;
        return qp2.o(this.a, i24Var.a) && qp2.o(this.b, i24Var.b) && this.c == i24Var.c && this.d == i24Var.d && qp2.o(this.e, i24Var.e);
    }

    public final int hashCode() {
        Uri uri = this.a;
        int iF = gt2.f(gt2.f(ps4.c((uri == null ? 0 : uri.hashCode()) * 31, this.b, 31), 31, this.c), 31, this.d);
        String str = this.e;
        return iF + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OcrUiState(imageUri=");
        sb.append(this.a);
        sb.append(", recognizedText=");
        sb.append(this.b);
        sb.append(", isProcessing=");
        sb.append(this.c);
        sb.append(", noTextFound=");
        sb.append(this.d);
        sb.append(", error=");
        return ps4.n(sb, this.e, ")");
    }

    public i24(Uri uri, String str, boolean z, boolean z2, String str2) {
        this.a = uri;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = str2;
    }
}
