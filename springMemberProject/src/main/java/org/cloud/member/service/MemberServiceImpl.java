package org.cloud.member.service;

import java.util.List;

import org.cloud.member.dto.MemberDto;
import org.cloud.member.mapper.MemberMapper;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
	private final MemberMapper memberMapper;
	
	@Override
	public List<MemberDto> selectMemberList() throws Exception {
		return memberMapper.selectMemberList();
	}
	
	@Override
	public void insertMember(MemberDto member) throws Exception {
		memberMapper.insertMember(member);
	}
	
	@Override
	public MemberDto selectDetail(String id) throws Exception {
		return memberMapper.selectDetail(id);
	}
	
	@Override
	public void updateMember(MemberDto member) throws Exception {
		memberMapper.updateMember(member);
	}
	
	@Override
	public void deleteMember(String id) throws Exception {
		memberMapper.deleteMember(id);
	}
}
