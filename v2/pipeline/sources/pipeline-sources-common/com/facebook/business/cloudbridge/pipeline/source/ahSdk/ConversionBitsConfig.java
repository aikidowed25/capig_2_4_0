/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.CoarseCVConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.ConversionValueRule;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.LockWindowRule;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.MMPSkanConfigMode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0001\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u0010\b\u0003\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u00c6\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fH\u00c6\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fH\u00c6\u0003J\u0088\u0001\u0010+\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\b\u0003\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f2\u0010\b\u0003\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00100\u001a\u00020\u0005H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b \u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b!\u0010\u0017\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionBitsConfig;", "", "defaultCurrency", "", "cutoffTime", "", "lastConfigChangeTime", "mmpSkanConfigMode", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/MMPSkanConfigMode;", "timerInterval", "timerBucket", "conversionValueRules", "", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionValueRule;", "lockWindowRules", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowRule;", "coarseCvConfigs", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseCVConfig;", "(Ljava/lang/String;Ljava/lang/Integer;ILcom/facebook/business/cloudbridge/pipeline/source/ahSdk/MMPSkanConfigMode;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCoarseCvConfigs", "()Ljava/util/List;", "getConversionValueRules", "getCutoffTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDefaultCurrency", "()Ljava/lang/String;", "getLastConfigChangeTime", "()I", "getLockWindowRules", "getMmpSkanConfigMode", "()Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/MMPSkanConfigMode;", "getTimerBucket", "getTimerInterval", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;ILcom/facebook/business/cloudbridge/pipeline/source/ahSdk/MMPSkanConfigMode;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionBitsConfig;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class ConversionBitsConfig {
    @Nullable
    private final String defaultCurrency;
    @Nullable
    private final Integer cutoffTime;
    private final int lastConfigChangeTime;
    @Nullable
    private final MMPSkanConfigMode mmpSkanConfigMode;
    @Nullable
    private final Integer timerInterval;
    @Nullable
    private final Integer timerBucket;
    @NotNull
    private final List<ConversionValueRule> conversionValueRules;
    @Nullable
    private final List<LockWindowRule> lockWindowRules;
    @Nullable
    private final List<CoarseCVConfig> coarseCvConfigs;

    public ConversionBitsConfig(@JsonProperty(value="default_currency") @Nullable String defaultCurrency, @JsonProperty(value="cutoff_time") @Nullable Integer cutoffTime, @JsonProperty(value="last_config_change_time") int lastConfigChangeTime, @JsonProperty(value="mmp_skan_config_mode") @Nullable MMPSkanConfigMode mmpSkanConfigMode, @JsonProperty(value="timer_interval") @Nullable Integer timerInterval, @JsonProperty(value="timer_bucket") @Nullable Integer timerBucket, @JsonProperty(value="conversion_value_rules") @NotNull List<ConversionValueRule> conversionValueRules, @JsonProperty(value="lock_window_rules") @Nullable List<LockWindowRule> lockWindowRules, @JsonProperty(value="coarse_cv_configs") @Nullable List<CoarseCVConfig> coarseCvConfigs) {
        Intrinsics.checkNotNullParameter(conversionValueRules, (String)"conversionValueRules");
        this.defaultCurrency = defaultCurrency;
        this.cutoffTime = cutoffTime;
        this.lastConfigChangeTime = lastConfigChangeTime;
        this.mmpSkanConfigMode = mmpSkanConfigMode;
        this.timerInterval = timerInterval;
        this.timerBucket = timerBucket;
        this.conversionValueRules = conversionValueRules;
        this.lockWindowRules = lockWindowRules;
        this.coarseCvConfigs = coarseCvConfigs;
    }

    public /* synthetic */ ConversionBitsConfig(String string, Integer n, int n2, MMPSkanConfigMode mMPSkanConfigMode, Integer n3, Integer n4, List list, List list2, List list3, int n5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n5 & 1) != 0) {
            string = null;
        }
        if ((n5 & 2) != 0) {
            n = null;
        }
        if ((n5 & 8) != 0) {
            mMPSkanConfigMode = null;
        }
        if ((n5 & 0x10) != 0) {
            n3 = null;
        }
        if ((n5 & 0x20) != 0) {
            n4 = null;
        }
        if ((n5 & 0x80) != 0) {
            list2 = null;
        }
        if ((n5 & 0x100) != 0) {
            list3 = null;
        }
        this(string, n, n2, mMPSkanConfigMode, n3, n4, list, list2, list3);
    }

    @Nullable
    public final String getDefaultCurrency() {
        return this.defaultCurrency;
    }

    @Nullable
    public final Integer getCutoffTime() {
        return this.cutoffTime;
    }

    public final int getLastConfigChangeTime() {
        return this.lastConfigChangeTime;
    }

    @Nullable
    public final MMPSkanConfigMode getMmpSkanConfigMode() {
        return this.mmpSkanConfigMode;
    }

    @Nullable
    public final Integer getTimerInterval() {
        return this.timerInterval;
    }

    @Nullable
    public final Integer getTimerBucket() {
        return this.timerBucket;
    }

    @NotNull
    public final List<ConversionValueRule> getConversionValueRules() {
        return this.conversionValueRules;
    }

    @Nullable
    public final List<LockWindowRule> getLockWindowRules() {
        return this.lockWindowRules;
    }

    @Nullable
    public final List<CoarseCVConfig> getCoarseCvConfigs() {
        return this.coarseCvConfigs;
    }

    @Nullable
    public final String component1() {
        return this.defaultCurrency;
    }

    @Nullable
    public final Integer component2() {
        return this.cutoffTime;
    }

    public final int component3() {
        return this.lastConfigChangeTime;
    }

    @Nullable
    public final MMPSkanConfigMode component4() {
        return this.mmpSkanConfigMode;
    }

    @Nullable
    public final Integer component5() {
        return this.timerInterval;
    }

    @Nullable
    public final Integer component6() {
        return this.timerBucket;
    }

    @NotNull
    public final List<ConversionValueRule> component7() {
        return this.conversionValueRules;
    }

    @Nullable
    public final List<LockWindowRule> component8() {
        return this.lockWindowRules;
    }

    @Nullable
    public final List<CoarseCVConfig> component9() {
        return this.coarseCvConfigs;
    }

    @NotNull
    public final ConversionBitsConfig copy(@JsonProperty(value="default_currency") @Nullable String defaultCurrency, @JsonProperty(value="cutoff_time") @Nullable Integer cutoffTime, @JsonProperty(value="last_config_change_time") int lastConfigChangeTime, @JsonProperty(value="mmp_skan_config_mode") @Nullable MMPSkanConfigMode mmpSkanConfigMode, @JsonProperty(value="timer_interval") @Nullable Integer timerInterval, @JsonProperty(value="timer_bucket") @Nullable Integer timerBucket, @JsonProperty(value="conversion_value_rules") @NotNull List<ConversionValueRule> conversionValueRules, @JsonProperty(value="lock_window_rules") @Nullable List<LockWindowRule> lockWindowRules, @JsonProperty(value="coarse_cv_configs") @Nullable List<CoarseCVConfig> coarseCvConfigs) {
        Intrinsics.checkNotNullParameter(conversionValueRules, (String)"conversionValueRules");
        return new ConversionBitsConfig(defaultCurrency, cutoffTime, lastConfigChangeTime, mmpSkanConfigMode, timerInterval, timerBucket, conversionValueRules, lockWindowRules, coarseCvConfigs);
    }

    public static /* synthetic */ ConversionBitsConfig copy$default(ConversionBitsConfig conversionBitsConfig, String string, Integer n, int n2, MMPSkanConfigMode mMPSkanConfigMode, Integer n3, Integer n4, List list, List list2, List list3, int n5, Object object) {
        if ((n5 & 1) != 0) {
            string = conversionBitsConfig.defaultCurrency;
        }
        if ((n5 & 2) != 0) {
            n = conversionBitsConfig.cutoffTime;
        }
        if ((n5 & 4) != 0) {
            n2 = conversionBitsConfig.lastConfigChangeTime;
        }
        if ((n5 & 8) != 0) {
            mMPSkanConfigMode = conversionBitsConfig.mmpSkanConfigMode;
        }
        if ((n5 & 0x10) != 0) {
            n3 = conversionBitsConfig.timerInterval;
        }
        if ((n5 & 0x20) != 0) {
            n4 = conversionBitsConfig.timerBucket;
        }
        if ((n5 & 0x40) != 0) {
            list = conversionBitsConfig.conversionValueRules;
        }
        if ((n5 & 0x80) != 0) {
            list2 = conversionBitsConfig.lockWindowRules;
        }
        if ((n5 & 0x100) != 0) {
            list3 = conversionBitsConfig.coarseCvConfigs;
        }
        return conversionBitsConfig.copy(string, n, n2, mMPSkanConfigMode, n3, n4, list, list2, list3);
    }

    @NotNull
    public String toString() {
        return "ConversionBitsConfig(defaultCurrency=" + this.defaultCurrency + ", cutoffTime=" + this.cutoffTime + ", lastConfigChangeTime=" + this.lastConfigChangeTime + ", mmpSkanConfigMode=" + this.mmpSkanConfigMode + ", timerInterval=" + this.timerInterval + ", timerBucket=" + this.timerBucket + ", conversionValueRules=" + this.conversionValueRules + ", lockWindowRules=" + this.lockWindowRules + ", coarseCvConfigs=" + this.coarseCvConfigs + ")";
    }

    public int hashCode() {
        int result = this.defaultCurrency == null ? 0 : this.defaultCurrency.hashCode();
        result = result * 31 + (this.cutoffTime == null ? 0 : ((Object)this.cutoffTime).hashCode());
        result = result * 31 + Integer.hashCode(this.lastConfigChangeTime);
        result = result * 31 + (this.mmpSkanConfigMode == null ? 0 : this.mmpSkanConfigMode.hashCode());
        result = result * 31 + (this.timerInterval == null ? 0 : ((Object)this.timerInterval).hashCode());
        result = result * 31 + (this.timerBucket == null ? 0 : ((Object)this.timerBucket).hashCode());
        result = result * 31 + ((Object)this.conversionValueRules).hashCode();
        result = result * 31 + (this.lockWindowRules == null ? 0 : ((Object)this.lockWindowRules).hashCode());
        result = result * 31 + (this.coarseCvConfigs == null ? 0 : ((Object)this.coarseCvConfigs).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionBitsConfig)) {
            return false;
        }
        ConversionBitsConfig conversionBitsConfig = (ConversionBitsConfig)other;
        if (!Intrinsics.areEqual((Object)this.defaultCurrency, (Object)conversionBitsConfig.defaultCurrency)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cutoffTime, (Object)conversionBitsConfig.cutoffTime)) {
            return false;
        }
        if (this.lastConfigChangeTime != conversionBitsConfig.lastConfigChangeTime) {
            return false;
        }
        if (this.mmpSkanConfigMode != conversionBitsConfig.mmpSkanConfigMode) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.timerInterval, (Object)conversionBitsConfig.timerInterval)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.timerBucket, (Object)conversionBitsConfig.timerBucket)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.conversionValueRules, conversionBitsConfig.conversionValueRules)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.lockWindowRules, conversionBitsConfig.lockWindowRules)) {
            return false;
        }
        return Intrinsics.areEqual(this.coarseCvConfigs, conversionBitsConfig.coarseCvConfigs);
    }
}

