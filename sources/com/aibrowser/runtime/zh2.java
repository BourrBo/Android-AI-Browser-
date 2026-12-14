package com.aibrowser.runtime;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;
    public final String h;
    public final String i;

    public zh2(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(j06.l0(str, ':', length, 4) + 1, j06.l0(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iL0 = j06.l0(str, '/', length, 4);
        return str.substring(iL0, kz6.f(iL0, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iL0 = j06.l0(str, '/', length, 4);
        int iF = kz6.f(iL0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iL0 < iF) {
            int i = iL0 + 1;
            int iG = kz6.g(str, '/', i, iF);
            arrayList.add(str.substring(i, iG));
            iL0 = iG;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iL0 = j06.l0(str, '?', 0, 6) + 1;
        return str.substring(iL0, kz6.g(str, '#', iL0, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, kz6.f(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zh2) && ((zh2) obj).i.equals(this.i);
    }

    public final boolean f() {
        return qp2.o(this.a, "https");
    }

    public final yh2 g() {
        int i;
        yh2 yh2Var = new yh2();
        String str = this.a;
        yh2Var.a = str;
        yh2Var.b = e();
        yh2Var.c = a();
        yh2Var.d = this.d;
        str.getClass();
        if (str.equals("http")) {
            i = 80;
        } else {
            i = str.equals("https") ? 443 : -1;
        }
        int i2 = this.e;
        yh2Var.e = i2 != i ? i2 : -1;
        ArrayList arrayList = yh2Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        yh2Var.g = strD != null ? yh2.f(yu7.a(strD, 0, 0, " \"'<>#", 83)) : null;
        if (this.h != null) {
            String str2 = this.i;
            strSubstring = str2.substring(j06.l0(str2, '#', 0, 6) + 1);
        }
        yh2Var.h = strSubstring;
        return yh2Var;
    }

    public final String h() {
        yh2 yh2Var;
        try {
            yh2Var = new yh2();
            yh2Var.d(this, "/...");
        } catch (IllegalArgumentException unused) {
            yh2Var = null;
        }
        yh2Var.getClass();
        yh2Var.b = yu7.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        yh2Var.c = yu7.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        return yh2Var.b().i;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final zh2 i(String str) {
        yh2 yh2Var;
        str.getClass();
        try {
            yh2Var = new yh2();
            yh2Var.d(this, str);
        } catch (IllegalArgumentException unused) {
            yh2Var = null;
        }
        if (yh2Var != null) {
            return yh2Var.b();
        }
        return null;
    }

    public final URI j() {
        String strReplaceAll;
        yh2 yh2VarG = g();
        ArrayList arrayList = yh2VarG.f;
        String str = yh2VarG.d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        yh2VarG.d = strReplaceAll;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, yu7.a((String) arrayList.get(i), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = yh2VarG.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? yu7.a(str2, 0, 0, "\\^`{|}", 67) : null);
            }
        }
        String str3 = yh2VarG.h;
        yh2VarG.h = str3 != null ? yu7.a(str3, 0, 0, " \"#<>\\^`{|}", 35) : null;
        String string = yh2VarG.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final String toString() {
        return this.i;
    }
}
