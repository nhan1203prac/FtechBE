package com.ftech.qtht.controller;
import com.ftech.qtht.config.CheckPermission;
import com.ftech.qtht.dto.request.OrganizationAddRequest;
import com.ftech.qtht.dto.request.OrganizationEditRequest;
import com.ftech.qtht.dto.request.OrganizationFilterRequest;
import com.ftech.qtht.mapper.OrganizationMapper;
import com.ftech.qtht.service.OrganizationService;
import com.ftech.util.web.Response;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/qlht/organization")
@RequiredArgsConstructor
public class OrganizationController {
    private final OrganizationService organizationService;
    private final OrganizationMapper organizationMapper;

    @Operation(summary = "Lấy danh sách tổ chức", description = "Lấy danh sách tổ chức")
    @GetMapping("")
    @CheckPermission(api ="/qlht/organization", action = "VIEW")
    public Response<?> getall (@ModelAttribute OrganizationFilterRequest filter) {
        return Response.ok(organizationService.all(filter));
    }

    @PostMapping("")
    @CheckPermission(api = "/qtht/organization", action = "CREATE")
    public Response<?> create (@Valid @RequestBody OrganizationAddRequest request) {
        return Response.ok(organizationService.add(request));
    }

    @PutMapping("/{id}")
    @CheckPermission(api = "/qtht/organization", action = "UPDATE")
    public Response<?> update (@PathVariable String id , @Valid @RequestBody OrganizationEditRequest requet) {
        return Response.ok(organizationService.update(id, requet));
    }
}
