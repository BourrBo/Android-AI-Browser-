package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.he;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.sm8;
import com.aibrowser.runtime.ut1;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/ai/edge/litertlm/ResponseFormat;", "", "type", "Lcom/google/ai/edge/litertlm/ResponseFormat$Type;", "schemaOrPattern", "", "<init>", "(Lcom/google/ai/edge/litertlm/ResponseFormat$Type;Ljava/lang/String;)V", "getType", "()Lcom/google/ai/edge/litertlm/ResponseFormat$Type;", "getSchemaOrPattern", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "Companion", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ResponseFormat {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String schemaOrPattern;
    private final Type type;

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/ai/edge/litertlm/ResponseFormat$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "REGEX", "JSON_OBJECT", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public enum Type {
        REGEX(1),
        JSON_OBJECT(2);

        private static final /* synthetic */ ut1 $ENTRIES = he.W(values());
        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static ut1 getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public ResponseFormat(Type type, String str) {
        type.getClass();
        str.getClass();
        this.type = type;
        this.schemaOrPattern = str;
    }

    public static /* synthetic */ ResponseFormat copy$default(ResponseFormat responseFormat, Type type, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            type = responseFormat.type;
        }
        if ((i & 2) != 0) {
            str = responseFormat.schemaOrPattern;
        }
        return responseFormat.copy(type, str);
    }

    public static final ResponseFormat json(String str) {
        return INSTANCE.json(str);
    }

    public static final ResponseFormat regex(String str) {
        return INSTANCE.regex(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSchemaOrPattern() {
        return this.schemaOrPattern;
    }

    public final ResponseFormat copy(Type type, String schemaOrPattern) {
        type.getClass();
        schemaOrPattern.getClass();
        return new ResponseFormat(type, schemaOrPattern);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseFormat)) {
            return false;
        }
        ResponseFormat responseFormat = (ResponseFormat) other;
        return this.type == responseFormat.type && qp2.o(this.schemaOrPattern, responseFormat.schemaOrPattern);
    }

    public final String getSchemaOrPattern() {
        return this.schemaOrPattern;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.schemaOrPattern.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "ResponseFormat(type=" + this.type + ", schemaOrPattern=" + this.schemaOrPattern + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\"\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0007b\u0002\b\bJ\u0014\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0007b\u0002\b\b¨\u0006\f"}, d2 = {"Lcom/google/ai/edge/litertlm/ResponseFormat$Companion;", "", "<init>", "()V", "json", "Lcom/google/ai/edge/litertlm/ResponseFormat;", "schema", "", "Lkotlin/jvm/JvmStatic;", "", "regex", "pattern", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(ea1 ea1Var) {
            this();
        }

        public final ResponseFormat json(String schema) {
            schema.getClass();
            try {
                sm8.b(schema);
                return new ResponseFormat(Type.JSON_OBJECT, schema);
            } catch (Exception e) {
                throw new IllegalArgumentException(ps4.k("Invalid JSON schema string: ", e.getMessage()), e);
            }
        }

        public final ResponseFormat regex(String pattern) {
            pattern.getClass();
            return new ResponseFormat(Type.REGEX, pattern);
        }

        private Companion() {
        }

        public final ResponseFormat json(Map<String, ? extends Object> schema) {
            schema.getClass();
            return json(JsonConvertersKt.toJsonObject(schema).toString());
        }
    }

    public static final ResponseFormat json(Map<String, ? extends Object> map) {
        return INSTANCE.json(map);
    }
}
