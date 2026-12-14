package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ih5 {
    public static final Set a = ix.f1(new String[]{"the", "and", "for", "that", "with", "from", "this", "what", "when", "where"});

    public static Set a(String str) {
        List listV;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        patternCompile.getClass();
        j06.y0(0);
        Matcher matcher = patternCompile.matcher(lowerCase);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(lowerCase.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(lowerCase.subSequence(iEnd, lowerCase.length()).toString());
            listV = arrayList;
        } else {
            listV = qp2.V(lowerCase.toString());
        }
        ez1 ez1Var = new ez1(new fz1(new os0(listV, (byte) 0), true, new uc5((byte) 15)));
        if (!ez1Var.hasNext()) {
            return sq1.k;
        }
        Object next = ez1Var.next();
        if (!ez1Var.hasNext()) {
            return hw2.w(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (ez1Var.hasNext()) {
            linkedHashSet.add(ez1Var.next());
        }
        return linkedHashSet;
    }
}
