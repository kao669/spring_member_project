package org.cloud.member.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.cloud.member.dto.MemberDto;

@Mapper
public interface MemberMapper {
	List<MemberDto> selectMemberList() throws Exception;
	void insertMember(MemberDto member) throws Exception;
	MemberDto selectDetail(String id) throws Exception;
	void updateMember(MemberDto member) throws Exception;
	void deleteMember(String id) throws Exception;
}
