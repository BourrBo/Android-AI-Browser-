package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x80 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public x80(String str, String str2, String str3, String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final String toString() {
        return "BrowserDocumentRequest(url=<redacted>, referringUrl=<redacted>, cookieHeader=<redacted>, isPrivate=" + this.e + ")";
    }
}
