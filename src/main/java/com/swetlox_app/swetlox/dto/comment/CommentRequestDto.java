package com.swetlox_app.swetlox.dto.comment;

import com.swetlox_app.swetlox.allenum.EntityType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentRequestDto {
    @NotBlank(message = "Entity ID is required")
    private String entityId;
    
    private EntityType entityType = EntityType.POST; // Default to POST
    
    @NotBlank(message = "Comment content cannot be empty")
    private String commentContent;
}
