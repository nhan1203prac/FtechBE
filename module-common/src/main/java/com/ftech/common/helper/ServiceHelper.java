package com.ftech.common.helper;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ServiceHelper {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <R> Map<String, Object> createResponse1(
        Integer pageNumber, Integer pageSize, Page<?> entities, List<R> items) {
        Map<String, Object> data = new HashMap<>();
        data.put("pageNumber", pageNumber);
        data.put("current", pageNumber + 1);
        data.put("pageSize", pageSize);
        data.put("total", entities.getTotalElements());
        data.put("items", items);
        return data;

    }

    public static Pageable createPageable(Integer page, Integer size, Sort sort) {
        if (page == null || size == null) {
            return PageRequest.of(0, Integer.MAX_VALUE, sort);
        }
        return PageRequest.of(page == 0 ? 0 : page - 1, size, sort);
    }


}
