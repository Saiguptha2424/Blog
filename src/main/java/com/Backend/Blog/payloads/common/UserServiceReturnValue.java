package com.Backend.Blog.payloads.common;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserServiceReturnValue {
    private String status;
    private String errorCode;
    private ErrorData errorData;
    private UserServiceReturnValue data;
}
