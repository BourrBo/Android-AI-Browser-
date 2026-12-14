package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.zu3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u0002\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;", "", "noRepeatNgramSize", "", "windowSize", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lkotlin/jvm/JvmOverloads;", "getNoRepeatNgramSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWindowSize", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;", "equals", "", "other", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class NoRepeatNgramConfig {
    private final Integer noRepeatNgramSize;
    private final Integer windowSize;

    public NoRepeatNgramConfig(Integer num, Integer num2) {
        this.noRepeatNgramSize = num;
        this.windowSize = num2;
        if (num != null && num.intValue() < 0) {
            zu3.h("noRepeatNgramSize should be >= 0, but got ", num, ".");
            throw null;
        }
        if (num2 == null || num2.intValue() >= 0) {
            return;
        }
        zu3.h("windowSize should be >= 0, but got ", num2, ".");
        throw null;
    }

    public static /* synthetic */ NoRepeatNgramConfig copy$default(NoRepeatNgramConfig noRepeatNgramConfig, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = noRepeatNgramConfig.noRepeatNgramSize;
        }
        if ((i & 2) != 0) {
            num2 = noRepeatNgramConfig.windowSize;
        }
        return noRepeatNgramConfig.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getNoRepeatNgramSize() {
        return this.noRepeatNgramSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWindowSize() {
        return this.windowSize;
    }

    public final NoRepeatNgramConfig copy(Integer noRepeatNgramSize, Integer windowSize) {
        return new NoRepeatNgramConfig(noRepeatNgramSize, windowSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoRepeatNgramConfig)) {
            return false;
        }
        NoRepeatNgramConfig noRepeatNgramConfig = (NoRepeatNgramConfig) other;
        return qp2.o(this.noRepeatNgramSize, noRepeatNgramConfig.noRepeatNgramSize) && qp2.o(this.windowSize, noRepeatNgramConfig.windowSize);
    }

    public final Integer getNoRepeatNgramSize() {
        return this.noRepeatNgramSize;
    }

    public final Integer getWindowSize() {
        return this.windowSize;
    }

    public int hashCode() {
        Integer num = this.noRepeatNgramSize;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.windowSize;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "NoRepeatNgramConfig(noRepeatNgramSize=" + this.noRepeatNgramSize + ", windowSize=" + this.windowSize + ")";
    }

    public NoRepeatNgramConfig(Integer num) {
        this(num, null, 2, null);
    }

    public NoRepeatNgramConfig() {
        this(null, null, 3, null);
    }

    public /* synthetic */ NoRepeatNgramConfig(Integer num, Integer num2, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
