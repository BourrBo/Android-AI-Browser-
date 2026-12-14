package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class m35 implements Serializable {
    public final Pattern k;

    public m35(int i, String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.k = patternCompile;
    }

    public static nl3 a(m35 m35Var, CharSequence charSequence) {
        m35Var.getClass();
        charSequence.getClass();
        Matcher matcher = m35Var.k.matcher(charSequence);
        matcher.getClass();
        if (matcher.find(0)) {
            return new nl3(matcher, charSequence);
        }
        return null;
    }

    public final nl3 b(int i, String str) {
        Matcher matcherRegion = this.k.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new nl3(matcherRegion, str);
        }
        return null;
    }

    public final nl3 c(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.k.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new nl3(matcher, charSequence);
        }
        return null;
    }

    public final boolean d(CharSequence charSequence) {
        charSequence.getClass();
        return this.k.matcher(charSequence).matches();
    }

    public final String e(CharSequence charSequence, String str) {
        charSequence.getClass();
        String strReplaceAll = this.k.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String f(String str, k82 k82Var) {
        str.getClass();
        nl3 nl3VarA = a(this, str);
        if (nl3VarA == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        do {
            sb.append((CharSequence) str, i, nl3VarA.b().k);
            sb.append((CharSequence) k82Var.A(nl3VarA));
            i = nl3VarA.b().l + 1;
            nl3VarA = nl3VarA.c();
            if (i >= length) {
                break;
            }
        } while (nl3VarA != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        return sb.toString();
    }

    public final String toString() {
        String string = this.k.toString();
        string.getClass();
        return string;
    }

    public m35(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.k = patternCompile;
    }
}
