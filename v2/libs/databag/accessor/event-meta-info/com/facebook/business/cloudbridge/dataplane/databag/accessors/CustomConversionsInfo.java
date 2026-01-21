/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;", "", "ccIDs", "", "wcaIDs", "valueRuleIDs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCcIDs", "()Ljava/lang/String;", "setCcIDs", "(Ljava/lang/String;)V", "getValueRuleIDs", "setValueRuleIDs", "getWcaIDs", "setWcaIDs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.accessor.event-meta-info.jar-java17"})
public final class CustomConversionsInfo {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private String ccIDs;
    @Nullable
    private String wcaIDs;
    @Nullable
    private String valueRuleIDs;

    public CustomConversionsInfo(@JsonProperty(value="ccs") @Nullable String ccIDs, @JsonProperty(value="cas") @Nullable String wcaIDs, @JsonProperty(value="vrc") @Nullable String valueRuleIDs) {
        this.ccIDs = ccIDs;
        this.wcaIDs = wcaIDs;
        this.valueRuleIDs = valueRuleIDs;
    }

    public /* synthetic */ CustomConversionsInfo(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        this(string, string2, string3);
    }

    @Nullable
    public final String getCcIDs() {
        return this.ccIDs;
    }

    public final void setCcIDs(@Nullable String string) {
        this.ccIDs = string;
    }

    @Nullable
    public final String getWcaIDs() {
        return this.wcaIDs;
    }

    public final void setWcaIDs(@Nullable String string) {
        this.wcaIDs = string;
    }

    @Nullable
    public final String getValueRuleIDs() {
        return this.valueRuleIDs;
    }

    public final void setValueRuleIDs(@Nullable String string) {
        this.valueRuleIDs = string;
    }

    @Nullable
    public final String component1() {
        return this.ccIDs;
    }

    @Nullable
    public final String component2() {
        return this.wcaIDs;
    }

    @Nullable
    public final String component3() {
        return this.valueRuleIDs;
    }

    @NotNull
    public final CustomConversionsInfo copy(@JsonProperty(value="ccs") @Nullable String ccIDs, @JsonProperty(value="cas") @Nullable String wcaIDs, @JsonProperty(value="vrc") @Nullable String valueRuleIDs) {
        return new CustomConversionsInfo(ccIDs, wcaIDs, valueRuleIDs);
    }

    public static /* synthetic */ CustomConversionsInfo copy$default(CustomConversionsInfo customConversionsInfo, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = customConversionsInfo.ccIDs;
        }
        if ((n & 2) != 0) {
            string2 = customConversionsInfo.wcaIDs;
        }
        if ((n & 4) != 0) {
            string3 = customConversionsInfo.valueRuleIDs;
        }
        return customConversionsInfo.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "CustomConversionsInfo(ccIDs=" + this.ccIDs + ", wcaIDs=" + this.wcaIDs + ", valueRuleIDs=" + this.valueRuleIDs + ")";
    }

    public int hashCode() {
        int result = this.ccIDs == null ? 0 : this.ccIDs.hashCode();
        result = result * 31 + (this.wcaIDs == null ? 0 : this.wcaIDs.hashCode());
        result = result * 31 + (this.valueRuleIDs == null ? 0 : this.valueRuleIDs.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomConversionsInfo)) {
            return false;
        }
        CustomConversionsInfo customConversionsInfo = (CustomConversionsInfo)other;
        if (!Intrinsics.areEqual((Object)this.ccIDs, (Object)customConversionsInfo.ccIDs)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.wcaIDs, (Object)customConversionsInfo.wcaIDs)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.valueRuleIDs, (Object)customConversionsInfo.valueRuleIDs);
    }

    public CustomConversionsInfo() {
        this(null, null, null, 7, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo$Companion;", "", "()V", "getPixelCCInfo", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;", "bag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "signals.cloudbridge.v2.libs.databag.accessor.event-meta-info.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final CustomConversionsInfo getPixelCCInfo(@NotNull DataBag bag) {
            CustomConversionsInfo customConversionsInfo;
            JsonNode dataMap;
            Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
            JsonNode jsonNode = dataMap = (JsonNode)bag.get((DataBagReader)new DataBagItem(Reflection.getOrCreateKotlinClass(JsonNode.class), "event_meta_info", CollectionsKt.listOf((Object)"event_meta_info")));
            JsonNode ccInfoNode = jsonNode != null ? jsonNode.get("cc_info") : null;
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode2 = ccInfoNode;
            if (jsonNode2 != null) {
                JsonNode it = jsonNode2;
                boolean bl = false;
                customConversionsInfo = (CustomConversionsInfo)objectMapper.readValue(it.toString(), CustomConversionsInfo.class);
            } else {
                customConversionsInfo = null;
            }
            return customConversionsInfo;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

