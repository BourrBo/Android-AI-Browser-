package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v52 {
    public static final v52 d = new v52("", "", false);
    public final String a;
    public final String b;
    public final boolean c;

    static {
        new v52("\n", "  ", true);
    }

    public v52(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            lw.n("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            lw.n("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
