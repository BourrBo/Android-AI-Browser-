package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ng0 {
    public static final LinkedHashMap c = new LinkedHashMap(52);
    public static final LinkedHashMap d = new LinkedHashMap(52);
    public mg0 a;
    public String b;

    static {
        a(new mg0(0), "version");
        a(new mg0(1), "Notice");
        a(new mg0(12, 0), "Copyright");
        a(new mg0(2), "FullName");
        a(new mg0(3), "FamilyName");
        a(new mg0(4), "Weight");
        a(new mg0(12, 1), "isFixedPitch");
        a(new mg0(12, 2), "ItalicAngle");
        a(new mg0(12, 3), "UnderlinePosition");
        a(new mg0(12, 4), "UnderlineThickness");
        a(new mg0(12, 5), "PaintType");
        a(new mg0(12, 6), "CharstringType");
        a(new mg0(12, 7), "FontMatrix");
        a(new mg0(13), "UniqueID");
        a(new mg0(5), "FontBBox");
        a(new mg0(12, 8), "StrokeWidth");
        a(new mg0(14), "XUID");
        a(new mg0(15), "charset");
        a(new mg0(16), "Encoding");
        a(new mg0(17), "CharStrings");
        a(new mg0(18), hy5.l);
        a(new mg0(12, 20), "SyntheticBase");
        a(new mg0(12, 21), "PostScript");
        a(new mg0(12, 22), "BaseFontName");
        a(new mg0(12, 23), "BaseFontBlend");
        a(new mg0(12, 30), "ROS");
        a(new mg0(12, 31), "CIDFontVersion");
        a(new mg0(12, 32), "CIDFontRevision");
        a(new mg0(12, 33), "CIDFontType");
        a(new mg0(12, 34), "CIDCount");
        a(new mg0(12, 35), "UIDBase");
        a(new mg0(12, 36), "FDArray");
        a(new mg0(12, 37), "FDSelect");
        a(new mg0(12, 38), "FontName");
        a(new mg0(6), "BlueValues");
        a(new mg0(7), "OtherBlues");
        a(new mg0(8), "FamilyBlues");
        a(new mg0(9), "FamilyOtherBlues");
        a(new mg0(12, 9), "BlueScale");
        a(new mg0(12, 10), "BlueShift");
        a(new mg0(12, 11), "BlueFuzz");
        a(new mg0(10), "StdHW");
        a(new mg0(11), "StdVW");
        a(new mg0(12, 12), "StemSnapH");
        a(new mg0(12, 13), "StemSnapV");
        a(new mg0(12, 14), "ForceBold");
        a(new mg0(12, 15), "LanguageGroup");
        a(new mg0(12, 16), "ExpansionFactor");
        a(new mg0(12, 17), "initialRandomSeed");
        a(new mg0(19), "Subrs");
        a(new mg0(20), "defaultWidthX");
        a(new mg0(21), "nominalWidthX");
    }

    public static void a(mg0 mg0Var, String str) {
        ng0 ng0Var = new ng0();
        ng0Var.a = mg0Var;
        ng0Var.b = str;
        c.put(mg0Var, ng0Var);
        d.put(str, ng0Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ng0) {
            return this.a.equals(((ng0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a.a);
    }

    public final String toString() {
        return this.b;
    }
}
