/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.config.MeterRegistryConfig
 *  io.micrometer.core.instrument.config.MeterRegistryConfigValidator
 *  io.micrometer.core.instrument.config.validate.PropertyValidator
 *  io.micrometer.core.instrument.config.validate.Validated
 *  io.micrometer.core.instrument.push.PushRegistryConfig
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import io.micrometer.core.instrument.config.MeterRegistryConfig;
import io.micrometer.core.instrument.config.MeterRegistryConfigValidator;
import io.micrometer.core.instrument.config.validate.PropertyValidator;
import io.micrometer.core.instrument.config.validate.Validated;
import io.micrometer.core.instrument.push.PushRegistryConfig;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\f\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpConfig;", "Lio/micrometer/core/instrument/push/PushRegistryConfig;", "containerID", "", "prefix", "s3Bucket", "validate", "Lio/micrometer/core/instrument/config/validate/Validated;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public interface OtlpConfig
extends PushRegistryConfig {
    @NotNull
    public String prefix();

    @Nullable
    public String s3Bucket();

    @Nullable
    public String containerID();

    @NotNull
    public Validated<?> validate();

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @NotNull
        public static String prefix(@NotNull OtlpConfig $this) {
            return "otlp";
        }

        @Nullable
        public static String s3Bucket(@NotNull OtlpConfig $this) {
            return (String)PropertyValidator.getString((MeterRegistryConfig)((MeterRegistryConfig)$this), (String)"s3Bucket").orElse(null);
        }

        @Nullable
        public static String containerID(@NotNull OtlpConfig $this) {
            return (String)PropertyValidator.getString((MeterRegistryConfig)((MeterRegistryConfig)$this), (String)"containerID").orElse(null);
        }

        @NotNull
        public static Validated<?> validate(@NotNull OtlpConfig $this) {
            Function[] functionArray = new Function[]{DefaultImpls::validate$lambda$0, MeterRegistryConfigValidator.checkRequired((String)"s3Bucket", OtlpConfig::s3Bucket), MeterRegistryConfigValidator.checkRequired((String)"containerID", OtlpConfig::containerID)};
            Validated validated = MeterRegistryConfigValidator.checkAll((MeterRegistryConfig)((MeterRegistryConfig)$this), (Function[])functionArray);
            Intrinsics.checkNotNullExpressionValue((Object)validated, (String)"checkAll(...)");
            return validated;
        }

        private static Validated validate$lambda$0(OtlpConfig c) {
            Intrinsics.checkNotNull((Object)c, (String)"null cannot be cast to non-null type io.micrometer.core.instrument.push.PushRegistryConfig");
            return PushRegistryConfig.validate((PushRegistryConfig)c);
        }
    }
}

