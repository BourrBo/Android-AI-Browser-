package com.aibrowser.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ez3 {
    public static final ez3 k;
    public static final ez3 l;
    public static final ez3 m;
    public static final ez3 n;
    public static final ez3 o;
    public static final ez3 p;
    public static final ez3 q;
    public static final ez3 r;
    public static final /* synthetic */ ez3[] s;

    /* JADX INFO: Fake field, exist only in values array */
    ez3 EF1;

    static {
        ez3 ez3Var = new ez3("FROM_IDE", 0);
        ez3 ez3Var2 = new ez3("FROM_BACKEND", 1);
        ez3 ez3Var3 = new ez3("FROM_TEST", 2);
        ez3 ez3Var4 = new ez3("FROM_BUILTINS", 3);
        k = ez3Var4;
        ez3 ez3Var5 = new ez3("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        ez3 ez3Var6 = new ez3("WHEN_CHECK_OVERRIDES", 5);
        ez3 ez3Var7 = new ez3("FOR_SCRIPT", 6);
        ez3 ez3Var8 = new ez3("FROM_REFLECTION", 7);
        l = ez3Var8;
        ez3 ez3Var9 = new ez3("WHEN_RESOLVE_DECLARATION", 8);
        ez3 ez3Var10 = new ez3("WHEN_GET_DECLARATION_SCOPE", 9);
        ez3 ez3Var11 = new ez3("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        ez3 ez3Var12 = new ez3("FOR_ALREADY_TRACKED", 11);
        m = ez3Var12;
        ez3 ez3Var13 = new ez3("WHEN_GET_ALL_DESCRIPTORS", 12);
        n = ez3Var13;
        ez3 ez3Var14 = new ez3("WHEN_TYPING", 13);
        ez3 ez3Var15 = new ez3("WHEN_GET_SUPER_MEMBERS", 14);
        o = ez3Var15;
        ez3 ez3Var16 = new ez3("FOR_NON_TRACKED_SCOPE", 15);
        p = ez3Var16;
        ez3 ez3Var17 = new ez3("FROM_SYNTHETIC_SCOPE", 16);
        ez3 ez3Var18 = new ez3("FROM_DESERIALIZATION", 17);
        q = ez3Var18;
        ez3 ez3Var19 = new ez3("FROM_JAVA_LOADER", 18);
        r = ez3Var19;
        s = new ez3[]{ez3Var, ez3Var2, ez3Var3, ez3Var4, ez3Var5, ez3Var6, ez3Var7, ez3Var8, ez3Var9, ez3Var10, ez3Var11, ez3Var12, ez3Var13, ez3Var14, ez3Var15, ez3Var16, ez3Var17, ez3Var18, ez3Var19, new ez3("WHEN_GET_LOCAL_VARIABLE", 19), new ez3("WHEN_FIND_BY_FQNAME", 20), new ez3("WHEN_GET_COMPANION_OBJECT", 21), new ez3("FOR_DEFAULT_IMPORTS", 22)};
    }

    public static ez3 valueOf(String str) {
        return (ez3) Enum.valueOf(ez3.class, str);
    }

    public static ez3[] values() {
        return (ez3[]) s.clone();
    }
}
