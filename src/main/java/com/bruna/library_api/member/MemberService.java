package com.bruna.library_api.member;

import com.bruna.library_api.common.exception.BusinessException;
import com.bruna.library_api.member.dto.MemberRequest;
import com.bruna.library_api.member.dto.MemberResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    @Autowired
    public MemberService(MemberRepository memberRepository){
        this.memberRepository = memberRepository;
    }

    public Member toEntity(MemberRequest memberRequest){
        return new Member(memberRequest.name(), memberRequest.email());
    }

    public MemberResponse toResponse(Member member){
        return new MemberResponse(member.getId(), member.getName(), member.getEmail());
    }

    public MemberResponse createMember(MemberRequest memberRequest){
        if(memberRepository.existsByEmail(memberRequest.email())){
            throw new BusinessException("Email is already registered.");
        }
        Member memberEntity = toEntity(memberRequest);
        return toResponse(memberRepository.save(memberEntity));
    }

    public List<MemberResponse> findAllMembers(){
        return memberRepository.findAll().stream().map(this::toResponse).toList();
    }

}
