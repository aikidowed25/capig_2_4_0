/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.meta.business.pipeline.core.util;

import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lcom/meta/business/pipeline/core/util/Web2AppEnrichmentUtils;", "", "()V", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
public final class Web2AppEnrichmentUtils {
    @NotNull
    public static final Companion Companion = new Companion(null);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bJ\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u000b"}, d2={"Lcom/meta/business/pipeline/core/util/Web2AppEnrichmentUtils$Companion;", "", "()V", "enrichUserData", "", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "updatedValues", "", "", "extractEnrichmentData", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nWeb2AppEnrichmentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Web2AppEnrichmentUtils.kt\ncom/meta/business/pipeline/core/util/Web2AppEnrichmentUtils$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Map<String, String> extractEnrichmentData(@NotNull ServerSideEvent event) {
            Map extractedData;
            block4: {
                String it;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                extractedData = new LinkedHashMap();
                ServerSideEvent.UserData userData = event.getUserData();
                if (userData == null) break block4;
                ServerSideEvent.UserData userData2 = userData;
                boolean bl = false;
                String string = userData2.getBrowserId();
                if (string != null) {
                    it = string;
                    boolean bl2 = false;
                    extractedData.put("fbp", it);
                }
                String string2 = userData2.getClickId();
                if (string2 != null) {
                    it = string2;
                    boolean bl3 = false;
                    extractedData.put("fbc", it);
                }
                String string3 = userData2.getClientIpAddress();
                if (string3 != null) {
                    it = string3;
                    boolean bl4 = false;
                    extractedData.put("client_ip_address", it);
                }
                String string4 = (String)CollectionsKt.firstOrNull((List)userData2.getExternalId());
                if (string4 != null) {
                    it = string4;
                    boolean bl5 = false;
                    extractedData.put("external_id", it);
                }
            }
            return extractedData;
        }

        public final void enrichUserData(@NotNull ServerSideEvent event, @NotNull Map<String, String> updatedValues) {
            block4: {
                String it;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                Intrinsics.checkNotNullParameter(updatedValues, (String)"updatedValues");
                if (event.getUserData() == null) {
                    event.setUserData(new ServerSideEvent.UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null));
                }
                ServerSideEvent.UserData userData = event.getUserData();
                Intrinsics.checkNotNull((Object)userData);
                ServerSideEvent.UserData userData2 = userData;
                String string = updatedValues.get("fbp");
                if (string != null) {
                    it = string;
                    boolean bl = false;
                    userData2.setBrowserId(it);
                }
                String string2 = updatedValues.get("fbc");
                if (string2 != null) {
                    it = string2;
                    boolean bl = false;
                    userData2.setClickId(it);
                }
                String string3 = updatedValues.get("client_ip_address");
                if (string3 != null) {
                    it = string3;
                    boolean bl = false;
                    userData2.setClientIpAddress(it);
                }
                String string4 = updatedValues.get("external_id");
                if (string4 == null) break block4;
                it = string4;
                boolean bl = false;
                userData2.setExternalId(CollectionsKt.listOf((Object)it));
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

