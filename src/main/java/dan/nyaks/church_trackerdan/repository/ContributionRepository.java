package dan.nyaks.church_trackerdan.repository;

import dan.nyaks.church_trackerdan.model.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ContributionRepository extends JpaRepository<Contribution,Long> {

    public List<Contribution> findByMemberId(Long memberId);

    @Query("SELECT SUM(c.amount) FROM Contribution c")
    Double sumAllContributions();
}
