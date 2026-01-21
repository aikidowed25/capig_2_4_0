/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventRuleGroupDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.IWLParametersDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\u0011\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u00c6\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u00c6\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tH\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00ac\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00104\u001a\u000205H\u00d6\u0001J\t\u00106\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u0012\u0010\u001fR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015\u00a8\u00067"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "", "id", "", "name", "creationTime", "enabledStatus", "", "plugins", "", "aamFields", "estRuleGroups", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventRuleGroupDTO;", "iwlParameters", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLParametersDTO;", "creationSourcePlatform", "creationSourceId", "customIntegrityScript", "isSideLoadingEnabled", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAamFields", "()Ljava/util/List;", "getCreationSourceId", "()Ljava/lang/String;", "getCreationSourcePlatform", "getCreationTime", "getCustomIntegrityScript", "getEnabledStatus", "()Z", "getEstRuleGroups", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIwlParameters", "getName", "getPlugins", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class GatewayFirstPartyPixelConfigDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String creationTime;
    private final boolean enabledStatus;
    @NotNull
    private final List<String> plugins;
    @NotNull
    private final List<String> aamFields;
    @Nullable
    private final List<EventRuleGroupDTO> estRuleGroups;
    @Nullable
    private final List<IWLParametersDTO> iwlParameters;
    @Nullable
    private final String creationSourcePlatform;
    @Nullable
    private final String creationSourceId;
    @Nullable
    private final String customIntegrityScript;
    @Nullable
    private final Boolean isSideLoadingEnabled;

    public GatewayFirstPartyPixelConfigDTO(@NotNull String id, @NotNull String name, @NotNull String creationTime, boolean enabledStatus, @NotNull List<String> plugins, @NotNull List<String> aamFields, @Nullable List<EventRuleGroupDTO> estRuleGroups, @Nullable List<IWLParametersDTO> iwlParameters, @Nullable String creationSourcePlatform, @Nullable String creationSourceId, @Nullable String customIntegrityScript, @Nullable Boolean isSideLoadingEnabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        Intrinsics.checkNotNullParameter(plugins, (String)"plugins");
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        this.id = id;
        this.name = name;
        this.creationTime = creationTime;
        this.enabledStatus = enabledStatus;
        this.plugins = plugins;
        this.aamFields = aamFields;
        this.estRuleGroups = estRuleGroups;
        this.iwlParameters = iwlParameters;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
        this.customIntegrityScript = customIntegrityScript;
        this.isSideLoadingEnabled = isSideLoadingEnabled;
    }

    public /* synthetic */ GatewayFirstPartyPixelConfigDTO(String string, String string2, String string3, boolean bl, List list, List list2, List list3, List list4, String string4, String string5, String string6, Boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x100) != 0) {
            string4 = null;
        }
        if ((n & 0x200) != 0) {
            string5 = null;
        }
        if ((n & 0x400) != 0) {
            string6 = null;
        }
        if ((n & 0x800) != 0) {
            bl2 = null;
        }
        this(string, string2, string3, bl, list, list2, list3, list4, string4, string5, string6, bl2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getCreationTime() {
        return this.creationTime;
    }

    public final boolean getEnabledStatus() {
        return this.enabledStatus;
    }

    @NotNull
    public final List<String> getPlugins() {
        return this.plugins;
    }

    @NotNull
    public final List<String> getAamFields() {
        return this.aamFields;
    }

    @Nullable
    public final List<EventRuleGroupDTO> getEstRuleGroups() {
        return this.estRuleGroups;
    }

    @Nullable
    public final List<IWLParametersDTO> getIwlParameters() {
        return this.iwlParameters;
    }

    @Nullable
    public final String getCreationSourcePlatform() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String getCreationSourceId() {
        return this.creationSourceId;
    }

    @Nullable
    public final String getCustomIntegrityScript() {
        return this.customIntegrityScript;
    }

    @Nullable
    public final Boolean isSideLoadingEnabled() {
        return this.isSideLoadingEnabled;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.creationTime;
    }

    public final boolean component4() {
        return this.enabledStatus;
    }

    @NotNull
    public final List<String> component5() {
        return this.plugins;
    }

    @NotNull
    public final List<String> component6() {
        return this.aamFields;
    }

    @Nullable
    public final List<EventRuleGroupDTO> component7() {
        return this.estRuleGroups;
    }

    @Nullable
    public final List<IWLParametersDTO> component8() {
        return this.iwlParameters;
    }

    @Nullable
    public final String component9() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String component10() {
        return this.creationSourceId;
    }

    @Nullable
    public final String component11() {
        return this.customIntegrityScript;
    }

    @Nullable
    public final Boolean component12() {
        return this.isSideLoadingEnabled;
    }

    @NotNull
    public final GatewayFirstPartyPixelConfigDTO copy(@NotNull String id, @NotNull String name, @NotNull String creationTime, boolean enabledStatus, @NotNull List<String> plugins, @NotNull List<String> aamFields, @Nullable List<EventRuleGroupDTO> estRuleGroups, @Nullable List<IWLParametersDTO> iwlParameters, @Nullable String creationSourcePlatform, @Nullable String creationSourceId, @Nullable String customIntegrityScript, @Nullable Boolean isSideLoadingEnabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        Intrinsics.checkNotNullParameter(plugins, (String)"plugins");
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        return new GatewayFirstPartyPixelConfigDTO(id, name, creationTime, enabledStatus, plugins, aamFields, estRuleGroups, iwlParameters, creationSourcePlatform, creationSourceId, customIntegrityScript, isSideLoadingEnabled);
    }

    public static /* synthetic */ GatewayFirstPartyPixelConfigDTO copy$default(GatewayFirstPartyPixelConfigDTO gatewayFirstPartyPixelConfigDTO, String string, String string2, String string3, boolean bl, List list, List list2, List list3, List list4, String string4, String string5, String string6, Boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            string = gatewayFirstPartyPixelConfigDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = gatewayFirstPartyPixelConfigDTO.name;
        }
        if ((n & 4) != 0) {
            string3 = gatewayFirstPartyPixelConfigDTO.creationTime;
        }
        if ((n & 8) != 0) {
            bl = gatewayFirstPartyPixelConfigDTO.enabledStatus;
        }
        if ((n & 0x10) != 0) {
            list = gatewayFirstPartyPixelConfigDTO.plugins;
        }
        if ((n & 0x20) != 0) {
            list2 = gatewayFirstPartyPixelConfigDTO.aamFields;
        }
        if ((n & 0x40) != 0) {
            list3 = gatewayFirstPartyPixelConfigDTO.estRuleGroups;
        }
        if ((n & 0x80) != 0) {
            list4 = gatewayFirstPartyPixelConfigDTO.iwlParameters;
        }
        if ((n & 0x100) != 0) {
            string4 = gatewayFirstPartyPixelConfigDTO.creationSourcePlatform;
        }
        if ((n & 0x200) != 0) {
            string5 = gatewayFirstPartyPixelConfigDTO.creationSourceId;
        }
        if ((n & 0x400) != 0) {
            string6 = gatewayFirstPartyPixelConfigDTO.customIntegrityScript;
        }
        if ((n & 0x800) != 0) {
            bl2 = gatewayFirstPartyPixelConfigDTO.isSideLoadingEnabled;
        }
        return gatewayFirstPartyPixelConfigDTO.copy(string, string2, string3, bl, list, list2, list3, list4, string4, string5, string6, bl2);
    }

    @NotNull
    public String toString() {
        return "GatewayFirstPartyPixelConfigDTO(id=" + this.id + ", name=" + this.name + ", creationTime=" + this.creationTime + ", enabledStatus=" + this.enabledStatus + ", plugins=" + this.plugins + ", aamFields=" + this.aamFields + ", estRuleGroups=" + this.estRuleGroups + ", iwlParameters=" + this.iwlParameters + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ", customIntegrityScript=" + this.customIntegrityScript + ", isSideLoadingEnabled=" + this.isSideLoadingEnabled + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.creationTime.hashCode();
        result = result * 31 + Boolean.hashCode(this.enabledStatus);
        result = result * 31 + ((Object)this.plugins).hashCode();
        result = result * 31 + ((Object)this.aamFields).hashCode();
        result = result * 31 + (this.estRuleGroups == null ? 0 : ((Object)this.estRuleGroups).hashCode());
        result = result * 31 + (this.iwlParameters == null ? 0 : ((Object)this.iwlParameters).hashCode());
        result = result * 31 + (this.creationSourcePlatform == null ? 0 : this.creationSourcePlatform.hashCode());
        result = result * 31 + (this.creationSourceId == null ? 0 : this.creationSourceId.hashCode());
        result = result * 31 + (this.customIntegrityScript == null ? 0 : this.customIntegrityScript.hashCode());
        result = result * 31 + (this.isSideLoadingEnabled == null ? 0 : ((Object)this.isSideLoadingEnabled).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GatewayFirstPartyPixelConfigDTO)) {
            return false;
        }
        GatewayFirstPartyPixelConfigDTO gatewayFirstPartyPixelConfigDTO = (GatewayFirstPartyPixelConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)gatewayFirstPartyPixelConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)gatewayFirstPartyPixelConfigDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationTime, (Object)gatewayFirstPartyPixelConfigDTO.creationTime)) {
            return false;
        }
        if (this.enabledStatus != gatewayFirstPartyPixelConfigDTO.enabledStatus) {
            return false;
        }
        if (!Intrinsics.areEqual(this.plugins, gatewayFirstPartyPixelConfigDTO.plugins)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.aamFields, gatewayFirstPartyPixelConfigDTO.aamFields)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.estRuleGroups, gatewayFirstPartyPixelConfigDTO.estRuleGroups)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.iwlParameters, gatewayFirstPartyPixelConfigDTO.iwlParameters)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)gatewayFirstPartyPixelConfigDTO.creationSourcePlatform)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourceId, (Object)gatewayFirstPartyPixelConfigDTO.creationSourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customIntegrityScript, (Object)gatewayFirstPartyPixelConfigDTO.customIntegrityScript)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.isSideLoadingEnabled, (Object)gatewayFirstPartyPixelConfigDTO.isSideLoadingEnabled);
    }
}

