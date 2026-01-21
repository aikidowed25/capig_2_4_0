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
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigBaseVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.IwlParametersVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0013J\u0011\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010'\u001a\u00020\u0004H\u00c6\u0003J\t\u0010(\u001a\u00020\u0004H\u00c6\u0003J\t\u0010)\u001a\u00020\u0004H\u00c6\u0003J\t\u0010*\u001a\u00020\tH\u00c6\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u00a7\u0001\u0010/\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0013\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u000102H\u00d6\u0003J\t\u00103\u001a\u000204H\u00d6\u0001J\t\u00105\u001a\u00020\u0004H\u00d6\u0001R\u001c\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015\u00a8\u00066"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigVO;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigBaseVO;", "aamFields", "", "", "id", "name", "creationTime", "enabledStatus", "", "plugins", "estRuleGroups", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/EventRuleGroupVO;", "iwlParameters", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/IwlParametersVO;", "creationSourcePlatform", "creationSourceId", "customIntegrityScript", "metaCAPIConfig", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAamFields", "()Ljava/util/List;", "getCreationSourceId", "()Ljava/lang/String;", "getCreationSourcePlatform", "getCreationTime", "getCustomIntegrityScript", "getEnabledStatus", "()Z", "getEstRuleGroups", "getId", "getIwlParameters", "getMetaCAPIConfig", "getName", "getPlugins", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AhPixelConfigVO
implements AhPixelConfigBaseVO {
    @NotNull
    private final List<String> aamFields;
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String creationTime;
    private final boolean enabledStatus;
    @NotNull
    private final List<String> plugins;
    @Nullable
    private final List<EventRuleGroupVO> estRuleGroups;
    @Nullable
    private final List<IwlParametersVO> iwlParameters;
    @Nullable
    private final String creationSourcePlatform;
    @Nullable
    private final String creationSourceId;
    @Nullable
    private final String customIntegrityScript;
    @Nullable
    private final String metaCAPIConfig;

    public AhPixelConfigVO(@NotNull List<String> aamFields, @NotNull String id, @NotNull String name, @NotNull String creationTime, boolean enabledStatus, @NotNull List<String> plugins, @Nullable List<EventRuleGroupVO> estRuleGroups, @Nullable List<IwlParametersVO> iwlParameters, @Nullable String creationSourcePlatform, @Nullable String creationSourceId, @Nullable String customIntegrityScript, @Nullable String metaCAPIConfig) {
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        Intrinsics.checkNotNullParameter(plugins, (String)"plugins");
        this.aamFields = aamFields;
        this.id = id;
        this.name = name;
        this.creationTime = creationTime;
        this.enabledStatus = enabledStatus;
        this.plugins = plugins;
        this.estRuleGroups = estRuleGroups;
        this.iwlParameters = iwlParameters;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
        this.customIntegrityScript = customIntegrityScript;
        this.metaCAPIConfig = metaCAPIConfig;
    }

    public /* synthetic */ AhPixelConfigVO(List list, String string, String string2, String string3, boolean bl, List list2, List list3, List list4, String string4, String string5, String string6, String string7, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x800) != 0) {
            string7 = null;
        }
        this(list, string, string2, string3, bl, list2, list3, list4, string4, string5, string6, string7);
    }

    @Override
    @NotNull
    public List<String> getAamFields() {
        return this.aamFields;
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

    @Nullable
    public final List<EventRuleGroupVO> getEstRuleGroups() {
        return this.estRuleGroups;
    }

    @Nullable
    public final List<IwlParametersVO> getIwlParameters() {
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
    public final String getMetaCAPIConfig() {
        return this.metaCAPIConfig;
    }

    @NotNull
    public final List<String> component1() {
        return this.aamFields;
    }

    @NotNull
    public final String component2() {
        return this.id;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final String component4() {
        return this.creationTime;
    }

    public final boolean component5() {
        return this.enabledStatus;
    }

    @NotNull
    public final List<String> component6() {
        return this.plugins;
    }

    @Nullable
    public final List<EventRuleGroupVO> component7() {
        return this.estRuleGroups;
    }

    @Nullable
    public final List<IwlParametersVO> component8() {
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
    public final String component12() {
        return this.metaCAPIConfig;
    }

    @NotNull
    public final AhPixelConfigVO copy(@NotNull List<String> aamFields, @NotNull String id, @NotNull String name, @NotNull String creationTime, boolean enabledStatus, @NotNull List<String> plugins, @Nullable List<EventRuleGroupVO> estRuleGroups, @Nullable List<IwlParametersVO> iwlParameters, @Nullable String creationSourcePlatform, @Nullable String creationSourceId, @Nullable String customIntegrityScript, @Nullable String metaCAPIConfig) {
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        Intrinsics.checkNotNullParameter(plugins, (String)"plugins");
        return new AhPixelConfigVO(aamFields, id, name, creationTime, enabledStatus, plugins, estRuleGroups, iwlParameters, creationSourcePlatform, creationSourceId, customIntegrityScript, metaCAPIConfig);
    }

    public static /* synthetic */ AhPixelConfigVO copy$default(AhPixelConfigVO ahPixelConfigVO, List list, String string, String string2, String string3, boolean bl, List list2, List list3, List list4, String string4, String string5, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            list = ahPixelConfigVO.aamFields;
        }
        if ((n & 2) != 0) {
            string = ahPixelConfigVO.id;
        }
        if ((n & 4) != 0) {
            string2 = ahPixelConfigVO.name;
        }
        if ((n & 8) != 0) {
            string3 = ahPixelConfigVO.creationTime;
        }
        if ((n & 0x10) != 0) {
            bl = ahPixelConfigVO.enabledStatus;
        }
        if ((n & 0x20) != 0) {
            list2 = ahPixelConfigVO.plugins;
        }
        if ((n & 0x40) != 0) {
            list3 = ahPixelConfigVO.estRuleGroups;
        }
        if ((n & 0x80) != 0) {
            list4 = ahPixelConfigVO.iwlParameters;
        }
        if ((n & 0x100) != 0) {
            string4 = ahPixelConfigVO.creationSourcePlatform;
        }
        if ((n & 0x200) != 0) {
            string5 = ahPixelConfigVO.creationSourceId;
        }
        if ((n & 0x400) != 0) {
            string6 = ahPixelConfigVO.customIntegrityScript;
        }
        if ((n & 0x800) != 0) {
            string7 = ahPixelConfigVO.metaCAPIConfig;
        }
        return ahPixelConfigVO.copy(list, string, string2, string3, bl, list2, list3, list4, string4, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "AhPixelConfigVO(aamFields=" + this.aamFields + ", id=" + this.id + ", name=" + this.name + ", creationTime=" + this.creationTime + ", enabledStatus=" + this.enabledStatus + ", plugins=" + this.plugins + ", estRuleGroups=" + this.estRuleGroups + ", iwlParameters=" + this.iwlParameters + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ", customIntegrityScript=" + this.customIntegrityScript + ", metaCAPIConfig=" + this.metaCAPIConfig + ")";
    }

    public int hashCode() {
        int result = ((Object)this.aamFields).hashCode();
        result = result * 31 + this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.creationTime.hashCode();
        result = result * 31 + Boolean.hashCode(this.enabledStatus);
        result = result * 31 + ((Object)this.plugins).hashCode();
        result = result * 31 + (this.estRuleGroups == null ? 0 : ((Object)this.estRuleGroups).hashCode());
        result = result * 31 + (this.iwlParameters == null ? 0 : ((Object)this.iwlParameters).hashCode());
        result = result * 31 + (this.creationSourcePlatform == null ? 0 : this.creationSourcePlatform.hashCode());
        result = result * 31 + (this.creationSourceId == null ? 0 : this.creationSourceId.hashCode());
        result = result * 31 + (this.customIntegrityScript == null ? 0 : this.customIntegrityScript.hashCode());
        result = result * 31 + (this.metaCAPIConfig == null ? 0 : this.metaCAPIConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AhPixelConfigVO)) {
            return false;
        }
        AhPixelConfigVO ahPixelConfigVO = (AhPixelConfigVO)other;
        if (!Intrinsics.areEqual(this.aamFields, ahPixelConfigVO.aamFields)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)ahPixelConfigVO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)ahPixelConfigVO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationTime, (Object)ahPixelConfigVO.creationTime)) {
            return false;
        }
        if (this.enabledStatus != ahPixelConfigVO.enabledStatus) {
            return false;
        }
        if (!Intrinsics.areEqual(this.plugins, ahPixelConfigVO.plugins)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.estRuleGroups, ahPixelConfigVO.estRuleGroups)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.iwlParameters, ahPixelConfigVO.iwlParameters)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)ahPixelConfigVO.creationSourcePlatform)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourceId, (Object)ahPixelConfigVO.creationSourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customIntegrityScript, (Object)ahPixelConfigVO.customIntegrityScript)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metaCAPIConfig, (Object)ahPixelConfigVO.metaCAPIConfig);
    }
}

