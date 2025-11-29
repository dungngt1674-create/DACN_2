package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.GroupRequest;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.entity.Group;

import java.util.List;
import java.util.Optional;

public interface GroupService {

    // Lấy tất cả group
    List<GroupResponse> getAllGroups();

    // Lấy group theo id
    GroupResponse getGroudByIdFe(String idFE);
    // Tạo mới group
    GroupResponse createGroup(GroupRequest group);

    // Cập nhật group
    GroupResponse updateGroup(String idFE, GroupRequest group);

    // Xóa group
    String deleteGroup(String idFE);
}