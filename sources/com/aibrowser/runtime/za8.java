package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class za8 {
    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static uy3 b(oz4 oz4Var) {
        int i = Integer.parseInt(oz4Var.H(Long.MAX_VALUE));
        long j = Long.parseLong(oz4Var.H(Long.MAX_VALUE));
        long j2 = Long.parseLong(oz4Var.H(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = Integer.parseInt(oz4Var.H(Long.MAX_VALUE));
        for (int i3 = 0; i3 < i2; i3++) {
            String strH = oz4Var.H(Long.MAX_VALUE);
            int iL0 = j06.l0(strH, ':', 0, 6);
            if (iL0 == -1) {
                lw.e("Unexpected header: ".concat(strH));
                return null;
            }
            String string = j06.K0(strH.substring(0, iL0)).toString();
            String strSubstring = strH.substring(iL0 + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new uy3(i, j, j2, new sy3(il3.Y(linkedHashMap)), null, null);
    }

    public static void c(uy3 uy3Var, nz4 nz4Var) {
        nz4Var.Z(uy3Var.a);
        nz4Var.writeByte(10);
        nz4Var.Z(uy3Var.b);
        nz4Var.writeByte(10);
        nz4Var.Z(uy3Var.c);
        nz4Var.writeByte(10);
        Set<Map.Entry> setEntrySet = uy3Var.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        nz4Var.Z(size);
        nz4Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                nz4Var.A((String) entry.getKey());
                nz4Var.A(":");
                nz4Var.A(str);
                nz4Var.writeByte(10);
            }
        }
    }
}
