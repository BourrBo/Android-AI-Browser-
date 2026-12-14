package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class k35 implements z72 {
    public final /* synthetic */ byte k;
    public final String l;

    public /* synthetic */ k35(String str, byte b) {
        this.k = b;
        this.l = str;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        String str;
        byte b = this.k;
        String str2 = this.l;
        switch (b) {
            case 0:
                String strJ = l8.j(new StringBuilder(), ey5.m.a.a, '.');
                str = q06.c0(str2, strJ, false) ? strJ : null;
                return str == null ? "" : str;
            default:
                String strJ2 = l8.j(new StringBuilder(), ey5.k.a.a, '.');
                str = q06.c0(str2, strJ2, false) ? strJ2 : null;
                return str == null ? "" : str;
        }
    }
}
