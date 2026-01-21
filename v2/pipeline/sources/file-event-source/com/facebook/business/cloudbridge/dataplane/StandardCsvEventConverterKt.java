/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.text.StringsKt
 */
package com.facebook.business.cloudbridge.dataplane;

import kotlin.Metadata;
import kotlin.text.StringsKt;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a8\u0006\u0003"}, d2={"orDefault", "", "default", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
public final class StandardCsvEventConverterKt {
    private static final String orDefault(String $this$orDefault, String string) {
        CharSequence charSequence = $this$orDefault;
        return charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? string : $this$orDefault;
    }

    public static final /* synthetic */ String access$orDefault(String $receiver, String string) {
        return StandardCsvEventConverterKt.orDefault($receiver, string);
    }
}

