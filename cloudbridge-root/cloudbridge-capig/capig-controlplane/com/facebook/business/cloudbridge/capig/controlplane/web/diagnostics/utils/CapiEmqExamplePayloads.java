/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqExamplePayloads;", "", "()V", "emptyEmqPayload", "", "highEmqPayload", "getHighEmqPayload", "()Ljava/lang/String;", "lowEmqPayload", "getLowEmqPayload", "mixedEmqPayload", "noEmqPayload", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapiEmqExamplePayloads {
    @NotNull
    public static final CapiEmqExamplePayloads INSTANCE = new CapiEmqExamplePayloads();
    @NotNull
    private static final String highEmqPayload = "\n      {\n        \"web\": [\n          {\n            \"event_match_quality\": {\n              \"composite_score\": 6.2\n            },\n            \"event_name\": \"pLTVPurchase\"\n          },\n          {\n            \"event_match_quality\": {\n              \"composite_score\": 7.2\n            },\n            \"event_name\": \"CompleteRegistration\"\n          }\n        ]\n      }\n      ";
    @NotNull
    private static final String lowEmqPayload = "\n      {\n        \"web\": [\n          {\n            \"event_match_quality\": {\n              \"composite_score\": 2.1\n            },\n            \"event_name\": \"pLTVPurchase\"\n          },\n          {\n            \"event_match_quality\": {\n              \"composite_score\": 3.8\n            },\n            \"event_name\": \"CompleteRegistration\"\n          }\n        ]\n      }\n      ";
    @NotNull
    public static final String mixedEmqPayload = "\n      {\n        \"web\": [\n          {\n            \"event_match_quality\": {\n              \"composite_score\": 5.5\n            },\n            \"event_name\": \"Purchase\"\n          },\n          {\n            \"event_match_quality\": {\n              \"composite_score\": \"invalid_score\"\n            },\n            \"event_name\": \"ViewContent\"\n          },\n          {\n            \"event_name\": \"AddToCart\"\n          }\n        ]\n      }\n      ";
    @NotNull
    public static final String emptyEmqPayload = "\n      {\n        \"web\": []\n      }\n      ";
    @NotNull
    public static final String noEmqPayload = "\n      {\n        \"web\": [\n          {\n            \"event_name\": \"Purchase\"\n          },\n          {\n            \"event_name\": \"ViewContent\"\n          }\n        ]\n      }\n    ";

    private CapiEmqExamplePayloads() {
    }

    @NotNull
    public final String getHighEmqPayload() {
        return highEmqPayload;
    }

    @NotNull
    public final String getLowEmqPayload() {
        return lowEmqPayload;
    }
}

