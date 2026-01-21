/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006\u0012\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0010J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u00c6\u0003J\u0011\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006H\u00c6\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H\u00c6\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0097\u0001\u00101\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00062\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u000206H\u00d6\u0001J\t\u00107\u001a\u00020\u0003H\u00d6\u0001R\"\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016\u00a8\u00068"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "", "creationTime", "", "tag", "plugins", "", "aamFields", "estRuleGroups", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleGroups;", "iwlParameters", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameter;", "creationSourcePlatform", "creationSourceId", "customIntegrityConfig", "metaCAPIConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAamFields", "()Ljava/util/List;", "setAamFields", "(Ljava/util/List;)V", "getCreationSourceId", "()Ljava/lang/String;", "setCreationSourceId", "(Ljava/lang/String;)V", "getCreationSourcePlatform", "setCreationSourcePlatform", "getCreationTime", "getCustomIntegrityConfig", "setCustomIntegrityConfig", "getEstRuleGroups", "setEstRuleGroups", "getIwlParameters", "setIwlParameters", "getMetaCAPIConfig", "setMetaCAPIConfig", "getPlugins", "setPlugins", "getTag", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.datasource-config.jar-java17"})
public final class AHPixelStorageConfig {
    @NotNull
    private final String creationTime;
    @Nullable
    private final String tag;
    @Nullable
    private List<String> plugins;
    @NotNull
    private List<String> aamFields;
    @Nullable
    private List<EventRuleGroups> estRuleGroups;
    @Nullable
    private List<IWLParameter> iwlParameters;
    @Nullable
    private String creationSourcePlatform;
    @Nullable
    private String creationSourceId;
    @Nullable
    private String customIntegrityConfig;
    @Nullable
    private String metaCAPIConfig;

    public AHPixelStorageConfig(@JsonProperty(value="creationTime") @NotNull String creationTime, @JsonProperty(value="tag") @Nullable String tag, @JsonProperty(value="plugins") @Nullable List<String> plugins, @JsonProperty(value="aamFields") @NotNull List<String> aamFields, @JsonProperty(value="estRuleGroups") @Nullable List<EventRuleGroups> estRuleGroups, @JsonProperty(value="iwlParameters") @Nullable List<IWLParameter> iwlParameters, @JsonProperty(value="creationSourcePlatform") @Nullable String creationSourcePlatform, @JsonProperty(value="creationSourceId") @Nullable String creationSourceId, @JsonProperty(value="customIntegrityConfig") @Nullable String customIntegrityConfig, @JsonProperty(value="metaCAPIConfig") @Nullable String metaCAPIConfig) {
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        this.creationTime = creationTime;
        this.tag = tag;
        this.plugins = plugins;
        this.aamFields = aamFields;
        this.estRuleGroups = estRuleGroups;
        this.iwlParameters = iwlParameters;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
        this.customIntegrityConfig = customIntegrityConfig;
        this.metaCAPIConfig = metaCAPIConfig;
    }

    public /* synthetic */ AHPixelStorageConfig(String string, String string2, List list, List list2, List list3, List list4, String string3, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            list = null;
        }
        if ((n & 8) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 0x10) != 0) {
            list3 = null;
        }
        if ((n & 0x20) != 0) {
            list4 = null;
        }
        if ((n & 0x40) != 0) {
            string3 = null;
        }
        if ((n & 0x80) != 0) {
            string4 = null;
        }
        if ((n & 0x100) != 0) {
            string5 = null;
        }
        if ((n & 0x200) != 0) {
            string6 = null;
        }
        this(string, string2, list, list2, list3, list4, string3, string4, string5, string6);
    }

    @NotNull
    public final String getCreationTime() {
        return this.creationTime;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    public final List<String> getPlugins() {
        return this.plugins;
    }

    public final void setPlugins(@Nullable List<String> list) {
        this.plugins = list;
    }

    @NotNull
    public final List<String> getAamFields() {
        return this.aamFields;
    }

    public final void setAamFields(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.aamFields = list;
    }

    @Nullable
    public final List<EventRuleGroups> getEstRuleGroups() {
        return this.estRuleGroups;
    }

    public final void setEstRuleGroups(@Nullable List<EventRuleGroups> list) {
        this.estRuleGroups = list;
    }

    @Nullable
    public final List<IWLParameter> getIwlParameters() {
        return this.iwlParameters;
    }

    public final void setIwlParameters(@Nullable List<IWLParameter> list) {
        this.iwlParameters = list;
    }

    @Nullable
    public final String getCreationSourcePlatform() {
        return this.creationSourcePlatform;
    }

    public final void setCreationSourcePlatform(@Nullable String string) {
        this.creationSourcePlatform = string;
    }

    @Nullable
    public final String getCreationSourceId() {
        return this.creationSourceId;
    }

    public final void setCreationSourceId(@Nullable String string) {
        this.creationSourceId = string;
    }

    @Nullable
    public final String getCustomIntegrityConfig() {
        return this.customIntegrityConfig;
    }

    public final void setCustomIntegrityConfig(@Nullable String string) {
        this.customIntegrityConfig = string;
    }

    @Nullable
    public final String getMetaCAPIConfig() {
        return this.metaCAPIConfig;
    }

    public final void setMetaCAPIConfig(@Nullable String string) {
        this.metaCAPIConfig = string;
    }

    @NotNull
    public final String component1() {
        return this.creationTime;
    }

    @Nullable
    public final String component2() {
        return this.tag;
    }

    @Nullable
    public final List<String> component3() {
        return this.plugins;
    }

    @NotNull
    public final List<String> component4() {
        return this.aamFields;
    }

    @Nullable
    public final List<EventRuleGroups> component5() {
        return this.estRuleGroups;
    }

    @Nullable
    public final List<IWLParameter> component6() {
        return this.iwlParameters;
    }

    @Nullable
    public final String component7() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String component8() {
        return this.creationSourceId;
    }

    @Nullable
    public final String component9() {
        return this.customIntegrityConfig;
    }

    @Nullable
    public final String component10() {
        return this.metaCAPIConfig;
    }

    @NotNull
    public final AHPixelStorageConfig copy(@JsonProperty(value="creationTime") @NotNull String creationTime, @JsonProperty(value="tag") @Nullable String tag, @JsonProperty(value="plugins") @Nullable List<String> plugins, @JsonProperty(value="aamFields") @NotNull List<String> aamFields, @JsonProperty(value="estRuleGroups") @Nullable List<EventRuleGroups> estRuleGroups, @JsonProperty(value="iwlParameters") @Nullable List<IWLParameter> iwlParameters, @JsonProperty(value="creationSourcePlatform") @Nullable String creationSourcePlatform, @JsonProperty(value="creationSourceId") @Nullable String creationSourceId, @JsonProperty(value="customIntegrityConfig") @Nullable String customIntegrityConfig, @JsonProperty(value="metaCAPIConfig") @Nullable String metaCAPIConfig) {
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        return new AHPixelStorageConfig(creationTime, tag, plugins, aamFields, estRuleGroups, iwlParameters, creationSourcePlatform, creationSourceId, customIntegrityConfig, metaCAPIConfig);
    }

    public static /* synthetic */ AHPixelStorageConfig copy$default(AHPixelStorageConfig aHPixelStorageConfig, String string, String string2, List list, List list2, List list3, List list4, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = aHPixelStorageConfig.creationTime;
        }
        if ((n & 2) != 0) {
            string2 = aHPixelStorageConfig.tag;
        }
        if ((n & 4) != 0) {
            list = aHPixelStorageConfig.plugins;
        }
        if ((n & 8) != 0) {
            list2 = aHPixelStorageConfig.aamFields;
        }
        if ((n & 0x10) != 0) {
            list3 = aHPixelStorageConfig.estRuleGroups;
        }
        if ((n & 0x20) != 0) {
            list4 = aHPixelStorageConfig.iwlParameters;
        }
        if ((n & 0x40) != 0) {
            string3 = aHPixelStorageConfig.creationSourcePlatform;
        }
        if ((n & 0x80) != 0) {
            string4 = aHPixelStorageConfig.creationSourceId;
        }
        if ((n & 0x100) != 0) {
            string5 = aHPixelStorageConfig.customIntegrityConfig;
        }
        if ((n & 0x200) != 0) {
            string6 = aHPixelStorageConfig.metaCAPIConfig;
        }
        return aHPixelStorageConfig.copy(string, string2, list, list2, list3, list4, string3, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "AHPixelStorageConfig(creationTime=" + this.creationTime + ", tag=" + this.tag + ", plugins=" + this.plugins + ", aamFields=" + this.aamFields + ", estRuleGroups=" + this.estRuleGroups + ", iwlParameters=" + this.iwlParameters + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ", customIntegrityConfig=" + this.customIntegrityConfig + ", metaCAPIConfig=" + this.metaCAPIConfig + ")";
    }

    public int hashCode() {
        int result = this.creationTime.hashCode();
        result = result * 31 + (this.tag == null ? 0 : this.tag.hashCode());
        result = result * 31 + (this.plugins == null ? 0 : ((Object)this.plugins).hashCode());
        result = result * 31 + ((Object)this.aamFields).hashCode();
        result = result * 31 + (this.estRuleGroups == null ? 0 : ((Object)this.estRuleGroups).hashCode());
        result = result * 31 + (this.iwlParameters == null ? 0 : ((Object)this.iwlParameters).hashCode());
        result = result * 31 + (this.creationSourcePlatform == null ? 0 : this.creationSourcePlatform.hashCode());
        result = result * 31 + (this.creationSourceId == null ? 0 : this.creationSourceId.hashCode());
        result = result * 31 + (this.customIntegrityConfig == null ? 0 : this.customIntegrityConfig.hashCode());
        result = result * 31 + (this.metaCAPIConfig == null ? 0 : this.metaCAPIConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AHPixelStorageConfig)) {
            return false;
        }
        AHPixelStorageConfig aHPixelStorageConfig = (AHPixelStorageConfig)other;
        if (!Intrinsics.areEqual((Object)this.creationTime, (Object)aHPixelStorageConfig.creationTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tag, (Object)aHPixelStorageConfig.tag)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.plugins, aHPixelStorageConfig.plugins)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.aamFields, aHPixelStorageConfig.aamFields)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.estRuleGroups, aHPixelStorageConfig.estRuleGroups)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.iwlParameters, aHPixelStorageConfig.iwlParameters)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)aHPixelStorageConfig.creationSourcePlatform)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourceId, (Object)aHPixelStorageConfig.creationSourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customIntegrityConfig, (Object)aHPixelStorageConfig.customIntegrityConfig)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metaCAPIConfig, (Object)aHPixelStorageConfig.metaCAPIConfig);
    }
}

