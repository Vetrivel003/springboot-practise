package org.bm.jsoninclude.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.util.List;

@Data
public class UserDefaultDto {

    public UserDefaultDto() {
        this.age = 0;
    }
    private String name;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private int age;

    private List<String> tags;
}
