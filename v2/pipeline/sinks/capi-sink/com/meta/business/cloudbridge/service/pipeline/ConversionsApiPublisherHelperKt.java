/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiPublisherHelperKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"logger", "Lmu/KLogger;", "getRedactedToken", "", "capiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "isValidConfig", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
public final class ConversionsApiPublisherHelperKt {
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    public static final boolean isValidConfig(@NotNull DataDestinationConfig config, @Nullable MetaCAPIConfig capiConfig) {
        block5: {
            block4: {
                Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                if (!config.getEnabled()) {
                    logger.info((Function0)new Function0<Object>(config){
                        final /* synthetic */ DataDestinationConfig $config;
                        {
                            this.$config = $config;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Publishing disabled for " + this.$config.getId() + "; not sending event to Conversions API.";
                        }
                    });
                    return false;
                }
                MetaCAPIConfig metaCAPIConfig = capiConfig;
                CharSequence charSequence = metaCAPIConfig != null ? metaCAPIConfig.getDestinationId() : null;
                if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) break block4;
                MetaCAPIConfig metaCAPIConfig2 = capiConfig;
                charSequence = metaCAPIConfig2 != null ? metaCAPIConfig2.getAccessToken() : null;
                if (!(charSequence == null || StringsKt.isBlank((CharSequence)charSequence))) break block5;
            }
            logger.info((Function0)new Function0<Object>(capiConfig, config){
                final /* synthetic */ MetaCAPIConfig $capiConfig;
                final /* synthetic */ DataDestinationConfig $config;
                {
                    this.$capiConfig = $capiConfig;
                    this.$config = $config;
                    super(0);
                }

                public final Object invoke() {
                    MetaCAPIConfig metaCAPIConfig = this.$capiConfig;
                    MetaCAPIConfig redactedConfig = metaCAPIConfig != null ? MetaCAPIConfig.copy$default((MetaCAPIConfig)metaCAPIConfig, (String)ConversionsApiPublisherHelperKt.getRedactedToken(this.$capiConfig), null, null, null, null, (int)30, null) : null;
                    return "Invalid CAPI Config:" + redactedConfig + " for: " + this.$config.getId() + "; not sending event to Conversions API.";
                }
            });
            return false;
        }
        return true;
    }

    @Nullable
    public static final String getRedactedToken(@Nullable MetaCAPIConfig capiConfig) {
        String string;
        MetaCAPIConfig metaCAPIConfig = capiConfig;
        CharSequence charSequence = metaCAPIConfig != null ? metaCAPIConfig.getAccessToken() : null;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            MetaCAPIConfig metaCAPIConfig2 = capiConfig;
            string = metaCAPIConfig2 != null ? metaCAPIConfig2.getAccessToken() : null;
        } else {
            string = "REDACTED";
        }
        return string;
    }
}

