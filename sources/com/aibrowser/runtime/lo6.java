package com.aibrowser.runtime;

import java.time.DateTimeException;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lo6 {
    public static final o36 a = new o36(new nq4((byte) 29));
    public static final o36 b = new o36(new jo6((byte) 0));
    public static final o36 c = new o36(new jo6((byte) 1));

    public static final eo6 a(String str, DateTimeFormatter dateTimeFormatter) {
        try {
            return new eo6((ZoneOffset) dateTimeFormatter.parse(str, new ko6()));
        } catch (DateTimeException e) {
            throw new h81(e);
        }
    }
}
