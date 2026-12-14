package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class do0 {
    public static final Map b;
    public static final Map c;
    public co0 a;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(26);
        linkedHashMap.put(new co0(1), "hstem");
        linkedHashMap.put(new co0(3), "vstem");
        linkedHashMap.put(new co0(4), "vmoveto");
        linkedHashMap.put(new co0(5), "rlineto");
        linkedHashMap.put(new co0(6), "hlineto");
        linkedHashMap.put(new co0(7), "vlineto");
        linkedHashMap.put(new co0(8), "rrcurveto");
        linkedHashMap.put(new co0(9), "closepath");
        linkedHashMap.put(new co0(10), "callsubr");
        linkedHashMap.put(new co0(11), "return");
        linkedHashMap.put(new co0(12), "escape");
        linkedHashMap.put(new co0(12, 0), "dotsection");
        linkedHashMap.put(new co0(12, 1), "vstem3");
        linkedHashMap.put(new co0(12, 2), "hstem3");
        linkedHashMap.put(new co0(12, 6), "seac");
        linkedHashMap.put(new co0(12, 7), "sbw");
        linkedHashMap.put(new co0(12, 12), "div");
        linkedHashMap.put(new co0(12, 16), "callothersubr");
        linkedHashMap.put(new co0(12, 17), "pop");
        linkedHashMap.put(new co0(12, 33), "setcurrentpoint");
        linkedHashMap.put(new co0(13), "hsbw");
        linkedHashMap.put(new co0(14), "endchar");
        linkedHashMap.put(new co0(21), "rmoveto");
        linkedHashMap.put(new co0(22), "hmoveto");
        linkedHashMap.put(new co0(30), "vhcurveto");
        linkedHashMap.put(new co0(31), "hvcurveto");
        b = Collections.unmodifiableMap(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(48);
        linkedHashMap2.put(new co0(1), "hstem");
        linkedHashMap2.put(new co0(3), "vstem");
        linkedHashMap2.put(new co0(4), "vmoveto");
        linkedHashMap2.put(new co0(5), "rlineto");
        linkedHashMap2.put(new co0(6), "hlineto");
        linkedHashMap2.put(new co0(7), "vlineto");
        linkedHashMap2.put(new co0(8), "rrcurveto");
        linkedHashMap2.put(new co0(10), "callsubr");
        linkedHashMap2.put(new co0(11), "return");
        linkedHashMap2.put(new co0(12), "escape");
        linkedHashMap2.put(new co0(12, 3), "and");
        linkedHashMap2.put(new co0(12, 4), "or");
        linkedHashMap2.put(new co0(12, 5), "not");
        linkedHashMap2.put(new co0(12, 9), "abs");
        linkedHashMap2.put(new co0(12, 10), "add");
        linkedHashMap2.put(new co0(12, 11), "sub");
        linkedHashMap2.put(new co0(12, 12), "div");
        linkedHashMap2.put(new co0(12, 14), "neg");
        linkedHashMap2.put(new co0(12, 15), "eq");
        linkedHashMap2.put(new co0(12, 18), "drop");
        linkedHashMap2.put(new co0(12, 20), "put");
        linkedHashMap2.put(new co0(12, 21), "get");
        linkedHashMap2.put(new co0(12, 22), "ifelse");
        linkedHashMap2.put(new co0(12, 23), "random");
        linkedHashMap2.put(new co0(12, 24), "mul");
        linkedHashMap2.put(new co0(12, 26), "sqrt");
        linkedHashMap2.put(new co0(12, 27), "dup");
        linkedHashMap2.put(new co0(12, 28), "exch");
        linkedHashMap2.put(new co0(12, 29), "index");
        linkedHashMap2.put(new co0(12, 30), "roll");
        linkedHashMap2.put(new co0(12, 34), "hflex");
        linkedHashMap2.put(new co0(12, 35), "flex");
        linkedHashMap2.put(new co0(12, 36), "hflex1");
        linkedHashMap2.put(new co0(12, 37), "flex1");
        linkedHashMap2.put(new co0(14), "endchar");
        linkedHashMap2.put(new co0(18), "hstemhm");
        linkedHashMap2.put(new co0(19), "hintmask");
        linkedHashMap2.put(new co0(20), "cntrmask");
        linkedHashMap2.put(new co0(21), "rmoveto");
        linkedHashMap2.put(new co0(22), "hmoveto");
        linkedHashMap2.put(new co0(23), "vstemhm");
        linkedHashMap2.put(new co0(24), "rcurveline");
        linkedHashMap2.put(new co0(25), "rlinecurve");
        linkedHashMap2.put(new co0(26), "vvcurveto");
        linkedHashMap2.put(new co0(27), "hhcurveto");
        linkedHashMap2.put(new co0(28), "shortint");
        linkedHashMap2.put(new co0(29), "callgsubr");
        linkedHashMap2.put(new co0(30), "vhcurveto");
        linkedHashMap2.put(new co0(31), "hvcurveto");
        c = Collections.unmodifiableMap(linkedHashMap2);
    }

    public do0(int i) {
        this.a = new co0(i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof do0) {
            return this.a.equals(((do0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = (String) c.get(this.a);
        if (str == null) {
            str = (String) b.get(this.a);
        }
        if (str != null) {
            return str.concat("|");
        }
        return Arrays.toString(this.a.a) + '|';
    }

    public do0(int i, int i2) {
        this.a = new co0(i, i2);
    }
}
