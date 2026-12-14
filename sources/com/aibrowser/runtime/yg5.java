package com.aibrowser.runtime;

import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yg5 {
    public static final yg5 k;
    public static final /* synthetic */ yg5[] l;
    public static final /* synthetic */ wt1 m;

    static {
        yg5 yg5Var = new yg5("AUTO", 0);
        k = yg5Var;
        yg5[] yg5VarArr = {yg5Var, new yg5("ALL", 1), new yg5("ENGLISH", 2), new yg5("HINDI", 3), new yg5("SPANISH", 4), new yg5("FRENCH", 5), new yg5("GERMAN", 6), new yg5("PORTUGUESE", 7)};
        l = yg5VarArr;
        m = new wt1(yg5VarArr);
    }

    public static String a(yg5 yg5Var) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        yg5Var.getClass();
        switch (yg5Var.ordinal()) {
            case 0:
                String languageTag = locale.toLanguageTag();
                if (!j06.o0(languageTag)) {
                    return languageTag;
                }
            case 1:
                return "all";
            case 2:
                return "en";
            case 3:
                return "hi";
            case 4:
                return "es";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "fr";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "de";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "pt";
            default:
                bv1.p();
                return null;
        }
    }

    public static yg5 valueOf(String str) {
        return (yg5) Enum.valueOf(yg5.class, str);
    }

    public static yg5[] values() {
        return (yg5[]) l.clone();
    }
}
