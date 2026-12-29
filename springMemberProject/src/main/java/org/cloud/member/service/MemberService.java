package org.cloud.member.service;

import java.util.List;

import org.cloud.member.dto.MemberDto;

public interface MemberService {
	List<MemberDto> selectMemberList() throws Exception;
	void insertMember(MemberDto member) throws Exception;
	MemberDto selectDetail(String id) throws Exception;
	void updateMember(MemberDto member) throws Exception;
	void deleteMember(String id) throws Exception;
}
