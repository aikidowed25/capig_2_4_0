/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.vertx.core.json.Json
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.json.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/model/CustomSnippetRuleRecordOutput;", "", "description", "", "enabled", "", "expression", "snippet_name", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getEnabled", "()Z", "getExpression", "getSnippet_name", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toJson", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CustomSnippetRuleRecordOutput {
    @NotNull
    private final String description;
    private final boolean enabled;
    @NotNull
    private final String expression;
    @NotNull
    private final String snippet_name;

    public CustomSnippetRuleRecordOutput(@JsonProperty(value="description") @NotNull String description, @JsonProperty(value="enabled") boolean enabled, @JsonProperty(value="expression") @NotNull String expression, @JsonProperty(value="snippet_name") @NotNull String snippet_name) {
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)expression, (String)"expression");
        Intrinsics.checkNotNullParameter((Object)snippet_name, (String)"snippet_name");
        this.description = description;
        this.enabled = enabled;
        this.expression = expression;
        this.snippet_name = snippet_name;
    }

    public /* synthetic */ CustomSnippetRuleRecordOutput(String string, boolean bl, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        this(string, bl, string2, string3);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getExpression() {
        return this.expression;
    }

    @NotNull
    public final String getSnippet_name() {
        return this.snippet_name;
    }

    @NotNull
    public final String toJson() {
        String string = Json.CODEC.toString((Object)this);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    @NotNull
    public final String component1() {
        return this.description;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final String component3() {
        return this.expression;
    }

    @NotNull
    public final String component4() {
        return this.snippet_name;
    }

    @NotNull
    public final CustomSnippetRuleRecordOutput copy(@JsonProperty(value="description") @NotNull String description, @JsonProperty(value="enabled") boolean enabled, @JsonProperty(value="expression") @NotNull String expression, @JsonProperty(value="snippet_name") @NotNull String snippet_name) {
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)expression, (String)"expression");
        Intrinsics.checkNotNullParameter((Object)snippet_name, (String)"snippet_name");
        return new CustomSnippetRuleRecordOutput(description, enabled, expression, snippet_name);
    }

    public static /* synthetic */ CustomSnippetRuleRecordOutput copy$default(CustomSnippetRuleRecordOutput customSnippetRuleRecordOutput, String string, boolean bl, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = customSnippetRuleRecordOutput.description;
        }
        if ((n & 2) != 0) {
            bl = customSnippetRuleRecordOutput.enabled;
        }
        if ((n & 4) != 0) {
            string2 = customSnippetRuleRecordOutput.expression;
        }
        if ((n & 8) != 0) {
            string3 = customSnippetRuleRecordOutput.snippet_name;
        }
        return customSnippetRuleRecordOutput.copy(string, bl, string2, string3);
    }

    @NotNull
    public String toString() {
        return "CustomSnippetRuleRecordOutput(description=" + this.description + ", enabled=" + this.enabled + ", expression=" + this.expression + ", snippet_name=" + this.snippet_name + ")";
    }

    public int hashCode() {
        int result2 = this.description.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + this.expression.hashCode();
        result2 = result2 * 31 + this.snippet_name.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomSnippetRuleRecordOutput)) {
            return false;
        }
        CustomSnippetRuleRecordOutput customSnippetRuleRecordOutput = (CustomSnippetRuleRecordOutput)other;
        if (!Intrinsics.areEqual((Object)this.description, (Object)customSnippetRuleRecordOutput.description)) {
            return false;
        }
        if (this.enabled != customSnippetRuleRecordOutput.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expression, (Object)customSnippetRuleRecordOutput.expression)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.snippet_name, (Object)customSnippetRuleRecordOutput.snippet_name);
    }

    public CustomSnippetRuleRecordOutput() {
        this(null, false, null, null, 15, null);
    }
}

