package com.ftech.common.helper;

import org.springframework.data.jpa.domain.Specification;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class GenericSpecification {

    public static <T> Specification<T> likeField(String field, String value) {
        return (root, query, cb) -> {
            if (value != null && !value.isEmpty()) {
                try {
                    String decodedValue = URLDecoder.decode(value, StandardCharsets.UTF_8.toString());
                    String processedValue = SystemUtils.escapeAndRemoveAccentsSqlLike(decodedValue);
                    return cb.like(
                        cb.function("unaccent", String.class, cb.lower(root.get(field))),
                        "%" + processedValue.toLowerCase() + "%",
                        '\\'
                    );
                } catch (Exception e) {
                    String processedValue = SystemUtils.escapeAndRemoveAccentsSqlLike(value);
                    return cb.like(
                        cb.function("unaccent", String.class, cb.lower(root.get(field))),
                        "%" + processedValue.toLowerCase() + "%",
                        '\\'
                    );
                }
            }
            return cb.conjunction();
        };
    }

    public static <T> Specification<T> hasFieldIs(String field, Boolean value) {
        return ((root, query, criteriaBuilder) ->
            criteriaBuilder.equal(root.get(field), value)
        );
    }
}
