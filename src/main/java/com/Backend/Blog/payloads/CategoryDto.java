package com.Backend.Blog.payloads;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {
    private int categoryId;
    @NotEmpty
    @Size(min = 3, max = 15,message = "characters should be in between 3 and 15")
    private String categoryTitle;
    @NotEmpty
    @Size(min = 6 ,max = 50,message ="characters should be in between 6 and 50" )
    private String categoryDescription;
}
