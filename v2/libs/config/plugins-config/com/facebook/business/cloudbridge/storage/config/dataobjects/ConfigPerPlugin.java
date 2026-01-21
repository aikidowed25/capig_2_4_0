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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003\u0012\b\b\u0003\u0010\n\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003Jc\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigPerPlugin;", "", "solutionType", "", "solutionName", "humanReadableName", "namespace", "catalog", "operator", "status", "description", "imageUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCatalog", "()Ljava/lang/String;", "getDescription", "getHumanReadableName", "getImageUrl", "getNamespace", "getOperator", "getSolutionName", "getSolutionType", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.plugins-config.jar-java17"})
public final class ConfigPerPlugin {
    @NotNull
    private final String solutionType;
    @NotNull
    private final String solutionName;
    @NotNull
    private final String humanReadableName;
    @NotNull
    private final String namespace;
    @NotNull
    private final String catalog;
    @NotNull
    private final String operator;
    @NotNull
    private final String status;
    @NotNull
    private final String description;
    @NotNull
    private final String imageUrl;

    public ConfigPerPlugin(@JsonProperty(value="SOLUTION_TYPE") @NotNull String solutionType, @JsonProperty(value="SOLUTION_NAME") @NotNull String solutionName, @JsonProperty(value="HUMAN_READABLE_NAME") @NotNull String humanReadableName, @JsonProperty(value="NAMESPACE") @NotNull String namespace, @JsonProperty(value="CATALOG") @NotNull String catalog, @JsonProperty(value="OPERATOR") @NotNull String operator, @JsonProperty(value="STATUS") @NotNull String status, @JsonProperty(value="DESCRIPTION") @NotNull String description, @JsonProperty(value="IMAGE_URL") @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)humanReadableName, (String)"humanReadableName");
        Intrinsics.checkNotNullParameter((Object)namespace, (String)"namespace");
        Intrinsics.checkNotNullParameter((Object)catalog, (String)"catalog");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)imageUrl, (String)"imageUrl");
        this.solutionType = solutionType;
        this.solutionName = solutionName;
        this.humanReadableName = humanReadableName;
        this.namespace = namespace;
        this.catalog = catalog;
        this.operator = operator;
        this.status = status;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public /* synthetic */ ConfigPerPlugin(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            string3 = "";
        }
        if ((n & 8) != 0) {
            string4 = "";
        }
        if ((n & 0x10) != 0) {
            string5 = "";
        }
        if ((n & 0x20) != 0) {
            string6 = "";
        }
        if ((n & 0x40) != 0) {
            string7 = "UNINSTALLED";
        }
        if ((n & 0x80) != 0) {
            string8 = "";
        }
        if ((n & 0x100) != 0) {
            string9 = "https://gw.alipayobjects.com/zos/rmsportal/JiqGstEfoWAOHiTxclqi.png";
        }
        this(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @NotNull
    public final String getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getSolutionName() {
        return this.solutionName;
    }

    @NotNull
    public final String getHumanReadableName() {
        return this.humanReadableName;
    }

    @NotNull
    public final String getNamespace() {
        return this.namespace;
    }

    @NotNull
    public final String getCatalog() {
        return this.catalog;
    }

    @NotNull
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String component1() {
        return this.solutionType;
    }

    @NotNull
    public final String component2() {
        return this.solutionName;
    }

    @NotNull
    public final String component3() {
        return this.humanReadableName;
    }

    @NotNull
    public final String component4() {
        return this.namespace;
    }

    @NotNull
    public final String component5() {
        return this.catalog;
    }

    @NotNull
    public final String component6() {
        return this.operator;
    }

    @NotNull
    public final String component7() {
        return this.status;
    }

    @NotNull
    public final String component8() {
        return this.description;
    }

    @NotNull
    public final String component9() {
        return this.imageUrl;
    }

    @NotNull
    public final ConfigPerPlugin copy(@JsonProperty(value="SOLUTION_TYPE") @NotNull String solutionType, @JsonProperty(value="SOLUTION_NAME") @NotNull String solutionName, @JsonProperty(value="HUMAN_READABLE_NAME") @NotNull String humanReadableName, @JsonProperty(value="NAMESPACE") @NotNull String namespace, @JsonProperty(value="CATALOG") @NotNull String catalog, @JsonProperty(value="OPERATOR") @NotNull String operator, @JsonProperty(value="STATUS") @NotNull String status, @JsonProperty(value="DESCRIPTION") @NotNull String description, @JsonProperty(value="IMAGE_URL") @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)humanReadableName, (String)"humanReadableName");
        Intrinsics.checkNotNullParameter((Object)namespace, (String)"namespace");
        Intrinsics.checkNotNullParameter((Object)catalog, (String)"catalog");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)imageUrl, (String)"imageUrl");
        return new ConfigPerPlugin(solutionType, solutionName, humanReadableName, namespace, catalog, operator, status, description, imageUrl);
    }

    public static /* synthetic */ ConfigPerPlugin copy$default(ConfigPerPlugin configPerPlugin, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, Object object) {
        if ((n & 1) != 0) {
            string = configPerPlugin.solutionType;
        }
        if ((n & 2) != 0) {
            string2 = configPerPlugin.solutionName;
        }
        if ((n & 4) != 0) {
            string3 = configPerPlugin.humanReadableName;
        }
        if ((n & 8) != 0) {
            string4 = configPerPlugin.namespace;
        }
        if ((n & 0x10) != 0) {
            string5 = configPerPlugin.catalog;
        }
        if ((n & 0x20) != 0) {
            string6 = configPerPlugin.operator;
        }
        if ((n & 0x40) != 0) {
            string7 = configPerPlugin.status;
        }
        if ((n & 0x80) != 0) {
            string8 = configPerPlugin.description;
        }
        if ((n & 0x100) != 0) {
            string9 = configPerPlugin.imageUrl;
        }
        return configPerPlugin.copy(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @NotNull
    public String toString() {
        return "ConfigPerPlugin(solutionType=" + this.solutionType + ", solutionName=" + this.solutionName + ", humanReadableName=" + this.humanReadableName + ", namespace=" + this.namespace + ", catalog=" + this.catalog + ", operator=" + this.operator + ", status=" + this.status + ", description=" + this.description + ", imageUrl=" + this.imageUrl + ")";
    }

    public int hashCode() {
        int result = this.solutionType.hashCode();
        result = result * 31 + this.solutionName.hashCode();
        result = result * 31 + this.humanReadableName.hashCode();
        result = result * 31 + this.namespace.hashCode();
        result = result * 31 + this.catalog.hashCode();
        result = result * 31 + this.operator.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + this.description.hashCode();
        result = result * 31 + this.imageUrl.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigPerPlugin)) {
            return false;
        }
        ConfigPerPlugin configPerPlugin = (ConfigPerPlugin)other;
        if (!Intrinsics.areEqual((Object)this.solutionType, (Object)configPerPlugin.solutionType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.solutionName, (Object)configPerPlugin.solutionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.humanReadableName, (Object)configPerPlugin.humanReadableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.namespace, (Object)configPerPlugin.namespace)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.catalog, (Object)configPerPlugin.catalog)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.operator, (Object)configPerPlugin.operator)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)configPerPlugin.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)configPerPlugin.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.imageUrl, (Object)configPerPlugin.imageUrl);
    }

    public ConfigPerPlugin() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}

