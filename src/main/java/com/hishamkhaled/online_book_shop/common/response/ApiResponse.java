package com.hishamkhaled.online_book_shop.common.response;


import java.util.List;

public record ApiResponse<T>(
        boolean success,
        String message,
        T data,
        PageMetadata pagination,
        List<ApiError> errors
) {

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data, null, null);
    }

    public static <T> ApiResponse<T> paginated(String message, T data, PageMetadata pagination) {
        return new ApiResponse<>(true, message, data, pagination, null);
    }

    public static <T> ApiResponse<T> failure(String message, List<ApiError> errors) {
        return new ApiResponse<>(false, message, null, null, errors);
    }
}
