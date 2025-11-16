package org.bm.jsoninclude.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class UserNonEmptyDto {
    private String name;    // "" removed
    private Integer age;    // null removed
    private List<String> tags; // [] removed
}
