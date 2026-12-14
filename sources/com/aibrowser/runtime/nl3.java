package com.aibrowser.runtime;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nl3 implements kl3 {
    public final Matcher a;
    public final CharSequence b;
    public final ml3 c;
    public ll3 d;

    public nl3(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new ml3(this);
    }

    public final List a() {
        ll3 ll3Var = this.d;
        if (ll3Var != null) {
            return ll3Var;
        }
        ll3 ll3Var2 = new ll3(this);
        this.d = ll3Var2;
        return ll3Var2;
    }

    public final yn2 b() {
        Matcher matcher = this.a;
        return et2.R(matcher.start(), matcher.end());
    }

    public final nl3 c() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        if (matcher2.find(iEnd)) {
            return new nl3(matcher2, charSequence);
        }
        return null;
    }
}
