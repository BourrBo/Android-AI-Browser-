package com.aibrowser.runtime;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zv3 {
    public static final m35 m = new m35("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final m35 n = new m35("\\{(.+?)\\}");
    public static final m35 o = new m35("http[s]?://");
    public static final m35 p = new m35(".*");
    public static final m35 q = new m35("([^/]*?|)");
    public static final m35 r = new m35("^[^?#]+\\?([^#]*).*");
    public final String a;
    public final ArrayList b;
    public final String c;
    public final o36 d;
    public final o36 e;
    public final b73 f;
    public boolean g;
    public final b73 h;
    public final b73 i;
    public final b73 j;
    public final o36 k;
    public final boolean l;

    public zv3(String str) {
        this.a = str;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        boolean z = false;
        z = false;
        final byte b = z ? (byte) 1 : (byte) 0;
        this.d = new o36(new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b2 = b;
                zv3 zv3Var = this.l;
                switch (b2) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        });
        final byte b2 = 1;
        this.e = new o36(new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b3 = b2;
                zv3 zv3Var = this.l;
                switch (b3) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        });
        final byte b3 = 2;
        z72 z72Var = new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b4 = b3;
                zv3 zv3Var = this.l;
                switch (b4) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        };
        fc3 fc3Var = fc3.l;
        this.f = hw2.t(fc3Var, z72Var);
        final byte b4 = 3;
        this.h = hw2.t(fc3Var, new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b5 = b4;
                zv3 zv3Var = this.l;
                switch (b5) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        });
        final byte b5 = 4;
        this.i = hw2.t(fc3Var, new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b6 = b5;
                zv3 zv3Var = this.l;
                switch (b6) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        });
        final byte b6 = 5;
        this.j = hw2.t(fc3Var, new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b7 = b6;
                zv3 zv3Var = this.l;
                switch (b7) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        });
        final byte b7 = 6;
        this.k = new o36(new z72(this) { // from class: com.aibrowser.runtime.xv3
            public final /* synthetic */ zv3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                List list;
                byte b8 = b7;
                zv3 zv3Var = this.l;
                switch (b8) {
                    case 0:
                        String str2 = zv3Var.c;
                        if (str2 != null) {
                            return new m35(0, str2);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(zv3.r.d(zv3Var.a));
                    case 2:
                        String str3 = zv3Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) zv3Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    lw.e(ps4.m("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) is0.F0(queryParameters);
                                if (str5 == null) {
                                    zv3Var.g = true;
                                    str5 = str4;
                                }
                                yv3 yv3Var = new yv3();
                                int i = 0;
                                for (nl3 nl3VarA = m35.a(zv3.n, str5); nl3VarA != null; nl3VarA = nl3VarA.c()) {
                                    jl3 jl3VarB = nl3VarA.c.b(1);
                                    jl3VarB.getClass();
                                    yv3Var.a(jl3VarB.a());
                                    if (nl3VarA.b().k > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, nl3VarA.b().k));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = nl3VarA.b().l + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                yv3Var.d(zv3.h(sb.toString()));
                                linkedHashMap.put(str4, yv3Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = zv3Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        zv3.a(fragment, arrayList2, sb2);
                        return new gh4(arrayList2, sb2.toString());
                    case 4:
                        gh4 gh4Var = (gh4) zv3Var.h.getValue();
                        return (gh4Var == null || (list = (List) gh4Var.k) == null) ? new ArrayList() : list;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        gh4 gh4Var2 = (gh4) zv3Var.h.getValue();
                        if (gh4Var2 != null) {
                            return (String) gh4Var2.l;
                        }
                        return null;
                    default:
                        String str7 = (String) zv3Var.j.getValue();
                        if (str7 != null) {
                            return new m35(0, str7);
                        }
                        return null;
                }
            }
        });
        new o36(new ol3(this));
        StringBuilder sb = new StringBuilder("^");
        if (!m.k.matcher(str).find()) {
            String strPattern = o.k.pattern();
            strPattern.getClass();
            sb.append(strPattern);
        }
        Pattern patternCompile = Pattern.compile("(\\?|#|$)");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        nl3 nl3Var = !matcher.find(0) ? null : new nl3(matcher, str);
        if (nl3Var != null) {
            a(str.substring(0, nl3Var.b().k), arrayList, sb);
            if (!p.k.matcher(sb).find() && !q.k.matcher(sb).find()) {
                z = true;
            }
            this.l = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        this.c = h(sb.toString());
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        int i = 0;
        for (nl3 nl3VarA = m35.a(n, str); nl3VarA != null; nl3VarA = nl3VarA.c()) {
            jl3 jl3VarB = nl3VarA.c.b(1);
            jl3VarB.getClass();
            arrayList.add(jl3VarB.a());
            if (nl3VarA.b().k > i) {
                String strQuote = Pattern.quote(str.substring(i, nl3VarA.b().k));
                strQuote.getClass();
                sb.append(strQuote);
            }
            String strPattern = q.k.pattern();
            strPattern.getClass();
            sb.append(strPattern);
            i = nl3VarA.b().l + 1;
        }
        if (i < str.length()) {
            String strQuote2 = Pattern.quote(str.substring(i));
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    public static void g(Bundle bundle, String str, String str2, nv3 nv3Var) {
        if (nv3Var == null) {
            str.getClass();
            bundle.putString(str, str2);
        } else {
            dx3 dx3Var = nv3Var.a;
            str.getClass();
            wr8.a(dx3Var, bundle, str, str2);
        }
    }

    public static String h(String str) {
        if (j06.f0(str, "\\Q", false) && j06.f0(str, "\\E", false)) {
            return q06.a0(str, ".*", "\\E.*\\Q");
        }
        return j06.f0(str, "\\.\\*", false) ? q06.a0(str, "\\.\\*", ".*") : str;
    }

    public final int b(Uri uri) {
        if (uri == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        Uri uri2 = Uri.parse(this.a);
        uri2.getClass();
        return is0.I0(pathSegments, uri2.getPathSegments()).size();
    }

    public final ArrayList c() {
        Collection collectionValues = ((Map) this.f.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ns0.s0(arrayList, ((yv3) it.next()).b());
        }
        return is0.T0(is0.T0(this.b, arrayList), (List) this.i.getValue());
    }

    public final Bundle d(Uri uri, LinkedHashMap linkedHashMap) {
        nl3 nl3VarC;
        nl3 nl3VarC2;
        String strDecode;
        uri.getClass();
        m35 m35Var = (m35) this.d.getValue();
        if (m35Var != null && (nl3VarC = m35Var.c(uri.toString())) != null) {
            int i = 0;
            Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
            if (e(nl3VarC, bundleB, linkedHashMap) && (!((Boolean) this.e.getValue()).booleanValue() || f(uri, bundleB, linkedHashMap))) {
                String fragment = uri.getFragment();
                m35 m35Var2 = (m35) this.k.getValue();
                if (m35Var2 != null && (nl3VarC2 = m35Var2.c(String.valueOf(fragment))) != null) {
                    List list = (List) this.i.getValue();
                    ArrayList arrayList = new ArrayList(js0.p0(list, 10));
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            qp2.l0();
                            throw null;
                        }
                        String str = (String) obj;
                        jl3 jl3VarB = nl3VarC2.c.b(i2);
                        if (jl3VarB != null) {
                            strDecode = Uri.decode(jl3VarB.a());
                            strDecode.getClass();
                        } else {
                            strDecode = null;
                        }
                        if (strDecode == null) {
                            strDecode = "";
                        }
                        try {
                            g(bundleB, str, strDecode, (nv3) linkedHashMap.get(str));
                            arrayList.add(nm6.a);
                            i = i2;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (et2.H(linkedHashMap, new b6(bundleB, (byte) 16)).isEmpty()) {
                    return bundleB;
                }
            }
        }
        return null;
    }

    public final boolean e(nl3 nl3Var, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            String strDecode = null;
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            String str = (String) obj;
            jl3 jl3VarB = nl3Var.c.b(i2);
            if (jl3VarB != null) {
                strDecode = Uri.decode(jl3VarB.a());
                strDecode.getClass();
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                g(bundle, str, strDecode, (nv3) linkedHashMap.get(str));
                arrayList2.add(nm6.a);
                i = i2;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof zv3)) {
            return false;
        }
        return this.a.equals(((zv3) obj).a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.LinkedHashMap] */
    public final boolean f(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        nl3 nl3Var;
        Object objValueOf;
        boolean z;
        String query;
        for (Map.Entry entry : ((Map) this.f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            yv3 yv3Var = (yv3) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = qp2.V(query);
            }
            Object obj = nm6.a;
            boolean z2 = false;
            Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
            for (String str2 : yv3Var.b()) {
                nv3 nv3Var = (nv3) linkedHashMap.get(str2);
                dx3 dx3Var = nv3Var != null ? nv3Var.a : null;
                if ((dx3Var instanceof hs0) && !nv3Var.c) {
                    hs0 hs0Var = (hs0) dx3Var;
                    hs0Var.e(bundleB, str2, hs0Var.g());
                }
            }
            for (String str3 : queryParameters) {
                String strC = yv3Var.c();
                if (strC != null) {
                    Pattern patternCompile = Pattern.compile(strC);
                    patternCompile.getClass();
                    str3.getClass();
                    Matcher matcher = patternCompile.matcher(str3);
                    matcher.getClass();
                    if (matcher.matches()) {
                        nl3Var = new nl3(matcher, str3);
                    } else {
                        nl3Var = null;
                    }
                } else {
                    nl3Var = null;
                }
                if (nl3Var == null) {
                    return z2;
                }
                ArrayList arrayListB = yv3Var.b();
                ArrayList arrayList = new ArrayList(js0.p0(arrayListB, 10));
                ?? r14 = z2;
                for (Object obj2 : arrayListB) {
                    int i = r14 + 1;
                    if (r14 < 0) {
                        qp2.l0();
                        throw null;
                    }
                    String str4 = (String) obj2;
                    jl3 jl3VarB = nl3Var.c.b(i);
                    String strA = jl3VarB != null ? jl3VarB.a() : null;
                    if (strA == null) {
                        strA = "";
                    }
                    nv3 nv3Var2 = (nv3) linkedHashMap.get(str4);
                    try {
                        str4.getClass();
                        if (bundleB.containsKey(str4)) {
                            if (bundleB.containsKey(str4)) {
                                if (nv3Var2 != null) {
                                    dx3 dx3Var2 = nv3Var2.a;
                                    wr8.b(dx3Var2, bundleB, str4, strA, dx3Var2.a(str4, bundleB));
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            try {
                                objValueOf = Boolean.valueOf(z);
                            } catch (IllegalArgumentException unused) {
                                objValueOf = obj;
                            }
                        } else {
                            g(bundleB, str4, strA, nv3Var2);
                            objValueOf = obj;
                        }
                    } catch (IllegalArgumentException unused2) {
                    }
                    arrayList.add(objValueOf);
                    r14 = i;
                    z2 = false;
                }
            }
            bundle.putAll(bundleB);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }
}
