package com.example.authorizationservice.util;

import com.example.authorizationservice.dto.ApiResponse;

public class Utils {
    public static ApiResponse<Object> Response(int status, String message, Object o) {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setStatus(status);
        apiResponse.setMessage(message);
        apiResponse.setData(o);
        return apiResponse;
    }
}
