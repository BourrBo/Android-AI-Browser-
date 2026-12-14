package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.qp2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/google/ai/edge/litertlm/EmbeddingOptions;", "", "normalize", "", "insertSpecialTokens", "outputSize", "", "visionTokensPerImage", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lkotlin/jvm/JvmOverloads;", "getNormalize", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInsertSpecialTokens", "getOutputSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVisionTokensPerImage", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/ai/edge/litertlm/EmbeddingOptions;", "equals", "other", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class EmbeddingOptions {
    private final Boolean insertSpecialTokens;
    private final Boolean normalize;
    private final Integer outputSize;
    private final Integer visionTokensPerImage;

    public /* synthetic */ EmbeddingOptions(Boolean bool, Boolean bool2, Integer num, Integer num2, int i, ea1 ea1Var) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }

    public static /* synthetic */ EmbeddingOptions copy$default(EmbeddingOptions embeddingOptions, Boolean bool, Boolean bool2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = embeddingOptions.normalize;
        }
        if ((i & 2) != 0) {
            bool2 = embeddingOptions.insertSpecialTokens;
        }
        if ((i & 4) != 0) {
            num = embeddingOptions.outputSize;
        }
        if ((i & 8) != 0) {
            num2 = embeddingOptions.visionTokensPerImage;
        }
        return embeddingOptions.copy(bool, bool2, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getNormalize() {
        return this.normalize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getInsertSpecialTokens() {
        return this.insertSpecialTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getOutputSize() {
        return this.outputSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getVisionTokensPerImage() {
        return this.visionTokensPerImage;
    }

    public final EmbeddingOptions copy(Boolean normalize, Boolean insertSpecialTokens, Integer outputSize, Integer visionTokensPerImage) {
        return new EmbeddingOptions(normalize, insertSpecialTokens, outputSize, visionTokensPerImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmbeddingOptions)) {
            return false;
        }
        EmbeddingOptions embeddingOptions = (EmbeddingOptions) other;
        return qp2.o(this.normalize, embeddingOptions.normalize) && qp2.o(this.insertSpecialTokens, embeddingOptions.insertSpecialTokens) && qp2.o(this.outputSize, embeddingOptions.outputSize) && qp2.o(this.visionTokensPerImage, embeddingOptions.visionTokensPerImage);
    }

    public final Boolean getInsertSpecialTokens() {
        return this.insertSpecialTokens;
    }

    public final Boolean getNormalize() {
        return this.normalize;
    }

    public final Integer getOutputSize() {
        return this.outputSize;
    }

    public final Integer getVisionTokensPerImage() {
        return this.visionTokensPerImage;
    }

    public int hashCode() {
        Boolean bool = this.normalize;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.insertSpecialTokens;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.outputSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.visionTokensPerImage;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "EmbeddingOptions(normalize=" + this.normalize + ", insertSpecialTokens=" + this.insertSpecialTokens + ", outputSize=" + this.outputSize + ", visionTokensPerImage=" + this.visionTokensPerImage + ")";
    }

    public EmbeddingOptions(Boolean bool) {
        this(bool, null, null, null, 14, null);
    }

    public EmbeddingOptions(Boolean bool, Boolean bool2) {
        this(bool, bool2, null, null, 12, null);
    }

    public EmbeddingOptions(Boolean bool, Boolean bool2, Integer num) {
        this(bool, bool2, num, null, 8, null);
    }

    public EmbeddingOptions(Boolean bool, Boolean bool2, Integer num, Integer num2) {
        this.normalize = bool;
        this.insertSpecialTokens = bool2;
        this.outputSize = num;
        this.visionTokensPerImage = num2;
    }

    public EmbeddingOptions() {
        this(null, null, null, null, 15, null);
    }
}
