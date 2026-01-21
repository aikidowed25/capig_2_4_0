/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/DiagnosticHelper;", "", "()V", "getDiagnosticEventCode", "Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticEventCode;", "key", "", "getEventName", "getIsFromFirstPartySource", "", "sourceType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DiagnosticHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String DIAGNOSTIC_KEY_DELIMITER = ";";
    public static final int DAY_IN_MIN = 1440;

    @Inject
    public DiagnosticHelper() {
    }

    @NotNull
    public final String getEventName(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        String[] stringArray = new String[]{DIAGNOSTIC_KEY_DELIMITER};
        return (String)CollectionsKt.first((List)StringsKt.split$default((CharSequence)key, (String[])stringArray, (boolean)false, (int)0, (int)6, null));
    }

    @Nullable
    public final DiagnosticEventCode getDiagnosticEventCode(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        String[] stringArray = new String[]{DIAGNOSTIC_KEY_DELIMITER};
        Object object = (String)CollectionsKt.getOrNull((List)StringsKt.split$default((CharSequence)key, (String[])stringArray, (boolean)false, (int)0, (int)6, null), (int)1);
        if (object == null || (object = StringsKt.toIntOrNull((String)object)) == null) {
            return null;
        }
        int code = (Integer)object;
        return DiagnosticEventCode.Companion.fromInt(code);
    }

    public final boolean getIsFromFirstPartySource(@NotNull DataSourceType sourceType) {
        Intrinsics.checkNotNullParameter((Object)sourceType, (String)"sourceType");
        return sourceType == DataSourceType.ADVERTISER_HOSTED_SDK || sourceType == DataSourceType.ADVERTISER_HOSTED_PIXEL;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/DiagnosticHelper$Companion;", "", "()V", "DAY_IN_MIN", "", "DIAGNOSTIC_KEY_DELIMITER", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

