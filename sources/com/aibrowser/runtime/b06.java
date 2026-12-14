package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b06 implements wm {
    public final String a;

    public /* synthetic */ b06(String str) {
        this.a = str;
    }

    public static final /* synthetic */ b06 a(String str) {
        return new b06(str);
    }

    public final /* synthetic */ String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b06) {
            return this.a.equals(((b06) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ps4.l("StringAnnotation(value=", this.a, ")");
    }
}
