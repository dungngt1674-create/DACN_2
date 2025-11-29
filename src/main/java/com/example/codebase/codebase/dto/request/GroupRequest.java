package com.example.codebase.codebase.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GroupRequest {
     String idFE;
    String groupName;
}
