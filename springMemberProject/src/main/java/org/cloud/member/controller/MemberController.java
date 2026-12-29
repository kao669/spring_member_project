package org.cloud.member.controller;

import java.util.List;

import org.cloud.member.dto.MemberDto;
import org.cloud.member.service.MemberService;
import org.cloud.member.service.MemberServiceImpl;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {
	private final MemberService memberService;
	private final MemberServiceImpl memberServiceImpl;
	
	@GetMapping("/openMemberList.do")
	public String openMemberList(Model model) throws Exception {
		List<MemberDto> memberList = memberService.selectMemberList();
		model.addAttribute("memberList", memberList);
		return "member/memberList";
	}
	
	@GetMapping("/openMemberWrite.do")
	public String openMemberWrite() {
		return "member/memberWrite";
	}
	
	@PostMapping("/insertMember.do")
	public String insertMember(MemberDto member) throws Exception {
		memberService.insertMember(member);
		return "redirect:/member/openMemberList.do";
	}
	
	@GetMapping("/openMemberDetail.do")
	public String openMemberDetail(@RequestParam("id") String id, Model model) throws Exception {
		MemberDto member = memberService.selectDetail(id);
		model.addAttribute("member", member);
		return "member/memberDetail";
	}
	
	@PostMapping("/updateMember.do")
	public String updateMember(MemberDto member) throws Exception {
		memberServiceImpl.updateMember(member);
		return "redirect:/member/openMemberList.do";
	}
	
	@PostMapping("/deleteMember.do")
	public String deleteMember(@RequestParam("id") String id) throws Exception {
		memberServiceImpl.deleteMember(id);
		return "redirect:/member/openMemberList.do";
	}
}
