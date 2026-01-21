/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "", "schema", "", "engine", "(Ljava/lang/String;Ljava/lang/String;)V", "getEngine", "()Ljava/lang/String;", "getSchema", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "TemplateEngine", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class CustomSchema {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String schema;
    @NotNull
    private final String engine;

    public CustomSchema(@JsonProperty(value="SCHEMA_STRING") @NotNull String schema, @JsonProperty(value="ENGINE") @NotNull String engine) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        Intrinsics.checkNotNullParameter((Object)engine, (String)"engine");
        this.schema = schema;
        this.engine = engine;
    }

    public /* synthetic */ CustomSchema(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = TemplateEngine.CUSTOM.toString();
        }
        this(string, string2);
    }

    @NotNull
    public final String getSchema() {
        return this.schema;
    }

    @NotNull
    public final String getEngine() {
        return this.engine;
    }

    @NotNull
    public final String component1() {
        return this.schema;
    }

    @NotNull
    public final String component2() {
        return this.engine;
    }

    @NotNull
    public final CustomSchema copy(@JsonProperty(value="SCHEMA_STRING") @NotNull String schema, @JsonProperty(value="ENGINE") @NotNull String engine) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        Intrinsics.checkNotNullParameter((Object)engine, (String)"engine");
        return new CustomSchema(schema, engine);
    }

    public static /* synthetic */ CustomSchema copy$default(CustomSchema customSchema, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = customSchema.schema;
        }
        if ((n & 2) != 0) {
            string2 = customSchema.engine;
        }
        return customSchema.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "CustomSchema(schema=" + this.schema + ", engine=" + this.engine + ")";
    }

    public int hashCode() {
        int result = this.schema.hashCode();
        result = result * 31 + this.engine.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomSchema)) {
            return false;
        }
        CustomSchema customSchema = (CustomSchema)other;
        if (!Intrinsics.areEqual((Object)this.schema, (Object)customSchema.schema)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.engine, (Object)customSchema.engine);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "CUSTOM_SCHEMA_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema$TemplateEngine;", "", "(Ljava/lang/String;I)V", "JINJA", "CUSTOM", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class TemplateEngine
    extends Enum<TemplateEngine> {
        public static final /* enum */ TemplateEngine JINJA = new TemplateEngine();
        public static final /* enum */ TemplateEngine CUSTOM = new TemplateEngine();
        private static final /* synthetic */ TemplateEngine[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static TemplateEngine[] values() {
            return (TemplateEngine[])$VALUES.clone();
        }

        public static TemplateEngine valueOf(String value) {
            return Enum.valueOf(TemplateEngine.class, value);
        }

        @NotNull
        public static EnumEntries<TemplateEngine> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = templateEngineArray = new TemplateEngine[]{TemplateEngine.JINJA, TemplateEngine.CUSTOM};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

