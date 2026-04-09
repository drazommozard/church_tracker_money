package dan.nyaks.church_trackerdan.service;


import dan.nyaks.church_trackerdan.ResourceNotFoundException;
import dan.nyaks.church_trackerdan.model.Member;
import dan.nyaks.church_trackerdan.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class MemberService {

    private MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member addMember( Member member) {
        return memberRepository.save(member);
    }
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
    }
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }


}
