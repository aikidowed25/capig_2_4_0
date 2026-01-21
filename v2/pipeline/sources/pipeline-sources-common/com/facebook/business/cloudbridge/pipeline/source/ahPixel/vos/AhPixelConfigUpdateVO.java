/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigBaseVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\fJ\u0011\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u000b\u0010#\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003Jh\u0010%\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010)H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0004H\u00d6\u0001R\"\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0005\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\b\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0007\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\t\u0010\u0017\"\u0004\b\u001d\u0010\u0019\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigUpdateVO;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigBaseVO;", "aamFields", "", "", "isAamEnabled", "", "isFirstPartyCookieEnabled", "isAutoMaticForkEnabled", "isUnhashedPIIEnabled", "customIntegrityScript", "ahpMetaConfig", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getAamFields", "()Ljava/util/List;", "setAamFields", "(Ljava/util/List;)V", "getAhpMetaConfig", "()Ljava/lang/String;", "setAhpMetaConfig", "(Ljava/lang/String;)V", "getCustomIntegrityScript", "setCustomIntegrityScript", "()Ljava/lang/Boolean;", "setAamEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setAutoMaticForkEnabled", "setFirstPartyCookieEnabled", "setUnhashedPIIEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigUpdateVO;", "equals", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AhPixelConfigUpdateVO
implements AhPixelConfigBaseVO {
    @NotNull
    private List<String> aamFields;
    @Nullable
    private Boolean isAamEnabled;
    @Nullable
    private Boolean isFirstPartyCookieEnabled;
    @Nullable
    private Boolean isAutoMaticForkEnabled;
    @Nullable
    private Boolean isUnhashedPIIEnabled;
    @Nullable
    private String customIntegrityScript;
    @Nullable
    private String ahpMetaConfig;

    public AhPixelConfigUpdateVO(@NotNull List<String> aamFields, @Nullable Boolean isAamEnabled, @Nullable Boolean isFirstPartyCookieEnabled, @Nullable Boolean isAutoMaticForkEnabled, @Nullable Boolean isUnhashedPIIEnabled, @Nullable String customIntegrityScript, @Nullable String ahpMetaConfig) {
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        this.aamFields = aamFields;
        this.isAamEnabled = isAamEnabled;
        this.isFirstPartyCookieEnabled = isFirstPartyCookieEnabled;
        this.isAutoMaticForkEnabled = isAutoMaticForkEnabled;
        this.isUnhashedPIIEnabled = isUnhashedPIIEnabled;
        this.customIntegrityScript = customIntegrityScript;
        this.ahpMetaConfig = ahpMetaConfig;
    }

    public /* synthetic */ AhPixelConfigUpdateVO(List list, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 2) != 0) {
            bl = null;
        }
        if ((n & 4) != 0) {
            bl2 = null;
        }
        if ((n & 8) != 0) {
            bl3 = null;
        }
        if ((n & 0x10) != 0) {
            bl4 = null;
        }
        if ((n & 0x20) != 0) {
            string = null;
        }
        if ((n & 0x40) != 0) {
            string2 = null;
        }
        this(list, bl, bl2, bl3, bl4, string, string2);
    }

    @Override
    @NotNull
    public List<String> getAamFields() {
        return this.aamFields;
    }

    public void setAamFields(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.aamFields = list;
    }

    @Nullable
    public final Boolean isAamEnabled() {
        return this.isAamEnabled;
    }

    public final void setAamEnabled(@Nullable Boolean bl) {
        this.isAamEnabled = bl;
    }

    @Nullable
    public final Boolean isFirstPartyCookieEnabled() {
        return this.isFirstPartyCookieEnabled;
    }

    public final void setFirstPartyCookieEnabled(@Nullable Boolean bl) {
        this.isFirstPartyCookieEnabled = bl;
    }

    @Nullable
    public final Boolean isAutoMaticForkEnabled() {
        return this.isAutoMaticForkEnabled;
    }

    public final void setAutoMaticForkEnabled(@Nullable Boolean bl) {
        this.isAutoMaticForkEnabled = bl;
    }

    @Nullable
    public final Boolean isUnhashedPIIEnabled() {
        return this.isUnhashedPIIEnabled;
    }

    public final void setUnhashedPIIEnabled(@Nullable Boolean bl) {
        this.isUnhashedPIIEnabled = bl;
    }

    @Nullable
    public final String getCustomIntegrityScript() {
        return this.customIntegrityScript;
    }

    public final void setCustomIntegrityScript(@Nullable String string) {
        this.customIntegrityScript = string;
    }

    @Nullable
    public final String getAhpMetaConfig() {
        return this.ahpMetaConfig;
    }

    public final void setAhpMetaConfig(@Nullable String string) {
        this.ahpMetaConfig = string;
    }

    @NotNull
    public final List<String> component1() {
        return this.aamFields;
    }

    @Nullable
    public final Boolean component2() {
        return this.isAamEnabled;
    }

    @Nullable
    public final Boolean component3() {
        return this.isFirstPartyCookieEnabled;
    }

    @Nullable
    public final Boolean component4() {
        return this.isAutoMaticForkEnabled;
    }

    @Nullable
    public final Boolean component5() {
        return this.isUnhashedPIIEnabled;
    }

    @Nullable
    public final String component6() {
        return this.customIntegrityScript;
    }

    @Nullable
    public final String component7() {
        return this.ahpMetaConfig;
    }

    @NotNull
    public final AhPixelConfigUpdateVO copy(@NotNull List<String> aamFields, @Nullable Boolean isAamEnabled, @Nullable Boolean isFirstPartyCookieEnabled, @Nullable Boolean isAutoMaticForkEnabled, @Nullable Boolean isUnhashedPIIEnabled, @Nullable String customIntegrityScript, @Nullable String ahpMetaConfig) {
        Intrinsics.checkNotNullParameter(aamFields, (String)"aamFields");
        return new AhPixelConfigUpdateVO(aamFields, isAamEnabled, isFirstPartyCookieEnabled, isAutoMaticForkEnabled, isUnhashedPIIEnabled, customIntegrityScript, ahpMetaConfig);
    }

    public static /* synthetic */ AhPixelConfigUpdateVO copy$default(AhPixelConfigUpdateVO ahPixelConfigUpdateVO, List list, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            list = ahPixelConfigUpdateVO.aamFields;
        }
        if ((n & 2) != 0) {
            bl = ahPixelConfigUpdateVO.isAamEnabled;
        }
        if ((n & 4) != 0) {
            bl2 = ahPixelConfigUpdateVO.isFirstPartyCookieEnabled;
        }
        if ((n & 8) != 0) {
            bl3 = ahPixelConfigUpdateVO.isAutoMaticForkEnabled;
        }
        if ((n & 0x10) != 0) {
            bl4 = ahPixelConfigUpdateVO.isUnhashedPIIEnabled;
        }
        if ((n & 0x20) != 0) {
            string = ahPixelConfigUpdateVO.customIntegrityScript;
        }
        if ((n & 0x40) != 0) {
            string2 = ahPixelConfigUpdateVO.ahpMetaConfig;
        }
        return ahPixelConfigUpdateVO.copy(list, bl, bl2, bl3, bl4, string, string2);
    }

    @NotNull
    public String toString() {
        return "AhPixelConfigUpdateVO(aamFields=" + this.aamFields + ", isAamEnabled=" + this.isAamEnabled + ", isFirstPartyCookieEnabled=" + this.isFirstPartyCookieEnabled + ", isAutoMaticForkEnabled=" + this.isAutoMaticForkEnabled + ", isUnhashedPIIEnabled=" + this.isUnhashedPIIEnabled + ", customIntegrityScript=" + this.customIntegrityScript + ", ahpMetaConfig=" + this.ahpMetaConfig + ")";
    }

    public int hashCode() {
        int result = ((Object)this.aamFields).hashCode();
        result = result * 31 + (this.isAamEnabled == null ? 0 : ((Object)this.isAamEnabled).hashCode());
        result = result * 31 + (this.isFirstPartyCookieEnabled == null ? 0 : ((Object)this.isFirstPartyCookieEnabled).hashCode());
        result = result * 31 + (this.isAutoMaticForkEnabled == null ? 0 : ((Object)this.isAutoMaticForkEnabled).hashCode());
        result = result * 31 + (this.isUnhashedPIIEnabled == null ? 0 : ((Object)this.isUnhashedPIIEnabled).hashCode());
        result = result * 31 + (this.customIntegrityScript == null ? 0 : this.customIntegrityScript.hashCode());
        result = result * 31 + (this.ahpMetaConfig == null ? 0 : this.ahpMetaConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AhPixelConfigUpdateVO)) {
            return false;
        }
        AhPixelConfigUpdateVO ahPixelConfigUpdateVO = (AhPixelConfigUpdateVO)other;
        if (!Intrinsics.areEqual(this.aamFields, ahPixelConfigUpdateVO.aamFields)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isAamEnabled, (Object)ahPixelConfigUpdateVO.isAamEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isFirstPartyCookieEnabled, (Object)ahPixelConfigUpdateVO.isFirstPartyCookieEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isAutoMaticForkEnabled, (Object)ahPixelConfigUpdateVO.isAutoMaticForkEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isUnhashedPIIEnabled, (Object)ahPixelConfigUpdateVO.isUnhashedPIIEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customIntegrityScript, (Object)ahPixelConfigUpdateVO.customIntegrityScript)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.ahpMetaConfig, (Object)ahPixelConfigUpdateVO.ahpMetaConfig);
    }

    public AhPixelConfigUpdateVO() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}

