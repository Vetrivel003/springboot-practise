package org.bm.jsoninclude.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Optional;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY) // class level rule
public class UserMixedDto {

    private String name;  // empty removed

    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String email; // ALWAYS included even if null or ""

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Integer age; // null removed (doesn't follow NON_EMPTY)

    @JsonInclude(JsonInclude.Include.NON_ABSENT)
    private Optional<String> nickname; // Optional.empty removed

    private List<String> tags; // empty removed
}
