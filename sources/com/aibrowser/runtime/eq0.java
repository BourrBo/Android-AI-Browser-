package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eq0 {
    public static final String a;
    public static final LinkedHashMap b;

    static {
        String str;
        String strL0 = is0.L0(qp2.W('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        a = strL0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listW = qp2.W("Boolean", "Z", "Char", "C", "Byte", "B", "Short", o94.l, "Int", "I", "Float", "F", "Long", "J", sb4.h0, o94.m);
        int iJ = vp2.j(0, listW.size() - 1, 2);
        if (iJ >= 0) {
            int i = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                str = a;
                sb.append(str);
                sb.append('/');
                sb.append((String) listW.get(i));
                int i2 = i + 1;
                linkedHashMap.put(sb.toString(), listW.get(i2));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append('/');
                linkedHashMap.put(ps4.n(sb2, (String) listW.get(i), "Array"), "[" + ((String) listW.get(i2)));
                if (i == iJ) {
                    break;
                } else {
                    i += 2;
                }
            }
            strL0 = str;
        }
        linkedHashMap.put(strL0 + "/Unit", "V");
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : qp2.W("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : qp2.W("Iterator", "Collection", wb4.n, "Set", "Map", "ListIterator")) {
            a(linkedHashMap, ps4.k("collections/", str3), "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i3 = 0; i3 < 23; i3++) {
            String strH = ps4.h(i3, "Function");
            StringBuilder sb3 = new StringBuilder();
            String str4 = a;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i3);
            a(linkedHashMap, strH, sb3.toString());
            a(linkedHashMap, "reflect/KFunction" + i3, str4 + "/reflect/KFunction");
        }
        for (String str5 : qp2.W("Char", "Byte", "Short", "Int", "Float", "Long", sb4.h0, "String", "Enum")) {
            a(linkedHashMap, str5 + ".Companion", a + "/jvm/internal/" + str5 + "CompanionObject");
        }
        b = linkedHashMap;
    }

    public static final void a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(a + '/' + str, hy5.u + str2 + ';');
    }

    public static final String b(String str) {
        str.getClass();
        String str2 = (String) b.get(str);
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder(hy5.u);
        String strReplace = str.replace('.', '$');
        strReplace.getClass();
        sb.append(strReplace);
        sb.append(';');
        return sb.toString();
    }
}
