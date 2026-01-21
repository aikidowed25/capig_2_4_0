/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/model/CustomSnippetRuleRecord;", "", "id", "", "description", "enabled", "", "last_updated", "expression", "snippet_name", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getEnabled", "()Z", "getExpression", "getId", "getLast_updated", "getSnippet_name", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CustomSnippetRuleRecord {
    @NotNull
    private final String id;
    @NotNull
    private final String description;
    private final boolean enabled;
    @NotNull
    private final String last_updated;
    @NotNull
    private final String expression;
    @NotNull
    private final String snippet_name;

    public CustomSnippetRuleRecord(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="description") @NotNull String description, @JsonProperty(value="enabled") boolean enabled, @JsonProperty(value="last_updated") @NotNull String last_updated, @JsonProperty(value="expression") @NotNull String expression, @JsonProperty(value="snippet_name") @NotNull String snippet_name) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)last_updated, (String)"last_updated");
        Intrinsics.checkNotNullParameter((Object)expression, (String)"expression");
        Intrinsics.checkNotNullParameter((Object)snippet_name, (String)"snippet_name");
        this.id = id;
        this.description = description;
        this.enabled = enabled;
        this.last_updated = last_updated;
        this.expression = expression;
        this.snippet_name = snippet_name;
    }

    public /* synthetic */ CustomSnippetRuleRecord(String string, String string2, boolean bl, String string3, String string4, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        if ((n & 0x10) != 0) {
            string4 = "";
        }
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        this(string, string2, bl, string3, string4, string5);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getLast_updated() {
        return this.last_updated;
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
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.description;
    }

    public final boolean component3() {
        return this.enabled;
    }

    @NotNull
    public final String component4() {
        return this.last_updated;
    }

    @NotNull
    public final String component5() {
        return this.expression;
    }

    @NotNull
    public final String component6() {
        return this.snippet_name;
    }

    @NotNull
    public final CustomSnippetRuleRecord copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="description") @NotNull String description, @JsonProperty(value="enabled") boolean enabled, @JsonProperty(value="last_updated") @NotNull String last_updated, @JsonProperty(value="expression") @NotNull String expression, @JsonProperty(value="snippet_name") @NotNull String snippet_name) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)last_updated, (String)"last_updated");
        Intrinsics.checkNotNullParameter((Object)expression, (String)"expression");
        Intrinsics.checkNotNullParameter((Object)snippet_name, (String)"snippet_name");
        return new CustomSnippetRuleRecord(id, description, enabled, last_updated, expression, snippet_name);
    }

    public static /* synthetic */ CustomSnippetRuleRecord copy$default(CustomSnippetRuleRecord customSnippetRuleRecord, String string, String string2, boolean bl, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = customSnippetRuleRecord.id;
        }
        if ((n & 2) != 0) {
            string2 = customSnippetRuleRecord.description;
        }
        if ((n & 4) != 0) {
            bl = customSnippetRuleRecord.enabled;
        }
        if ((n & 8) != 0) {
            string3 = customSnippetRuleRecord.last_updated;
        }
        if ((n & 0x10) != 0) {
            string4 = customSnippetRuleRecord.expression;
        }
        if ((n & 0x20) != 0) {
            string5 = customSnippetRuleRecord.snippet_name;
        }
        return customSnippetRuleRecord.copy(string, string2, bl, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "CustomSnippetRuleRecord(id=" + this.id + ", description=" + this.description + ", enabled=" + this.enabled + ", last_updated=" + this.last_updated + ", expression=" + this.expression + ", snippet_name=" + this.snippet_name + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.description.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + this.last_updated.hashCode();
        result2 = result2 * 31 + this.expression.hashCode();
        result2 = result2 * 31 + this.snippet_name.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomSnippetRuleRecord)) {
            return false;
        }
        CustomSnippetRuleRecord customSnippetRuleRecord = (CustomSnippetRuleRecord)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)customSnippetRuleRecord.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)customSnippetRuleRecord.description)) {
            return false;
        }
        if (this.enabled != customSnippetRuleRecord.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.last_updated, (Object)customSnippetRuleRecord.last_updated)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.expression, (Object)customSnippetRuleRecord.expression)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.snippet_name, (Object)customSnippetRuleRecord.snippet_name);
    }

    public CustomSnippetRuleRecord() {
        this(null, null, false, null, null, null, 63, null);
    }
}

