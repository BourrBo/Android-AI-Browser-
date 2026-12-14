package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.zu3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;", "", "repetitionPenalty", "", "presencePenalty", "frequencyPenalty", "windowSize", "", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)V", "Lkotlin/jvm/JvmOverloads;", "getRepetitionPenalty", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPresencePenalty", "getFrequencyPenalty", "getWindowSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;)Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;", "equals", "", "other", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class RepetitionPenaltyConfig {
    private final Float frequencyPenalty;
    private final Float presencePenalty;
    private final Float repetitionPenalty;
    private final Integer windowSize;

    public RepetitionPenaltyConfig(Float f, Float f2, Float f3, Integer num) {
        this.repetitionPenalty = f;
        this.presencePenalty = f2;
        this.frequencyPenalty = f3;
        this.windowSize = num;
        if (f != null && f.floatValue() < 1.0f) {
            zu3.h("repetitionPenalty should be >= 1.0, but got ", f, ".");
            throw null;
        }
        if (num == null || num.intValue() >= 0) {
            return;
        }
        zu3.h("windowSize should be >= 0, but got ", num, ".");
        throw null;
    }

    public static /* synthetic */ RepetitionPenaltyConfig copy$default(RepetitionPenaltyConfig repetitionPenaltyConfig, Float f, Float f2, Float f3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            f = repetitionPenaltyConfig.repetitionPenalty;
        }
        if ((i & 2) != 0) {
            f2 = repetitionPenaltyConfig.presencePenalty;
        }
        if ((i & 4) != 0) {
            f3 = repetitionPenaltyConfig.frequencyPenalty;
        }
        if ((i & 8) != 0) {
            num = repetitionPenaltyConfig.windowSize;
        }
        return repetitionPenaltyConfig.copy(f, f2, f3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getRepetitionPenalty() {
        return this.repetitionPenalty;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getPresencePenalty() {
        return this.presencePenalty;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getFrequencyPenalty() {
        return this.frequencyPenalty;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getWindowSize() {
        return this.windowSize;
    }

    public final RepetitionPenaltyConfig copy(Float repetitionPenalty, Float presencePenalty, Float frequencyPenalty, Integer windowSize) {
        return new RepetitionPenaltyConfig(repetitionPenalty, presencePenalty, frequencyPenalty, windowSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepetitionPenaltyConfig)) {
            return false;
        }
        RepetitionPenaltyConfig repetitionPenaltyConfig = (RepetitionPenaltyConfig) other;
        return qp2.o(this.repetitionPenalty, repetitionPenaltyConfig.repetitionPenalty) && qp2.o(this.presencePenalty, repetitionPenaltyConfig.presencePenalty) && qp2.o(this.frequencyPenalty, repetitionPenaltyConfig.frequencyPenalty) && qp2.o(this.windowSize, repetitionPenaltyConfig.windowSize);
    }

    public final Float getFrequencyPenalty() {
        return this.frequencyPenalty;
    }

    public final Float getPresencePenalty() {
        return this.presencePenalty;
    }

    public final Float getRepetitionPenalty() {
        return this.repetitionPenalty;
    }

    public final Integer getWindowSize() {
        return this.windowSize;
    }

    public int hashCode() {
        Float f = this.repetitionPenalty;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.presencePenalty;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.frequencyPenalty;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Integer num = this.windowSize;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "RepetitionPenaltyConfig(repetitionPenalty=" + this.repetitionPenalty + ", presencePenalty=" + this.presencePenalty + ", frequencyPenalty=" + this.frequencyPenalty + ", windowSize=" + this.windowSize + ")";
    }

    public RepetitionPenaltyConfig(Float f) {
        this(f, null, null, null, 14, null);
    }

    public RepetitionPenaltyConfig(Float f, Float f2) {
        this(f, f2, null, null, 12, null);
    }

    public RepetitionPenaltyConfig(Float f, Float f2, Float f3) {
        this(f, f2, f3, null, 8, null);
    }

    public RepetitionPenaltyConfig() {
        this(null, null, null, null, 15, null);
    }

    public /* synthetic */ RepetitionPenaltyConfig(Float f, Float f2, Float f3, Integer num, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? null : f, (i & 2) != 0 ? null : f2, (i & 4) != 0 ? null : f3, (i & 8) != 0 ? null : num);
    }
}
