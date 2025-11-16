package org.bm.jsoninclude.controller;

import org.bm.jsoninclude.dto.UserDefaultDto;
import org.bm.jsoninclude.dto.UserMixedDto;
import org.bm.jsoninclude.dto.UserNonEmptyDto;
import org.bm.jsoninclude.dto.UserNonNullDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class UserController {

    @GetMapping("/default")
    public UserDefaultDto getDefault() {
        UserDefaultDto dto = new UserDefaultDto();
        dto.setTags(new ArrayList<>());
        return dto;
    }

    @GetMapping("/non-null")
    public UserNonNullDto getNonNull() {
        UserNonNullDto dto = new UserNonNullDto();
        dto.setTags(new ArrayList<>());
        return dto;
    }

    @GetMapping("/non-empty")
    public UserNonEmptyDto getNonEmpty() {
        return new UserNonEmptyDto();
    }

    @GetMapping("/mixed")
    public UserMixedDto getMixed() {
        UserMixedDto dto = new UserMixedDto();
        dto.setEmail(null);
        dto.setNickname(Optional.empty());
        dto.setTags(new ArrayList<>());
        dto.setName("");
        return dto;
    }
}
