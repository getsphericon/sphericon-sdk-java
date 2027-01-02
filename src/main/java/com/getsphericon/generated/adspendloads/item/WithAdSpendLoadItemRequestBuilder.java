package com.getsphericon.generated.adspendloads.item;

import com.getsphericon.generated.adspendloads.item.undo.UndoRequestBuilder;
import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /ad-spend-loads/{adSpendLoadId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithAdSpendLoadItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The undo property
     * @return a {@link UndoRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UndoRequestBuilder undo() {
        return new UndoRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithAdSpendLoadItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithAdSpendLoadItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/ad-spend-loads/{adSpendLoadId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithAdSpendLoadItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithAdSpendLoadItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/ad-spend-loads/{adSpendLoadId}", rawUrl);
    }
}
