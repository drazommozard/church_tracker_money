package dan.nyaks.church_trackerdan.repository;

import dan.nyaks.church_trackerdan.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member ,Long> {

}
