package com.example.codebase.codebase.service.impl;

import com.example.codebase.codebase.dto.request.GroupRequest;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.entity.Group;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.GroupMapper;
import com.example.codebase.codebase.repository.GroupRepository;
import com.example.codebase.codebase.service.GroupService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    GroupMapper mapper;
    @Override
    public List<GroupResponse> getAllGroups() {
        List<Group> list = groupRepository.findAll();
        List<GroupResponse> responses = list.stream().map(
                group -> mapper.toGroupResponse(group) ).toList();
        return  responses;
    }

    @Override
    public GroupResponse getGroudByIdFe(String idFE) {
       var group = groupRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.GROUP_NOT_EXISTED));
        GroupResponse response = mapper.toGroupResponse(group);
        return response;


    }

    @Override
    public GroupResponse createGroup(GroupRequest group) {

        if (groupRepository.existsByGroupName(group.getGroupName())) {
            throw new AppException(ErrorCode.GROUP_EXISTED);
        }
        var group1 = mapper.toGroup(group);


        group1.setIdFE(group1.getGroupName() + new Date().toString() );
        groupRepository.save(group1);

        var newGroup = groupRepository.findByIdFE(group1.getIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        GroupResponse response = mapper.toGroupResponse(newGroup);
        return response;
    }

    @Override
    public GroupResponse updateGroup(String idFE, GroupRequest group) {
        var existingGroup = groupRepository.findByIdFE(idFE)
                .orElseThrow(() -> new AppException(ErrorCode.GROUP_NOT_EXISTED));
        existingGroup.setGroupName(group.getGroupName());
        GroupResponse response = mapper.toGroupResponse(groupRepository.save(existingGroup));

        return response;
    }

    @Override
    public String deleteGroup(String idFE) {
        var group = groupRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        groupRepository.delete(group);
        return "Delete successfully";
    }
}