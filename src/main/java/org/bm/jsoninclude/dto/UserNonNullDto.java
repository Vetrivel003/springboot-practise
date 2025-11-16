package org.bm.jsoninclude.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserNonNullDto {
    private String name;
    private Integer age;
    private List<String> tags; // empty still included
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private boolean active;
}
