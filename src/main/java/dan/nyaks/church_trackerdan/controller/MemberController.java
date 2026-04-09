package dan.nyaks.church_trackerdan.controller;

import dan.nyaks.church_trackerdan.model.Member;
import dan.nyaks.church_trackerdan.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    @Autowired
    public MemberController( MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<Member> findAll() {
        return memberService.getAllMembers();
    }

    @PostMapping
    public Member save(@Valid @RequestBody Member member) {

        return memberService.addMember(member);
    }

    @GetMapping("/{id}")
    public Member getMember(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }
}
