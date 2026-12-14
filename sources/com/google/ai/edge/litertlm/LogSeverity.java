package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.he;
import com.aibrowser.runtime.ut1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/ai/edge/litertlm/LogSeverity;", "", "severity", "", "<init>", "(Ljava/lang/String;II)V", "getSeverity", "()I", "VERBOSE", "DEBUG", "INFO", "WARNING", "ERROR", "FATAL", "INFINITY", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum LogSeverity {
    VERBOSE(0),
    DEBUG(1),
    INFO(2),
    WARNING(3),
    ERROR(4),
    FATAL(5),
    INFINITY(1000);

    private static final /* synthetic */ ut1 $ENTRIES = he.W(values());
    private final int severity;

    LogSeverity(int i) {
        this.severity = i;
    }

    public static ut1 getEntries() {
        return $ENTRIES;
    }

    public final int getSeverity() {
        return this.severity;
    }
}
