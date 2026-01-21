/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiConnectorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OmniAiPartnerType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J)\u0010\u000e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\b\u0010\u0013\u001a\u00020\u0004H\u0017J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0004H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiPartnerConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "partners", "", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiConnectorConfig;", "metaAi", "(Ljava/util/Map;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiConnectorConfig;)V", "getMetaAi", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiConnectorConfig;", "getPartners", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.omni-ai-agent-config.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOmniAiParterConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OmniAiParterConfig.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiPartnerConfig\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,36:1\n8443#2,2:37\n9125#2,4:39\n*S KotlinDebug\n*F\n+ 1 OmniAiParterConfig.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiPartnerConfig\n*L\n27#1:37,2\n27#1:39,4\n*E\n"})
public final class OmniAiPartnerConfig
extends ConfigObject {
    @NotNull
    private final Map<String, OmniAiConnectorConfig> partners;
    @NotNull
    private final OmniAiConnectorConfig metaAi;

    public OmniAiPartnerConfig(@NotNull Map<String, OmniAiConnectorConfig> partners, @NotNull OmniAiConnectorConfig metaAi) {
        Intrinsics.checkNotNullParameter(partners, (String)"partners");
        Intrinsics.checkNotNullParameter((Object)metaAi, (String)"metaAi");
        this.partners = partners;
        this.metaAi = metaAi;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ OmniAiPartnerConfig(Map map, OmniAiConnectorConfig omniAiConnectorConfig, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            void $this$associateTo$iv$iv;
            OmniAiPartnerType[] $this$associate$iv = OmniAiPartnerType.values();
            boolean $i$f$associate = false;
            int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)$this$associate$iv.length), (int)16);
            OmniAiPartnerType[] omniAiPartnerTypeArray = $this$associate$iv;
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            boolean $i$f$associateTo = false;
            for (void element$iv$iv : $this$associateTo$iv$iv) {
                Map map2 = destination$iv$iv;
                void it = element$iv$iv;
                boolean bl = false;
                Pair pair = TuplesKt.to((Object)it.name(), (Object)new OmniAiConnectorConfig(null, null, 3, null));
                map2.put(pair.getFirst(), pair.getSecond());
            }
            map = destination$iv$iv;
        }
        if ((n & 2) != 0) {
            omniAiConnectorConfig = new OmniAiConnectorConfig("https://intern.facebook.com", null, 2, null);
        }
        this(map, omniAiConnectorConfig);
    }

    @NotNull
    public final Map<String, OmniAiConnectorConfig> getPartners() {
        return this.partners;
    }

    @NotNull
    public final OmniAiConnectorConfig getMetaAi() {
        return this.metaAi;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "OMNI_AI_PARTNER_CONFIG";
    }

    @NotNull
    public final Map<String, OmniAiConnectorConfig> component1() {
        return this.partners;
    }

    @NotNull
    public final OmniAiConnectorConfig component2() {
        return this.metaAi;
    }

    @NotNull
    public final OmniAiPartnerConfig copy(@NotNull Map<String, OmniAiConnectorConfig> partners, @NotNull OmniAiConnectorConfig metaAi) {
        Intrinsics.checkNotNullParameter(partners, (String)"partners");
        Intrinsics.checkNotNullParameter((Object)metaAi, (String)"metaAi");
        return new OmniAiPartnerConfig(partners, metaAi);
    }

    public static /* synthetic */ OmniAiPartnerConfig copy$default(OmniAiPartnerConfig omniAiPartnerConfig, Map map, OmniAiConnectorConfig omniAiConnectorConfig, int n, Object object) {
        if ((n & 1) != 0) {
            map = omniAiPartnerConfig.partners;
        }
        if ((n & 2) != 0) {
            omniAiConnectorConfig = omniAiPartnerConfig.metaAi;
        }
        return omniAiPartnerConfig.copy(map, omniAiConnectorConfig);
    }

    @NotNull
    public String toString() {
        return "OmniAiPartnerConfig(partners=" + this.partners + ", metaAi=" + this.metaAi + ")";
    }

    public int hashCode() {
        int result = ((Object)this.partners).hashCode();
        result = result * 31 + this.metaAi.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmniAiPartnerConfig)) {
            return false;
        }
        OmniAiPartnerConfig omniAiPartnerConfig = (OmniAiPartnerConfig)((Object)other);
        if (!Intrinsics.areEqual(this.partners, omniAiPartnerConfig.partners)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metaAi, (Object)omniAiPartnerConfig.metaAi);
    }

    public OmniAiPartnerConfig() {
        this(null, null, 3, null);
    }
}

